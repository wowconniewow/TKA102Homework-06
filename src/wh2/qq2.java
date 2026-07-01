package wh2;

public class qq2 {

	//1.計算1~1000的偶數和
	public static void main(String[] args) {
		int sum1 = 0;
		for (int i = 2; i <= 1000; i += 2) {
			sum1 += i;//sun= sun+i
		}
	
		System.out.println(sum1);
		
	//2.計算1~10的聯乘績(用for)
		int product1 = 1;
		for (int a = 1; a<=10; a++) {
			product1 *= a;//product=product*a
		}
		System.out.println(product1);
		
	//3.計算1~10的連乘積(用while)
		int product2 = 1;
		int count = 1;
		while (count <= 10) {
			product2 *= count;
			count++;
		}
		System.out.println(product2);
		
		int product3 = 1;
		int count3 = 1;
			do {
				product3 *= count3;
				count3++;
			}while (count3 <= 10); 
		System.out.println(product3);
		
		int product4 = 1;
		for (int c = 1; c<=10; c++) {
			product4 *= c;
		}
		System.out.println(product4);
	//4.結果為1 4 9 16 25 36 49 64 81 100
//		是1*1.2*2.3*3
		for (int d = 1; d <= 10; d++) {
			System.out.print( d * d + " ");
		}
		System.out.println();
//	 5.
//		if ( f % 10 != 4)
//		if ( f / 10 != 4)
		int f ;
		for (f = 1; f <= 49; f++) {
			if ( f % 10 != 4 && f / 10 !=4) {
			System.out.print( f + " " );
			}
		}
		System.out.println();
//	6.
		int x, y;
		for(y = 10; y >= 1; y--) {
			for(x = 1; x <= y; x++) {
			System.out.print( x + "\t");
			}
		System.out.println();
		}
		
//  7.
		for(;;) {
			for(;;) {
				
			}
		}
			
	}
}