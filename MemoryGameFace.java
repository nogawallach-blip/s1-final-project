
    // NOTE:  you are not expected to understand the contents of this class
//   you will be expected, inside your own class, to make an instance of
//   this class and to call 4 methods on it:
//
//     showBlock(int block, String text)   turns a block face up and shows the text
//     hideBlock(int block)                turns a block face down again
//     waitForClick()                      waits until a block is clicked, then
//                                         returns that block's number (1-20)
//     setMessage(String message)          adds a line to the message box
//
//   The board is 5 across x 4 down. Blocks are numbered 1-20, left to right,
//   top to bottom. Each block is 80 x 80 and starts every 100 pixels:
//
//                x =   0   100   200   300   400
//          y =   0     1     2     3     4     5
//          y = 100     6     7     8     9    10
//          y = 200    11    12    13    14    15
//          y = 300    16    17    18    19    20



////////////////////////////////////////////

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.concurrent.LinkedBlockingQueue;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;


@SuppressWarnings("serial")
public class MemoryGameFace extends JFrame {

    private final int WIDTH = 600;
    private final int HEIGHT = 600;

    private final int COLUMNS = 5;
    private final int ROWS = 4;
    private final int BLOCKS = 20;
    private final int BLOCK_SIZE = 80;
    private final int SPACING = 100;
    private final int PADDING = 20;
    private final int BOARD_WIDTH = 520;
    private final int BOARD_HEIGHT = 420;
    private final int MESSAGE_HEIGHT = 100;
    private final int GAP = 20;

    private final Color PAGE = new Color(238, 241, 245);
    private final Color BOARD = new Color(47, 62, 78);
    private final Color BLOCK_DOWN = new Color(91, 141, 239);
    private final Color BLOCK_UP = Color.white;
    private final Color TEXT = new Color(31, 41, 55);

    private BoardPanel boardPanel;
    private JTextArea textArea;
    private JScrollPane scroll;
    private String[] faceUp;
    private LinkedBlockingQueue<Integer> clicks;

    public static void main(String args[]) {
        new MemoryGameArray();
    }

    public MemoryGameFace() {
        init();

        if (SwingUtilities.isEventDispatchThread()) {
            createGUI();
            return;
        }
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    createGUI();
                }
            });
        } catch (Exception e) {
            System.err.println("createGUI didn't successfully complete");
        }
    }

    private void init() {
        faceUp = new String[BLOCKS];
        clicks = new LinkedBlockingQueue<Integer>();
    }

    private void createGUI() {
        setTitle("Memory Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new GridBagLayout());
        contentPane.setBackground(PAGE);
        contentPane.setPreferredSize(new Dimension(WIDTH, HEIGHT));

        boardPanel = new BoardPanel();
        boardPanel.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        boardPanel.setMinimumSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        contentPane.add(boardPanel, c);

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFocusable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setMargin(new Insets(8, 10, 8, 10));
        Font f = new Font(Font.SANS_SERIF, Font.BOLD, 16);
        textArea.setFont(f);
        scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(BOARD_WIDTH, MESSAGE_HEIGHT));
        scroll.setMinimumSize(new Dimension(BOARD_WIDTH, MESSAGE_HEIGHT));
        scroll.setBorder(BorderFactory.createLineBorder(BOARD, 2));

        c.gridy = 1;
        c.insets = new Insets(GAP, 0, 0, 0);
        contentPane.add(scroll, c);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setAlwaysOnTop(true);
        setAlwaysOnTop(false);
    }

    public void showBlock(int block, final String text) {
        final int slot = checkBlock(block);
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                faceUp[slot] = (text == null) ? "" : text;
                boardPanel.repaint();
            }
        });
    }

    public void hideBlock(int block) {
        final int slot = checkBlock(block);
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                faceUp[slot] = null;
                boardPanel.repaint();
            }
        });
    }

    public int waitForClick() {
        if (SwingUtilities.isEventDispatchThread()) {
            throw new IllegalStateException("waitForClick() would freeze the window if called from a Swing event");
        }
        clicks.clear();
        try {
            return clicks.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    public void setMessage(String message) {
        final String line = String.valueOf(message);
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                if (textArea.getDocument().getLength() > 0) {
                    textArea.append("\n");
                }
                textArea.append(line);
                textArea.setCaretPosition(textArea.getDocument().getLength());
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        JScrollBar bar = scroll.getVerticalScrollBar();
                        bar.setValue(bar.getMaximum());
                    }
                });
            }
        });
    }

    private int checkBlock(int block) {
        if (block < 1 || block > BLOCKS) {
            throw new IllegalArgumentException("block must be 1 to " + BLOCKS + ", not " + block);
        }
        return block - 1;
    }

    private void blockPressed(int px, int py) {
        int x = px - PADDING;
        int y = py - PADDING;
        if (x < 0 || y < 0) {
            return;
        }
        int column = x / SPACING;
        int row = y / SPACING;
        if (column >= COLUMNS || row >= ROWS) {
            return;
        }
        if (x % SPACING >= BLOCK_SIZE || y % SPACING >= BLOCK_SIZE) {
            return;
        }
        clicks.offer(row * COLUMNS + column + 1);
    }


    private class BoardPanel extends JPanel {
        public BoardPanel() {
            super();
            setOpaque(false);
            addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) {
                    if (SwingUtilities.isLeftMouseButton(e)) {
                        blockPressed(e.getX(), e.getY());
                    }
                }
            });
        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            g2.setColor(BOARD);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);

            for (int i = 0; i < BLOCKS; i++) {
                int x = PADDING + (i % COLUMNS) * SPACING;
                int y = PADDING + (i / COLUMNS) * SPACING;
                if (faceUp[i] == null) {
                    g2.setColor(BLOCK_DOWN);
                    g2.fillRoundRect(x, y, BLOCK_SIZE, BLOCK_SIZE, 16, 16);
                } else {
                    g2.setColor(BLOCK_UP);
                    g2.fillRoundRect(x, y, BLOCK_SIZE, BLOCK_SIZE, 16, 16);
                    drawText(g2, faceUp[i], x, y);
                }
            }
            g2.dispose();
        }

        private void drawText(Graphics2D g2, String text, int x, int y) {
            Graphics2D t = (Graphics2D) g2.create(x, y, BLOCK_SIZE, BLOCK_SIZE);
            int size = 28;
            Font font = new Font(Font.SANS_SERIF, Font.BOLD, size);
            FontMetrics fm = t.getFontMetrics(font);
            while (fm.stringWidth(text) > BLOCK_SIZE - 10 && size > 10) {
                size--;
                font = new Font(Font.SANS_SERIF, Font.BOLD, size);
                fm = t.getFontMetrics(font);
            }
            String shown = text;
            if (fm.stringWidth(shown) > BLOCK_SIZE - 10) {
                String dots = "...";
                while (shown.length() > 0 && fm.stringWidth(shown + dots) > BLOCK_SIZE - 10) {
                    shown = shown.substring(0, shown.length() - 1);
                }
                shown = shown + dots;
            }
            t.setFont(font);
            t.setColor(TEXT);
            int tx = (BLOCK_SIZE - fm.stringWidth(shown)) / 2;
            int ty = (BLOCK_SIZE - fm.getHeight()) / 2 + fm.getAscent();
            t.drawString(shown, tx, ty);
            t.dispose();
        }
    }
}

