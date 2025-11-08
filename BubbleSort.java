import java.util.Scanner;
public class BubbleSort{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=5;
        int arr[]=new int[n];
		int swap=0;
		
		System.out.println("Before Sorting");

		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		} 

		for(int i=0;i<arr.length-1;i++){
			for(int j=0;j<arr.length-i-1;j++){
				if(arr[j]>arr[j+1]){
					swap=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=swap;
				}
			}
		}
		
		//Another way of Bubble sort

		/*for(int i=0;i<arr.length-1;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]>arr[j]){
					swap=arr[i];
					arr[i]=arr[j];
					arr[j]=swap;
				}
			}
		}*/
		
		System.out.print("After Soting ");
		for(int k=0;k<n;k++){
			System.out.print(arr[k]+" ");
		}
	}
}