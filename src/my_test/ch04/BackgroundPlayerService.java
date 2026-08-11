package my_test.ch04;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

// 역할: 플레이어의 벽 충돌 감지 서비스 (백그라운드에서 루프)
public class BackgroundPlayerService extends BasicBackgroundService implements Runnable {

    private Player player;

    public BackgroundPlayerService(Player player) {
        super();

        this.player = player;
    }


    @Override
    public void run() {

        // 게임 종료 시까지 계속 실행
        while (true){

            // 벽충돌 확인 및 플래그 제어
            crashProc(player);

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }

}
