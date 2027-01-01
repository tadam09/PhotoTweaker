# PhotoTweaker

A Java command-line tool for cropping and resizing images. I'm building this to practice writing clean, testable Java code and to grow my portfolio as a software engineering student.

## Current Status
**Work in progress** — Right now, the program loads, saves, and crops `PNG` files with unit tests built for helper methods. Next is adding support for other image formats before moving on to resizing.

## What It Does So Far
* **File Handling:** Loads and saves `PNG` images using Java's built-in `ImageIO` and `BufferedImage` classes, and catches errors like missing folders or bad file paths.
* **Cropping:** Uses Java's built-in `BufferedImage` class and 4 arguments (`x`, `y`, `width`, `height`) to crop the image to the specified dimensions.
* **Testing:** Includes JUnit 5 unit tests for cropping images as well as loading and saving files using temporary folders (`@TempDir`).

## Built With
* Java
* Maven
* JUnit 5

## Roadmap
- [x] Load and save `PNG` images
- [x] Handle missing directories and invalid inputs
- [x] Unit tests for file handling
- [x] Image cropping and unit tests
- [x] Set up `Main` load, crop, and save workflow using command-line arguments
- [x] Interactive command-line interface prompts
- [ ] Support other formats (`JPG`, `BMP`, etc.)
- [ ] Image resizing

## Running the Tests
If you want to clone the repo and run the tests:

```bash
git clone https://github.com/tadam09/PhotoTweaker.git
cd PhotoTweaker
./mvnw test
```

## Usage
Compile the project and run `Main` with your input and output file paths:

```bash
./mvnw compile
java -cp target/classes phototweaker.Main <input_path> <output_path>
```

You will then be prompted to enter the crop coordinates (`x`, `y`) and dimensions (`width`, `height`).

