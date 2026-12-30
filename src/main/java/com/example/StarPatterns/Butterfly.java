package com.example.StarPatterns;

public class Butterfly
{
    public static void main(String[] args) {
        int n = 5;

        //Top Half: i goes 1 to 5
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int s = 1; s <= 2 * (n - i); s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }

        //Bottom half: i goes 5 to 1
        for (int i = n; i >= 1; i--)
        {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int s = 1; s <= 2 * (n - i); s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }
}
