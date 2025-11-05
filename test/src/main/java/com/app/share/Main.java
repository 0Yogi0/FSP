package com.app.share;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        //reverse each letter from each word

        String str = "hello my name is yogesh";

        String[] strArr = str.split(" ");
        String[] revArr = new String[strArr.length];
        int count =0;
        for(String word:strArr){
            char[] revWordArr = new char[word.length()];
            for(int i=0;i<word.length();i++){

                revWordArr[i] = word.charAt(word.length()-i-1);

            }

            revArr[count] = Arrays.toString(revWordArr);
            count++;
        }

        System.out.println(Arrays.toString(revArr));





    }
}