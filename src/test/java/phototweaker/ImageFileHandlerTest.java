package phototweaker;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ImageFileHandlerTest {

    @Nested
    class LoadTests {

        @TempDir Path tempDir;
        private BufferedImage testImage;

        @BeforeEach
        void setUp() {
            testImage = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        }

        @Test
        void load_validImageFile_returnsBufferedImage() throws IOException {
            Path imagePath = tempDir.resolve("valid.png");
            ImageIO.write(testImage, "png", imagePath.toFile());

            BufferedImage result = ImageFileHandler.load(imagePath);

            assertNotNull(result, "Image should not be null.");
            assertEquals(10, result.getWidth(), "Width should be 10 pixels.");
            assertEquals(10, result.getHeight(), "Height should be 10 pixels.");
        }

        @Test
        void load_minimum1x1Image_returnsBufferedImage() throws IOException {
            Path tinyPath = tempDir.resolve("tiny.png");
            BufferedImage tinyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            ImageIO.write(tinyImage, "png", tinyPath.toFile());

            BufferedImage result = ImageFileHandler.load(tinyPath);

            assertNotNull(result, "Image should not be null.");
            assertEquals(1, result.getWidth(), "Width should be 1 pixel.");
            assertEquals(1, result.getHeight(), "Height should be 1 pixel.");
        }

        @Test
        void load_pathWithSpacesInDirectory_returnsBufferedImage() throws IOException {
            Path spacedDir = tempDir.resolve("my test folder");
            Files.createDirectories(spacedDir);
            Path imagePath = spacedDir.resolve("sample image.png");
            ImageIO.write(testImage, "png", imagePath.toFile());

            BufferedImage result = ImageFileHandler.load(imagePath);

            assertNotNull(result, "Image should not be null.");
            assertEquals(10, result.getWidth(), "Width should be 10 pixels.");
            assertEquals(10, result.getHeight(), "Height should be 10 pixels.");
        }

        @Test
        void load_nonExistentFile_throwsIOException() {
            Path missingPath = tempDir.resolve("doesnotexist.png");

            IOException exception = assertThrows(IOException.class, () -> {
                ImageFileHandler.load(missingPath);
                });

            assertTrue(exception.getMessage().contains("Image file not found"));
        }

        @Test
        void load_corruptedOrNonImageFile_throwsIOException() throws IOException {
            Path textFilePath = tempDir.resolve("fakeimage.png");
            Files.writeString(textFilePath, "This is a corrupted image.");

            IOException exception = assertThrows(IOException.class, () -> {
                ImageFileHandler.load(textFilePath);
            });

            assertTrue(exception.getMessage().contains("Unsupported or corrupted image format"));
        }
    }

    @Nested
    class SaveTests {

        @TempDir Path tempDir;
        private BufferedImage testImage;

        @BeforeEach
        void setUp() {
            testImage = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        }

        @Test
        void save_validImageAndExistingDirectory_writesPngFile() throws IOException {
            Path outputPath = tempDir.resolve("output.png");
            String formatType = "png";

            ImageFileHandler.save(testImage, outputPath, formatType);

            assertTrue(Files.exists(outputPath), "File does not exist.");
            assertTrue(Files.size(outputPath) > 0, "File should be larger than 0 bytes");
        }

        @Test
        void save_missingDirectories_createsDirectoriesAndSavesFile() throws IOException {
            Path outputPath = tempDir.resolve("folder/subFolder/output.png");
            String formatType = "png";

            ImageFileHandler.save(testImage, outputPath, formatType);

            assertTrue(Files.isDirectory(outputPath.getParent()), "Parent directories do not exist.");
            assertTrue(Files.exists(outputPath), "File does not exist.");
        }

        @Test
        void save_fileAlreadyExists_overwritesExistingFile() throws IOException {
            Path outputPath = tempDir.resolve("existing.png");
            Files.writeString(outputPath, "old dummy content");
            String formatType = "png";

            ImageFileHandler.save(testImage, outputPath, formatType);
            BufferedImage result = ImageIO.read(outputPath.toFile());

            assertNotNull(result, "Image should not be null.");
            assertEquals(10, result.getWidth(), "Width should be 10 pixels.");
            assertEquals(10, result.getHeight(), "Height should be 10 pixels.");
        }

        @Test
        void save_nullImage_throwsIOException() {
            Path outputPath = tempDir.resolve("null.png");

            IOException exception = assertThrows(IOException.class, () -> {
                ImageFileHandler.save(null, outputPath, "png");
            });

            assertTrue(exception.getMessage().contains("Cannot save a null image."));
        }

        @Test
        void save_nullOutputPath_throwsIOException() {
            IOException exception = assertThrows(IOException.class, () -> {
                ImageFileHandler.save(testImage, null, "png");
            });

            assertTrue(exception.getMessage().contains("Cannot save to a null output path."));
        }

        @Test
        void save_nullImageFormat_throwsIOException() {
            Path outputPath = tempDir.resolve("format.png");

            IOException exception = assertThrows(IOException.class, () -> {
                ImageFileHandler.save(testImage, outputPath, null);
            });

            assertTrue(exception.getMessage().contains("Cannot save with a null or blank format."));
        }

        @Test
        void save_blankImageFormat_throwsIOException() {
            Path outputPath = tempDir.resolve("format.png");

            IOException exception = assertThrows(IOException.class, () -> {
                ImageFileHandler.save(testImage, outputPath, " ");
            });

            assertTrue(exception.getMessage().contains("Cannot save with a null or blank format."));
        }
    }
}
