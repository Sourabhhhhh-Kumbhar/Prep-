package com.example.StarPatterns;

public class Pyramid
{
    public static void main(String[] args)
    {
        int n = 5;

        for(int i = 1; i <= n; i++)
        {
            //Print Spaces
            for(int s = 1; s <= n - i; s++)
            {
                System.out.print(" ");
            }

            //Print Stars
            for(int j = 1; j <= 2 * i - 1; j++)
            {
                System.out.print("*");
            }

            //Go To Next Line
            System.out.println();
        }
    }
}
