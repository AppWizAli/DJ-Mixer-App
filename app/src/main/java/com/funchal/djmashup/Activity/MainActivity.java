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

import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.databinding.ActivityMainBinding;


public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    private long mLastClickTime = 0;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityMainBinding inflate = ActivityMainBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());


        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);
        adAdmob.FullscreenAd(this);


        //Reguler Native Ads
        //FrameLayout admob_native_frame = (FrameLayout) findViewById(R.id.Admob_Native_Frame);
        //AdMobNative.getInstance().showNativeBigFirst(this, admob_native_frame);

        //Small Native Ads
        FrameLayout admob_small_native = (FrameLayout) findViewById(R.id.Admob_Small_Native);
        AdMobNative.getInstance().showNativeSmallFirst(this, admob_small_native);

        resize();
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - MainActivity.this.mLastClickTime >= 2000) {
                    MainActivity.this.mLastClickTime = SystemClock.elapsedRealtime();
                    MainActivity.this.onBackPressed();
                }
            }
        });
        this.binding.drum.setOnClickListener(new AnonymousClass2());
        this.binding.ringtone.setOnClickListener(new AnonymousClass3());
        this.binding.creation.setOnClickListener(new AnonymousClass4());
        this.binding.cutter.setOnClickListener(new AnonymousClass5());
        this.binding.beatMusic.setOnClickListener(new AnonymousClass6());
        this.binding.djmixer.setOnClickListener(new AnonymousClass7());
    }

    
    
    
    public class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MainActivity.this.mLastClickTime >= 2000) {
                MainActivity.this.mLastClickTime = SystemClock.elapsedRealtime();
                               Intent intent2 = new Intent(MainActivity.this, Drum_Pad.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    MainActivity.this.startActivity(intent2);
            }
        }
    }

    
    
    
    public class AnonymousClass3 implements View.OnClickListener {
        AnonymousClass3() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MainActivity.this.mLastClickTime >= 2000) {
                MainActivity.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MainActivity.this, RingtoneTune.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    MainActivity.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass4 implements View.OnClickListener {
        AnonymousClass4() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MainActivity.this.mLastClickTime >= 2000) {
                MainActivity.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MainActivity.this, MY_Creation.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    MainActivity.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass5 implements View.OnClickListener {
        AnonymousClass5() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MainActivity.this.mLastClickTime >= 2000) {
                MainActivity.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MainActivity.this, MusicCutter_List.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    MainActivity.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass6 implements View.OnClickListener {
        AnonymousClass6() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MainActivity.this.mLastClickTime >= 2000) {
                MainActivity.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MainActivity.this, Beat_Music.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    MainActivity.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass7 implements View.OnClickListener {
        AnonymousClass7() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MainActivity.this.mLastClickTime >= 2000) {
                MainActivity.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(MainActivity.this, DJ_Mixer.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    MainActivity.this.startActivity(intent2);
            }
        }
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.djmixer, 437, 260, true);
        HelperResizer.setSize(this.binding.beatMusic, 437, 260, true);
        HelperResizer.setSize(this.binding.cutter, 437, 260, true);
        HelperResizer.setSize(this.binding.ringtone, 437, 260, true);
        HelperResizer.setSize(this.binding.drum, 437, 260, true);
        HelperResizer.setSize(this.binding.creation, 437, 260, true);
    }


}
