
package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeCombo;

    @FXML
    private ComboBox<String> filterCombo;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Label nameCounter;

    @FXML
    private Label errorLabel;

    @FXML
    private Label headerLabel;

    @FXML
    private Label detailLabel;

    @FXML
    private Label averageLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private FlowPane cardsBox;

    @FXML
    private Button saveButton;

    @FXML
    private Button deleteButton;

    private CharacterManager manager;

    private Character selectedCharacter;
    private VBox selectedCard;

    // Menghubungkan Model dengan Controller
    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    // Inisialisasi komponen FXML
    @FXML
    private void initialize() {

        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.setValue(CharacterType.WARRIOR);

        filterCombo.getItems().setAll(
                "SEMUA",
                "WARRIOR",
                "MAGE",
                "ARCHER",
                "HEALER"
        );

        filterCombo.setValue("SEMUA");

        SpinnerValueFactory.IntegerSpinnerValueFactory factory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1, 99, 1
                );

        levelSpinner.setValueFactory(factory);

        typeCombo.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

                    if (newValue == null) {
                        return;
                    }

                    int maximum = newValue == CharacterType.MAGE ? 60 : 99;

                    factory.setMax(maximum);

                    if (factory.getValue() > maximum) {
                        factory.setValue(maximum);
                    }
                }
        );

        // ChangeListener untuk counter nama
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    int length = newValue.length();

                    nameCounter.setText(length + "/20");

                    saveButton.setDisable(newValue.isBlank());

                    // Menghapus pesan error ketika pengguna mengetik
                    errorLabel.setText("");
                }
        );

        deleteButton.setDisable(true);

        nameCounter.setText("0/20");
    }

    // Menyimpan karakter
    @FXML
    private void handleSave() {

        if (manager == null) {
            statusLabel.setText("Model belum terhubung.");
            return;
        }

        String name = nameField.getText();
        CharacterType type = typeCombo.getValue();
        Integer level = levelSpinner.getValue();

        // Validasi nama kosong
        if (name == null || name.isBlank()) {
            errorLabel.setText("Nama karakter wajib diisi.");
            return;
        }

        // Validasi panjang nama
        if (name.length() < 3 || name.length() > 20) {
            errorLabel.setText(
                    "Nama harus terdiri dari 3 sampai 20 karakter."
            );
            return;
        }

        // Validasi format nama
        if (!name.matches("\\p{L}+(?: \\p{L}+)*")) {
            errorLabel.setText(
                    "Nama hanya boleh berisi huruf dan satu spasi."
            );
            return;
        }

        // Validasi nama duplikat
        if (manager.isNameTaken(name)) {
            errorLabel.setText("Nama karakter sudah digunakan.");
            return;
        }

        try {

            Character character = new Character(name, type, level);

            boolean success = manager.addCharacter(character);

            if (success) {
                refreshList();

                statusLabel.setText(
                        "Karakter " + name + " berhasil disimpan."
                );

                resetForm();
            } else {
                errorLabel.setText("Karakter gagal disimpan.");
            }

        } catch (IllegalArgumentException exception) {
            errorLabel.setText(exception.getMessage());
        }
    }

    // Reset form
    @FXML
    private void handleReset() {
        resetForm();
    }

    private void resetForm() {

        nameField.clear();

        typeCombo.setValue(CharacterType.WARRIOR);

        levelSpinner.getValueFactory().setValue(1);

        errorLabel.setText("");

        selectedCharacter = null;
        selectedCard = null;

        deleteButton.setDisable(true);

        detailLabel.setText(
                "Pilih karakter untuk melihat detail."
        );

        refreshList();
    }

    // Menangani tombol ESC pada nameField
    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {

            resetForm();

            statusLabel.setText("Form berhasil direset.");

            event.consume();
        }
    }

    // Filter karakter berdasarkan role
    @FXML
    private void handleFilter() {

        if (manager == null || filterCombo.getValue() == null) {
            return;
        }

        refreshList();
    }

    // Menghapus karakter yang dipilih
    @FXML
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            return;
        }

        String name = selectedCharacter.getName();

        boolean success = manager.removeCharacter(name);

        if (success) {

            selectedCharacter = null;
            selectedCard = null;

            deleteButton.setDisable(true);

            refreshList();

            statusLabel.setText(
                    "Karakter " + name + " berhasil dihapus."
            );

            detailLabel.setText(
                    "Pilih karakter untuk melihat detail."
            );
        }
    }

    // Memperbarui daftar kartu
    private void refreshList() {

        if (manager == null) {
            return;
        }

        cardsBox.getChildren().clear();

        selectedCharacter = null;
        selectedCard = null;

        deleteButton.setDisable(true);

        ArrayList<Character> characters;

        String selectedFilter = filterCombo.getValue();

        if (selectedFilter == null || selectedFilter.equals("SEMUA")) {

            characters = manager.getAllCharacters();

        } else {

            CharacterType type =
                    CharacterType.valueOf(selectedFilter);

            // Filter dilakukan oleh Model
            characters = manager.findByType(type);
        }

        headerLabel.setText(
                characters.size() + " dari "
                + manager.getTotalCharacters() + " karakter"
        );

        averageLabel.setText(
                String.format(
                        "Rata-rata level: %.2f",
                        manager.getAverageLevel()
                )
        );

        // Fitur tambahan: pesan ketika daftar kosong
        if (characters.isEmpty()) {

            Label emptyLabel = new Label(
                    "Belum ada karakter pada daftar ini."
            );

            emptyLabel.setStyle(
                    "-fx-text-fill: #AAB2D5;"
                    + "-fx-font-size: 15px;"
                    + "-fx-padding: 20px;"
            );

            cardsBox.getChildren().add(emptyLabel);

            return;
        }

        for (Character character : characters) {
            createCharacterCard(character);
        }
    }

    // Membuat kartu karakter
    private void createCharacterCard(Character character) {

        VBox card = new VBox(8);

        card.setPrefWidth(220);
        card.setMinHeight(150);
        card.setStyle(defaultCardStyle());

        Label nameLabel = new Label(character.getName());

        nameLabel.setStyle(
                "-fx-text-fill: #FFD166;"
                + "-fx-font-size: 17px;"
                + "-fx-font-weight: bold;"
        );

        Label typeLabel = new Label(
                "Role: " + character.getType()
        );

        Label levelLabel = new Label(
                "Level: " + character.getLevel()
        );

        Label hpLabel = new Label(
                "HP: " + character.getHitPoints()
        );

        Label attackLabel = new Label(
                "Attack: " + character.getAttackPower()
        );

        typeLabel.setStyle("-fx-text-fill: white;");
        levelLabel.setStyle("-fx-text-fill: white;");
        hpLabel.setStyle("-fx-text-fill: white;");
        attackLabel.setStyle("-fx-text-fill: white;");

        card.getChildren().addAll(
                nameLabel,
                typeLabel,
                levelLabel,
                hpLabel,
                attackLabel
        );

        card.setPadding(new javafx.geometry.Insets(15));

        // MouseEvent: hover masuk
        card.setOnMouseEntered(event -> {

            if (card != selectedCard) {
                card.setStyle(hoverCardStyle());
            }
        });

        // MouseEvent: hover keluar
        card.setOnMouseExited(event -> {

            if (card != selectedCard) {
                card.setStyle(defaultCardStyle());
            }
        });

        // MouseEvent: klik dan double-click
        card.setOnMouseClicked(event -> {

            selectCard(card, character);

            // Double-click menyalin nama ke form
            if (event.getClickCount() == 2) {

                nameField.setText(character.getName());

                nameField.positionCaret(
                        nameField.getText().length()
                );

                nameField.requestFocus();

                statusLabel.setText(
                        "Nama " + character.getName()
                        + " disalin ke form."
                );
            }
        });

        cardsBox.getChildren().add(card);
    }

    // Memilih kartu karakter
    private void selectCard(VBox card, Character character) {

        if (selectedCard != null) {
            selectedCard.setStyle(defaultCardStyle());
        }

        selectedCard = card;
        selectedCharacter = character;

        selectedCard.setStyle(selectedCardStyle());

        deleteButton.setDisable(false);

        detailLabel.setText(
                "Nama: " + character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
                + " | HP: " + character.getHitPoints()
                + " | Attack: " + character.getAttackPower()
        );

        statusLabel.setText(
                "Karakter " + character.getName() + " dipilih."
        );
    }

    // Style kartu normal
    private String defaultCardStyle() {

        return "-fx-background-color: #1C2033;"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: #343B59;"
                + "-fx-border-radius: 12;"
                + "-fx-border-width: 1;"
                + "-fx-cursor: hand;";
    }

    // Style ketika hover
    private String hoverCardStyle() {

        return "-fx-background-color: #252B43;"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: #FFD166;"
                + "-fx-border-radius: 12;"
                + "-fx-border-width: 2;"
                + "-fx-cursor: hand;";
    }

    // Style ketika dipilih
    private String selectedCardStyle() {

        return "-fx-background-color: #343B59;"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: #FFD166;"
                + "-fx-border-radius: 12;"
                + "-fx-border-width: 3;"
                + "-fx-cursor: hand;";
    }
}
