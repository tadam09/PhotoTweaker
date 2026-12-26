package phototweaker;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ImageFileHandlerTest {

    @Test
    void testLoadValidImage() throws IOException {
        BufferedImage result = ImageFileHandler.load("src/test/resources/test-small.png");

        assertNotNull(result, "Loaded image should not be null");
        assertEquals(100, result.getWidth(), "Image width should be 100");
        assertEquals(100, result.getHeight(), "Image height should be 100");
    }

    @Test
    void testLoadMinimum1x1Image(@TempDir Path tempDir) throws IOException {
        BufferedImage tinyImg = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        File tinyFile = tempDir.resolve("tiny.png").toFile();
        ImageIO.write(tinyImg, "png", tinyFile);

        BufferedImage result = ImageFileHandler.load(tinyFile.getAbsolutePath());

        assertNotNull(result, "Loaded image should not be null");
        assertEquals(1, result.getWidth(), "Image width should be 1");
        assertEquals(1, result.getHeight(), "Image height should be 1");
    }

    @Test
    void testLoadPathWithSpaces(@TempDir Path tempDir) throws IOException {
        Path spacedFile = tempDir.resolve("my test image.png");
        Files.copy(Path.of("src/test/resources/test-small.png"), spacedFile);
        BufferedImage result = ImageFileHandler.load(spacedFile.toAbsolutePath().toString());

        assertNotNull(result, "Loaded image should not be null");
        assertEquals(100, result.getWidth(), "Image width should be 100");
        assertEquals(100, result.getHeight(), "Image height should be 100");
    }

    @Test
    void testLoadNonExistentFileThrowsIOException() {
        String missingPath = "src/test/resources/does-not-exist.png";

        IOException exception = assertThrows(IOException.class, () -> {
            ImageFileHandler.load(missingPath);
        });
        assertTrue(exception.getMessage().contains("Image file not found"));
    }

    @Test
    void testLoadCorruptedOrTextFileThrowsIOException(@TempDir Path tempDir) throws IOException {
        Path fakeImage = tempDir.resolve("corrupted.png");
        Files.writeString(fakeImage, "This is plain text, not image bytes.");

        IOException exception = assertThrows(IOException.class, () -> {
            ImageFileHandler.load(fakeImage.toAbsolutePath().toString());
        });
        assertTrue(exception.getMessage().contains("Unsupported or corrupted image format"));
    }
}