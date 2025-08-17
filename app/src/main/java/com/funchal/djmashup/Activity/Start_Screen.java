package com.funchal.djmashup.Activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.R;

import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import com.funchal.djmashup.databinding.ActivityStartScreenBinding;


public class Start_Screen extends AppCompatActivity {
    ActivityStartScreenBinding binding;
    private long mLastClickTime = 0;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityStartScreenBinding inflate = ActivityStartScreenBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());



        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);

            this.binding.startLogo.setVisibility(View.VISIBLE);
        resize();



        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            if (!hasPermissions(this,  "android.permission.RECORD_AUDIO","android.permission.READ_MEDIA_AUDIO")) {
                requestPermission();
            }

        }else{
            if (!hasPermissions(this, "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO")) {
                requestPermission();
            }

        }




        this.binding.start.setOnClickListener(new AnonymousClass1());
        this.binding.privacy.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                Intent intent = new Intent(Start_Screen.this, PrivacyPolicyActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                Start_Screen.this.startActivity(intent);
            }
        });
        this.binding.share.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                MyUtils.share_app(Start_Screen.this);
            }
        });
        this.binding.rate.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {

                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setData(Uri.parse("market://details?id=" + getPackageName()));
                startActivity(i);


            }
        });



        if (!checkSystemWritePermission()) {

            AlertDialog.Builder dialog = new AlertDialog.Builder(Start_Screen.this);
            dialog.setCancelable(true);
            dialog.setMessage("Allow modifying system settings");
            dialog.setTitle("Please Enable Setting" );
            dialog.setCancelable(false);
            dialog.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    openAndroidPermissionsMenu();
                }
            });
            dialog.create();
            dialog.show();

        }

    }
    
    
    
    public class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - Start_Screen.this.mLastClickTime >= 2000) {
                Start_Screen.this.mLastClickTime = SystemClock.elapsedRealtime();

                    Intent intent2 = new Intent(Start_Screen.this, MainActivity.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    Start_Screen.this.startActivity(intent2);

            }
        }
    }

    private void requestPermission() {


        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            if (Build.VERSION.SDK_INT >= 23) {
                requestPermissions(new String[]{"android.permission.RECORD_AUDIO","android.permission.READ_MEDIA_AUDIO"}, 101);
            }
        }else{
            if (Build.VERSION.SDK_INT >= 23) {
                requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO"}, 101);
            }
        }
    }

    public static boolean hasPermissions(Context context, String... strArr) {
        boolean z = true;
        for (String str : strArr) {
            if (!hasPermission(context, str)) {
                z = false;
            }
        }
        return z;
    }

    public static boolean hasPermission(Context context, String str) {
        int checkCallingOrSelfPermission = context.checkCallingOrSelfPermission(str);
        StringBuilder sb = new StringBuilder();
        sb.append("permission: ");
        sb.append(str);
        sb.append(" = \t\t");
        sb.append(checkCallingOrSelfPermission == 0 ? "GRANTED" : "DENIED");
        Log.v("TAG", sb.toString());
        return checkCallingOrSelfPermission == 0;
    }

    private boolean checkSystemWritePermission() {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        boolean canWrite = Settings.System.canWrite(this);
        Log.d("TAG", "Can Write Settings: " + canWrite);
        return canWrite;
    }

    private void openAndroidPermissionsMenu() {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + getPackageName()));
        startActivity(intent);
    }

    
    @Override 
    public void onResume() {
        super.onResume();
        HelperResizer.FS(this);
        HelperResizer.FS2(this);





    }

    @Override 
    public void onBackPressed() {
        if (SystemClock.elapsedRealtime() - this.mLastClickTime >= 2000) {
            this.mLastClickTime = SystemClock.elapsedRealtime();
                startActivity(new Intent(this, ExitScreen.class));

        }
    }

    public void resize() {
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.startLogo, 1080, 837, true);
        HelperResizer.setSize(this.binding.start, 786, 346, true);
        HelperResizer.setSize(this.binding.share, 100, 100, true);
        HelperResizer.setSize(this.binding.rate, 100, 100, true);
        HelperResizer.setSize(this.binding.privacy, 100, 100, true);
    }


}
