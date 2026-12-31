package phototweaker;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Files;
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

    public static void save(BufferedImage image, Path outputPath) throws IOException {
        if (image == null) {
            throw new IOException("Cannot save a null image.");
        }

        if (outputPath == null) {
            throw new IOException("Need a given output path");
        }

        Path parentDir = outputPath.getParent();

        if (parentDir != null) {
            Files.createDirectories(parentDir);
        }

        if (!ImageIO.write(image, "png", outputPath.toFile())) {
            throw new IOException("Failed to write image to: " + outputPath.toAbsolutePath());
        }
    }
}
