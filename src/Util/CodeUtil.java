package Util;

import java.util.Random;

public class CodeUtil {
    public static String getCode(){
        String[] code=new String[52];
        for(int i=0;i<26;i++){
            code[i]=String.valueOf((char)('a'+i));
        }
        for(int i=26;i<52;i++){
            code[i]=String.valueOf((char)('A'+i-26));
        }
        String codeStr="";
        for(int i=0;i<4;i++){
            codeStr+=code[new Random().nextInt(52)];
        }
        codeStr+=new Random().nextInt(10);
        return codeStr;
    }
}
