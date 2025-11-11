package com.javaweb.utils;

import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class MapUtil {
	public <T> T getObject(Map<String,Object> params, String key, Class<T> tClass) {
		Object value = params.getOrDefault(key, null);
		if(value!=null) {
			if(tClass.getTypeName().equals("java.lang.Integer")) {
				value = value!=""?Integer.valueOf(value.toString()):null;
			}
			if(tClass.getTypeName().equals("java.lang.Float")) {
				value = value!=""?Float.valueOf(value.toString()):null;
			}
			if(tClass.getTypeName().equals("java.lang.Double")) {
				value = value!=""?Double.valueOf(value.toString()):null;
			}
			if(tClass.getTypeName().equals("java.lang.String")) {
				value = String.valueOf(value.toString());
			}
		}
		return tClass.cast(value);
	}
}
