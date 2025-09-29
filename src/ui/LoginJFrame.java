package ui;

import domain.User;
import Util.*;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;


public class LoginJFrame extends JFrame implements MouseListener,KeyListener {

    File file=new File("src\\userinfo.txt");

    ArrayList<User> allUsers = new ArrayList<User>();

    JButton login=new JButton();
    JButton register=new JButton();
    JButton showPassword =new JButton();

    JTextField username=new JTextField();
    JPasswordField password=new JPasswordField();
    JTextField code=new JTextField();

    JLabel rightCode=new JLabel();

    public LoginJFrame() {
        //读取用户数据
        readUserInfoUtil.readUserInfo(allUsers, file);
        //初始化页面
        init();
        //初始化页面组件
        initView();
        //设置可见
        this.setVisible(true);
    }
    //初始化页面
    private void init(){
        //设置大小
        this.setSize(485, 428);
        //设置标题
        this.setTitle("拼图游戏 V1.0登录");
        //设置图标
        this.setIconImage(Toolkit.getDefaultToolkit().getImage("image\\new\\1\\all.jpg"));
        //设置关闭模式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置居中
        this.setLocationRelativeTo(null);
        //取消默认居中
        this.setLayout(null);
    }

    //初始化页面组件
    private void initView(){
        //添加用户名文字
        JLabel usernameText=new JLabel(new ImageIcon("image\\login\\用户名.png"));
        usernameText.setBounds(116, 135, 47, 17);
        this.add(usernameText);

        //添加用户名输入框
        username.setBounds(195, 135, 200, 30);
        username.addKeyListener(this);
        this.add(username);

        //添加密码文字
        JLabel passwordText=new JLabel(new ImageIcon("image\\login\\密码.png"));
        passwordText.setBounds(130, 195, 32, 16);
        this.add(passwordText);

        //添加密码输入框
        password.setBounds(195, 195, 200, 30);
        password.addKeyListener(this);
        this.add(password);

        //添加查看密码
        showPassword.setBounds(395, 195, 18, 29);
        showPassword.setIcon(new ImageIcon("image\\login\\显示密码.png"));
        showPassword.addMouseListener(this);
        register.setBorderPainted(false);
        this.add(showPassword);

        //添加验证码文字
        JLabel codeText=new JLabel(new ImageIcon("image\\login\\验证码.png"));
        codeText.setBounds(116, 256, 50, 30);
        this.add(codeText);

        //添加验证码输入框
        code.setBounds(195, 256, 100, 30);
        code.addKeyListener(this);
        this.add(code);

        String codeStr= CodeUtil.getCode();
        //设置内容
        rightCode.setText(codeStr);
        //添加鼠标事件
        rightCode.addMouseListener(this);
        //设置字体
        rightCode.setFont(new Font("微软雅黑",Font.BOLD,12));
        rightCode.setForeground(Color.RED);
        //设置边框
        rightCode.setBorder(new LineBorder(new Color(5,5,0),1));
        //设置背景
        rightCode.setOpaque(true);
        rightCode.setBackground(new Color(255, 255, 255));
        //设置内容
        rightCode.setText(codeStr);
        rightCode.setHorizontalAlignment(SwingConstants.CENTER);
        //设置位置
        rightCode.setBounds(300, 256, 54, 30);
        //添加到界面
        this.add(rightCode);

       //登录
        login.setBounds(123, 310, 128, 47);
        login.setIcon(new ImageIcon("image\\login\\登录按钮.png"));
        //去除按钮的边框
        login.setBorderPainted(false);
        //去除按钮的背景
        login.setContentAreaFilled(false);
        //添加鼠标事件
        login.addMouseListener(this);
        this.add(login);

        //添加注册按钮

        register.setBounds(256, 310, 128, 47);
        register.setIcon(new ImageIcon("image\\login\\注册按钮.png"));
        //去除按钮的边框
        register.setBorderPainted(false);
        //去除按钮的背景
        register.setContentAreaFilled(false);
        //添加鼠标事件
        register.addMouseListener(this);
        this.add(register);

        //添加背景图
        JLabel label = new JLabel(new ImageIcon("image\\login\\background.png"));
        label.setBounds(0, 0, 470, 390);
        this.add(label);
    }

    //判断用户是否存在
    public boolean contains(User user){
        for(int i = 0; i< allUsers.size(); i++){
            User rightUser= allUsers.get(i);
            if(rightUser.getName().equals(user.getName())&&rightUser.getPassword().equals(user.getPassword())){
                return true;
            }
        }
        return false;
    }

    //登录
    private void performLogin(){
        String usernameInput = username.getText();
        String passwordInput = password.getText();
        String codeInput = code.getText();

        User userInfo = new User(usernameInput, passwordInput);
        if(codeInput.isEmpty()){
            DialogUtil.showJDialog("验证码不能为空");
        }else if (usernameInput.isEmpty() || passwordInput.isEmpty()){
            DialogUtil.showJDialog("用户名或密码不能为空");
        }else if (!codeInput.equalsIgnoreCase(rightCode.getText())){
            DialogUtil.showJDialog("验证码输入错误");
            rightCode.setText(CodeUtil.getCode());
        }else if(contains(userInfo)){
            this.setVisible(false);
            new GameJFrame();
        }else{
            DialogUtil.showJDialog("用户名或密码错误");
        }
    }

    //刷新数据
    public void refreshUserList(){
        //清空数据
        allUsers.clear();
        //读取数据
        readUserInfoUtil.readUserInfo(allUsers, file);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        //点击按钮
        if(e.getSource()==login){
            performLogin();
        }else if(e.getSource()==register){
            RegisterJFrame registerJFrame = new RegisterJFrame(this);
            this.setVisible(false);
        }else if(e.getSource()==rightCode){
            //获取新的验证码
            String codeStr= CodeUtil.getCode();
            rightCode.setText(codeStr);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Object source=e.getSource();
        if(source==login){
            login.setIcon(new ImageIcon("image\\login\\登录按下.png"));
        }
        if(source==register){
            register.setIcon(new ImageIcon("image\\login\\注册按下.png"));
        }
        if(source==showPassword){
            showPassword.setIcon(new ImageIcon("image\\login\\显示密码按下.png"));
            password.setEchoChar((char) 0);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if(e.getSource()==login){
            login.setIcon(new ImageIcon("image\\login\\登录按钮.png"));
        }
        if(e.getSource()==register){
            register.setIcon(new ImageIcon("image\\login\\注册按钮.png"));
        }
        if(e.getSource()==showPassword){
            showPassword.setIcon(new ImageIcon("image\\login\\显示密码.png"));
            password.setEchoChar('•');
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

        if(e.getKeyCode()==KeyEvent.VK_ENTER){
            if(e.getSource()==username){
                password.requestFocusInWindow();
            }else if(e.getSource()==password){
                code.requestFocusInWindow();
            }else if(e.getSource()==code){
                performLogin();
            }
        }
    }

}
