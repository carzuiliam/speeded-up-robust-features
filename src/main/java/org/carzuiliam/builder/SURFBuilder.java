package org.carzuiliam.builder;

import org.carzuiliam.model.HessianDetector;
import org.carzuiliam.model.IntegralImage;
import org.carzuiliam.model.KeyPoint;
import org.carzuiliam.utils.HessianDeterminant;
import org.carzuiliam.utils.ImageUtils;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class SURFBuilder {

    private BufferedImage inputImage;
    private IntegralImage integralImage;
    private float[][] determinant;
    private int filterSize;
    private float keypointThreshold;

    public SURFBuilder() {
        this.filterSize = 9;
        this.keypointThreshold = 1000f;
    }

    public SURFBuilder setInputImage(String resourceName) throws IOException {
        if (resourceName == null) {
            this.inputImage = null;
            return this;
        }

        InputStream input = getClass().getClassLoader().getResourceAsStream(resourceName);
        if (input == null) {
            throw new FileNotFoundException("File " + resourceName + " not found.");
        }

        this.inputImage = ImageIO.read(input);
        return this;
    }

    public SURFBuilder setFilterSize(int filterSize) {
        this.filterSize = filterSize;
        return this;
    }

    public SURFBuilder setKeypointThreshold(float threshold) {
        this.keypointThreshold = threshold;
        return this;
    }

    public void generate(String filename) throws IOException {
        if (this.inputImage == null) {
            throw new IllegalStateException("No input image set.");
        }

        int width = this.inputImage.getWidth();
        int height = this.inputImage.getHeight();

        byte[] gray = ImageUtils.readImageToByteArray(this.inputImage);
        this.integralImage = new IntegralImage(gray, width, height);
        this.determinant = HessianDeterminant.calculate(this.integralImage, this.filterSize);

        HessianDetector detector = new HessianDetector(this.determinant, this.filterSize, this.keypointThreshold);
        List<KeyPoint> keypoints = detector.detect();
        System.out.println("Detectados " + keypoints.size() + " keypoints.");

        BufferedImage outputImg = drawKeypoints(gray, width, height, keypoints);
        ImageIO.write(outputImg, "jpg", new java.io.File("target/output", filename));
    }

    private BufferedImage drawKeypoints(byte[] gray, int width, int height, List<KeyPoint> keypoints) {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int val = Byte.toUnsignedInt(gray[y * width + x]);
                int rgb = (val << 16) | (val << 8) | val;
                img.setRGB(x, y, rgb);
            }
        }

        Graphics2D g = img.createGraphics();
        g.setColor(Color.RED);

        for (KeyPoint kp : keypoints) {
            int x = kp.x();
            int y = kp.y();
            int r = Math.max(1, kp.scale() / 2);
            g.drawOval(x - r, y - r, 2 * r, 2 * r);
        }

        g.dispose();

        return img;
    }
}
