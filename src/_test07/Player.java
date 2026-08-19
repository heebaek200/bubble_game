package _test07;

import lombok.Getter;
import lombok.Setter;

import javax.swing.*;

@Getter
public class Player extends JLabel implements Moveable {

    // 위치 좌표
    private int x;
    private int y;

    // 이미지 아이콘 (좌측, 우측 바라봄)
    private ImageIcon playerR;
    private ImageIcon playerL;

    // 플레이어 속도 상태
    private final int SPEED = 4;
    private final int JUMP_SPEED = 2;
    private final int JUMP_HEIGHT = 65;

    // 플레이어의 움직임 상태
    @Setter
    private boolean left;
    @Setter
    private boolean right;
    private boolean up;
    @Setter
    private boolean down;

    // 플레이어의 벽 충돌 상태
    @Setter
    private boolean leftWallCrash;
    @Setter
    private boolean rightWallCrash;

    // 플레이어의 방향 상태
    private PlayerWay playerWay;

    public Player() {
        initData();
        setInitLayout();
    }

    private void initData() {
        // 초기위치
        x = 55;
        y = 535;
        left = right = up = down = false;

        // 이미지 아이콘 초기 설정
        playerR = new ImageIcon("images/playerR.png");
        playerL = new ImageIcon("images/playerL.png");

        playerWay = PlayerWay.RIGHT;
    }

    private void setInitLayout() {
        // 크기 설정
        setSize(50, 50);
        // 위치 설정
        setLocation(x, y);
        // 오른쪽으로 바라보기
        setIcon(playerR);
    }

    @Override
    public void left() {
        left = true;
        playerWay = PlayerWay.LEFT;
        setIcon(playerL);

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
        playerWay = PlayerWay.RIGHT;
        setIcon(playerR);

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
        new Thread(() -> {
            for (int i = 0; i < JUMP_HEIGHT; i++) {
                y -= JUMP_SPEED;
                setLocation(x, y);

                try {
                    Thread.sleep(5);        // (낙하스피드보다는 느리게 설정)
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            // 낙하
            up = false;
            down();

        }).start();
    }

    // TODO - 0 while로 교체
    @Override
    public void down() {
        down = true;

        new Thread(() -> {

            while (down) {
                y += JUMP_SPEED;
                setLocation(x, y);

                try {
                    Thread.sleep(3);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            down = false;

        }).start();

    }

    // 물방울 발사
    public void fireBubble(BubbleFrame frame) {
        Bubble bubble = new Bubble(this);
        frame.add(bubble);
    }

}
