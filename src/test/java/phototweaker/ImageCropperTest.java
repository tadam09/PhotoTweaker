package phototweaker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

class ImageCropperTest {

    private BufferedImage testImage;

    @BeforeEach
    void setUp() {
        testImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
    }

    @Test
    void crop_validArea_returnsCroppedImage() {
        testImage.setRGB(89, 89, 0xFF0000);

        BufferedImage result = ImageCropper.crop(testImage, 10, 10, 80, 80);

        assertNotNull(result, "Image should not be null.");
        assertEquals(80, result.getWidth(), "Width should be 80 pixels.");
        assertEquals(80, result.getHeight(), "Height should be 80 pixels.");
        assertEquals(testImage.getRGB(89, 89), result.getRGB(79, 79), "Bottom-right pixel should " +
                "match crop end.");
    }

    @Test
    void crop_maximumDimensions_returnsFullImage() {
        BufferedImage result = ImageCropper.crop(testImage, 0, 0, 100, 100);

        assertNotNull(result, "Image should not be null.");
        assertEquals(100, result.getWidth(), "Width should be 100 pixels.");
        assertEquals(100, result.getHeight(), "Height should be 100 pixels.");
    }

    @Test
    void crop_minimum1x1Area_returns1x1Image() {
        BufferedImage result = ImageCropper.crop(testImage, 99, 99, 1, 1);

        assertNotNull(result, "Image should not be null.");
        assertEquals(1, result.getWidth(), "Width should be 1 pixel.");
        assertEquals(1, result.getHeight(), "Height should be 1 pixel.");
    }

    @Test
    void crop_nullImage_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(null, 0, 0, 10, 10)
        );

        assertTrue(exception.getMessage().contains("Image cannot be null."));
    }

    @Test
    void crop_negativeArguments_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(testImage, 0, 0, -1, -1)
        );

        assertTrue(exception.getMessage().contains("Coordinates or crop dimensions cannot be less than 0."));
    }

    @Test
    void crop_zeroWidthAndHeight_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(testImage, 0, 0, 0, 0)
        );
        assertTrue(exception.getMessage().contains("Crop dimensions cannot be 0."));
    }

    @Test
    void crop_argumentsLargerThanImage_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(testImage, 101, 10, 10, 10)
        );

        assertTrue(exception.getMessage().contains("Coordinates or crop dimensions cannot be greater than image " +
                "dimensions."));
    }

    @Test
    void crop_areaExceedsBoundaries_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                ImageCropper.crop(testImage, 10, 10, 100, 100)
        );

        assertTrue(exception.getMessage().contains("Crop area exceeds image dimensions."));
    }
}
