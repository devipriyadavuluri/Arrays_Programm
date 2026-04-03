package com.array;

import java.util.Arrays;

public class LeftRotation {
	public static void leftShift(int arr[] ,int k)
	{
		int size=arr.length;
		for(int i=0; i<k; i++)
		{
			int first=arr[0];
			for(int j=0; j<arr.length-1; j++)
			{
				arr[j]=arr[j+1];
			}
			arr[size-1]=first;
		}
		System.out.println(Arrays.toString(arr));
	}
	public static void rightShift(int arr[],int k)
	{
		int size=arr.length;
		for(int i=0; i<k; i++)
		{
			int last=arr[arr.length-1];
			for(int j=arr.length-1; j>0; j--)
			{
				arr[j]=arr[j-1];
			}
			arr[0]=last;
		}
		System.out.println("RightShift array:"+Arrays.toString(arr));
	}
	public static void main(String[] args)
	{
		int arr[]= {1,2,3,4,5};
		int k=2;
		//]leftShift(arr,k);
		rightShift(arr, k);
	}

}
