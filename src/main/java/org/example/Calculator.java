package org.example;

public class Calculator {
    public int add (int a, int b) {
        // return 0;
        // 以上去做JUnit測試，只有一個通過。改成以下就可以全數通過
        // return a + b;
//        if (a<0)
//            return a-b;
        return a+b;
    }

    public double div(double a, double b) throws Exception {
//        return 0;
        if(b==0) throw new Exception("div 0");
                else return a/b;
    }
}
