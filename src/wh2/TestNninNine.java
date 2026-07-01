package wh2;

public class TestNninNine {

	public static void main(String[] args) {
			
//		老師標準答案
		for(int i = 1; i <= 9; i++) { //外層迴圈for開始
			for (int j = 1; j <= 9; j++) {//內層迴圈
				System.out.print( i + "*" + j + "=" + ( i * j) + "\t");
			}
			System.out.println();
		}System.out.println("==========================================");
		//1.使用for迴圈+while迴圈
        for (int k = 1; k <= 9; k++) {
        	int l = 1;
        	while ( l <= 9 ) {
        		System.out.print(k + "*" + l + "=" + ( k * l) + "\t");
        		l++;
        	}
        	System.out.println();	
        }System.out.println("==========================================");
		//2.使用for迴圈+do while迴圈
		for (int m = 1; m <= 9; m++) {
			int n =1;
			do {
				System.out.print( m + "*" + n + "=" + ( m * n )+ "\t");
				n++;
			}
			while ( n <= 9);
		System.out.println();
		}System.out.println("==========================================");
		
		//3.使用while迴圈+do while迴圈	
        int p = 1;
		while ( p <= 9) {
        	int s = 1;
        	do {
        		System.out.print( p + "*" + s + "=" + ( p * s )+ "\t");
        		s++;
        	}
        	while ( s <= 9 );
        		p++;
        System.out.println();	
        }
        	
        
        
		
	}
		
		
		
		
		
		
		
}
	
	
	
	
	

