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

    public static void save(BufferedImage image, Path outputPath, String imageFormat) throws IOException {
        if (image == null) {
            throw new IOException("Cannot save a null image.");
        }

        if (outputPath == null) {
            throw new IOException("Cannot save to a null output path.");
        }

        if (imageFormat == null || imageFormat.isBlank()) {
            throw new IOException("Cannot save with a null or empty format.");
        }

        Path parentDir = outputPath.getParent();

        if (parentDir != null) {
            Files.createDirectories(parentDir);
        }

        if ((imageFormat.equalsIgnoreCase("jpg") || imageFormat.equalsIgnoreCase("jpeg") ||
            imageFormat.equalsIgnoreCase("bmp")) && image.getColorModel().hasAlpha()) {
            BufferedImage rgbImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_RGB);
            rgbImage.getGraphics().drawImage(image, 0, 0, java.awt.Color.WHITE, null);
            image = rgbImage;
        }

        if (!ImageIO.write(image, imageFormat, outputPath.toFile())) {
            throw new IOException("Failed to write image to: " + outputPath.toAbsolutePath());
        }
    }
}
