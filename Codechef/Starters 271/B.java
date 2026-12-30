//https://www.codechef.com/START271D/problems/DBLSCAN

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int x = sc.nextInt();
            int a[] = new int[n];
            int sum = 0;
            for(int i = 0 ; i < n ; i++){
                a[i] = sc.nextInt();
                sum += a[i];
            }
            int k = x-sum;
            int c = 0;
            for(int i = 0 ; i < n ; i++){
                if(k == a[i]){
                    c++;
                } 
            }
            System.out.println(c == 1 ? "YES" : "NO");
        }
	}
}
