// Experiment 7: Image Obfuscation Mechanism (Pixel Inversion)
// NOTE: Place input image ('input.jfif') in the same directory. Output: obfuscated.png
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageObfuscationDemo {
    public static void main(String[] args) {
        try {
            // Prefer .jfif, but fallback to .jpg if .jfif fails
            File jpgFile = new File("input.jpg");
            BufferedImage image = null;
            if (jpgFile.exists()) {
                image = ImageIO.read(jpgFile);
            } else {
                System.err.println("input.jpg not found in " + new File(".").getAbsolutePath());
                System.exit(1);
            }
            if (image == null) {
                System.err.println("Failed to load image (format may not be supported by ImageIO). Try a different JPEG image or PNG.");
                System.exit(1);
            }
            int width = image.getWidth();
            int height = image.getHeight();
            // Obfuscate image by inverting pixel values
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int pixel = image.getRGB(x, y);
                    int alpha = (pixel >> 24) & 0xff;
                    int red = (pixel >> 16) & 0xff;
                    int green = (pixel >> 8) & 0xff;
                    int blue = pixel & 0xff;
                    // Invert:
                    red = 255 - red;
                    green = 255 - green;
                    blue = 255 - blue;
                    int obfuscatedPixel = (alpha << 24) | (red << 16) | (green << 8) | blue;
                    image.setRGB(x, y, obfuscatedPixel);
                }
            }
            // Output image
            ImageIO.write(image, "png", new File("obfuscated.png"));
            System.out.println("Image obfuscation completed successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
