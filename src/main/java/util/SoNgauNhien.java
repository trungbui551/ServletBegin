package util;

import java.util.Random;

public class SoNgauNhien {
	public static int getSoNgauNhien() {
		Random rd = new Random();
		int s1 = rd.nextInt(10) ;
		int s2 = rd.nextInt(10);
		int s3 = rd.nextInt(10) ;
		int s4 = rd.nextInt(10) ;
		int s5 = rd.nextInt(10) ;
		int s6 = rd.nextInt(10) ;
		
		int s =  s1*100000+s2*10000+s3*1000+s4*100+s5*10+s6;
		return s;
	}
}
