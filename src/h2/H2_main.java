package h2;

public class H2_main {

	public static void main(String[] args) {
		
		int n = 585;
		int digits = 0;
		int [] a= {0,0,0,0,0,0,0,0,0};
		
		
		
		if (n == 0) 
		{
            digits = 1;
		}
		
		for (int i = n; i > 0 ; i = i/10)
		{
			
			digits ++;
			
			
		}
		
		 int index = a.length - 1;  
	        int number = n;
	        
	        while (number > 0) {
	            a[index] = number % 10;  
	            number = number / 10;    
	            index--;                  
	        }
		
		
	}

}
