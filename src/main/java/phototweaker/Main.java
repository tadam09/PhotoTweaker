package phototweaker;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedImage image = ImageFileHandler.load(args[0]);
            BufferedImage cropped_image = ImageCropper.crop(image, 500, 200, 2000, 1800);
            ImageFileHandler.save(cropped_image, args[1]);
            System.out.println("Image saved successfully.");
        } catch (IOException e) {
            System.err.println("File error: " + e.getMessage());
        }
    }


}