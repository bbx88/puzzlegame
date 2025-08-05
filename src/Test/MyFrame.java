package Test;

import javax.swing.*;
import java.awt.event.*;
import java.util.Random;

public class MyFrame extends JFrame implements MouseListener,KeyListener
{
    JButton b1 = new JButton("点我啊");
    JButton b2 = new JButton("再点我啊");
    JButton b3 = new JButton("再点我啊");
    public MyFrame() {

        this.setSize(603,680);
        this.setTitle("事件演示");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);



        this.addKeyListener(this);


        this.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("鼠标点击了");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("鼠标按下了");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("鼠标松开了");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("鼠标进入了");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("鼠标离开了");
    }

    @Override
    public void keyTyped(KeyEvent e) {
        System.out.println("键盘被按下了");

    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("键盘被按下了");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("键盘被松开了");
        int key=e.getKeyChar();
        if(key==65)
            System.out.println("A键被按下了");
    }
}
