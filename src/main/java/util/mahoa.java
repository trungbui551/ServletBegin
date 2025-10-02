package util;

import java.security.MessageDigest;

import org.apache.tomcat.util.codec.binary.Base64;

public class mahoa {

	public static String toSHAI(String str) {
		String salt = "jfojsdjfljawkle";
		String result = null;
		str = str + salt;
		try {
			byte[] dataBytes = str.getBytes("UTF-8");
			MessageDigest md = MessageDigest.getInstance("SHA-1");
			result = Base64.encodeBase64String(md.digest(dataBytes));

		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return result;
	}
}
