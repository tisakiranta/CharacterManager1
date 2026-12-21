
package com.unpri.charactermanager.view;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;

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
        super("Character Manager - TP12");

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
        header.setBorder(AppTheme.HEADER_BORDER);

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
        holder.setBorder(AppTheme.HOLDER_BORDER);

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

        averageLevelLabel.setFont(
            AppTheme.FONT_BODY.deriveFont(
                java.awt.Font.BOLD, 16f
            )
        );

        averageLevelLabel.setForeground(AppTheme.GOLD);
        averageLevelLabel.setBorder(AppTheme.AVERAGE_BORDER);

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

        // Mini Challenge: high level character
        if (c.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {
            lbl.setForeground(AppTheme.GOLD);
            lbl.setFont(AppTheme.FONT_BOLD);
        }

        lbl.setToolTipText(
            AppTheme.describe(c.getType())
        );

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
        legend.setBorder(AppTheme.LEGEND_BORDER);

        JLabel head = new JLabel("Legenda Role");

        head.setFont(AppTheme.FONT_BOLD);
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

    JPanel status = new JPanel(new BorderLayout());

    status.setBackground(AppTheme.BG_STATUS);
    status.setBorder(
        javax.swing.BorderFactory.createEmptyBorder(6, 16, 6, 16)
    );

    // Status di sebelah kiri
    statusLabel = new JLabel(" ");

    statusLabel.setFont(AppTheme.FONT_MONO);
    statusLabel.setForeground(AppTheme.TEXT_MUTED);

    // Versi aplikasi di sebelah kanan
    JLabel versionLabel = new JLabel("v0.5");

    versionLabel.setFont(AppTheme.FONT_MONO);
    versionLabel.setForeground(AppTheme.GOLD);

    status.add(statusLabel, BorderLayout.WEST);
    status.add(versionLabel, BorderLayout.EAST);

    return status;
}
}
