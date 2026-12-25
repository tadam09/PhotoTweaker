package phototweaker;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ImageCropperTest {

    @Test
    void testImageLoadsWithExpectedSize() throws IOException {
        URL url = getClass().getResource("/test-small.png");
        assertNotNull(url, "test-small.png was not found on the classpath");

        BufferedImage image = ImageIO.read(url);

        assertEquals(100, image.getWidth());
        assertEquals(100, image.getHeight());
    }
}