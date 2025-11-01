package com.shubh.models.string;

import java.util.Arrays;

public class Practice_String {

    public static void main(String[] args) {

        String str1 = "javaProgramming";
        String str2 = "hEllo";

        get_character_from_string(str1,4);
        replace_character_in_string(str1, 4, 'P');
        reverseString(str1);
        sortString(str2);
        unicode_val_character(str2); // 104 69 108 108 111
        removeLeading_zero();
        compareToString("testing","testing0");
    }

    public static void compareToString(String str1, String str2)
    {
        if(str1.equals(str2))
            System.out.println("Both strings are equals");
        else
            System.out.println("Strings are not equals");
    }

    public static void removeLeading_zero()
    {
        String str= "0000abdd";
        int i = 0;
        while (i<str.length() && str.charAt(i)=='0'){
            i++;
        }
        StringBuffer sb = new StringBuffer(str);
        sb.replace(0,i,"");
        System.out.println(sb.toString());
    }

    public static void unicode_val_character(String string)
    {
        System.out.println(string.codePointAt(0));
        System.out.println(string.codePointAt(1));
        System.out.println(string.codePointAt(2));
        System.out.println(string.codePointAt(3));
        System.out.println(string.codePointAt(4));
    }
    public static void sortString(String str)
    {
        char[] charArray = str.toCharArray();
        Arrays.sort(charArray);
        String sortedString = new String(charArray);
        System.out.println(sortedString);
    }

    public static void reverseString(String str)
    {
        String revString = "";
        for (int i=0;i<str.length(); i++)
        {
            revString = str.charAt(i) + revString;
        }
        System.out.println(revString);
    }

    public static void replace_character_in_string(String string, int index, char c)
    {
        string = "javaDrogramming";
        string = string.substring(0,index) + c + string.substring(index+1);
        System.out.println(string);
    }

    public static void get_character_from_string(String string, int index)
    {
        System.out.println(string.charAt(index));
    }
}
