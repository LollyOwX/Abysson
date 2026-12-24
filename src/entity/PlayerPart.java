package entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

// ── Pezzi d'armatura visibili: zone {x, y, larghezza, altezza} nello sprite 19x19 ──
// Ordine delle viste: giù, su, sinistra, destra. Con una sola vista, vale per tutte.
public enum PlayerPart {
    HELMET   (r(3, 3, 14, 9)),
    GORGET   (r(8, 12, 5, 2)),
    PAULDRON (r(4, 12, 4, 2,  13, 12, 3, 2)),
    REREBRACE(r()),
    COUTER   (r()),
    VANBRACE (r()),
    GAUNTLET (r(4, 14, 3, 3,  13, 14, 3, 3)),
    CUIRASSE (r(7, 14, 6, 3)),
    CUISSE   (r(5, 17, 10, 1)),
    POLEYN   (r()),
    GREAVE   (r()),
    SABATON  (r(5, 18, 10, 1));

    public static final int SPRITE = 19;
    private final int[][] views;

    PlayerPart(int[]... views) { this.views = views; }

    private static int[] r(int... xywh) { return xywh; }

    // ── Vista a partire dal nome del frame (es. "leftup_1") ──
    public static int view(String frame) {
        if (frame.contains("down")) return 0;
        if (frame.startsWith("left")) return 2;
        if (frame.startsWith("right")) return 3;
        return 1;
    }

    // ── Copia le zone di questo pezzo dallo sprite sorgente ──
    public void paste(Graphics2D g, BufferedImage source, int view) {
        int[] zones = views[view % views.length];
        for (int i = 0; i < zones.length; i += 4) {
            int x = zones[i], y = zones[i + 1], x2 = x + zones[i + 2], y2 = y + zones[i + 3];
            g.drawImage(source, x, y, x2, y2, x, y, x2, y2, null);
        }
    }
}