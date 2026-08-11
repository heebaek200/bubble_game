package my_test.ch04;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public abstract class BasicBackgroundService {


    // swing Image / ImageIcon 의 단점 : 좌표값으로 현재 픽셀 추출 불가 -> BufferedImage 사용

    // 메모리에 픽셀 배열로 저장된 이미지
    // getRGB(x, y)로 특정 좌표의 색상값을 직접 읽을 수 있음
    protected BufferedImage image;

    // 의존성 주입(DI Dependency Injection)
    public BasicBackgroundService() {
        try {
            image = ImageIO.read(new File("images/backgroundMapService.png"));
        } catch (IOException e) {
            System.out.println("이미지 경로 및 파일명 확인");
            throw new RuntimeException(e);
        }
    }

    // 벽충돌 확인 및 플래그 제어
    protected boolean crashProc(Moveable character) {
        boolean result = false;

        Color leftColor = new Color(image.getRGB(
                character.getX() + 5,
                character.getY() + 25
        ));
        Color rightColor = new Color(image.getRGB(
                character.getX() + 50 + 10,
                character.getY() + 25
        ));

        if (isRed(leftColor)) {
            // 현재 플레이어 왼쪽 벽에 충돌된 상태
            character.setLeftWallCrash(true);
            character.setLeft(false);      // 움직임 해제
            result = true;
        } else {
            character.setLeftWallCrash(false);
        }

        if (isRed(rightColor)) {
            // 현재 플레이어 오른쪽 벽에 충돌된 상태
            character.setRightWallCrash(true);
            character.setRight(false);      // 움직임 해제
            result = true;
        } else {
            character.setRightWallCrash(false);
        }

        return result;
    }

    protected boolean isRed(Color color) {
        return color.getRed() == 255 && color.getGreen() == 0 && color.getBlue() == 0;
    }


}
