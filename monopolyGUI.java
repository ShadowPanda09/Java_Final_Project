/*
This WHOLE file is Claude carried - most of it is pretty much written by claude. Very few changes
*/


import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Simple Swing window that draws the Monopoly board and shows each player
 * as a colored circle. Call refresh() after anything changes (a move, a
 * purchase, rent, etc.) to redraw.
 */
public class monopolyGUI extends JFrame {

    private final BoardPanel panel;

    public monopolyGUI(ArrayList<square> board, List<player> players) {
        super("Monopoly");
        panel = new BoardPanel(board, players);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /** Redraws the board. Safe to call from your game loop. */
    public void refresh() {
        panel.repaint();
    }

    // ------------------------------------------------------------------

    private static class BoardPanel extends JPanel {

        private static final Color[] PLAYER_COLORS = {
            new Color(220, 20, 60),   // red
            new Color(30, 100, 230),  // blue
            new Color(34, 160, 60),   // green
            new Color(150, 60, 200)   // purple
        };

        private final ArrayList<square> board;
        private final List<player> players;

        BoardPanel(ArrayList<square> board, List<player> players) {
            this.board = board;
            this.players = players;
            setPreferredSize(new Dimension(880, 880));
            setBackground(Color.WHITE);
        }

        /** Maps a board position (0-39) to a {col, row} on an 11x11 grid. Go is bottom-right. */
        private int[] gridPos(int pos) {
            if (pos <= 10) return new int[] {10 - pos, 10};          // bottom row, right to left
            if (pos <= 20) return new int[] {0, 10 - (pos - 10)};    // left column, bottom to top
            if (pos <= 30) return new int[] {pos - 20, 0};           // top row, left to right
            return new int[] {10, pos - 30};                         // right column, top to bottom
        }

        private Color colorFor(String name) {
            switch (name) {
                case "Brown":      return new Color(139, 69, 19);
                case "Light Blue": return new Color(135, 206, 250);
                case "Pink":       return new Color(255, 105, 180);
                case "Orange":     return new Color(255, 165, 0);
                case "Red":        return new Color(220, 30, 30);
                case "Yellow":     return new Color(255, 230, 0);
                case "Green":      return new Color(30, 150, 60);
                case "Dark Blue":  return new Color(20, 40, 160);
                default:           return Color.GRAY;
            }
        }

        private Color colorOf(player p) {
            int i = players.indexOf(p);
            return i < 0 ? Color.BLACK : PLAYER_COLORS[i % PLAYER_COLORS.length];
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int cell = Math.min(getWidth(), getHeight()) / 11;
            int offX = (getWidth() - cell * 11) / 2;
            int offY = (getHeight() - cell * 11) / 2;

            // squares
            for (square s : board) {
                int[] rc = gridPos(s.getPosition());
                drawSquare(g, s, offX + rc[0] * cell, offY + rc[1] * cell, cell, rc[0], rc[1]);
            }

            drawCenter(g, offX + cell * 2, offY + cell * 2, cell * 7);

            // tokens (drawn last so they sit on top)
            int tokenD = Math.max(10, cell / 4);
            int[] countOnSquare = new int[40];
            for (player p : players) {
                if (p.isBankrupt()) continue;
                int pos = p.getPosition();
                int slot = countOnSquare[pos]++;
                int[] rc = gridPos(pos);
                int x = offX + rc[0] * cell;
                int y = offY + rc[1] * cell;
                int tx = x + cell / 2 - tokenD + (slot % 2) * tokenD;
                int ty = y + cell - 2 * tokenD - 4 + (slot / 2) * tokenD;
                g.setColor(colorOf(p));
                g.fillOval(tx, ty, tokenD, tokenD);
                g.setColor(Color.BLACK);
                g.setStroke(new BasicStroke(1.5f));
                g.drawOval(tx, ty, tokenD, tokenD);
            }
        }

        private void drawSquare(Graphics2D g, square s, int x, int y, int cell, int col, int row) {
            g.setColor(new Color(205, 230, 209));
            g.fillRect(x, y, cell, cell);

            // color band on the side facing the middle of the board
            if (s instanceof colorproperty) {
                int band = cell / 5;
                g.setColor(colorFor(((colorproperty) s).getColor()));
                if (row == 10)      g.fillRect(x, y, cell, band);
                else if (row == 0)  g.fillRect(x, y + cell - band, cell, band);
                else if (col == 0)  g.fillRect(x + cell - band, y, band, cell);
                else                g.fillRect(x, y, band, cell);
            }

            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(1f));
            g.drawRect(x, y, cell, cell);

            // owner outline
            if (s instanceof property) {
                property prop = (property) s;
                if (prop.getOwner() != null) {
                    g.setColor(colorOf(prop.getOwner()));
                    g.setStroke(new BasicStroke(4f));
                    g.drawRect(x + 2, y + 2, cell - 4, cell - 4);
                    if (prop.isMortgaged()) {
                        g.setColor(Color.BLACK);
                        g.drawLine(x + 4, y + 4, x + cell - 4, y + cell - 4);
                    }
                }
            }

            // label
            String[] lines;
            if (s instanceof property) {
                property prop = (property) s;
                lines = (prop.getName() + "|$" + prop.getCost()).split("[ |]");
            } else if (s instanceof actionSquares) {
                actionSquares a = (actionSquares) s;
                String t = a.getActionType();
                if (t.equals("Go"))            lines = new String[] {"GO", "Collect", "$" + a.getAmount()};
                else if (t.equals("Tax"))      lines = new String[] {"Tax", "Pay $" + a.getAmount()};
                else                           lines = t.split(" ");
            } else {
                lines = new String[] {s.getName()};
            }

            g.setFont(new Font("SansSerif", Font.BOLD, Math.max(8, cell / 8)));
            FontMetrics fm = g.getFontMetrics();
            int lineH = fm.getHeight() - 2;
            int textY = y + cell / 4 + fm.getAscent() / 2;
            if (s instanceof colorproperty && row == 10) textY += cell / 6;
            g.setColor(Color.BLACK);
            for (String line : lines) {
                g.drawString(line, x + (cell - fm.stringWidth(line)) / 2, textY);
                textY += lineH;
            }
        }

        private void drawCenter(Graphics2D g, int x, int y, int size) {
            g.setColor(new Color(235, 245, 235));
            g.fillRect(x, y, size, size);

            g.setColor(new Color(200, 30, 30));
            g.setFont(new Font("SansSerif", Font.BOLD, size / 9));
            FontMetrics fm = g.getFontMetrics();
            String title = "MONOPOLY";
            g.drawString(title, x + (size - fm.stringWidth(title)) / 2, y + size / 4);

            g.setFont(new Font("SansSerif", Font.PLAIN, Math.max(12, size / 20)));
            fm = g.getFontMetrics();
            int rowH = fm.getHeight() + 10;
            int ty = y + size / 3 + 20;
            int dot = fm.getHeight() - 4;

            for (player p : players) {
                g.setColor(colorOf(p));
                g.fillOval(x + size / 8, ty - dot + 2, dot, dot);
                g.setColor(Color.BLACK);
                g.drawOval(x + size / 8, ty - dot + 2, dot, dot);

                String status = p.getName() + "   $" + p.getMoney()
                        + "   (" + p.getProperties().size() + " props)";
                if (p.isInJail()) status += "  [JAIL]";
                if (p.isBankrupt()) status = p.getName() + "  BANKRUPT";
                g.drawString(status, x + size / 8 + dot + 10, ty);
                ty += rowH;
            }
        }
    }
}