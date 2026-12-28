package phototweaker;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ImageFileHandlerTest {
    private BufferedImage makeImage(int width, int height) {
        return new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }
// ---LOAD TESTS---
    @Nested
    class LoadTests {
        @Test
        void testLoadValidImage(@TempDir Path tempDir) throws IOException {
            BufferedImage testImg = makeImage(100, 100);
            File testFile = tempDir.resolve("test.png").toFile();
            ImageIO.write(testImg, "png", testFile);

            BufferedImage result = ImageFileHandler.load(testFile.getAbsolutePath());

            assertNotNull(result, "Loaded image should not be null");
            assertEquals(100, result.getWidth(), "Image width should be 100");
            assertEquals(100, result.getHeight(), "Image height should be 100");
        }

        @Test
        void testLoadMinimum1x1Image(@TempDir Path tempDir) throws IOException {
            BufferedImage tinyImg = makeImage(1,1);
            File tinyFile = tempDir.resolve("tiny.png").toFile();
            ImageIO.write(tinyImg, "png", tinyFile);

            BufferedImage result = ImageFileHandler.load(tinyFile.getAbsolutePath());

            assertNotNull(result, "Loaded image should not be null");
            assertEquals(1, result.getWidth(), "Image width should be 1");
            assertEquals(1, result.getHeight(), "Image height should be 1");
        }

        @Test
        void testLoadPathWithSpaces(@TempDir Path tempDir) throws IOException {
            BufferedImage image = makeImage(100, 100);
            Path spacedFile = tempDir.resolve("my test image.png");
            ImageIO.write(image, "png", spacedFile.toFile());

            BufferedImage result = ImageFileHandler.load(spacedFile.toAbsolutePath().toString());

            assertNotNull(result, "Loaded image should not be null");
            assertEquals(100, result.getWidth(), "Image width should be 100");
            assertEquals(100, result.getHeight(), "Image height should be 100");
        }

        @Test
        void testLoadNonExistentFileThrowsIOException() {
            String missingPath = "src/test/resources/does-not-exist.png";

            IOException exception = assertThrows(IOException.class, () ->
                ImageFileHandler.load(missingPath)
            );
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

// ---SAVE TESTS---
    @Nested
    class SaveTests {
        @TempDir Path tempHome;
        private final String originalHome = System.getProperty("user.home");
        private Path desktop;

        @BeforeEach
        void setDesktopPath() throws IOException {
            System.setProperty("user.home", tempHome.toString());
            desktop = Files.createDirectory(tempHome.resolve("Desktop"));
        }

        @AfterEach
        void resetHome() {
            System.setProperty("user.home", originalHome);
        }

        @Test
        void savesNormalImage() throws IOException {
            ImageFileHandler.save(makeImage(100, 100), "normal.png");
            BufferedImage saved = ImageIO.read(desktop.resolve("normal.png").toFile());

            assertNotNull(saved, "Image should not be null");
            assertEquals(100, saved.getWidth(), "Image width should be 100");
            assertEquals(100, saved.getHeight(), "Image height should be 100");
        }

        @Test
        void savesOnePixelImage() throws IOException {
            ImageFileHandler.save(makeImage(1, 1), "tiny.png");
            BufferedImage saved = ImageIO.read(desktop.resolve("tiny.png").toFile());

            assertNotNull(saved, "Image should not be null");
            assertEquals(1, saved.getWidth(), "Image width should be 1");
            assertEquals(1, saved.getHeight(), "Image height should be 1");
        }

        @Test
        void overwritesExistingFile() throws IOException {
            Path existingImage = desktop.resolve("existing.png");
            Files.writeString(existingImage, "rewriting this");

            ImageFileHandler.save(makeImage(100, 100), "existing.png");
            BufferedImage saved = ImageIO.read(existingImage.toFile());

            assertNotNull(saved, "Image should not be null");
            assertEquals(100, saved.getWidth(), "Image width should be 100");
            assertEquals(100, saved.getHeight(), "Image height should be 100");
        }

        @Test
        void throwsForNullImage() {
            IOException exception = assertThrows(IOException.class, () ->
                    ImageFileHandler.save(null, "null.png")
            );
            assertTrue(exception.getMessage().contains("Cannot save a null image."));
        }

        @Test
        void throwsWhenDesktopIsMissing() throws IOException {
            Files.delete(desktop);

            IOException exception = assertThrows(IOException.class, () ->
                    ImageFileHandler.save(makeImage(100, 100), "output.png")
            );
            assertTrue(exception.getMessage().contains("Destination directory does not exist"));
        }
    }




}