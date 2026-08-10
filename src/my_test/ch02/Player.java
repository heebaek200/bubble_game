package my_test.ch02;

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

    // 플레이어의 움직임 상태
    @Setter
    private boolean left;
    @Setter
    private boolean right;
    private boolean up;
    private boolean down;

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


    }

    private void setInitLayout() {
        // 크기 설정
        setSize(50, 50);
        // 위치 설정
        setLocation(x, y);
        // 오른쪽으로 바라보기
        setIcon(playerR);
        right = true;
    }

    @Override
    public void left() {
        left = true;
        setIcon(playerL);

        // 스레드로 스무스한 움직임
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (left) {
                    x -= SPEED;
                    setLocation(x, y);

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }).start();
    }

    @Override
    public void right() {
        right = true;
        setIcon(playerR);

        // 스레드로 스무스한 움직임
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (right) {
                    x += SPEED;
                    setLocation(x, y);

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }).start();
    }

    @Override
    public void up() {
        // 점프 기능 구현해보기
        //up = true;
        final int JUMP_HEIGHT = -150;


        new Thread(new Runnable() {
            @Override
            public void run() {
                int yIndex = 0;
                int currentY = y;
                for (; yIndex > JUMP_HEIGHT ; yIndex -= JUMP_SPEED) {
                    y =  currentY + yIndex;
                    setLocation(x, y);

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

                down();
            }
        }).start();
    }

    @Override
    public void down() {
        // 점프 기능 구현해보기
        //down = true;
        final int JUMP_HEIGHT = 150;


        new Thread(new Runnable() {
            @Override
            public void run() {
                int yIndex = 0;
                int currentY = y;

                for (; yIndex < JUMP_HEIGHT ; yIndex += JUMP_SPEED) {
                    y =  currentY + yIndex;
                    setLocation(x, y);

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        }).start();

    }
}
