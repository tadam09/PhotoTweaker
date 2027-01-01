package phototweaker;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;


public class ImageFileHandler {
    public static BufferedImage load(Path inputPath) throws IOException {
        if (inputPath == null) {
            throw new IOException("Cannot load from a null input path.");
        }

        File inputFile = inputPath.toFile();

        if (!inputFile.isFile()) {
            throw new IOException("Image file not found: " + inputPath.toAbsolutePath());
        }

        BufferedImage image = ImageIO.read(inputFile);
        if (image == null) {
            throw new IOException("Unsupported or corrupted image format: " + inputPath.toAbsolutePath());
        }
        return image;
    }

    public static void save(BufferedImage image, Path outputPath) throws IOException {
        if (image == null) {
            throw new IOException("Cannot save a null image.");
        }

        if (outputPath == null) {
            throw new IOException("Cannot save to a null output path.");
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
