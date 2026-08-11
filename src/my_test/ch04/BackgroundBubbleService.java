package my_test.ch04;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class BackgroundBubbleService extends BasicBackgroundService implements Runnable {

    // 메모리에 픽셀 배열로 저장된 이미지
    // getRGB(x, y)로 특정 좌표의 색상값을 직접 읽을 수 있음
    private BufferedImage image;
    private Player player;
    private Bubble bubble;

    // 의존성 주입(DI Dependency Injection)
    public BackgroundBubbleService(Player player, Bubble bubble) {
        super();

        this.player = player;
        this.bubble = bubble;

    }

    @Override
    public void run() {
        // 상단을 넘어갈 때까지 실행
        while (true){

            // 벽충돌 확인 및 플래그 제어
            boolean stop = crashProc(bubble);

            // 벽충돌 후 스레드 종료
            if (stop) {
                break;
            }

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
