package com.funchal.djmashup.Activity;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.R;

import com.funchal.djmashup.databinding.ActivityRingtoneBinding;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import com.funchal.djmashup.Utils.SharePrefs;
import es.dmoral.toasty.Toasty;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;


public class Ringtone extends AppCompatActivity {
    ActivityRingtoneBinding binding;
    Context context;
    private FrameLayout flNativeAds;
    MediaPlayer mediaPlayer;
    SharePrefs sharePrefs;
    String TAG = " tag";
    int rate = 0;
    private long mLastClickTime = 0;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRingtoneBinding inflate = ActivityRingtoneBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());




        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.FullscreenAd(this);




        this.context = this;
        this.sharePrefs = new SharePrefs(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.flNativeAds);
        this.flNativeAds = frameLayout;
        frameLayout.setVisibility(View.GONE);
        resize();
        final String stringExtra = getIntent().getStringExtra("path");
        String name = new File(stringExtra).getName();
        if (name.indexOf(".") > 0) {
            name = name.substring(0, name.lastIndexOf("."));
        }
        this.binding.name.setText(name);
        this.mediaPlayer = new MediaPlayer();
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                Ringtone.this.onBackPressed();
            }
        });
        this.binding.set.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - Ringtone.this.mLastClickTime >= 2000) {
                    Ringtone.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Ringtone.this.SetAsRingtoneAndroid(new File(stringExtra));
                }
            }
        });
        this.binding.share.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - Ringtone.this.mLastClickTime >= 2000) {
                    Ringtone.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent = new Intent("android.intent.action.SEND");
                    Ringtone gRWINFT_Ringtone = Ringtone.this;
                    Uri uriForFile = FileProvider.getUriForFile(gRWINFT_Ringtone, gRWINFT_Ringtone.getPackageName(), new File(stringExtra));
                    intent.setType("*/*");
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("android.intent.extra.STREAM", uriForFile);
                    Ringtone.this.startActivity(Intent.createChooser(intent, "Share using"));
                }
            }
        });
        try {
            this.mediaPlayer.setDataSource(stringExtra);
            this.mediaPlayer.prepare();
        } catch (IOException e) {
            e.printStackTrace();
            String str = this.TAG;
            Log.d(str, "onCreate: ckk " + e.getMessage());
        }
        this.binding.play.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Ringtone.this.mediaPlayer.isPlaying()) {
                    Ringtone.this.mediaPlayer.pause();
                } else {
                    Ringtone.this.mediaPlayer.start();
                }
            }
        });
        final Handler handler = new Handler();
        handler.post(new Runnable() { 
            @Override 
            public void run() {
                if (Ringtone.this.mediaPlayer != null) {
                    Ringtone.this.binding.playSeekbar.setProgress(Ringtone.this.mediaPlayer.getCurrentPosition());
                }
                if (Ringtone.this.mediaPlayer.isPlaying()) {
                    Ringtone.this.binding.play.setImageResource(R.drawable.ringtone_pause);
                } else {
                    Ringtone.this.binding.play.setImageResource(R.drawable.ringtone_play);
                }
                handler.postDelayed(this, 500L);
            }
        });
        this.binding.playSeekbar.setMax(this.mediaPlayer.getDuration());
        this.binding.playSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    Ringtone.this.mediaPlayer.seekTo(i);
                }
            }
        });
    }

    
    public void SetAsRingtoneAndroid(File file) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", file.getName());
        contentValues.put("mime_type", MyUtils.AUDIO_MIME_TYPE_MP3);
        contentValues.put("_size", Long.valueOf(file.length()));
        contentValues.put("artist", Integer.valueOf((int) R.string.app_name));
        contentValues.put("is_ringtone", (Boolean) true);
        if (Build.VERSION.SDK_INT >= 29) {
            Uri insert = getContentResolver().insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
            try {
                OutputStream openOutputStream = getContentResolver().openOutputStream(insert);
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    bufferedInputStream.read(bArr, 0, length);
                    bufferedInputStream.close();
                    openOutputStream.write(bArr);
                    openOutputStream.close();
                    openOutputStream.flush();
                } catch (IOException unused) {
                }
                if (openOutputStream != null) {
                    openOutputStream.close();
                }
            } catch (Exception unused2) {
            }
            RingtoneManager.setActualDefaultRingtoneUri(getApplicationContext(), 1, insert);
            Toasty.success(this, "Ringtone Set Successfully", 0).show();
            return;
        }
        contentValues.put("_data", file.getAbsolutePath());
        Uri contentUriForPath = MediaStore.Audio.Media.getContentUriForPath(file.getAbsolutePath());
        ContentResolver contentResolver = getContentResolver();
        contentResolver.delete(contentUriForPath, "_data=\"" + file.getAbsolutePath() + "\"", null);
        RingtoneManager.setActualDefaultRingtoneUri(getApplicationContext(), 1, getContentResolver().insert(contentUriForPath, contentValues));
        getContentResolver().insert(MediaStore.Audio.Media.getContentUriForPath(file.getAbsolutePath()), contentValues);
        Toasty.success(this, "Ringtone Set Successfully", 0).show();
    }

    @Override 
    public void onBackPressed() {
        finish();
    }



    
    @Override 
    public void onDestroy() {
        super.onDestroy();
        if (this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.stop();
        }
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.img, 649, 649, true);
        HelperResizer.setSize(this.binding.play, 358, 116, true);
        HelperResizer.setSize(this.binding.share, 282, 116, true);
        HelperResizer.setSize(this.binding.set, 412, 116, true);
    }


}
