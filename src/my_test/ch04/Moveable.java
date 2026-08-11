package my_test.ch04;

public interface Moveable {

    void left();
    void right();
    void up();
    void down();
    void setLeftWallCrash(boolean bool);
    void setRightWallCrash(boolean bool);
    void setLeft(boolean bool);
    void setRight(boolean bool);
    int getX();
    int getY();

}
