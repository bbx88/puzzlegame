package Test;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class imageMaking {
    public static void main(String[] args) {
        try {
            String path="image/sport/sport10/";
            String inputPath = path+"all.jpg";
            String outputDir = path;
            // 先删除除 all.jpg 外的所有图片
            deleteImages(outputDir);
            processImage(inputPath, outputDir);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void deleteImages(String outputDir) {
        File dir = new File(outputDir);
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && !file.getName().equals("all.jpg")) {
                    if (file.getName().endsWith(".jpg") || file.getName().endsWith(".png")) {
                        file.delete();
                    }
                }
            }
        }
    }

    private static void processImage(String inputPath, String outputDir) throws IOException {
        // 读取原始图片
        BufferedImage originalImage = ImageIO.read(new File(inputPath));

        // 等比例缩放至 420x420
        BufferedImage resizedImage = resizeImage(originalImage, 420, 420);

        // 保存为 all.jpg
        ImageIO.write(resizedImage, "jpg", new File(outputDir + "all.jpg"));

        // 分割为 9 张小图片
        splitImage(resizedImage, outputDir);
    }

    private static BufferedImage resizeImage(BufferedImage img, int targetW, int targetH) {
        double ratio = Math.min((double)targetW/img.getWidth(), (double)targetH/img.getHeight());
        int newW = (int)(img.getWidth() * ratio);
        int newH = (int)(img.getHeight() * ratio);

        BufferedImage resized = new BufferedImage(targetW, targetH, img.getType());
        Graphics2D g = resized.createGraphics();
        g.drawImage(img, (targetW - newW)/2, (targetH - newH)/2, newW, newH, null);
        g.dispose();
        return resized;
    }

    private static void splitImage(BufferedImage image, String outputDir) throws IOException {
        int tileWidth = image.getWidth() / 3;
        int tileHeight = image.getHeight() / 3;
        int counter = 1;

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                BufferedImage subImage = image.getSubimage(x * tileWidth, y * tileHeight, tileWidth, tileHeight);
                ImageIO.write(subImage, "jpg", new File(outputDir + counter + ".jpg"));
                counter++;
            }
        }
    }
}