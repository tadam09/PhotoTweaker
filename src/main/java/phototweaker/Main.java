package phototweaker;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Cannot run program without an input and output path.");
            return;
        }

        Path inputPath = Path.of(args[0]);
        Path outputPath = Path.of(args[1]);

        try (Scanner console = new Scanner(System.in)) {
            BufferedImage image = ImageFileHandler.load(inputPath);

            System.out.print("X coordinate: ");
            int x = console.nextInt();
            System.out.print("Y coordinate: ");
            int y = console.nextInt();
            System.out.print("Crop box width: ");
            int width = console.nextInt();
            System.out.print("Crop box height: ");
            int height = console.nextInt();


            BufferedImage croppedImage = ImageCropper.crop(image, x, y, width, height);
            ImageFileHandler.save(croppedImage, outputPath);
            System.out.println("Image saved successfully to: " + outputPath.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("File error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid coordinates or crop dimensions: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("Input error: Coordinates and dimensions must be whole numbers.");
        }
    }
}
