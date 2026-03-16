import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageEncryptor {

    // Encrypt or decrypt using XOR
    public static BufferedImage processImage(BufferedImage img, int key) {
        int width = img.getWidth();
        int height = img.getHeight();

        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                int pixel = img.getRGB(x, y);

                // XOR operation for encryption/decryption
                int encryptedPixel = pixel ^ key;

                result.setRGB(x, y, encryptedPixel);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        try {
            File inputFile = new File("input.jpg"); // put your image here
            BufferedImage image = ImageIO.read(inputFile);

            int key = 123456; // secret key

            // Encrypt
            BufferedImage encrypted = processImage(image, key);
            ImageIO.write(encrypted, "jpg", new File("encrypted.jpg"));

            // Decrypt (apply same operation again)
            BufferedImage decrypted = processImage(encrypted, key);
            ImageIO.write(decrypted, "jpg", new File("decrypted.jpg"));

            System.out.println("Encryption and Decryption complete!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}