package hw1;

public class qq1 {

	public static void main(String[] args) {
		
		byte a = 12, b = 6;
		
		
		int c = a + b;
		
		int d = a * b;
		System.out.println("第一題");
		System.out.println(c);
		System.out.println(d);
	System.out.println("=================");
	
	    short egg = 200;
	    
	    byte f = 12;
	    
	    int g = egg / f;
	    
	    int h = egg % f;
	    System.out.println("第二題");
	    System.out.println(g+"打又"+h+"顆");
	System.out.println("=================");
	
		int seconds=256559;
		
		int day = seconds / (60*60*24);
		int sec = seconds % (60*60*24);
		
		int hour = sec / (60*60);
		    sec = sec % (60*60);
		    
		int minute = sec / 60;
		    sec = sec % 60;
		    
		int second = sec;    
		
		System.out.println("第三題");
		System.out.println(day+"天"+hour+"時"+minute+"分又"+second+"秒");
	System.out.println("=================");
	
		final double PI = 3.1415, r = 5;
		double area = PI * r * r;
		double longg = PI * r * 2;
		
		System.out.println("第四題");
		System.out.println("圓面積"+area);
		System.out.println("圓周長"+longg);
	System.out.println("=========");
	
	 	//1500000*(1+2%)*10years;
		double money = 1500000;
		       money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
			   money = money * 1.02;
	
	
		System.out.println("第五題");
		System.out.println(money);
	System.out.println("===========");
	
		System.out.println("第六題");
		
		System.out.println(5+5);
		//這裡是兩個數字的直接加法意思;
		System.out.println(5+'5');
		//單引號是字元,是指對應萬國碼,是53,
		//所以是5+53=58;
		System.out.println(5+"5");
		//雙引號是字串,雙引號裡面的會直接顯示出來
	System.out.println("=============");
	
	
	}
	
}
