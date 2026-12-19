//Q1. Write a program to any languages find and display all contiguous subarrays whose sum equals a given target value. The array may contain positive, negative, and zero values.
//Input:
//arr = [1, 2, 3, -2, 5, -3, 2]
//target=5
//Output:
//[2,3]
//[2,3,-2,5,-3]
//[3,-2, 5, -3, 2]
//[5]

package myPkg;

public class SumEqualsTrg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,-2,5,-3,2};
		int target=5;
		int sum, select;
		boolean flag=true;
		for(int i=0;i<arr.length;i++){
		    if(flag==true){
		        select=arr[i];
		        sum = 0;
		        for(int j=i;j<arr.length;j++){
		            sum+=arr[j];
		            if(sum==target){
		                for(int k=i;k<=j;k++){
		                    System.out.print(arr[k]+", ");
		                }
		            }
		            System.out.println();
		        }
		    }
		    else{
		      flag=false;
		  }
		}
	}
}