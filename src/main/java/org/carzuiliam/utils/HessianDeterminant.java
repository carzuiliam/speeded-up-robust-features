package org.carzuiliam.utils;

import org.carzuiliam.model.IntegralImage;

public class HessianDeterminant {

    public static float[][] calculate(IntegralImage ii, int filterSize) {
        int width = ii.width;
        int height = ii.height;
        float[][] determinant = new float[height][width];

        int halfSize = filterSize / 2;
        int quarterSize = filterSize / 4;

        for (int y = halfSize; y < height - halfSize; y++) {
            for (int x = halfSize; x < width - halfSize; x++) {

                int Dxx = ii.boxSum(x - halfSize, y - quarterSize, x + halfSize, y + quarterSize)
                        - 3 * ii.boxSum(x - quarterSize, y - quarterSize, x + quarterSize, y + quarterSize);

                int Dyy = ii.boxSum(x - quarterSize, y - halfSize, x + quarterSize, y + halfSize)
                        - 3 * ii.boxSum(x - quarterSize, y - quarterSize, x + quarterSize, y + quarterSize);

                int Dxy = ii.boxSum(x, y, x + quarterSize, y + quarterSize)
                        + ii.boxSum(x - quarterSize, y - quarterSize, x, y)
                        - ii.boxSum(x - quarterSize, y, x, y + quarterSize)
                        - ii.boxSum(x, y - quarterSize, x + quarterSize, y);

                determinant[y][x] = (Dxx * Dyy) - (0.81f * Dxy * Dxy);
            }
        }

        return determinant;
    }
}
