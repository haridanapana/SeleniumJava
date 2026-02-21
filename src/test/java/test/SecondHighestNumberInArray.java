package test;

public class SecondHighestNumberInArray {

	public static void main(String[] args) {

		int array[] = { 5, 3, 8, 2, 9 };
		int temp,size=0;
		size=array.length;
		
		for(int i=0;i<size;i++) {
			for(int j=i+1;j<size;j++) {
				if(array[i]>array[j]) {
					temp=array[i];
					array[i]=array[j];
					array[j]=temp;
				}
			}
		}
		
     System.out.println("Second Largets number in an array is "+array[size-2]);
	}

}
