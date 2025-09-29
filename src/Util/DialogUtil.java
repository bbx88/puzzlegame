package Util;

import javax.swing.*;
import java.awt.*;

public class DialogUtil {
    //显示弹窗
    public static void showJDialog(String content){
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
}
