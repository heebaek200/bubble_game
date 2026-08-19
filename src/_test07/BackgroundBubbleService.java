package _test07;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;


/**
 * 물방울 충돌 방지 서비스
 *
 * 스레드 미사용
 *  : 이미 물방울 각 개체가 스레드를 생성하고 있어 이를 활용
 */
public class BackgroundBubbleService {

    private BufferedImage image;
    private Bubble bubble;

    public BackgroundBubbleService(Bubble bubble) {
        this.bubble = bubble;

        try {
            image = ImageIO.read(new File("images/backgroundMapService.png"));
        } catch (IOException e) {
            System.err.println("해당 경로에 이미지를 찾을 수 없음");
        }
    }

    // 오른쪽 벽 충돌 감지
    public boolean rightWall() {
        Color rightColor = new Color(image.getRGB(bubble.getX() + 60, bubble.getY() + 25));

        return isRed(rightColor);
    }

    // 왼쪽 벽 충돌 감지
    public boolean leftWall() {
        Color leftColor = new Color(image.getRGB(bubble.getX() + 10, bubble.getY() + 25));

        return isRed(leftColor);
    }

    // 천장 충돌 감지
    public boolean topWall() {
        Color topColor = new Color(image.getRGB(bubble.getX() + 35, bubble.getY() + 0));

        return isRed(topColor);
    }

    private boolean isRed(Color color) {
        return color.getRed() == 255 && color.getGreen() == 0 && color.getBlue() == 0;
    }
}
