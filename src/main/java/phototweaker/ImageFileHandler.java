package phototweaker;

import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class ImageFileHandler {
    public static BufferedImage load(String filepath) throws IOException {
        File file = new File(filepath);

        if (!file.isFile()) {
            throw new IOException("Image file not found: " + filepath);
        }

        BufferedImage image = ImageIO.read(file);
        if (image == null) {
            throw new IOException("Unsupported or corrupted image format: " + filepath);
        }
        return image;
    }

    public static void save(BufferedImage image, String filepath) throws IOException {
        if (image == null) {
            throw new IOException("Cannot save a null image.");
        }

        String userHome = System.getProperty("user.home");
        File desktopDir = new File(userHome, "Desktop");
        File outputFile = new File(desktopDir, filepath);

        if (!ImageIO.write(image, "png", outputFile)) {
            throw new IOException("Failed to write image to: " + outputFile.getAbsolutePath());
        }
    }
}
