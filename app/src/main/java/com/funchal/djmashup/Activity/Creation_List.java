package com.funchal.djmashup.Activity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.databinding.ActivityCreationListBinding;
import com.funchal.djmashup.Adapter.CreationAdapter;
import com.funchal.djmashup.Interface.CreationClick;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;


public class Creation_List extends AppCompatActivity implements CreationClick {
    private FrameLayout adContainerView;
    ActivityCreationListBinding binding;
    ArrayList<File> creationList = new ArrayList<>();
    private long mLastClickTime = 0;
    MediaPlayer mPlayer;

    @Override 
    public void OnClick(String str, boolean z) {
    }

    
    @Override
    
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityCreationListBinding inflate = ActivityCreationListBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());


        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);
        adAdmob.FullscreenAd(this);


        resize();
        String stringExtra = getIntent().getStringExtra("key");
        if (stringExtra.equals("drum")) {
            this.binding.creationText.setText("Drumpad Creation");
            this.creationList = MyUtils.getfolderdata(MyUtils.create_folder("Drum_Pad"));
        } else if (stringExtra.equals("djMixer")) {
            this.creationList = MyUtils.getfolderdata(MyUtils.create_folder("DJ_Mixer"));
            this.binding.creationText.setText("DJ Mixer Creation");
        } else if (stringExtra.equals("ringtone")) {
            this.binding.creationText.setText("Ringtone Creation");
            this.creationList = MyUtils.getfolderdata(MyUtils.create_folder("Name Ringtone"));
        } else if (stringExtra.equals("myMusic")) {
            this.binding.creationText.setText("My music Creation");
            this.creationList = MyUtils.getfolderdata(MyUtils.create_folder("Music_Cutter"));
        } else if (stringExtra.equals("beat")) {
            this.binding.creationText.setText("Beat music Creation");
            this.creationList = MyUtils.getfolderdata(MyUtils.create_folder("Beat_Music"));
        }
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - Creation_List.this.mLastClickTime >= 2000) {
                    Creation_List.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Creation_List.this.onBackPressed();
                }
            }
        });
        ArrayList<File> arrayList = this.creationList;
        if (arrayList == null || arrayList.isEmpty()) {
            this.binding.nodata.setVisibility(View.VISIBLE);
            return;
        }
        this.binding.nodata.setVisibility(View.GONE);
        this.binding.creationRclv.setLayoutManager(new LinearLayoutManager(this));
        this.binding.creationRclv.setAdapter(new CreationAdapter(this, this.creationList, new CreationClick() { 
            @Override 
            public final void OnClick(String str, boolean z) {
                Creation_List.this.OnClick(str, z);
            }
        }));
    }

    public void playAudio(String str) {
        try {
            MediaPlayer mediaPlayer = this.mPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.release();
                this.mPlayer = null;
            }
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            this.mPlayer = mediaPlayer2;
            mediaPlayer2.setDataSource(str);
            this.mPlayer.prepare();
            this.mPlayer.setLooping(true);
            this.mPlayer.start();
        } catch (IOException unused) {
            Log.e("TAG", "prepare() failed");
        }
    }

    public void pausePlaying() {
        this.mPlayer.release();
        this.mPlayer = null;
    }

    @Override 
    public void onBackPressed() {

        finish();

        MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.mPlayer = null;
        }
    }

    
    @Override
    
    public void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.mPlayer = null;
        }
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.nodata, 644, 693, true);
    }

}
