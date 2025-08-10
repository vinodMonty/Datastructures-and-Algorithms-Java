package com.datastructues.BitManipulation;

public class Main {
    public static void main(String[] args) {
        int a = 1, b = 2;
        new Basics().swapTwoNumbers(a,b);
        System.out.println(a);
        System.out.println(b);
        System.out.println(new Basics().isIthBitSet(13,3));
        System.out.println(new Basics().countSetBits(13));

    }
}
