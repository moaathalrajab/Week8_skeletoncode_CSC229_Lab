/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week8_skeletoncode_lab;
import java.util.Arrays;
/**
 *
 * @author MoaathAlrajab
 */
public class Problem01 {
    
    public static long getSumOfPrimes(int n)
    {
        int sum = 0;
        
        boolean[] primes = new boolean[n + 1]; // false if not prime, true if prime
        Arrays.fill(primes, true); // true by default
        primes[0] = false;
        primes[1] = false;
        for (int i = 2; i <= n; i++)
        {
            if (primes[i] == true) // found prime number
            {
                sum += i;
                for (int j = i; j <= n; j += i) primes[i] = false;
            }
        }

        return sum;
    
    }
    
}
