package phototweaker;

import java.awt.image.BufferedImage;

public class ImageCropper {
    public static BufferedImage crop(BufferedImage image, int x, int y, int w, int h) {
        if (image == null) {
            throw new IllegalArgumentException("Image cannot be null.");
        }

        if (x < 0 || y < 0 || w < 0 || h < 0) {
            throw new IllegalArgumentException("Coordinates or crop dimensions cannot be less than 0.");
        }

        if (w == 0 || h == 0) {
            throw new IllegalArgumentException("Crop dimensions cannot be 0.");
        }

        if (x > image.getWidth() || y > image.getHeight() || w > image.getWidth() || h > image.getHeight()) {
            throw new IllegalArgumentException("Coordinates or crop dimensions cannot be greater than image dimensions.");
        }

        if (x + w > image.getWidth() || y + h > image.getHeight()) {
            throw new IllegalArgumentException("Crop area exceeds image boundaries.");
        }
        return image.getSubimage(x, y, w, h);
    }

}

