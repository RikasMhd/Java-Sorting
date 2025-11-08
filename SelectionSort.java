import java.util.Scanner;
public class SelectionSort{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int arr[]={4,10,3,9,7,5};
		int min;
		int swap=0;
		
		for(int i=0;i<arr.length-1;i++){
			min=i;
			for(int j=i+1;j<arr.length;j++){
				if(arr[j]<arr[min]){
					min=j;
					
				}
			}
			swap=arr[i];
			arr[i]=arr[min];
			arr[min]=swap;	
		}
		
		System.out.println("After Sorting");
		for(int k=0;k<arr.length;k++){
			System.out.println(arr[k]+" ");
		}
		
	}
}