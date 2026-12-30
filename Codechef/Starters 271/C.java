//https://www.codechef.com/START271D/problems/BONUSQ

import java.lang.*;
import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- > 0){
		    int n = sc.nextInt();
		    int m = sc.nextInt();
		    int k = sc.nextInt();
		    String s[] = new String[n];
		    int incorrect[] = new int[m];
		    for(int i = 0 ; i < n ; i++){
		        s[i] = sc.next();
		    }
		    int passed = 0;
		    for(int i = 0 ; i < m ; i++){
		        int pass = 0;
		        for(int j = 0 ; j < n ; j++){
		            int marks = 0;
		            for(int l = 0 ; l < m ; l++){
		                if(s[j].charAt(l) == '1'){
		                    marks++;
		                }
		            }
		            if(s[j].charAt(i) != '1') marks++;
		            if(marks >= k) pass++;
		        }
		        passed = Math.max(passed, pass);
		    }
		    System.out.println(passed);
		}
	}
}
