package com.cn.lnrcc.utils.json;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

public class JsonUtil {
	static Gson gson = new Gson();
	public static String lstMapToJson(List<Map<String, Object>> obj) {
		return objectToJson(obj);
	}
	public static String mapToJson(Map<String, Object> obj) {
		return objectToJson(obj);
	}
	public static String objectToJson(Object obj) {
		return gson.toJson(obj);
	}
	public static Object jsonToObject(String json, Class<?> clazz) {
		return gson.fromJson(json, clazz);
	}
	public static Object mapToObject(Map<String, Object> obj, Class<?> clazz) {
		return jsonToObject(mapToJson(obj), clazz);
	}
    public static Map<String, Object> jsonToMap(String json) {
        return (Map<String, Object>) jsonToObject(json, HashMap.class);
    }
}
