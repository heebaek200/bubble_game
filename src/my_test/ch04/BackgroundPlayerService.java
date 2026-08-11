package my_test.ch04;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

// 역할: 플레이어의 벽 충돌 감지 서비스 (백그라운드에서 루프)
public class BackgroundPlayerService implements Runnable {

    // swing Image / ImageIcon 의 단점 : 좌표값으로 현재 픽셀 추출 불가 -> BufferedImage 사용

    // 메모리에 픽셀 배열로 저장된 이미지
    // getRGB(x, y)로 특정 좌표의 색상값을 직접 읽을 수 있음
    private BufferedImage image;
    private Player player;

    // 의존성 주입(DI Dependency Injection)
    public BackgroundPlayerService(Player player) {
        this.player = player;

        try {
            image = ImageIO.read(new File("images/backgroundMapService.png"));
        } catch (IOException e) {
            System.out.println("이미지 경로 및 파일명 확인");
            throw new RuntimeException(e);
        }
    }


    @Override
    public void run() {

        // 게임 종료 시까지 계속 실행
        while (true){

            Color leftColor = new Color(image.getRGB(
                    player.getX() + 5,
                    player.getY() + 25
            ));
            Color rightColor = new Color(image.getRGB(
                    player.getX() + 50 + 10,
                    player.getY() + 25
            ));

            //System.out.println("leftColor : " + leftColor);
            //System.out.println("rightColor : " + rightColor);

            if (isRed(leftColor)) {
                // 현재 플레이어 왼쪽 벽에 충돌된 상태
                player.setLeftWallCrash(true);
                player.setLeft(false);      // 움직임 해제
            } else {
                player.setLeftWallCrash(false);
            }

            if (isRed(rightColor)) {
                // 현재 플레이어 왼쪽 벽에 충돌된 상태
                player.setRightWallCrash(true);
                player.setRight(false);      // 움직임 해제
            } else {
                player.setRightWallCrash(false);
            }

            // 왼쪽 벽 감지 판단 - 빨간색이라면
            // 플레이어가 왼쪽에 충돌했음

            // 오른쪽 벽 감지 판단 - 빨간색이라면

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }

    private boolean isRed(Color color) {
        return color.getRed() == 255 && color.getGreen() == 0 && color.getBlue() == 0;
    }

}
