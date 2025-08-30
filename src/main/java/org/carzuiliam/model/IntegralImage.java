package org.carzuiliam.model;

public class IntegralImage {
    public final int width;
    public final int height;
    public final int[][] integral;

    public IntegralImage(byte[] grayImage, int width, int height) {
        this.width = width;
        this.height = height;
        this.integral = new int[height][width];
        computeIntegral(grayImage);
    }

    private void computeIntegral(byte[] grayImage) {
        for (int y = 0; y < height; y++) {
            int rowSum = 0;

            for (int x = 0; x < width; x++) {
                rowSum += Byte.toUnsignedInt(grayImage[y * width + x]);

                if (y == 0) {
                    integral[y][x] = rowSum;
                } else {
                    integral[y][x] = rowSum + integral[y - 1][x];
                }
            }
        }
    }

    public int boxSum(int x1, int y1, int x2, int y2) {
        int A = (x1 > 0 && y1 > 0) ? integral[y1 - 1][x1 - 1] : 0;
        int B = (y1 > 0) ? integral[y1 - 1][x2] : 0;
        int C = (x1 > 0) ? integral[y2][x1 - 1] : 0;
        int D = integral[y2][x2];

        return D + A - B - C;
    }
}
