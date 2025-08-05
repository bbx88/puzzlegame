package Test;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class imageChange {
    /**
     * 等比例缩放图片并保存到原位置
     * @param inputPath 输入图片路径
     * @param targetWidth 目标宽度
     * @param targetHeight 目标高度
     * @throws IOException 读取或写入图片时可能抛出此异常
     */
    public static void resizeImageToOriginalPath(String inputPath, int targetWidth, int targetHeight) throws IOException {
        File inputFile = new File(inputPath);
        BufferedImage originalImage = ImageIO.read(inputFile);

        if (originalImage == null) {
            System.err.println("无法读取图片文件: " + inputPath);
            return;
        }

        int originalWidth = originalImage.getWidth();
        int originalHeight = originalImage.getHeight();

        // 计算缩放比例
        double widthRatio = (double) targetWidth / originalWidth;
        double heightRatio = (double) targetHeight / originalHeight;
        double ratio = Math.min(widthRatio, heightRatio);

        int newWidth = (int) (originalWidth * ratio);
        int newHeight = (int) (originalHeight * ratio);

        // 创建新的 BufferedImage 对象
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, originalImage.getType());
        Graphics2D g = resizedImage.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        // 计算居中位置
        int x = (targetWidth - newWidth) / 2;
        int y = (targetHeight - newHeight) / 2;

        g.drawImage(originalImage, x, y, newWidth, newHeight, null);
        g.dispose();

        // 获取文件扩展名
        String formatName = inputPath.substring(inputPath.lastIndexOf(".") + 1);
        ImageIO.write(resizedImage, formatName, inputFile);
    }

    public static void main(String[] args) {
        String imagePath = "image/myAbout.png";
        int targetWidth = 258;
        int targetHeight = 258;
        try {
            resizeImageToOriginalPath(imagePath, targetWidth, targetHeight);
            System.out.println("图片缩放完成并保存到原位置: " + imagePath);
        } catch (IOException e) {
            System.err.println("处理图片时出错: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

