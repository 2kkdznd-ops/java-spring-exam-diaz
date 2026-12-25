package com.example.exam.java.q1;

/**
 * Q1. 1から10までの数値を足しあわせ、コンソールに出力しなさい。
 */
public class Sum {

    // mainメソッドを作成
    public static void main(String[] args) {
        int a = 0;
        for(int i = 0; i <= 10;i++){
            a = a+i;
        }

        System.out.println(a);
    }
}
