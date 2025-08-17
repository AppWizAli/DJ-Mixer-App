package com.funchal.djmashup.Activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

import com.bumptech.glide.Glide;
import com.funchal.djmashup.R;

import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.databinding.ActivitySplashScreenBinding;


public class Splash_Screen extends AppCompatActivity {
    public static String ads_loading_flg = "1";
    public static String ads_loading_flg_activity = "0";
    public static String appopen = "11";
    public static String banner_creationList = "11";
    public static String banner_cutterList = "11";
    public static String banner_selectMusic = "11";
    public static String banner_singleCat = "11";
    public static String fullscreen_albums = "11";
    public static String fullscreen_beatMusic = "11";
    public static String fullscreen_creation = "11";
    public static String fullscreen_creationList = "11";
    public static String fullscreen_cutterList = "11";
    public static String fullscreen_djMixer = "11";
    public static String fullscreen_drumPad = "11";
    public static String fullscreen_exit = "11";
    public static String fullscreen_main = "11";
    public static String fullscreen_musiCutter = "11";
    public static String fullscreen_preload = "11";
    public static String fullscreen_ringtone = "11";
    public static String fullscreen_ringtune = "11";
    public static String fullscreen_selectMusic = "11";
    public static String fullscreen_singleCat = "11";
    public static String fullscreen_splash = "11";
    public static String fullscreen_start = "11";
    public static String isShowInterestialSplash = "0";
    public static String nativeid_main = "11";
    public static String nativeid_myCreation = "11";
    public static String nativeid_ringtone = "11";
    public static String nativeid_start = "11";
    public static String pubid = "11";
    ActivitySplashScreenBinding binding;
    SharedPreferences.Editor myEdit;
    private long secondsRemaining;
    SharedPreferences sharedPreferences;

    
    @Override
    
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivitySplashScreenBinding inflate = ActivitySplashScreenBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());
        getOnlineIds();
        resize();
        Glide.with((FragmentActivity) this).load(Integer.valueOf((int) R.drawable.splash_gif)).into(this.binding.splashGif);
    }

    
    public void navigateToStart() {
        startActivity(new Intent(this, Start_Screen.class));
        finish();
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.FS2(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.splashLogo, 608, 608, true);
        HelperResizer.setSize(this.binding.splashText, 724, 133, true);
        HelperResizer.setSize(this.binding.splashGif, 150, 150, true);
    }

    private void getOnlineIds() {
        SharedPreferences sharedPreferences = getSharedPreferences("bdcPref", 0);
        this.sharedPreferences = sharedPreferences;
        this.myEdit = sharedPreferences.edit();
        ads_loading_flg = this.sharedPreferences.getString("ads_loading_flg", "11");
        ads_loading_flg_activity = this.sharedPreferences.getString("ads_loading_flg_activity", "11");
        isShowInterestialSplash = this.sharedPreferences.getString("isShowInterestialSplash", "11");
        banner_selectMusic = this.sharedPreferences.getString("banner_selectMusic", "11");
        banner_cutterList = this.sharedPreferences.getString("banner_cutterList", "11");
        banner_creationList = this.sharedPreferences.getString("banner_creationList", "11");
        banner_singleCat = this.sharedPreferences.getString("banner_singleCat", "11");
        fullscreen_preload = this.sharedPreferences.getString("fullscreen_preload", "11");
        fullscreen_exit = this.sharedPreferences.getString("fullscreen_exit", "11");
        fullscreen_selectMusic = this.sharedPreferences.getString("fullscreen_selectMusic", "11");
        fullscreen_splash = this.sharedPreferences.getString("fullscreen_splash", "11");
        fullscreen_main = this.sharedPreferences.getString("fullscreen_main", "11");
        fullscreen_albums = this.sharedPreferences.getString("fullscreen_albums", "11");
        fullscreen_creationList = this.sharedPreferences.getString("fullscreen_creationList", "11");
        fullscreen_musiCutter = this.sharedPreferences.getString("fullscreen_musiCutter", "11");
        fullscreen_start = this.sharedPreferences.getString("fullscreen_start", "11");
        fullscreen_drumPad = this.sharedPreferences.getString("fullscreen_drumPad", "11");
        fullscreen_djMixer = this.sharedPreferences.getString("fullscreen_djMixer", "11");
        fullscreen_beatMusic = this.sharedPreferences.getString("fullscreen_beatMusic", "11");
        fullscreen_cutterList = this.sharedPreferences.getString("fullscreen_cutterList", "11");
        fullscreen_ringtune = this.sharedPreferences.getString("fullscreen_ringtune", "11");
        fullscreen_creation = this.sharedPreferences.getString("fullscreen_creation", "11");
        fullscreen_ringtone = this.sharedPreferences.getString("fullscreen_ringtone", "11");
        fullscreen_singleCat = this.sharedPreferences.getString("fullscreen_singleCat", "11");
        nativeid_start = this.sharedPreferences.getString("nativeid_start", "11");
        nativeid_main = this.sharedPreferences.getString("nativeid_main", "11");
        nativeid_ringtone = this.sharedPreferences.getString("nativeid_ringtone", "11");
        nativeid_myCreation = this.sharedPreferences.getString("nativeid_myCreation", "11");
        appopen = this.sharedPreferences.getString("appopen", "11");
        pubid = this.sharedPreferences.getString("pubid", "11");

            next();

    }

    void next() {

        goToMain();

    }

    public void goToMain() {

        navigateToStart();
    }


    
    public boolean isNetworkAvailable() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }




}
