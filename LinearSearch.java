public class LinearSearch{
    
		public static int linear(int arr[],int key){
			
			for(int i=0;i<arr.length;i++){
				if(arr[i]==key){
					return i;
				}
			}
			return -1;
		}
		
		public static void main(String [] args){
			System.out.print(linear(new int[]{20,35,40,45,50,51,55,67},37));
		}	
}