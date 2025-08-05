package ui;

import User.User;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class LoginJFrame extends JFrame implements MouseListener {
    static ArrayList<User> list=new ArrayList<>();
    static {
        list.add(new User("1","1"));
        list.add(new User("2","2"));
    }

    JButton login=new JButton();
    JButton register=new JButton();
    JButton showPassword =new JButton();

    JTextField username=new JTextField();
    JPasswordField password=new JPasswordField();
    JTextField code=new JTextField();

    JLabel rightCode=new JLabel();


    public LoginJFrame() {
        init();
        initView();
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
    private void initView(){
        //添加用户名文字
        JLabel usernameText=new JLabel(new ImageIcon("image\\login\\用户名.png"));
        usernameText.setBounds(116, 135, 47, 17);
        this.add(usernameText);

        //添加用户名输入框
        username.setBounds(195, 135, 200, 30);
        this.add(username);

        //添加密码文字
        JLabel passwordText=new JLabel(new ImageIcon("image\\login\\密码.png"));
        passwordText.setBounds(130, 195, 32, 16);
        this.add(passwordText);

        //添加密码输入框
        password.setBounds(195, 195, 200, 30);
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
        this.add(code);

        String codeStr=CodeUtil.getCode();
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

        JLabel tips=new JLabel("tips:目前暂未开放注册，默认账号密码为1");
        tips.setForeground(Color.RED);
        tips.setBounds(140, 350, 300, 30);
        this.add(tips);

        //添加背景图
        JLabel label = new JLabel(new ImageIcon("image\\login\\background.png"));
        label.setBounds(0, 0, 470, 390);
        this.add(label);
    }

    public void showJDialog(String content){
        JDialog jDialog=new JDialog();
        jDialog.setSize(200,150);
        jDialog.setAlwaysOnTop(true);
        jDialog.setLocationRelativeTo(null);
        jDialog.setModal(true);
        jDialog.setTitle("错误");
        jDialog.setIconImage(Toolkit.getDefaultToolkit().getImage("image\\warning.png"));
        jDialog.setLayout(null);

        JLabel warning =new JLabel(content);
        warning.setBounds(25,0,200,100);
        jDialog.add(warning);
        jDialog.setVisible(true);
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==login){
            String usernameInput = username.getText();
            String passwordInput = password.getText();
            String codeInput = code.getText();

            User userInfo = new User(usernameInput, passwordInput);
            if(codeInput.isEmpty()){
                showJDialog("验证码不能为空");
            }else if (usernameInput.isEmpty() || passwordInput.isEmpty()){
                showJDialog("用户名或密码不能为空");
            }else if (!codeInput.equalsIgnoreCase(rightCode.getText())){
                showJDialog("验证码输入错误");
            }else if(contains(userInfo)){
                this.setVisible(false);
                new GameJFrame();
            }else{
                showJDialog("用户名或密码错误");
            }
        }else if(e.getSource()==register){

        }else if(e.getSource()==rightCode){
            //获取新的验证码
            String codeStr=CodeUtil.getCode();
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

    public boolean contains(User user){
        for(int i=0;i<list.size();i++){
            User rightUser=list.get(i);
            if(rightUser.getName().equals(user.getName())&&rightUser.getPassword().equals(user.getPassword())){
                return true;
            }
        }
        return false;
    }
}
