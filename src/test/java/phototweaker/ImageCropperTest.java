package phototweaker;

import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

class ImageCropperTest {
    private BufferedImage makeImage(int width, int height) {
        return new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }

    // ---CROP TESTS---
    @Test
    void testCropValidImage() {
        BufferedImage image = makeImage(100, 100);
        image.setRGB(89, 89, 0xFF0000);

        BufferedImage result = ImageCropper.crop(image, 10, 10, 80, 80);

        assertNotNull(result, "Image should not be null");
        assertEquals(80, result.getWidth(), "Image width should be 80");
        assertEquals(80, result.getHeight(), "Image height should be 80");
        assertEquals(image.getRGB(89, 89), result.getRGB(79, 79), "Bottom-right pixel should match" +
                     " crop end");
    }

    @Test
    void testCropMaximumDimensions() {
        BufferedImage image = makeImage(100, 100);

        BufferedImage result = ImageCropper.crop(image, 0, 0, 100, 100);

        assertNotNull(result, "Image should not be null");
        assertEquals(100, result.getWidth(), "Image width should be 100");
        assertEquals(100, result.getHeight(), "Image height should be 100");
    }

    @Test
    void testCropMinimum1x1Image() {
        BufferedImage image = makeImage(100, 100);

        BufferedImage result = ImageCropper.crop(image, 99, 99, 1, 1);

        assertNotNull(result, "Image should not be null");
        assertEquals(1, result.getWidth(), "Image width should be 1");
        assertEquals(1, result.getHeight(), "Image height should be 1");
    }

    @Test
    void testNullImageThrowsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(null, 0, 0, 10, 10)
        );
        assertTrue(exception.getMessage().contains("Image cannot be null"));
    }

    @Test
    void testNegativeArgumentsThrowsIllegalArgumentException() {
        BufferedImage image = makeImage(100, 100);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(image, 0, 0, -1, -1)
        );
        assertTrue(exception.getMessage().contains("Coordinates or crop dimensions cannot be less than 0"));
    }

    @Test
    void testZeroWidthAndHeightThrowsIllegalArgumentException() {
        BufferedImage image = makeImage(100, 100);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(image, 0, 0, 0, 0)
        );
        assertTrue(exception.getMessage().contains("Crop dimensions cannot be 0"));
    }

    @Test
    void testArgumentsLargerThanImageThrowsIllegalArgumentException() {
        BufferedImage image = makeImage(100, 100);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(image, 101, 10, 10, 10)
        );
        assertTrue(exception.getMessage().contains("Coordinates or crop dimensions cannot be greater than image " +
                   "dimensions"));
    }

    @Test
    void testCropAreaLargerThanImageThrowsIllegalArgumentException() {
        BufferedImage image = makeImage(100, 100);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(image, 10, 10, 100, 100)
        );
        assertTrue(exception.getMessage().contains("Crop area exceeds boundaries"));
    }
}
