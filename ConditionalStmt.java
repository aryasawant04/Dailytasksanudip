package anudipD2;
//program to accept num from user and chek if p n or ne
//progrm to accept marssk of 5 sub and grade and display
//program to accept age and gender an disp output acc to cond 1age <60 roi 5% IF AGE >60 MALE 9% FE 9.5
import java.util.Scanner;

public class ConditionalStmt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		
	Scanner sc = new Scanner(System.in);
	
	int num = sc.nextInt();
	// 1 st 
		System.out.println("Enter a num ");	
			
	
			if(num % 2==0) {
				System.out.println(num  + " is even and its square is " + (num*num) );
			}
    // 2nd 
			int inp = sc.nextInt();
		
				System.out.println("Enter a num ");	
					
			
					if(inp<0) {
						System.out.println(inp + " is -ve " + inp*inp);
					}
					
					else {
						
						System.out.println(inp + "is +ve" + inp*inp*inp );
					}
					
					
		//3rd 
					int val = sc.nextInt();
					 
						System.out.println("Enter a num ");	
							
					
							if(val <0) {
								System.out.println(val  + " is +ve ");
							}
							else if(val>0){
								System.out.println(val + "is -ve");
								
							}
							else {
								System.out.println(val + " is zero");
							}
		//4th
			int math = sc.nextInt();
			int sci = sc.nextInt();
			int hist= sc.nextInt();
			int it = sc.nextInt();
			int chem= sc.nextInt();

			int tot=math+sci+hist+it+chem;
			int percent =(tot%500)*100 ;
			
			
			switch(percent) {
			
			case 100 :
				System.out.println("S rank");
				break;
			case 80:
				System.out.println("A rank");
				break;
			case 60:
				System.out.println("B rank");
				break;
			case 35:
				System.out.println("C rank");
				break;
			case 0:
				System.out.println("F rank");
				break;
				
			default:
				System.out.println(" invalid data ");
			}
			
			// 5th 
			
			int age= sc.nextInt();
			String gender = sc.nextLine();
			
			if (age>60) {
				if (gender=="M") {
					System.out.println("rate of interst will be 9 %");
				}
				else {
					System.out.println("rate of interst will be 9.5 %");
				}
				
				
				System.out.println("rate of intrest will be 5%");
			}
			
							
 
					
     	sc.close();
	}

}
