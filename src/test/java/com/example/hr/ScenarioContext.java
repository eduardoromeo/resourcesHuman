package com.example.hr;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {
    private static Map<String,Object> ctx = new HashMap<>();

    public static void set(String key, Object value) { ctx.put(key, value); }
    public static Object get(String key) { return ctx.get(key); }
    public static void clear() { ctx.clear(); }
}