public class Binary{
	public static void main(String [] args){
		int n=10;
		int count=1;
		while(n>1){
			count++;
			n=n/2;
		}
		System.out.print(count);
	} 
}