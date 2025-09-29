package ui;

import domain.GameInfo;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;
import java.util.Properties;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener,ActionListener {

    int[][] data=new int[3][3];

    int x=0;
    int y=0;

    int[][] win={{1,2,3},{4,5,6},{7,8,0}};

    int step=0;

    String path="image\\animal\\animal3\\";

    //创建选项下的条目
    JMenu changeImage = new JMenu("更换图片");
    JMenu saveMenu = new JMenu("存档");
    JMenu loadMenu = new JMenu("读档");

    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLogin = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");

    JMenuItem accountItem = new JMenuItem("联系方式");

    JMenuItem girl=new JMenuItem("美女");
    JMenuItem animal=new JMenuItem("动物");
    JMenuItem sport=new JMenuItem("运动");
    JMenuItem human=new JMenuItem("类人");

    JMenuItem save0=new JMenuItem("存档0(空)");
    JMenuItem save1=new JMenuItem("存档1(空)");
    JMenuItem save2=new JMenuItem("存档2(空)");
    JMenuItem save3=new JMenuItem("存档3(空)");
    JMenuItem save4=new JMenuItem("存档4(空)");

    JMenuItem load0=new JMenuItem("读档0(空)");
    JMenuItem load1=new JMenuItem("读档1(空)");
    JMenuItem load2=new JMenuItem("读档2(空)");
    JMenuItem load3=new JMenuItem("读档3(空)");
    JMenuItem load4=new JMenuItem("读档4(空)");

    public GameJFrame() {
        //初始化页面
        initJFrame();

        //初始化菜单
        initJMenuBar();

        //初始化数据（打乱）
        initData();

        //初始化图片
        initImage();

        //显示界面
        this.setVisible(true);

    }

    private void initJFrame() {
        //设置界面大小
        this.setSize(603, 680);
        //设置界面标题
        this.setTitle("拼图单机版 V1.0");
        //设置界面图标
        this.setIconImage(Toolkit.getDefaultToolkit().getImage("image\\new\\1\\all.jpg"));
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //取消默认居中放置
        this.setLayout(null);
        //添加键盘监听
        this.addKeyListener(this);
    }

    private void initJMenuBar() {

        //初始化菜单
        JMenuBar jmenuBar = new JMenuBar();

        //创建两个选项的对象
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");

        //将每个选项添加到下面的条目
        functionJMenu.add(changeImage);
        functionJMenu.add(replayItem);
        functionJMenu.add(reLogin);
        functionJMenu.add(closeItem);
        functionJMenu.add(saveMenu);
        functionJMenu.add(loadMenu);

        aboutJMenu.add(accountItem);

        changeImage.add(human);
        changeImage.add(animal);
        changeImage.add(girl);
        changeImage.add(sport);

        saveMenu.add(save0);
        saveMenu.add(save1);
        saveMenu.add(save2);
        saveMenu.add(save3);
        saveMenu.add(save4);

        loadMenu.add(load0);
        loadMenu.add(load1);
        loadMenu.add(load2);
        loadMenu.add(load3);
        loadMenu.add(load4);

        //将菜单两个选项添加到菜单
        jmenuBar.add(functionJMenu);
        jmenuBar.add(aboutJMenu);

        //添加监听事件
        girl.addActionListener(this);
        animal.addActionListener(this);
        sport.addActionListener(this);
        human.addActionListener(this);

        replayItem.addActionListener(this);
        reLogin.addActionListener(this);
        closeItem.addActionListener(this);

        save0.addActionListener(this);
        save1.addActionListener(this);
        save2.addActionListener(this);
        save3.addActionListener(this);
        save4.addActionListener(this);

        load0.addActionListener(this);
        load1.addActionListener(this);
        load2.addActionListener(this);
        load3.addActionListener(this);
        load4.addActionListener(this);

        accountItem.addActionListener(this);

        //读取存档信息
        getGameInfo();

        //设置菜单
        this.setJMenuBar(jmenuBar);
    }

    private void initImage() {
        //清空原来的图片
        this.getContentPane().removeAll();
        //判断是否胜利
        if(isWin()){
            JLabel winLabel = new JLabel(new ImageIcon("image\\win.png"));
            winLabel.setBounds(203, 283, 197,73);
            this.getContentPane().add(winLabel);

        }
        //添加步数
        JLabel stepLabel = new JLabel("步数："+step);
        stepLabel.setBounds(50, 30, 100, 20);
        this.getContentPane().add(stepLabel);

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                int num=data[i][j];
                ImageIcon icon = new ImageIcon(path+num+".jpg");
                JLabel jLabel = new JLabel(icon);
                jLabel.setBounds(j*140+83, i*140+134,140,140);
                jLabel.setBorder(new BevelBorder(BevelBorder.LOWERED));
                this.add(jLabel);

            }
        }
        //添加背景图
        JLabel background = new JLabel(new ImageIcon("image\\background.png"));
        background.setBounds(40,40,508,560);
        this.getContentPane().add(background);

        //刷新界面
        this.repaint();
    }

    private void initData(){
        int[] temArr={0,1,2,3,4,5,6,7,8};
        Random r=new Random();
        for(int i=0;i<temArr.length;i++){
            int index=r.nextInt(temArr.length);
            int temp=temArr[i];
            temArr[i]=temArr[index];
            temArr[index]=temp;
        }

        for(int i=0;i<temArr.length;i++){
            if(temArr[i]==0){
                x=i/3;
                y=i%3;
            }
            data[i/3][i%3]=temArr[i];
        }

    }

    //判断是否胜利
    public boolean isWin(){
        for(int i=0;i<data.length;i++){
            for(int j=0;j<data[i].length;j++){
                if(data[i][j]!=win[i][j]){
                    return false;
                }
            }
        }
        return true;
    }

    //获取存档信息
    public void getGameInfo(){
        File file=new File("save");
        File[] files = file.listFiles();
        for (File f : files) {
            GameInfo gameInfo;
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                gameInfo = (GameInfo) ois.readObject();
                ois.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
            //获取存档文件名
            String name=f.getName();
            //获取存档索引
            int index=name.charAt(4)-'0';
            //修改菜单项文字
            saveMenu.getItem(index).setText("存档"+index+" "+gameInfo.getStep()+"步");
            loadMenu.getItem(index).setText("读档"+index+" "+gameInfo.getStep()+"步");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj=e.getSource();
        //改变图片
        if(obj==girl||obj==animal||obj==sport||obj==human){
            Random r=new Random();
            if(obj==girl){
                String newPath;
                do {
                    int num=r.nextInt(13)+1;
                    newPath="image\\girl\\girl"+num+"\\";
                } while (newPath.equals(path));
                path = newPath;
            }
            if(obj==animal){
                String newPath;
                do {
                    int num=r.nextInt(8)+1;
                    newPath="image\\animal\\animal"+num+"\\";
                } while (newPath.equals(path));
                path = newPath;
            }
            if(obj==sport){
                String newPath;
                do {
                    int num=r.nextInt(10)+1;
                    newPath="image\\sport\\sport"+num+"\\";
                } while (newPath.equals(path));
                path = newPath;
            }
            if(obj==human){
                String newPath;
                do {
                    int num=r.nextInt(2)+1;
                    newPath="image\\human\\human"+num+"\\";
                } while (newPath.equals(path));
                path = newPath;
            }
            initData();
            initImage();
        }
        //重新游戏
        if(obj==replayItem){
            initData();
            step=0;
            initImage();
        }
        //重新登录
        if(obj==reLogin){
            this.setVisible(false);
            new LoginJFrame();
        }
        //关闭游戏
        if(obj==closeItem){
            System.exit(0);
        }
        //保存游戏
        if (obj == save0 || obj == save1 || obj == save2 || obj == save3 || obj == save4) {
            //获取点击的是哪个菜单项
            JMenuItem item = (JMenuItem) obj;
            String str = item.getText();
            int index = str.charAt(2) - '0';

            //将当前游戏数据保存到文件中
            try {
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("save\\save" + index + ".data"));
                GameInfo gameInfo=new GameInfo(data,x,y,path,step);
                oos.writeObject(gameInfo);
                oos.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            //修改菜单项文字
            item.setText("存档"+index+"("+step+"步)");
            loadMenu.getItem(index).setText("读档"+index+"("+step+"步)");

        }
        //读档游戏
        if (obj == load0 || obj == load1 || obj == load2 || obj == load3 || obj == load4) {
            //获取点击的是哪个菜单项
            JMenuItem item = (JMenuItem) obj;
            String str = item.getText();
            int index = str.charAt(2) - '0';

            GameInfo gameInfo=null;

            //从文件中读取游戏数据
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("save\\save" + index + ".data"));
                gameInfo = (GameInfo) ois.readObject();
                ois.close();
            } catch (IOException ioException){
                ioException.printStackTrace();
            }catch (ClassNotFoundException classNotFoundException) {
                classNotFoundException.printStackTrace();
            }
            //将读取到的游戏数据赋值给当前游戏数据
            data = gameInfo.getData();
            x = gameInfo.getX();
            y = gameInfo.getY();
            path = gameInfo.getPath();
            step = gameInfo.getStep();
            initImage();
        }

        //联系方式
        if(obj==accountItem){
            Properties prop=new Properties();
            try {
                FileInputStream fis=new FileInputStream("game.properties");
                prop.load(fis);
                fis.close();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            String path=(String)prop.get("account");

            JDialog jd=new JDialog();
            //设置大小
            jd.setSize(344,344);
            //弹窗标题
            jd.setTitle("微信");
            jd.setLocationRelativeTo(null);
            //弹框置顶
            jd.setAlwaysOnTop(true);
            //弹框图标
            jd.setIconImage(Toolkit.getDefaultToolkit().getImage("image\\wechat.png"));
            //弹框不关闭无法操作
            jd.setModal(true);
            //添加图片
            JLabel jLabel=new JLabel(new ImageIcon(path));
            jLabel.setBounds(0,0,258,258);
            jd.getContentPane().add(jLabel);
            //显示弹框
            jd.setVisible(true);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key=e.getKeyChar();
        if(key=='q'||key=='Q'){
            this.getContentPane().removeAll();
            JLabel j1=new JLabel(new ImageIcon(path+"all.jpg"));
            j1.setBounds(83,134,420,420);
            this.add(j1);
            JLabel background = new JLabel(new ImageIcon("image\\background.png"));
            background.setBounds(40,40,508,560);
            this.getContentPane().add(background);
            this.repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(isWin()){
            return;
        }
        int keyCode=e.getKeyCode();
        if(keyCode==KeyEvent.VK_UP||keyCode==KeyEvent.VK_W){
            if(x==2){
                return;
            }
            data[x][y]=data[x+1][y];
            data[x+1][y]=0;
            x++;
            //增加步数
            step++;
            initImage();
        }
        if(keyCode==KeyEvent.VK_DOWN||keyCode==KeyEvent.VK_S){
            if(x==0){
                return;
            }
            data[x][y]=data[x-1][y];
            data[x-1][y]=0;
            x--;
            //增加步数
            step++;
            initImage();
        }
        if(keyCode==KeyEvent.VK_LEFT||keyCode==KeyEvent.VK_A){
            if(y==2){
                return;
            }
            data[x][y]=data[x][y+1];
            data[x][y+1]=0;
            y++;
            //增加步数
            step++;
            initImage();
        }
        if(keyCode==KeyEvent.VK_RIGHT||keyCode==KeyEvent.VK_D){
            if(y==0){
                return;
            }
            data[x][y]=data[x][y-1];
            data[x][y-1]=0;
            y--;
            //增加步数
            step++;
            initImage();
        }
        if(keyCode=='q'||keyCode=='Q'){
            initImage();
        }

        if(keyCode==KeyEvent.VK_ESCAPE){
            data=new int[][]{
                    {1,2,3},
                    {4,5,6},
                    {7,8,0}
            };
            initImage();
        }
    }
}
