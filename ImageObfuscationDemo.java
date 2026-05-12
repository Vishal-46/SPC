// Experiment 7: Image Obfuscation Mechanism (Pixel Inversion)
// NOTE: Place input image ('input.jfif') in the same directory. Output: obfuscated.png
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageObfuscationDemo {
    public static void main(String[] args) {
        try {
            BufferedImage image = ImageIO.read(new File("input.jfif"));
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
