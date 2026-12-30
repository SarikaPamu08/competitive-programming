//https://www.codechef.com/START271D/problems/ABSTWIN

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
		    int a[] = new int[n];
		    for(int i = 0 ; i < n ; i++){
		        a[i] = sc.nextInt();
		    }
		    HashMap<Integer, Integer> hm = new HashMap<>();
		    for(int i = 0 ; i < n ; i++){
		        hm.put(a[i] , hm.getOrDefault(a[i], 0)+1);
		    }
		    int max1 = 0;
		    int max2 = 0;
		    int noOfMax = 0;
		    for(int k : hm.keySet()){
		        if(hm.get(k) > max1){
		            max2 = max1;
		            max1 = hm.get(k);
		        }else if(hm.get(k) > max2 && hm.get(k) < max1){
		            max2 = hm.get(k);
		        }
		    }
		    for(int k : hm.keySet()){
		        if(hm.get(k) == max1){
		            noOfMax++;
		        }
		    }
		    int ans = 0;
		    for(int i = 0 ; i < n ; i++){
		        int k = hm.getOrDefault((i+1), 0);
		        int m = max1;
		        if(k == max1 && noOfMax == 1){
		            m = max2;
		        }
		        if(hm.get(a[i]) == max1) {
                    int rem = noOfMax;
                    if(k == max1) {
                        rem--;
                    }
                    if(rem == 1) {
                        m = Math.max(max1-1, max2);
                    }
                }
		        if(k > m) ans++;
		    }
		    System.out.println(ans);
		}
	}
}
