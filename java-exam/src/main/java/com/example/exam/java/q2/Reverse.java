package com.example.exam.java.q2;

import java.util.ArrayList;
import java.util.List;

/**
 * Q2. 文字列を逆転させなさい。確認する文字列はどんなものでも構いません。
 *
 * <pre>
 * (例)
 * "abcde" => "edcba"
 * "よいしれうらなうなかよいあのこ" => "このあいよかなうならうれしいよ"
 * </pre>
 *
 * メソッドreverseを作成しなさい。
 */
public class Reverse {

    public static void main(String[] args) {
        String reversed = reverse("よいしれうらなうなかよいあのこ");
         System.out.println(reversed);
    }

    // reverseメソッドを作成
    public static String reverse(String a){
        List<Character>  c = new ArrayList<> ();
        for(int i = 0; i < a.length(); i++){
            c.add(a.charAt(i));
        }

        String r ="";
        for(int j = c.size() - 1; j >= 0; j--){
            r = r + c.get(j);
        }

        return r;

    }

}
