public class Digitfind{
     public static void main(String args[]){
	 int num=67453658;
	 int digit=0;
		
		while(num!=0){
			
			num=num/10;
			digit++;
		}
		System.out.println(digit);
	 //============================================================================
	   int max=0;
	   int rem=0;
	   int num1=234498;
	 while(num1!=0){
		
		 rem=num1%10;
		 num1=num1/10;
		
		 if(rem>max){
			 
			 max=rem;
		 }
	 }
	 System.out.println(max);
	 
	//============================================================================ 
	 int min=10;
	   int num2=234498;
	 while(num2!=0){
		
		 rem=num2%10;
		 num2=num2/10;
		
		 if(rem<min){
			 
			 min=rem;
		 }
	 }
	 System.out.println(min);
	 
	//============================        polindrome        =======================================
	int number=1281;
	int reverse=0;
	int backup=number;
	while(number>0){
		
		int rem1=number%10;
		reverse=(reverse*10)+rem1;
		number=number/10;		
	}
		 
	 if(reverse==backup){
		System.out.println("This is a polindrom");
	}
	 else{
		 System.out.println("This is not a polindrom");	
	 }


//==============================================================
       
    

}
}	