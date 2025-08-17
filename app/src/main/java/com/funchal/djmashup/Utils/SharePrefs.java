package com.funchal.djmashup.Utils;

import android.content.Context;
import android.content.SharedPreferences;


public class SharePrefs {
    public static final String COOKIES = "Cookies";
    public static final String CSRF = "csrf";
    public static final String ISINSTALOGIN = "IsInstaLogin";
    public static final String PREFERENCE = "AllInOneDownloader";
    public static final String SESSIONID = "session__id";
    public static final String USERID = "user__id";
    private static SharePrefs instance;
    private final SharedPreferences sharedPreferences;

    public SharePrefs(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFERENCE, 0);
    }

    public static SharePrefs getInstance(Context context) {
        if (instance == null) {
            instance = new SharePrefs(context);
        }
        return instance;
    }

    public Boolean getBoolean(String str) {
        return Boolean.valueOf(this.sharedPreferences.getBoolean(str, false));
    }

    public String getString(String str) {
        return this.sharedPreferences.getString(str, "");
    }

    public void putBoolean(String str, Boolean bool) {
        this.sharedPreferences.edit().putBoolean(str, bool.booleanValue()).apply();
    }

    public void putInt(String str, Integer num) {
        this.sharedPreferences.edit().putInt(str, num.intValue()).apply();
    }

    public int getInt(String str) {
        return this.sharedPreferences.getInt(str, 0);
    }

    public void putString(String str, String str2) {
        this.sharedPreferences.edit().putString(str, str2).apply();
    }
}
