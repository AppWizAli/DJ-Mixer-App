package com.funchal.djmashup.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.AdMobNative;
import com.funchal.djmashup.R;

import com.funchal.djmashup.databinding.ActivityMyCreationBinding;
import com.funchal.djmashup.Utils.HelperResizer;


public class MY_Creation extends AppCompatActivity {
    ActivityMyCreationBinding binding;
    private long mLastClickTime = 0;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityMyCreationBinding inflate = ActivityMyCreationBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());


        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);
        adAdmob.FullscreenAd(this);


        //Small Native Ads
        FrameLayout admob_small_native = (FrameLayout) findViewById(R.id.Admob_Small_Native);
        AdMobNative.getInstance().showNativeSmallFirst(this, admob_small_native);


        resize();
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - MY_Creation.this.mLastClickTime >= 2000) {
                    MY_Creation.this.mLastClickTime = SystemClock.elapsedRealtime();
                    MY_Creation.this.onBackPressed();
                }
            }
        });
        this.binding.drumPad.setOnClickListener(new AnonymousClass2());
        this.binding.djMixer.setOnClickListener(new AnonymousClass3());
        this.binding.ringtone.setOnClickListener(new AnonymousClass4());
        this.binding.myMusic.setOnClickListener(new AnonymousClass5());
    }

    
    
    
    public class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MY_Creation.this.mLastClickTime >= 2000) {
                MY_Creation.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MY_Creation.this, Creation_List.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("key", "drum");
                    MY_Creation.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass3 implements View.OnClickListener {
        AnonymousClass3() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MY_Creation.this.mLastClickTime >= 2000) {
                MY_Creation.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MY_Creation.this, Creation_List.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("key", "djMixer");
                    MY_Creation.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass4 implements View.OnClickListener {
        AnonymousClass4() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MY_Creation.this.mLastClickTime >= 2000) {
                MY_Creation.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MY_Creation.this, Creation_List.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("key", "ringtone");
                    MY_Creation.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass5 implements View.OnClickListener {
        AnonymousClass5() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MY_Creation.this.mLastClickTime >= 2000) {
                MY_Creation.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MY_Creation.this, Creation_List.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("key", "myMusic");
                    MY_Creation.this.startActivity(intent2);

            }
        }
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.djMixer, 437, 260, true);
        HelperResizer.setSize(this.binding.myMusic, 437, 260, true);
        HelperResizer.setSize(this.binding.drumPad, 437, 260, true);
        HelperResizer.setSize(this.binding.ringtone, 437, 260, true);
    }

    @Override 
    public void onBackPressed() {
            finish();

    }


}
