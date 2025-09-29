package ui;

import Util.DialogUtil;
import Util.readUserInfoUtil;
import cn.hutool.core.io.FileUtil;
import domain.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;


public class RegisterJFrame extends JFrame implements MouseListener, KeyListener {

    private LoginJFrame parentFrame;

    File file = new File("src\\userinfo.txt");

    ArrayList<User> allUsers = new ArrayList<>();

    JButton submit=new JButton();
    JButton reset=new JButton();

    JTextField userName =new JTextField();
    JPasswordField password=new JPasswordField();
    JPasswordField confirmPassword=new JPasswordField();

    public RegisterJFrame(LoginJFrame parentFrame) {
        this.parentFrame = parentFrame;
        //读取数据
        readUserInfoUtil.readUserInfo(allUsers, file);
        //初始化界面
        init();
        //初始化组件
        initView();
        //设置可见
        this.setVisible(true);
    }

    //初始化页面
    private void init(){
        //设置大小
        this.setSize(485, 428);
        //设置标题
        this.setTitle("拼图游戏 V1.0注册");
        //设置图标
        this.setIconImage(Toolkit.getDefaultToolkit().getImage("image\\new\\1\\all.jpg"));
        //设置关闭模式
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //设置居中
        this.setLocationRelativeTo(null);
        //取消默认居中
        this.setLayout(null);

        //添加窗口关闭监听
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if(parentFrame!=null){
                    parentFrame.setVisible(true);
                }
            }
        });
    }

    //初始化组件
    private void initView(){
        //添加用户名文字
        JLabel usernameText=new JLabel(new ImageIcon("image\\register\\注册用户名.png"));
        usernameText.setBounds(95, 135, 79, 17);
        this.add(usernameText);

        //添加用户名输入框
        userName.setBounds(195, 135, 200, 30);
        userName.addKeyListener(this);
        this.add(userName);

        //添加密码文字
        JLabel passwordText=new JLabel(new ImageIcon("image\\register\\注册密码.png"));
        passwordText.setBounds(110, 195, 64, 16);
        this.add(passwordText);

        //添加密码输入框
        password.setBounds(195, 195, 200, 30);
        password.addKeyListener(this);
        this.add(password);

        //添加确认密码文字
        JLabel confirmPasswordText=new JLabel(new ImageIcon("image\\register\\再次输入密码.png"));
        confirmPasswordText.setBounds(78, 256, 96, 16);
        this.add(confirmPasswordText);

        //添加确认密码输入框
        confirmPassword.setBounds(195, 256, 200, 30);
        confirmPassword.addKeyListener(this);
        this.add(confirmPassword);

        //添加提交按钮
        submit.setBounds(123, 310, 128, 47);
        submit.setIcon(new ImageIcon("image\\register\\注册按钮.png"));
        //去除按钮的边框
        submit.setBorderPainted(false);
        //去除按钮的背景
        submit.setContentAreaFilled(false);
        //添加鼠标监听
        submit.addMouseListener(this);
        this.add(submit);

        //添加重置按钮
        reset.setBounds(256, 310, 128, 47);
        reset.setIcon(new ImageIcon("image\\register\\重置按钮.png"));
        reset.setBorderPainted(false);
        reset.setContentAreaFilled(false);
        reset.addMouseListener(this);
        this.add(reset);


        //添加背景图
        JLabel label = new JLabel(new ImageIcon("image\\login\\background.png"));
        label.setBounds(0, 0, 470, 390);
        this.add(label);
    }

    //注册
    private void performRegister(){
        //获取用户名
        String userName = this.userName.getText();
        //获取密码
        char[] passwordChars = password.getPassword();
        String passwordStr = new String(passwordChars);
        //获取确认密码
        char[] confirmPasswordChars = confirmPassword.getPassword();
        String confirmPasswordStr = new String(confirmPasswordChars);

        if(userName.isEmpty() || passwordStr.isEmpty() || confirmPasswordStr.isEmpty()){
            DialogUtil.showJDialog("用户名和密码不能为空");
            return;
        }
        if(!passwordStr.equals(confirmPasswordStr)){
            DialogUtil.showJDialog("两次密码不一致");
            performReset(2);
            return;
        }
        if(!userName.matches("[a-zA-Z0-9]{1,16}")){
            DialogUtil.showJDialog("用户名只能包含字母和数字,16位以内");
            performReset(1);
            return;
        }
        if(!passwordStr.matches("\\S*(?=\\S{6,})(?=\\S*\\d)(?=\\S*[a-z])\\S*")){
            DialogUtil.showJDialog("密码不符合要求,至少包含6位字母、数字");
            performReset(2);
            return;
        }
        if(containsUserName(userName)){
            DialogUtil.showJDialog("用户名已存在,请重新输入");
            performReset(1);
            return;
        }
        //添加用户
        allUsers.add(new User(userName, passwordStr));
        //写入文件
        FileUtil.writeLines(allUsers, file, "UTF-8");
        DialogUtil.showJDialog("注册成功");

        //关闭当前窗口
        this.dispose();

        //通知父窗口刷新用户列表
        if(parentFrame!=null){
            parentFrame.refreshUserList();
            parentFrame.setVisible(true);
        }

    }

    //重置,1:全部重置,2:密码重置
    private void performReset(int type){
        if(type == 1){
            userName.setText("");
            password.setText("");
            confirmPassword.setText("");
        }
        if(type == 2){
            password.setText("");
            confirmPassword.setText("");
        }
    }

    //判断用户名是否存在
    public boolean containsUserName(String userName) {
        for(User u : allUsers){
            if (u.getName().equals(userName)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();
        if(source == submit){
            performRegister();
        }
        if(source == reset){
            performReset(1);
        }

    }

    @Override
    public void mousePressed(MouseEvent e) {
        Object source = e.getSource();
        if (source == submit) {
            submit.setIcon(new ImageIcon("image\\register\\注册按下.png"));
        }
        if (source == reset) {
            reset.setIcon(new ImageIcon("image\\register\\重置按下.png"));
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Object source = e.getSource();
        if (source == submit) {
            submit.setIcon(new ImageIcon("image\\register\\注册按钮.png"));
        }
        if (source == reset) {
            reset.setIcon(new ImageIcon("image\\register\\重置按钮.png"));
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (e.getSource() == userName) {
                password.requestFocusInWindow();
            } else if (e.getSource() == password) {
                confirmPassword.requestFocusInWindow();
            } else if (e.getSource() == confirmPassword) {
                performRegister();
            }
        }
    }
}
