package org.carzuiliam.model;

import java.util.ArrayList;
import java.util.List;

public class HessianDetector {

    private final float[][] determinant;
    private final int scale;
    private final float threshold;

    public HessianDetector(float[][] determinant, int scale, float threshold) {
        this.determinant = determinant;
        this.scale = scale;
        this.threshold = threshold;
    }

    public List<KeyPoint> detect() {
        List<KeyPoint> keypoints = new ArrayList<>();

        int height = determinant.length;
        int width = determinant[0].length;

        for (int y = 1; y < height - 1; y++) {
            for (int x = 1; x < width - 1; x++) {
                float val = determinant[y][x];

                if (val < threshold) continue; // descarta fracos

                // Checa se é máximo local na vizinhança 3x3
                if (isLocalMaximum(x, y, val)) {
                    keypoints.add(new KeyPoint(x, y, scale, val));
                }
            }
        }

        return keypoints;
    }

    private boolean isLocalMaximum(int cx, int cy, float centerVal) {
        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                if (dx == 0 && dy == 0) continue;
                if (determinant[cy + dy][cx + dx] >= centerVal) {
                    return false;
                }
            }
        }
        return true;
    }
}
