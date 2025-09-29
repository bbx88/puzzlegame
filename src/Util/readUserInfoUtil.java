package Util;

import domain.User;
import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.util.List;

public class readUserInfoUtil {
    //读取用户数据
    public static void readUserInfo(List<User> allUsers, File file) {
        //读取数据
        List<String> userInfoString = FileUtil.readUtf8Lines(file);
        //遍历集合创建User对象并添加到集合中
        for(String str:userInfoString){
            String[] userInfoArray = str.split("&");
            String[] arr1=userInfoArray[0].split("=");
            String[] arr2=userInfoArray[1].split("=");
            allUsers.add(new User(arr1[1],arr2[1]));
        }
    }
}
