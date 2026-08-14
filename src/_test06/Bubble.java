package _test06;

import lombok.Getter;

import javax.swing.*;

@Getter
public class Bubble extends JLabel implements Moveable {

    // 위치 좌표
    private int x;
    private int y;
    private Player player;
    private ImageIcon bubbleIcon;
    private ImageIcon bombIcon;
    private BackgroundBubbleService backgroundBubbleService;

    // 버블 이동 상태
    private static final int HORIZONTAL_DISTANCE = 400; // 버블의 수평 이동 거리
    private static final int BUBBLE_SPEED_MS = 1; // 버블 이동 간격 (ms)
    private static final int SCREEN_TOP = 0; // 화면 천장 경계 y값

    private boolean leftMoving;
    private boolean rightMoving;
    private boolean upMoving;

    // 생성자 (DI)
    public Bubble(Player player) {
        this.player = player;
        this.backgroundBubbleService = new BackgroundBubbleService(this); // 합성관계
        initData();
        setInitLayout();

        if (player.getPlayerWay() == PlayerWay.LEFT) {
            new Thread(() -> {
                left();
            }).start();
        } else if (player.getPlayerWay() == PlayerWay.RIGHT) {
            new Thread(() -> {
                right();
            }).start();
        }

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
        leftMoving = true;
        for (int i = 0 ; i < HORIZONTAL_DISTANCE ; i++) {
            if (backgroundBubbleService.leftWall()) {  // 좌측벽에 부딪힘
                break;
            }

            x--;
            setLocation(x, y);

            try {
                Thread.sleep(BUBBLE_SPEED_MS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        // 도착 후 상승
        leftMoving = false;
        up();
    }

    @Override
    public void right() {
        rightMoving = true;
        for (int i = 0 ; i < HORIZONTAL_DISTANCE ; i++) {
            if (backgroundBubbleService.rightWall()) {  // 우측벽에 부딪힘
                break;
            }

            x++;
            setLocation(x, y);

            try {
                Thread.sleep(BUBBLE_SPEED_MS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        // 도착 후 상승
        rightMoving = false;
        up();
    }

    @Override
    public void up() {
        upMoving = true;

        while (true) {
            if (backgroundBubbleService.topWall()) break;

            y--;
            setLocation(x, y);

            try {
                Thread.sleep(BUBBLE_SPEED_MS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        upMoving = false;
        explode();
    }

    private void explode() {
        try {
            // 3초 대기
            Thread.sleep(3 * 1000);

            // 폭발 이미지로 변경
            setIcon(bombIcon);

            // 3초 대기
            Thread.sleep(1000);

            // 부모 컴퍼넌트에서 제거
            if (getParent() != null) {
                setVisible(false);
                var parent = getParent();
                parent.remove(this);
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
