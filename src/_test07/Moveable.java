package _test07;

public interface Moveable {

    void left();
    void right();
    void up();

    // Adapter 클래스가 너무 많이 생겨서 default 문법을 인터페이스에서 사용할 수 있게 됨.
    // 인터페이스 안에 일반 메서드 구현할 수 있다.
    default void down() {}

}
