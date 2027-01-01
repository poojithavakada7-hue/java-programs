import java.util.*;
class Diagonal{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter no. of rows and columns size :");
		int n = sc.nextInt();
		System.out.println("enter rows and columns Values :");
		int arr[][] = new int[n][n];
		for(int i=0;i<n;i++){
			for(int j=0;j<n;j++){
				arr[i][j]=sc.nextInt();	
			}
		}
		int pd=0,sd=0;
		for(int i=0;i<n;i++){
			 pd=pd+arr[i][i];
			 sd=sd+arr[i][n-1-i];
		}
	System.out.println("Output is:"+ Math.abs(pd-sd));
	}
}