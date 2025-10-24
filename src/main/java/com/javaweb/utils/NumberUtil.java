package com.javaweb.utils;

public class NumberUtil {
	public static boolean isNumber(String data) {
	    if (data == null || data.trim().isEmpty()) {
	        return false;
	    }
	    try {
	        Integer.parseInt(data.trim());
	        return true;
	    } catch (NumberFormatException ex) {
	        return false;
	    }
	}


}
