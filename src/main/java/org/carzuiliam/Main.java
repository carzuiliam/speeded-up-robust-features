package org.carzuiliam;

import org.carzuiliam.builder.SURFBuilder;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        SURFBuilder surfBuilder = new SURFBuilder()
                .setInputImage("images/lena.jpg")
                .setFilterSize(9)
                .setKeypointThreshold(1000f);

        surfBuilder.generate("integral_test.jpg");
    }
}
