package com.array;

public class SubArray {
	public static void main(String[] args)
	{
		int arr[]= {1,2,3,4,5};
		for(int i=0; i<arr.length-1; i++)
		{
			for(int j=i; j<=i+1; j++)
			{
				System.out.print(arr[j]+" ");
			}
			System.out.println();
		}
	}
}
