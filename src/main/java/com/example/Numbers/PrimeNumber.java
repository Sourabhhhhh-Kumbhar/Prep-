package com.example.Numbers;

class CheckPrime
{
    static boolean isPrime(int n)
    {
        if(n <= 1)
        {
            return false;
        }
        for(int i = 2; i < n; i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }
        return true;
    }
}

public class PrimeNumber
{
    public static void main(String[] args)
    {
        int n = 7;

        boolean result = CheckPrime.isPrime(n);

        System.out.println("Is " + n + " Prime ? " + result);
    }
}