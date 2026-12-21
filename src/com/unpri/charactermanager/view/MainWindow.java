
package com.unpri.charactermanager.view;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel cardsPanel;
    private JLabel countLabel;
    private JLabel statusLabel;
    private JLabel averageLevelLabel;

    public MainWindow(CharacterManager manager) {
        super("Character Manager - TP8");

        this.manager = manager;

        initComponents();

        pack();
        setMinimumSize(new Dimension(900, 480));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        getContentPane().setBackground(AppTheme.BG_MAIN);
        setLayout(new BorderLayout());

        add(createHeaderPanel(), BorderLayout.NORTH);

        add(
            new CharacterFormPanel(manager, this::refreshList),
            BorderLayout.WEST
        );

        add(createListArea(), BorderLayout.CENTER);
        add(createLegendPanel(), BorderLayout.EAST);
        add(createStatusPanel(), BorderLayout.SOUTH);

        refreshList();
    }

    // Memperbarui daftar karakter dan statistik secara dinamis
    private void refreshList() {

        cardsPanel.removeAll();

        for (Character c : manager.getAllCharacters()) {
            cardsPanel.add(createCharacterLabel(c));
        }

        cardsPanel.revalidate();
        cardsPanel.repaint();

        int total = manager.getTotalCharacters();

        countLabel.setText(total + " karakter");

        averageLevelLabel.setText(
            String.format(
                "Rata-rata Level: %.2f",
                manager.getAverageLevel()
            )
        );

        statusLabel.setText(
            "Total: " + total + " karakter | Siap"
        );
    }

    private JPanel createHeaderPanel() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(AppTheme.BG_MAIN);
        header.setBorder(
            BorderFactory.createEmptyBorder(16, 16, 8, 16)
        );

        JLabel title = new JLabel("Character Manager");

        title.setFont(AppTheme.FONT_TITLE);
        title.setForeground(AppTheme.TEXT_MAIN);

        countLabel = new JLabel(" ");

        countLabel.setFont(AppTheme.FONT_BODY);
        countLabel.setForeground(AppTheme.GOLD);

        header.add(title, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);

        return header;
    }

    private JPanel createListArea() {

        cardsPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        cardsPanel.setBackground(AppTheme.BG_MAIN);

        JPanel holder = new JPanel(new BorderLayout());

        holder.setBackground(AppTheme.BG_MAIN);
        holder.setBorder(
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        );

        holder.add(cardsPanel, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(holder);

        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BG_MAIN);
        scroll.setPreferredSize(new Dimension(420, 280));

        JPanel listContainer = new JPanel(new BorderLayout());
        listContainer.setBackground(AppTheme.BG_MAIN);

        listContainer.add(scroll, BorderLayout.CENTER);

        averageLevelLabel = new JLabel(
            "Rata-rata Level: 0.00",
            SwingConstants.CENTER
        );

        averageLevelLabel.setFont(AppTheme.FONT_BODY.deriveFont(
            java.awt.Font.BOLD, 16f
        ));

        averageLevelLabel.setForeground(AppTheme.GOLD);

        averageLevelLabel.setBorder(
            BorderFactory.createEmptyBorder(12, 5, 12, 5)
        );

        listContainer.add(averageLevelLabel, BorderLayout.SOUTH);

        return listContainer;
    }

    private JLabel createCharacterLabel(Character c) {

        String info =
            c.getName()
            + " | " + c.getType()
            + " | Lv." + c.getLevel()
            + " | HP:" + c.getHitPoints()
            + " | ATK:" + c.getAttackPower();

        JLabel lbl = new JLabel(info);

        lbl.setFont(AppTheme.FONT_BODY);
        lbl.setForeground(AppTheme.TEXT_LIGHT);
        lbl.setBackground(AppTheme.colorFor(c.getType()));
        lbl.setOpaque(true);
        lbl.setBorder(AppTheme.CARD_BORDER);

        lbl.setToolTipText(AppTheme.describe(c.getType()));

        lbl.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return lbl;
    }

    private JPanel createLegendPanel() {

        JPanel legend = new JPanel();

        legend.setLayout(
            new BoxLayout(legend, BoxLayout.Y_AXIS)
        );

        legend.setBackground(AppTheme.BG_MAIN);

        legend.setBorder(
            BorderFactory.createEmptyBorder(8, 8, 8, 16)
        );

        JLabel head = new JLabel("Legenda Role");

        head.setFont(
            AppTheme.FONT_BODY.deriveFont(
                java.awt.Font.BOLD
            )
        );

        head.setForeground(AppTheme.TEXT_MAIN);

        legend.add(head);
        legend.add(Box.createVerticalStrut(8));

        for (CharacterType type : CharacterType.values()) {

            JLabel chip = new JLabel(type.name());

            chip.setOpaque(true);
            chip.setBackground(AppTheme.colorFor(type));
            chip.setForeground(AppTheme.TEXT_LIGHT);
            chip.setFont(AppTheme.FONT_MONO);
            chip.setBorder(AppTheme.CARD_BORDER);
            chip.setToolTipText(AppTheme.describe(type));

            legend.add(chip);
            legend.add(Box.createVerticalStrut(6));
        }

        legend.add(Box.createVerticalGlue());

        return legend;
    }

    private JPanel createStatusPanel() {

        JPanel status = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 16, 6)
        );

        status.setBackground(AppTheme.BG_STATUS);

        statusLabel = new JLabel(" ");

        statusLabel.setFont(AppTheme.FONT_MONO);
        statusLabel.setForeground(AppTheme.TEXT_MUTED);

        status.add(statusLabel);

        return status;
    }
}
