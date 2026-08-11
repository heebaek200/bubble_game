package my_test.ch04;

import lombok.Getter;
import lombok.Setter;

import javax.swing.*;

@Getter
public class Bubble extends JLabel implements Moveable {

    // 위치 좌표
    private int x;
    private int y;

    private Player player;
    private BubbleFrame frame;
    private ImageIcon bubbleIcon;
    private ImageIcon bombIcon;

    // 버블 속도 상태
    private final int SPEED = 8;
    private final int JUMP_SPEED = 10;

    // 움직임 상태
    @Setter
    private boolean left;
    @Setter
    private boolean right;
    private boolean up;
    private boolean down;

    // 버블의 벽 충돌 상태
    private boolean leftWallCrash;
    private boolean rightWallCrash;

    // 생성자 (DI)
    public Bubble(Player player, BubbleFrame frame) {
        this.player = player;
        this.frame = frame;
        initData();
        setInitLayout();

        // 플레이어 방향에 따라 방울이 날아가는 방향
        if (player.isLookRight()) {
            right();
        } else {
            left();
        }

        // 벽 충돌 스레드 실행
        new Thread(new BackgroundBubbleService(player, this)).start();
    }

    private void initData() {
        bubbleIcon = new ImageIcon("images/bubble.png");
        bombIcon = new ImageIcon("images/bomb.png");
    }

    private void setInitLayout() {
        x = player.getX();
        y = player.getY();
        setLocation(x, y);
        setSize(50, 50);
        setIcon(bubbleIcon);
    }

    @Override
    public void left() {
        left = true;

        // 스레드로 스무스한 움직임
        new Thread(() -> {
            while (left) {
                x -= SPEED;
                setLocation(x, y);

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }

    @Override
    public void right() {
        right = true;

        // 스레드로 스무스한 움직임
        new Thread(() -> {
            while (right) {
                x += SPEED;
                setLocation(x, y);

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }

    @Override
    public void up() {
        up = true;
        left = false;
        right = false;

        new Thread(() -> {
            for (int i = 0; y > 0; i++) {
                y -= JUMP_SPEED;
                setLocation(x, y);

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            // 낙하
            up = false;
            down();

        }).start();
    }

    @Override
    public void down() {
        // 프레임에서 제거
        setIcon(bombIcon);

        new Thread(() -> {
            // 1초가 지난 뒤
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            // 라벨 제거
            frame.remove(this);

            // 화면 새로고침
            frame.revalidate();
            frame.repaint();
        }).start();
    }

    @Override
    public void setLeft(boolean bool) {}

    @Override
    public void setRight(boolean bool) {}

    @Override
    public void setLeftWallCrash(boolean bool) {
        leftWallCrash = bool;

        if (leftWallCrash) up();
    }

    @Override
    public void setRightWallCrash(boolean bool) {
        rightWallCrash = bool;

        if (rightWallCrash) up();
    }
}
