package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BlockPuzzleUI extends JFrame {

    private JButton[][] boardButtons;
    private Board currentBoard;
    private JComboBox<BlockName>[] blockSelectors;
    private JTextArea outputArea;
    private JButton solveButton;
    private JButton resetButton;

    // Modern fonts
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font OUTPUT_FONT = new Font("Consolas", Font.PLAIN, 12);

    public BlockPuzzleUI() {
        setTitle("Block Puzzle Solver");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        currentBoard = new Board();

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(Color.WHITE);

        // Board panel
        JPanel boardPanel = createBoardPanel();

        // Control panel
        JPanel controlPanel = createControlPanel();

        // Output panel
        JPanel outputPanel = createOutputPanel();

        mainPanel.add(boardPanel, BorderLayout.WEST);
        mainPanel.add(controlPanel, BorderLayout.CENTER);
        mainPanel.add(outputPanel, BorderLayout.SOUTH);

        add(mainPanel);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createBoardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Board (Click to toggle cells)");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 10, 5));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(8, 8, 2, 2));
        gridPanel.setBackground(Color.DARK_GRAY);
        gridPanel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 3));

        boardButtons = new JButton[8][8];

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                final int row = i;
                final int col = j;

                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(50, 50));
                btn.setBackground(Color.WHITE);
                btn.setFocusPainted(false);
                btn.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
                btn.setOpaque(true);

                btn.addActionListener(e -> {
                    currentBoard.table[row][col] = !currentBoard.table[row][col];
                    updateBoardDisplay();
                });

                boardButtons[i][j] = btn;
                gridPanel.add(btn);
            }
        }

        panel.add(gridPanel, BorderLayout.CENTER);
        return panel;
    }

    @SuppressWarnings("unchecked")
    private JPanel createControlPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Controls"));

        // Block selectors
        JPanel blockPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        blockSelectors = new JComboBox[3];

        for (int i = 0; i < 3; i++) {
            JLabel label = new JLabel("Block " + (i + 1) + ":");
            JComboBox<BlockName> combo = new JComboBox<>(BlockName.values());
            blockSelectors[i] = combo;

            blockPanel.add(label);
            blockPanel.add(combo);
        }

        // Set default values
        blockSelectors[0].setSelectedItem(BlockName.HORIZONTAL_FIVE);
        blockSelectors[1].setSelectedItem(BlockName.LARGE_SQUARE);
        blockSelectors[2].setSelectedItem(BlockName.UP_T);

        panel.add(blockPanel);
        panel.add(Box.createVerticalStrut(10));

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 5, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        solveButton = new JButton("Solve Puzzle");
        solveButton.setFont(BUTTON_FONT);
        solveButton.setBackground(new Color(34, 139, 34));
        solveButton.setForeground(Color.WHITE);
        solveButton.setFocusPainted(false);
        solveButton.setOpaque(true);
        solveButton.setBorderPainted(false);
        solveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        solveButton.addActionListener(e -> solvePuzzle());

        // Hover effect for solve button
        solveButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                solveButton.setBackground(new Color(40, 167, 69));
            }
            public void mouseExited(MouseEvent e) {
                solveButton.setBackground(new Color(34, 139, 34));
            }
        });

        resetButton = new JButton("Reset to Empty Board");
        resetButton.setFont(BUTTON_FONT);
        resetButton.setBackground(new Color(220, 53, 69));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        resetButton.setOpaque(true);
        resetButton.setBorderPainted(false);
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        resetButton.addActionListener(e -> resetBoard());

        // Hover effect for reset button
        resetButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                resetButton.setBackground(new Color(200, 35, 51));
            }
            public void mouseExited(MouseEvent e) {
                resetButton.setBackground(new Color(220, 53, 69));
            }
        });

        buttonPanel.add(solveButton);
        buttonPanel.add(resetButton);

        panel.add(buttonPanel);

        return panel;
    }

    private JPanel createOutputPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Output");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 10, 5));
        panel.add(titleLabel, BorderLayout.NORTH);

        outputArea = new JTextArea(10, 50);
        outputArea.setEditable(false);
        outputArea.setFont(OUTPUT_FONT);
        outputArea.setBackground(new Color(248, 249, 250));
        outputArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void updateBoardDisplay() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (currentBoard.table[i][j]) {
                    boardButtons[i][j].setBackground(new Color(59, 130, 246));
                } else {
                    boardButtons[i][j].setBackground(Color.WHITE);
                }
            }
        }
    }

    private void solvePuzzle() {
        outputArea.setText("Solving...\n");

        BlockName[] hand = new BlockName[3];
        hand[0] = (BlockName) blockSelectors[0].getSelectedItem();
        hand[1] = (BlockName) blockSelectors[1].getSelectedItem();
        hand[2] = (BlockName) blockSelectors[2].getSelectedItem();

        // Create a copy of the current board for solving
        Board solveBoard = Main.deepCopyBoard(currentBoard);

        Solution sol = Main.findSolution(solveBoard, hand);

        if (sol != null) {
            outputArea.append("Solution found!\n\n");
            outputArea.append(sol.toString() + "\n\n");

            // Apply a solution to the board
            currentBoard.play(sol.mostTopLefts[0], (BlockName) sol.order[0]);
            currentBoard.play(sol.mostTopLefts[1], (BlockName) sol.order[1]);
            currentBoard.play(sol.mostTopLefts[2], (BlockName) sol.order[2]);

            updateBoardDisplay();

            outputArea.append("Board updated with solution.\n");
            outputArea.append("The new board state is now ready.\n");
            outputArea.append("Select new blocks and click 'Solve Puzzle' again, or 'Reset to Empty Board' to start over.\n");
        } else {
            outputArea.append("No solution found for this configuration.\n");
        }
    }

    private void resetBoard() {
        currentBoard = new Board();
        updateBoardDisplay();
        outputArea.setText("Board reset to empty state.\n");
    }

    public static void main(String[] args) {

        BlockDecoder bd = new BlockDecoder();

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new BlockPuzzleUI();
        });
    }
}