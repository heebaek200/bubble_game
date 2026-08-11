package my_test.ch04;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class BubbleFrame extends JFrame {

    private JLabel backgroundMap;
    private Player player;

    public BubbleFrame() {
        initData();
        setInitLayout();
        addEventListener();

        // 플레이어의 위치에 따라 픽셀 감지하는 백그라운드 서비스 객체 생성.
        new Thread(new BackgroundPlayerService(player)).start();

    }

    // 데이터 초기화
    private void initData() {
        setTitle("버블버블");
        setSize(1000, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 배경 이미지
        backgroundMap = new JLabel(new ImageIcon("images/backgroundMap.png"));
        //backgroundMap = new JLabel(new ImageIcon("images/backgroundMap.png"));
        // 루트 패널에 JLabel 설정
        setContentPane(backgroundMap);

        // 합성관계인 플레이어 객체 생성
        player = new Player();
    }

    // 레이아웃 초기화
    private void setInitLayout() {
        // 좌표기반
        setLayout(null);
        // 창 크기조절 금지
        setResizable(false);
        // JFrame을 화면 가운데 배치
        setLocationRelativeTo(null);

        // 플레이어 설정
        add(player);

        // 표시
        setVisible(true);
    }

    // 리스너 초기화
    private void addEventListener() {

        // 키보드 이벤트를 프레임에 설정
        addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();

                switch (keyCode) {
                    case KeyEvent.VK_LEFT:

                        // 이미 왼쪽으로 이동 중이면 무시 (스레드 중복 생성 방지)
                        if (!player.isLeft() && !player.isLeftWallCrash()) {
                            player.left();
                        }

                        break;
                    case KeyEvent.VK_RIGHT:

                        if (!player.isRight() && !player.isRightWallCrash()) {
                            player.right();
                        }

                        break;
                    case KeyEvent.VK_UP:

                        // 점프 중이거나 낙하 중이면 무시 (이중 점프 방지)
                        if (!player.isUp() && !player.isDown()) {
                            player.up();
                        }

                        break;

                    case KeyEvent.VK_SPACE:
                        // 물방울 발사
                        player.fireBubble(BubbleFrame.this);
                        break;
                }


            }

            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();

                switch (keyCode) {
                    case KeyEvent.VK_LEFT:
                        // 왼쪽으로 가고 있다가 방향키를 떼면 스레드의 반복을 멈추기
                        player.setLeft(false);
                        break;
                    case KeyEvent.VK_RIGHT:
                        // 오른쪽으로 가고 있다가 방향키를 떼면 스레드의 반복을 멈추기
                        player.setRight(false);
                        break;
                    case KeyEvent.VK_UP:

                        break;
                }
            }

        });

    }

    // 테스트 코드 작성
    public static void main(String[] args) {
        new BubbleFrame();
    }

}
