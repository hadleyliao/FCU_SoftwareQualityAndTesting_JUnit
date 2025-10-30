package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

//    @Test
//    void add_pp() {
//        Calculator c = new Calculator();
//        int actual = c.add(100,100);
//        assertEquals(200,actual);
//    }
//
//    @Test
//    void add_pn() {
//        Calculator c = new Calculator();
//        int actual = c.add(100,-500);
//        assertEquals(-400,actual);
//    }
//
//    @Test
//    void add_np() {
//        Calculator c = new Calculator();
//        int actual = c.add(-100,100);
//        assertEquals(0,actual);
//    }
//
//    @Test
//    void add_nn() {
//        Calculator c = new Calculator();
//        int actual = c.add(-100,-100);
//        assertEquals(-200,actual);

    // 將以上測試加法案例全部寫在一起如下
    @Test
    void add_test() {
        Calculator c = new Calculator();
        assertAll("tset add",
                () -> assertEquals(200, c.add(100, 100)),
                () -> assertEquals(-100, c.add(100, -200)),
                () -> assertEquals(100, c.add(-100, 200)),
                () -> assertEquals(-300, c.add(-100, -200))
        );
    }


    @Test
    void div_test() throws Exception{
        Calculator c = new Calculator();
        assertEquals(2, c.div(4,2));
    }

    @Test
    void div_test_exception() {
        Calculator c = new Calculator();
        assertThrows(Exception.class,()-> c.div(4,0));
    }
}