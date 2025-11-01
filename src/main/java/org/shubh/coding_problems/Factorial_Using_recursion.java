package org.shubh.coding_problems;

public class Factorial_Using_recursion {
    
    public static int fact(int i){
        if(i!=0)
            return i * fact(i-1);
        return 1;
    }

    public static void main(String[] args) {
        
        int result = fact(15); // 5*4*3*2*1=120
        System.out.println(result);
    }
}
