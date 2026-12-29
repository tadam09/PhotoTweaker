# PhotoTweaker

A Java command-line tool for cropping and resizing images. I'm building this to practice writing clean, testable Java code and to grow my portfolio as a software engineering student.

## Current Status
**Work in progress** — Right now, the program loads and saves `PNG` files with unit tests covering file handling and errors. Next up is finishing the cropping logic and adding support for other image formats before moving on to resizing.

## What It Does So Far
* **File Handling:** Loads and saves `PNG` images using Java's built-in `ImageIO` and `BufferedImage` classes, and catches errors like missing folders or bad file paths.
* **Testing:** Includes JUnit 5 tests for loading and saving files, using temporary folders (`@TempDir`) so tests don't clutter up storage.

## Built With
* Java
* Maven
* JUnit 5

## Roadmap
- [x] Load and save `PNG` images
- [x] Handle missing directories and invalid inputs
- [x] Unit tests for file handling
- [x] Image cropping and tests
- [ ] Set up `Main` load, crop, and save workflow
- [ ] Support for other formats (`JPG`, `BMP`, etc.)
- [ ] Image resizing
- [ ] Command-line interface (CLI) prompts

## Running the Tests
If you want to clone the repo and run the tests:

```bash
git clone https://github.com/tadam09/PhotoTweaker.git
cd PhotoTweaker
./mvnw test
```
