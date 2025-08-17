package com.funchal.djmashup.Activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.media.MediaScannerConnection;
import android.media.PlaybackParams;
import android.media.audiofx.Equalizer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.R;

import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.Service.VolumeBoosterService;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.HelperResizer1;
import com.funchal.djmashup.Utils.MyUtils;
import com.funchal.djmashup.Utils.SharePrefs;
import com.funchal.djmashup.databinding.ActivityDjMixerBinding;


import es.dmoral.toasty.Toasty;

import java.io.File;
import java.io.IOException;


public class DJ_Mixer extends AppCompatActivity implements SeekBar.OnSeekBarChangeListener {
    public static AudioModel audioModelA = null;
    public static AudioModel audioModelB = null;
    public static boolean isChangeA = false;
    public static boolean isChangeB = false;
    int A1;
    int A2;
    int A3;
    int A4;
    int A5;
    int A6;
    int A7;
    int A8;
    int B1;
    int B2;
    int B3;
    int B4;
    int B5;
    int B6;
    int B7;
    int B8;
    public MediaPlayer ahyeah;
    AudioManager audioManager;
    ActivityDjMixerBinding binding;
    boolean clearA;
    boolean clearB;
    public MediaPlayer crowd;
    public MediaPlayer dirtyWub;
    public MediaPlayer drop;
    public MediaPlayer dubSiren;
    public Equalizer equalizerA;
    public Equalizer equalizerB;
    public MediaPlayer filthWobble;
    public MediaPlayer groov;
    Handler handlerA;
    Handler handlerB;
    Handler handlerLoopA;
    Handler handlerLoopB;
    public MediaPlayer letGo;
    private MediaRecorder mRecorder;
    MediaPlayer mediaPlayerA;
    MediaPlayer mediaPlayerB;
    public MediaPlayer ohYeah;
    SharePrefs sharePrefs;
    public MediaPlayer vocalWub;
    public MediaPlayer whassup;
    public MediaPlayer wobble;
    String TAG = "RAJ";
    float volumeA = 0.5f;
    float volumeB = 0.5f;
    float tempoA = 1.0f;
    float tempoB = 1.0f;
    public double RotationA = Math.cos(Math.toRadians(45.0d));
    public double RotationA1 = Math.cos(Math.toRadians(45.0d));
    public double RotationB = Math.cos(Math.toRadians(45.0d));
    public double RotationB1 = Math.cos(Math.toRadians(45.0d));
    Animation diskAnimation = null;
    private int temp = 0;
    SeekBar[] slidersA = new SeekBar[5];
    SeekBar[] slidersB = new SeekBar[5];
    int min_level = 0;
    int max_level = 100;
    int num_sliders = 0;
    private String[] loopArray = {"1/64", "1/32", "1/16", "1/8", "1/4", "1/2", "1", "2", "4", "8", "16", "32", "64", "128"};
    private int[] loopTimeArray = {60, 120, 215, 300, 450, 600, 1000, HelperResizer.NEXT_CLICK_TIME, 4000, 8000, 16000, 32000, 64000, 128000};
    int loopPositionA = 9;
    int loopPositionB = 9;
    int loopStartTimeA = 0;
    int loopStartTimeB = 0;
    boolean isRecording = false;
    int rate = 0;
    private long mLastClickTime = 0;

    @Override 
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override 
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    
    @Override
    
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityDjMixerBinding inflate = ActivityDjMixerBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());


        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.FullscreenAd(this);


        HelperResizer.FS(this);
        resize();
        this.sharePrefs = new SharePrefs(this);
        this.mediaPlayerA = new MediaPlayer();
        this.mediaPlayerB = new MediaPlayer();
        this.audioManager = (AudioManager) getApplicationContext().getSystemService(Context.AUDIO_SERVICE);
        this.diskAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate_disk_anim);
        this.equalizerA = setEqualizer(this.equalizerA, this.mediaPlayerA);
        this.equalizerB = setEqualizer(this.equalizerB, this.mediaPlayerB);
        this.equalizerA.setEnabled(true);
        this.equalizerB.setEnabled(true);
        this.slidersA[0] = this.binding.SeekbarEqA1;
        this.slidersA[1] = this.binding.SeekbarEqA2;
        this.slidersA[2] = this.binding.SeekbarEqA3;
        this.slidersA[3] = this.binding.SeekbarEqA4;
        this.slidersA[4] = this.binding.SeekbarEqA5;
        this.slidersB[0] = this.binding.SeekbarEqB1;
        this.slidersB[1] = this.binding.SeekbarEqB2;
        this.slidersB[2] = this.binding.SeekbarEqB3;
        this.slidersB[3] = this.binding.SeekbarEqB4;
        this.slidersB[4] = this.binding.SeekbarEqB5;
        Equalizer equalizer = this.equalizerA;
        if (equalizer != null) {
            this.num_sliders = equalizer.getNumberOfBands();
            short[] bandLevelRange = this.equalizerA.getBandLevelRange();
            this.min_level = bandLevelRange[0];
            this.max_level = bandLevelRange[1];
            for (int i = 0; i < this.num_sliders && i < 5; i++) {
                this.slidersA[i].setOnSeekBarChangeListener(this);
                this.slidersB[i].setOnSeekBarChangeListener(this);
            }
            this.slidersA[0].setProgress(1800);
            this.slidersA[1].setProgress(1500);
            this.slidersA[2].setProgress(1500);
            this.slidersA[3].setProgress(1500);
            this.slidersA[4].setProgress(1800);
            this.slidersB[0].setProgress(1800);
            this.slidersB[1].setProgress(1500);
            this.slidersB[2].setProgress(1500);
            this.slidersB[3].setProgress(1500);
            this.slidersB[4].setProgress(1800);
        }
        this.handlerA = new Handler();
        this.handlerB = new Handler();
        this.handlerLoopA = new Handler();
        this.handlerLoopB = new Handler();
        setSelectedName();
        setOtherSounds();
        setCUESbuttens();
        setloopBtns();
        this.binding.vumeterA.setColor(getResources().getColor(R.color.colorA));
        this.binding.vumeterB.setColor(getResources().getColor(R.color.colorB));
        this.binding.vumeterB.setScrollBarSize(12);
        this.binding.vumeterA.pause();
        this.binding.vumeterB.pause();
        this.binding.playA.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    DJ_Mixer.this.mediaPlayerA.pause();
                    DJ_Mixer.this.binding.playA.setImageResource(R.drawable.play);
                    DJ_Mixer.this.binding.disk1.clearAnimation();
                    DJ_Mixer.this.binding.vumeterA.pause();
                    return;
                }
                DJ_Mixer.this.setResourcetoA();
                DJ_Mixer.this.mediaPlayerA.setLooping(true);
                DJ_Mixer.this.binding.playA.setImageResource(R.drawable.pause);
                DJ_Mixer.this.mediaPlayerA.start();
                DJ_Mixer.this.updateASeekbar();
                DJ_Mixer.this.binding.vumeterA.resume(true);
                DJ_Mixer.this.binding.disk1.startAnimation(DJ_Mixer.this.diskAnimation);
            }
        });
        this.binding.playB.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    DJ_Mixer.this.mediaPlayerB.pause();
                    DJ_Mixer.this.binding.playB.setImageResource(R.drawable.play1);
                    DJ_Mixer.this.binding.disk2.clearAnimation();
                    DJ_Mixer.this.binding.vumeterB.pause();
                    return;
                }
                DJ_Mixer.this.setResourcetoB();
                DJ_Mixer.this.mediaPlayerB.setLooping(true);
                DJ_Mixer.this.binding.playB.setImageResource(R.drawable.pause1);
                DJ_Mixer.this.mediaPlayerB.start();
                DJ_Mixer.this.updateBSeekbar();
                DJ_Mixer.this.binding.vumeterB.resume(true);
                DJ_Mixer.this.binding.disk2.startAnimation(DJ_Mixer.this.diskAnimation);
            }
        });
        this.binding.back.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.onBackPressed();
            }
        });
        this.binding.equlizerBtn.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.binding.eqlizerLay.getVisibility() == View.VISIBLE) {
                    DJ_Mixer.this.goneAllLayout();
                    DJ_Mixer.this.binding.equlizerBtn.setImageResource(R.drawable.ic_equilizer);
                } else {
                    DJ_Mixer.this.binding.eqlizerLay.setVisibility(View.VISIBLE);
                    DJ_Mixer.this.binding.otherSoundLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.defaultLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.loopLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.cuseLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.equlizerBtn.setImageResource(R.drawable.ic_equilizer_selected);
                }
                DJ_Mixer.this.binding.otherBtn.setImageResource(R.drawable.ic_other_sound);
                DJ_Mixer.this.binding.cuseBtn.setImageResource(R.drawable.ic_cues);
                DJ_Mixer.this.binding.repeatBtn.setImageResource(R.drawable.ic_loop);
            }
        });
        this.binding.otherBtn.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.binding.otherSoundLay.getVisibility() == View.VISIBLE) {
                    DJ_Mixer.this.goneAllLayout();
                    DJ_Mixer.this.binding.otherBtn.setImageResource(R.drawable.ic_other_sound);
                } else {
                    DJ_Mixer.this.binding.otherSoundLay.setVisibility(View.VISIBLE);
                    DJ_Mixer.this.binding.defaultLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.eqlizerLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.cuseLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.loopLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.otherBtn.setImageResource(R.drawable.ic_other_sound_select);
                }
                DJ_Mixer.this.binding.equlizerBtn.setImageResource(R.drawable.ic_equilizer);
                DJ_Mixer.this.binding.cuseBtn.setImageResource(R.drawable.ic_cues);
                DJ_Mixer.this.binding.repeatBtn.setImageResource(R.drawable.ic_loop);
            }
        });
        this.binding.cuseBtn.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.binding.cuseLay.getVisibility() == View.VISIBLE) {
                    DJ_Mixer.this.goneAllLayout();
                    DJ_Mixer.this.binding.cuseBtn.setImageResource(R.drawable.ic_cues);
                } else {
                    DJ_Mixer.this.binding.cuseLay.setVisibility(View.VISIBLE);
                    DJ_Mixer.this.binding.eqlizerLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.defaultLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.otherSoundLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.loopLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.cuseBtn.setImageResource(R.drawable.ic_cues_selected);
                }
                DJ_Mixer.this.binding.equlizerBtn.setImageResource(R.drawable.ic_equilizer);
                DJ_Mixer.this.binding.otherBtn.setImageResource(R.drawable.ic_other_sound);
                DJ_Mixer.this.binding.repeatBtn.setImageResource(R.drawable.ic_loop);
            }
        });
        this.binding.repeatBtn.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.binding.loopLay.getVisibility() == View.VISIBLE) {
                    DJ_Mixer.this.goneAllLayout();
                    DJ_Mixer.this.binding.repeatBtn.setImageResource(R.drawable.ic_loop);
                } else {
                    DJ_Mixer.this.binding.cuseLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.eqlizerLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.defaultLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.otherSoundLay.setVisibility(View.GONE);
                    DJ_Mixer.this.binding.loopLay.setVisibility(View.VISIBLE);
                    DJ_Mixer.this.binding.repeatBtn.setImageResource(R.drawable.ic_loop_selected);
                }
                DJ_Mixer.this.binding.equlizerBtn.setImageResource(R.drawable.ic_equilizer);
                DJ_Mixer.this.binding.otherBtn.setImageResource(R.drawable.ic_other_sound);
                DJ_Mixer.this.binding.cuseBtn.setImageResource(R.drawable.ic_cues);
            }
        });
        this.binding.musicA.setOnClickListener(new AnonymousClass8());
        this.binding.musicB.setOnClickListener(new AnonymousClass9());
        this.binding.resetA.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.slidersA[0].setProgress(1800);
                DJ_Mixer.this.slidersA[1].setProgress(1500);
                DJ_Mixer.this.slidersA[2].setProgress(1500);
                DJ_Mixer.this.slidersA[3].setProgress(1500);
                DJ_Mixer.this.slidersA[4].setProgress(1800);
            }
        });
        this.binding.resetB.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.slidersB[0].setProgress(1800);
                DJ_Mixer.this.slidersB[1].setProgress(1500);
                DJ_Mixer.this.slidersB[2].setProgress(1500);
                DJ_Mixer.this.slidersB[3].setProgress(1500);
                DJ_Mixer.this.slidersB[4].setProgress(1800);
            }
        });
        this.binding.record.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.isRecording) {
                    DJ_Mixer.this.pauseRecording();
                    DJ_Mixer.this.isRecording = false;
                    DJ_Mixer.this.binding.record.setImageResource(R.drawable.recorder);
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying() || DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    DJ_Mixer.this.startRecording();
                    DJ_Mixer.this.isRecording = true;
                    DJ_Mixer.this.binding.record.setImageResource(R.drawable.record_stop);
                } else {
                    Toasty.info(DJ_Mixer.this, "You play the song first ,after record will start", 0).show();
                }
            }
        });
        initializeSeekbar();
        setDisk();
    }

    
    
    
    public class AnonymousClass8 implements View.OnClickListener {
        AnonymousClass8() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - DJ_Mixer.this.mLastClickTime >= 2000) {
                DJ_Mixer.this.mLastClickTime = SystemClock.elapsedRealtime();
                HelperResizer.show = false;
                    Intent intent2 = new Intent(DJ_Mixer.this, SelectMusic.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("key", "musicA");
                    DJ_Mixer.this.startActivity(intent2);

            }
        }
    }

    
    
    
    public class AnonymousClass9 implements View.OnClickListener {
        AnonymousClass9() {
        }

        @Override 
        public void onClick(View view) {
            HelperResizer.show = false;
            if (SystemClock.elapsedRealtime() - DJ_Mixer.this.mLastClickTime >= 2000) {
                DJ_Mixer.this.mLastClickTime = SystemClock.elapsedRealtime();

                    Intent intent2 = new Intent(DJ_Mixer.this, SelectMusic.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("key", "musicB");
                    DJ_Mixer.this.startActivity(intent2);

            }
        }
    }

    public void goneAllLayout() {
        this.binding.eqlizerLay.setVisibility(View.GONE);
        this.binding.cuseLay.setVisibility(View.GONE);
        this.binding.otherSoundLay.setVisibility(View.GONE);
        this.binding.loopLay.setVisibility(View.GONE);
        this.binding.defaultLay.setVisibility(View.VISIBLE);
    }

    
    @Override 
    public void onResume() {
        super.onResume();
        if (isChangeA) {
            setNameA();
            setSelectedName();
            if (this.mediaPlayerA.isPlaying()) {
                this.mediaPlayerA.stop();
                this.mediaPlayerA.release();
                try {
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    this.mediaPlayerA = mediaPlayer;
                    mediaPlayer.setDataSource(audioModelA.getaPath());
                    this.mediaPlayerA.prepare();
                    this.mediaPlayerA.start();
                    this.mediaPlayerA.setLooping(true);
                    MediaPlayer mediaPlayer2 = this.mediaPlayerA;
                    float f = this.volumeA;
                    mediaPlayer2.setVolume(f, f);
                    MediaPlayer mediaPlayer3 = this.mediaPlayerA;
                    mediaPlayer3.setPlaybackParams(mediaPlayer3.getPlaybackParams().setSpeed(this.tempoA));
                    MediaPlayer mediaPlayer4 = this.mediaPlayerA;
                    mediaPlayer4.setPlaybackParams(mediaPlayer4.getPlaybackParams().setPitch(this.tempoA));
                    updateASeekbar();
                    this.equalizerA = setEqualizer(this.equalizerA, this.mediaPlayerA);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    MediaPlayer mediaPlayer5 = new MediaPlayer();
                    this.mediaPlayerA = mediaPlayer5;
                    mediaPlayer5.setDataSource(audioModelA.getaPath());
                    this.mediaPlayerA.prepare();
                    this.mediaPlayerA.setLooping(true);
                    this.equalizerA = setEqualizer(this.equalizerA, this.mediaPlayerA);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            isChangeA = false;
        }
        if (isChangeB) {
            setNameB();
            setSelectedName();
            if (this.mediaPlayerB.isPlaying()) {
                this.mediaPlayerB.stop();
                this.mediaPlayerB.release();
                try {
                    MediaPlayer mediaPlayer6 = new MediaPlayer();
                    this.mediaPlayerB = mediaPlayer6;
                    mediaPlayer6.setDataSource(audioModelB.getaPath());
                    this.mediaPlayerB.prepare();
                    this.mediaPlayerB.start();
                    this.mediaPlayerB.setLooping(true);
                    MediaPlayer mediaPlayer7 = this.mediaPlayerB;
                    float f2 = this.volumeB;
                    mediaPlayer7.setVolume(f2, f2);
                    MediaPlayer mediaPlayer8 = this.mediaPlayerB;
                    mediaPlayer8.setPlaybackParams(mediaPlayer8.getPlaybackParams().setSpeed(this.tempoB));
                    MediaPlayer mediaPlayer9 = this.mediaPlayerB;
                    mediaPlayer9.setPlaybackParams(mediaPlayer9.getPlaybackParams().setPitch(this.tempoB));
                    updateBSeekbar();
                    this.equalizerB = setEqualizer(this.equalizerB, this.mediaPlayerB);
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } else {
                try {
                    MediaPlayer mediaPlayer10 = new MediaPlayer();
                    this.mediaPlayerB = mediaPlayer10;
                    mediaPlayer10.setDataSource(audioModelB.getaPath());
                    this.mediaPlayerB.prepare();
                    this.mediaPlayerB.setLooping(true);
                    this.equalizerB = setEqualizer(this.equalizerB, this.mediaPlayerB);
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            isChangeB = false;
        }
    }

    public void updateBSeekbar() {
        this.binding.seekbarB.setMax(this.mediaPlayerB.getDuration());
        this.binding.seekbarB.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    DJ_Mixer.this.mediaPlayerB.seekTo(i);
                }
            }
        });
        Handler handler = this.handlerB;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.handlerB.post(new Runnable() { 
            @Override 
            public void run() {
                DJ_Mixer.this.binding.seekbarB.setProgress(DJ_Mixer.this.mediaPlayerB.getCurrentPosition());
                DJ_Mixer.this.handlerB.postDelayed(this, 200L);
            }
        });
    }

    public void updateASeekbar() {
        this.binding.seekbarA.setMax(this.mediaPlayerA.getDuration());
        this.binding.seekbarA.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    DJ_Mixer.this.mediaPlayerA.seekTo(i);
                }
            }
        });
        Handler handler = this.handlerA;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.handlerA.post(new Runnable() { 
            @Override 
            public void run() {
                DJ_Mixer.this.binding.seekbarA.setProgress(DJ_Mixer.this.mediaPlayerA.getCurrentPosition());
                DJ_Mixer.this.handlerA.postDelayed(this, 200L);
            }
        });
    }

    
    public void setMPData(double d, double d2, boolean z, boolean z2, MediaPlayer mediaPlayer) {
        RotateAnimation rotateAnimation = new RotateAnimation((float) d, (float) d2, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(0L);
        rotateAnimation.setFillEnabled(true);
        rotateAnimation.setFillAfter(true);
        if (z) {
            this.binding.disk2.startAnimation(rotateAnimation);
        } else {
            this.binding.disk1.startAnimation(rotateAnimation);
        }
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                if (!z2) {
                    int i = this.temp;
                    if (i == 3) {
                        this.temp = 0;
                        mediaPlayer.seekTo(mediaPlayer.getCurrentPosition() - 800);
                        return;
                    }
                    this.temp = i + 1;
                    return;
                }
                int i2 = this.temp;
                if (i2 == 3) {
                    this.temp = 0;
                    mediaPlayer.seekTo(mediaPlayer.getCurrentPosition() + 800);
                    return;
                }
                this.temp = i2 + 1;
            } else if (!z2) {
                int i3 = this.temp;
                if (i3 == 3) {
                    this.temp = 0;
                    mediaPlayer.seekTo(mediaPlayer.getCurrentPosition() - 800);
                    return;
                }
                this.temp = i3 + 1;
            } else {
                int i4 = this.temp;
                if (i4 == 3) {
                    this.temp = 0;
                    mediaPlayer.seekTo(mediaPlayer.getCurrentPosition() + 800);
                    return;
                }
                this.temp = i4 + 1;
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    
    public boolean updatePlayer(float f, MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        PlaybackParams playbackParams = mediaPlayer.getPlaybackParams();
        playbackParams.setSpeed(f);
        playbackParams.setPitch(f);
        mediaPlayer.setPlaybackParams(playbackParams);
        return true;
    }

    public void setResourcetoA() {
        if (audioModelA == null) {
            if (this.mediaPlayerA.isPlaying()) {
                this.mediaPlayerA.stop();
                this.mediaPlayerA.release();
            }
            MediaPlayer create = MediaPlayer.create(this, (int) R.raw.record1_beat);
            this.mediaPlayerA = create;
            create.setLooping(true);
            this.equalizerA = setEqualizer(this.equalizerA, this.mediaPlayerA);
            MediaPlayer mediaPlayer = this.mediaPlayerA;
            float f = this.volumeA;
            mediaPlayer.setVolume(f, f);
            MediaPlayer mediaPlayer2 = this.mediaPlayerA;
            mediaPlayer2.setPlaybackParams(mediaPlayer2.getPlaybackParams().setSpeed(this.tempoA));
            MediaPlayer mediaPlayer3 = this.mediaPlayerA;
            mediaPlayer3.setPlaybackParams(mediaPlayer3.getPlaybackParams().setPitch(this.tempoA));
            updateASeekbar();
        }
    }

    public void setResourcetoB() {
        if (audioModelB == null) {
            if (this.mediaPlayerB.isPlaying()) {
                this.mediaPlayerB.stop();
                this.mediaPlayerB.release();
            }
            MediaPlayer create = MediaPlayer.create(this, (int) R.raw.record2_beat);
            this.mediaPlayerB = create;
            create.setLooping(true);
            this.equalizerB = setEqualizer(this.equalizerB, this.mediaPlayerB);
            MediaPlayer mediaPlayer = this.mediaPlayerB;
            float f = this.volumeB;
            mediaPlayer.setVolume(f, f);
            MediaPlayer mediaPlayer2 = this.mediaPlayerB;
            mediaPlayer2.setPlaybackParams(mediaPlayer2.getPlaybackParams().setSpeed(this.tempoB));
            MediaPlayer mediaPlayer3 = this.mediaPlayerB;
            mediaPlayer3.setPlaybackParams(mediaPlayer3.getPlaybackParams().setPitch(this.tempoB));
            updateBSeekbar();
        }
    }

    @Override 
    public void onBackPressed() {
        finish();
    }


    
    
    
    public class AnonymousClass19 implements View.OnClickListener {
        final  Context val$context;

        AnonymousClass19(Context context) {
            this.val$context = context;
        }

        @Override 
        public void onClick(View view) {
                ((Activity) this.val$context).finish();

            DJ_Mixer.this.rate = 0;
        }
    }

    
    @Override
    
    public void onDestroy() {
        super.onDestroy();
        this.handlerA.removeCallbacksAndMessages(null);
        this.handlerB.removeCallbacksAndMessages(null);
        MediaPlayer mediaPlayer = this.mediaPlayerB;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.mediaPlayerB.release();
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayerA;
        if (mediaPlayer2 != null) {
            mediaPlayer2.stop();
            this.mediaPlayerA.release();
        }
        MediaRecorder mediaRecorder = this.mRecorder;
        if (mediaRecorder != null) {
            mediaRecorder.stop();
            this.mRecorder.release();
        }
    }

    public void setOtherSounds() {
        this.binding.groov.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.groov != null) {
                    DJ_Mixer.this.groov.stop();
                    DJ_Mixer.this.groov.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.groov = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.bust_dat_groove);
                DJ_Mixer.this.groov.start();
            }
        });
        this.binding.letsGo.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.letGo != null) {
                    DJ_Mixer.this.letGo.stop();
                    DJ_Mixer.this.letGo.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.letGo = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.let_go);
                DJ_Mixer.this.letGo.start();
            }
        });
        this.binding.wassup.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.whassup != null) {
                    DJ_Mixer.this.whassup.stop();
                    DJ_Mixer.this.whassup.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.whassup = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.wassup_all);
                DJ_Mixer.this.whassup.start();
            }
        });
        this.binding.crowd.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.crowd != null) {
                    DJ_Mixer.this.crowd.stop();
                    DJ_Mixer.this.crowd.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.crowd = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.crowd);
                DJ_Mixer.this.crowd.start();
            }
        });
        this.binding.ohYeah.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.ohYeah != null) {
                    DJ_Mixer.this.ohYeah.stop();
                    DJ_Mixer.this.ohYeah.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.ohYeah = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.oh_yeah);
                DJ_Mixer.this.ohYeah.start();
            }
        });
        this.binding.ahYeah.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.ahyeah != null) {
                    DJ_Mixer.this.ahyeah.stop();
                    DJ_Mixer.this.ahyeah.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.ahyeah = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.ah_yeah);
                DJ_Mixer.this.ahyeah.start();
            }
        });
        this.binding.vocalWub.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.vocalWub != null) {
                    DJ_Mixer.this.vocalWub.stop();
                    DJ_Mixer.this.vocalWub.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.vocalWub = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.vocal_wub);
                DJ_Mixer.this.vocalWub.start();
            }
        });
        this.binding.dirtyWub.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.dirtyWub != null) {
                    DJ_Mixer.this.dirtyWub.stop();
                    DJ_Mixer.this.dirtyWub.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.dirtyWub = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.dirty_wub);
                DJ_Mixer.this.dirtyWub.start();
            }
        });
        this.binding.drop.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.drop != null) {
                    DJ_Mixer.this.drop.stop();
                    DJ_Mixer.this.drop.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.drop = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.drop);
                DJ_Mixer.this.drop.start();
            }
        });
        this.binding.dubSiren.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.dubSiren != null) {
                    DJ_Mixer.this.dubSiren.stop();
                    DJ_Mixer.this.dubSiren.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.dubSiren = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.dub_siren);
                DJ_Mixer.this.dubSiren.start();
            }
        });
        this.binding.filthWobble.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.filthWobble != null) {
                    DJ_Mixer.this.filthWobble.stop();
                    DJ_Mixer.this.filthWobble.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.filthWobble = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.filth_wobble);
                DJ_Mixer.this.filthWobble.start();
            }
        });
        this.binding.wobble.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.wobble != null) {
                    DJ_Mixer.this.wobble.stop();
                    DJ_Mixer.this.wobble.release();
                }
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.wobble = MediaPlayer.create(gRWINFT_DJ_Mixer, (int) R.raw.wobble);
                DJ_Mixer.this.wobble.start();
            }
        });
    }

    public void initializeSeekbar() {
        this.binding.tempoA.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                float f = i / 100.0f;
                try {
                    if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                        DJ_Mixer.this.mediaPlayerA.setPlaybackParams(DJ_Mixer.this.mediaPlayerA.getPlaybackParams().setSpeed((float) (f + 0.5d)));
                        DJ_Mixer.this.mediaPlayerA.setPlaybackParams(DJ_Mixer.this.mediaPlayerA.getPlaybackParams().setPitch(DJ_Mixer.this.tempoA));
                    }
                } catch (Exception unused) {
                }
                DJ_Mixer.this.tempoA = (float) (f + 0.5d);
            }
        });
        this.binding.tempoB.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                float f = i / 100.0f;
                try {
                    if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                        DJ_Mixer.this.mediaPlayerB.setPlaybackParams(DJ_Mixer.this.mediaPlayerB.getPlaybackParams().setSpeed((float) (f + 0.5d)));
                        DJ_Mixer.this.mediaPlayerB.setPlaybackParams(DJ_Mixer.this.mediaPlayerB.getPlaybackParams().setPitch(DJ_Mixer.this.tempoB));
                    }
                } catch (Exception unused) {
                }
                DJ_Mixer.this.tempoB = (float) (f + 0.5d);
            }
        });
        this.binding.btmSeekbar.setMax(100);
        this.binding.btmSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                float f = i / 100.0f;
                float f2 = 1.0f - f;
                DJ_Mixer.this.mediaPlayerA.setVolume(f2, f2);
                DJ_Mixer.this.mediaPlayerB.setVolume(f, f);
                DJ_Mixer.this.volumeA = f2;
                DJ_Mixer.this.volumeB = f;
            }
        });
        this.binding.volumeA.setMax(50);
        this.binding.volumeA.setProgress(25);
        this.binding.volumeA.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                VolumeBoosterService.boostLoudness(i);
            }

            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                VolumeBoosterService.init(gRWINFT_DJ_Mixer, gRWINFT_DJ_Mixer.mediaPlayerA.getAudioSessionId(), DJ_Mixer.this.audioManager.generateAudioSessionId());
            }
        });
        this.binding.volumeB.setMax(50);
        this.binding.volumeB.setProgress(25);
        this.binding.volumeB.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
            @Override 
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override 
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                String str = DJ_Mixer.this.TAG;
                Log.d(str, "onProgressChanged: ckk " + i);
                VolumeBoosterService.boostLoudness(i);
            }

            @Override 
            public void onStartTrackingTouch(SeekBar seekBar) {
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                VolumeBoosterService.init(gRWINFT_DJ_Mixer, gRWINFT_DJ_Mixer.mediaPlayerB.getAudioSessionId(), DJ_Mixer.this.audioManager.generateAudioSessionId());
            }
        });
    }

    public Equalizer setEqualizer(Equalizer equalizer, MediaPlayer mediaPlayer) {
        try {
            try {
                return new Equalizer(Integer.MAX_VALUE, mediaPlayer.getAudioSessionId());
            } catch (Exception unused) {
                return new Equalizer(Integer.MAX_VALUE, this.audioManager.generateAudioSessionId());
            }
        } catch (Exception unused2) {
            return equalizer;
        }
    }

    @Override 
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        try {
            if (this.equalizerA != null) {
                int i2 = this.min_level;
                int i3 = i2 + (((this.max_level - i2) * i) / 3000);
                for (int i4 = 0; i4 < this.num_sliders; i4++) {
                    if (this.slidersA[i4] == seekBar) {
                        String str = this.TAG;
                        Log.d(str, "onProgressChanged:  " + i4);
                        String str2 = this.TAG;
                        Log.d(str2, "onProgressChanged:  " + (i3 / 100));
                        this.equalizerA.setEnabled(true);
                        this.equalizerA.setBandLevel((short) i4, (short) i3);
                        break;
                    }
                }
            }
        } catch (Exception unused) {
            this.equalizerA.setEnabled(false);
            this.equalizerA = setEqualizer(this.equalizerA, this.mediaPlayerA);
        }
        try {
            if (this.equalizerB != null) {
                int i5 = this.min_level;
                int i6 = i5 + (((this.max_level - i5) * i) / 3000);
                for (int i7 = 0; i7 < this.num_sliders; i7++) {
                    if (this.slidersB[i7] == seekBar) {
                        this.equalizerB.setEnabled(true);
                        this.equalizerB.setBandLevel((short) i7, (short) i6);
                        return;
                    }
                }
            }
        } catch (Exception unused2) {
            this.equalizerB.setEnabled(false);
            this.equalizerB = setEqualizer(this.equalizerB, this.mediaPlayerB);
        }
    }

    public void setDisk() {
        this.binding.disk1.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                float width = DJ_Mixer.this.binding.disk1.getWidth() / 2;
                float height = DJ_Mixer.this.binding.disk1.getHeight() / 2;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int action = motionEvent.getAction();
                if (action == 0) {
                    DJ_Mixer.this.setResourcetoA();
                    try {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.updatePlayer(5.75f, gRWINFT_DJ_Mixer.mediaPlayerA);
                        DJ_Mixer.this.binding.playA.setImageResource(R.drawable.pause);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                        DJ_Mixer.this.mediaPlayerA.pause();
                    }
                    DJ_Mixer.this.binding.disk1.clearAnimation();
                    DJ_Mixer.this.RotationA = Math.toDegrees(Math.atan2(x - width, height - y));
                } else if (action == 1) {
                    DJ_Mixer.this.RotationA = Math.cos(Math.toRadians(45.0d));
                    DJ_Mixer.this.RotationA1 = Math.cos(Math.toRadians(45.0d));
                    DJ_Mixer.this.binding.disk1.startAnimation(DJ_Mixer.this.diskAnimation);
                    DJ_Mixer.this.binding.vumeterA.resume(true);
                    DJ_Mixer.this.binding.playA.setImageResource(R.drawable.pause);
                    DJ_Mixer.this.mediaPlayerA.start();
                    try {
                        DJ_Mixer gRWINFT_DJ_Mixer2 = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer2.updatePlayer(gRWINFT_DJ_Mixer2.tempoA, DJ_Mixer.this.mediaPlayerA);
                        DJ_Mixer.this.binding.playA.setImageResource(R.drawable.pause);
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                    DJ_Mixer.this.binding.seekbarA.setProgress(DJ_Mixer.this.mediaPlayerA.getCurrentPosition());
                } else if (action == 2) {
                    DJ_Mixer gRWINFT_DJ_Mixer3 = DJ_Mixer.this;
                    gRWINFT_DJ_Mixer3.RotationA1 = gRWINFT_DJ_Mixer3.RotationA;
                    DJ_Mixer.this.RotationA = Math.toDegrees(Math.atan2(x - width, height - y));
                    DJ_Mixer.this.mediaPlayerA.start();
                    double d = DJ_Mixer.this.RotationA1;
                    double d2 = DJ_Mixer.this.RotationA;
                    if (d < d2) {
                        DJ_Mixer gRWINFT_DJ_Mixer4 = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer4.setMPData(d, d2, false, true, gRWINFT_DJ_Mixer4.mediaPlayerA);
                    } else {
                        DJ_Mixer gRWINFT_DJ_Mixer5 = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer5.setMPData(d, d2, false, false, gRWINFT_DJ_Mixer5.mediaPlayerA);
                    }
                }
                return true;
            }
        });
        this.binding.disk2.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                float width = DJ_Mixer.this.binding.disk2.getWidth() / 2;
                float height = DJ_Mixer.this.binding.disk2.getHeight() / 2;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int action = motionEvent.getAction();
                if (action == 0) {
                    DJ_Mixer.this.setResourcetoB();
                    try {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.updatePlayer(5.75f, gRWINFT_DJ_Mixer.mediaPlayerB);
                        DJ_Mixer.this.binding.playB.setImageResource(R.drawable.pause1);
                        DJ_Mixer.this.binding.vumeterB.resume(true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                        DJ_Mixer.this.mediaPlayerB.pause();
                    }
                    DJ_Mixer.this.binding.disk2.clearAnimation();
                    DJ_Mixer.this.RotationB = Math.toDegrees(Math.atan2(x - width, height - y));
                } else if (action == 1) {
                    DJ_Mixer.this.RotationB = Math.cos(Math.toRadians(45.0d));
                    DJ_Mixer.this.RotationB1 = Math.cos(Math.toRadians(45.0d));
                    DJ_Mixer.this.binding.disk2.startAnimation(DJ_Mixer.this.diskAnimation);
                    DJ_Mixer.this.binding.playB.setImageResource(R.drawable.pause1);
                    DJ_Mixer.this.binding.vumeterB.resume(true);
                    DJ_Mixer.this.mediaPlayerB.start();
                    try {
                        DJ_Mixer gRWINFT_DJ_Mixer2 = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer2.updatePlayer(gRWINFT_DJ_Mixer2.tempoB, DJ_Mixer.this.mediaPlayerB);
                        DJ_Mixer.this.binding.playB.setImageResource(R.drawable.pause1);
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                    DJ_Mixer.this.binding.seekbarB.setProgress(DJ_Mixer.this.mediaPlayerB.getCurrentPosition());
                } else if (action == 2) {
                    DJ_Mixer gRWINFT_DJ_Mixer3 = DJ_Mixer.this;
                    gRWINFT_DJ_Mixer3.RotationB1 = gRWINFT_DJ_Mixer3.RotationB;
                    DJ_Mixer.this.RotationB = Math.toDegrees(Math.atan2(x - width, height - y));
                    DJ_Mixer.this.mediaPlayerB.start();
                    double d = DJ_Mixer.this.RotationB1;
                    double d2 = DJ_Mixer.this.RotationB;
                    if (d < d2) {
                        DJ_Mixer gRWINFT_DJ_Mixer4 = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer4.setMPData(d, d2, true, true, gRWINFT_DJ_Mixer4.mediaPlayerB);
                    } else {
                        DJ_Mixer gRWINFT_DJ_Mixer5 = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer5.setMPData(d, d2, true, false, gRWINFT_DJ_Mixer5.mediaPlayerB);
                    }
                }
                return true;
            }
        });
    }

    public void setSelectedName() {
        this.binding.trackNameB.setSelected(true);
        this.binding.trackNameA.setSelected(true);
        this.binding.trackNameB1.setSelected(true);
        this.binding.trackNameB2.setSelected(true);
        this.binding.trackNameB3.setSelected(true);
        this.binding.trackNameA2.setSelected(true);
        this.binding.trackNameA1.setSelected(true);
        this.binding.trackNameA3.setSelected(true);
    }

    public void setNameB() {
        this.binding.trackNameB.setText(audioModelB.getaName());
        this.binding.trackNameB1.setText(audioModelB.getaName());
        this.binding.trackNameB2.setText(audioModelB.getaName());
        this.binding.trackNameB3.setText(audioModelB.getaName());
    }

    public void setNameA() {
        this.binding.trackNameA.setText(audioModelA.getaName());
        this.binding.trackNameA1.setText(audioModelA.getaName());
        this.binding.trackNameA2.setText(audioModelA.getaName());
        this.binding.trackNameA3.setText(audioModelA.getaName());
    }

    public void setCUESbuttens() {
        this.binding.A1.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA1.setVisibility(View.GONE);
                    DJ_Mixer.this.A1 = 0;
                    DJ_Mixer.this.binding.A1.setText("1");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A1 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A1 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A1;
                        textView.setText("1\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A1));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A1);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.A2.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA2.setVisibility(View.GONE);
                    DJ_Mixer.this.A2 = 0;
                    DJ_Mixer.this.binding.A2.setText("2");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A2 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A2 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A2;
                        textView.setText("2\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A2));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A2);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.A3.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA3.setVisibility(View.GONE);
                    DJ_Mixer.this.A3 = 0;
                    DJ_Mixer.this.binding.A3.setText("3");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A3 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A3 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A3;
                        textView.setText("3\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A3));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A3);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.A4.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA4.setVisibility(View.GONE);
                    DJ_Mixer.this.A4 = 0;
                    DJ_Mixer.this.binding.A4.setText("4");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A4 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A4 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A4;
                        textView.setText("4\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A4));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A4);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.A5.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA5.setVisibility(View.GONE);
                    DJ_Mixer.this.A5 = 0;
                    DJ_Mixer.this.binding.A5.setText("5");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A5 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A5 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A5;
                        textView.setText("5\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A5));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A5);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.A6.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA6.setVisibility(View.GONE);
                    DJ_Mixer.this.A6 = 0;
                    DJ_Mixer.this.binding.A6.setText("6");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A6 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A6 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A6;
                        textView.setText("6\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A6));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A6);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.A7.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA7.setVisibility(View.GONE);
                    DJ_Mixer.this.A7 = 0;
                    DJ_Mixer.this.binding.A7.setText("7");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A7 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A7 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A7;
                        textView.setText("7\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A7));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A7);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.A8.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.binding.closeA8.setVisibility(View.GONE);
                    DJ_Mixer.this.A8 = 0;
                    DJ_Mixer.this.binding.A8.setText("8");
                } else if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    if (DJ_Mixer.this.A8 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.A8 = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.A8;
                        textView.setText("8\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.A8));
                    } else {
                        DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.A8);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.B1.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB1.setVisibility(View.GONE);
                    DJ_Mixer.this.B1 = 0;
                    DJ_Mixer.this.binding.B1.setText("1");
                } else if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B1 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B1 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B1;
                        textView.setText("1\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B1));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B1);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.B2.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB2.setVisibility(View.GONE);
                    DJ_Mixer.this.B2 = 0;
                    DJ_Mixer.this.binding.B2.setText("2");
                } else if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B2 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B2 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B2;
                        textView.setText("2\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B2));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B2);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.B3.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB3.setVisibility(View.GONE);
                    DJ_Mixer.this.B3 = 0;
                    DJ_Mixer.this.binding.B3.setText("3");
                } else if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B3 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B3 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B3;
                        textView.setText("3\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B3));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B3);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.B4.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB4.setVisibility(View.GONE);
                    DJ_Mixer.this.B4 = 0;
                    DJ_Mixer.this.binding.B4.setText("4");
                } else if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B4 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B4 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B4;
                        textView.setText("4\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B4));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B4);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.B5.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB5.setVisibility(View.GONE);
                    DJ_Mixer.this.B5 = 0;
                    DJ_Mixer.this.binding.B5.setText("5");
                } else if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B5 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B5 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B5;
                        textView.setText("5\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B5));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B5);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.B6.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB6.setVisibility(View.GONE);
                    DJ_Mixer.this.B6 = 0;
                    DJ_Mixer.this.binding.B6.setText("6");
                } else if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B6 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B6 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B6;
                        textView.setText("6\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B6));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B6);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.B7.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB7.setVisibility(View.GONE);
                    DJ_Mixer.this.B7 = 0;
                    DJ_Mixer.this.binding.B7.setText("7");
                } else if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B7 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B7 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B7;
                        textView.setText("7\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B7));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B7);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.B8.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.binding.closeB8.setVisibility(View.GONE);
                    DJ_Mixer.this.B8 = 0;
                    DJ_Mixer.this.binding.B8.setText("8");
                    return;
                }
                if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    if (DJ_Mixer.this.B8 == 0) {
                        DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                        gRWINFT_DJ_Mixer.B8 = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                        TextView textView = DJ_Mixer.this.binding.B8;
                        textView.setText("8\n" + MyUtils.formateMilliSeccond(DJ_Mixer.this.B8));
                    } else {
                        DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.B8);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
        this.binding.clearA.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.A1 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA1.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA1.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A2 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA2.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA2.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A3 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA3.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA3.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A4 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA4.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA4.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A5 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA5.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA5.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A6 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA6.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA6.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A7 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA7.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA7.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A8 != 0) {
                    if (DJ_Mixer.this.clearA) {
                        DJ_Mixer.this.binding.closeA8.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeA8.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.A1 == 0 && DJ_Mixer.this.A2 == 0 && DJ_Mixer.this.A3 == 0 && DJ_Mixer.this.A4 == 0 && DJ_Mixer.this.A5 == 0 && DJ_Mixer.this.A6 == 0 && DJ_Mixer.this.A7 == 0 && DJ_Mixer.this.A8 == 0) {
                    DJ_Mixer.this.clearA = false;
                } else if (!DJ_Mixer.this.clearA) {
                    DJ_Mixer.this.clearA = true;
                } else {
                    DJ_Mixer.this.clearA = false;
                }
            }
        });
        this.binding.clearB.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.B1 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB1.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB1.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B2 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB2.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB2.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B3 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB3.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB3.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B4 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB4.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB4.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B5 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB5.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB5.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B6 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB6.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB6.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B7 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB7.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB7.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B8 != 0) {
                    if (DJ_Mixer.this.clearB) {
                        DJ_Mixer.this.binding.closeB8.setVisibility(View.GONE);
                    } else {
                        DJ_Mixer.this.binding.closeB8.setVisibility(View.VISIBLE);
                    }
                }
                if (DJ_Mixer.this.B1 == 0 && DJ_Mixer.this.B2 == 0 && DJ_Mixer.this.B3 == 0 && DJ_Mixer.this.B4 == 0 && DJ_Mixer.this.B5 == 0 && DJ_Mixer.this.B6 == 0 && DJ_Mixer.this.B7 == 0 && DJ_Mixer.this.B8 == 0) {
                    DJ_Mixer.this.clearB = false;
                } else if (!DJ_Mixer.this.clearB) {
                    DJ_Mixer.this.clearB = true;
                } else {
                    DJ_Mixer.this.clearB = false;
                }
            }
        });
    }

    public void setloopBtns() {
        this.binding.loop1A.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionA = 6;
                DJ_Mixer.this.binding.loopCountA.setText("1");
            }
        });
        this.binding.loop2A.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionA = 7;
                DJ_Mixer.this.binding.loopCountA.setText("2");
            }
        });
        this.binding.loop4A.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionA = 8;
                DJ_Mixer.this.binding.loopCountA.setText("4");
            }
        });
        this.binding.loop8A.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionA = 9;
                DJ_Mixer.this.binding.loopCountA.setText("8");
            }
        });
        this.binding.loop12A.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionA = 5;
                DJ_Mixer.this.binding.loopCountA.setText("1/2");
            }
        });
        this.binding.loop14A.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionA = 4;
                DJ_Mixer.this.binding.loopCountA.setText("1/4");
            }
        });
        this.binding.loop1B.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionB = 6;
                DJ_Mixer.this.binding.loopCountB.setText("1");
            }
        });
        this.binding.loop2B.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionB = 7;
                DJ_Mixer.this.binding.loopCountB.setText("2");
            }
        });
        this.binding.loop4B.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionB = 8;
                DJ_Mixer.this.binding.loopCountB.setText("4");
            }
        });
        this.binding.loop8B.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionB = 9;
                DJ_Mixer.this.binding.loopCountB.setText("8");
            }
        });
        this.binding.loop12B.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionB = 5;
                DJ_Mixer.this.binding.loopCountB.setText("1/2");
            }
        });
        this.binding.loop14B.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionB = 4;
                DJ_Mixer.this.binding.loopCountB.setText("1/4");
            }
        });
        this.binding.nextA.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionA++;
                if (DJ_Mixer.this.loopPositionA + 1 > DJ_Mixer.this.loopArray.length) {
                    DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                    gRWINFT_DJ_Mixer.loopPositionA--;
                    return;
                }
                DJ_Mixer.this.binding.loopCountA.setText(DJ_Mixer.this.loopArray[DJ_Mixer.this.loopPositionA]);
            }
        });
        this.binding.nextB.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.loopPositionB++;
                if (DJ_Mixer.this.loopPositionB + 1 > DJ_Mixer.this.loopArray.length) {
                    DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                    gRWINFT_DJ_Mixer.loopPositionB--;
                    return;
                }
                DJ_Mixer.this.binding.loopCountB.setText(DJ_Mixer.this.loopArray[DJ_Mixer.this.loopPositionB]);
            }
        });
        this.binding.previousA.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.loopPositionA--;
                if (DJ_Mixer.this.loopPositionA < 0) {
                    DJ_Mixer.this.loopPositionA++;
                    return;
                }
                DJ_Mixer.this.binding.loopCountA.setText(DJ_Mixer.this.loopArray[DJ_Mixer.this.loopPositionA]);
            }
        });
        this.binding.previousB.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                gRWINFT_DJ_Mixer.loopPositionB--;
                if (DJ_Mixer.this.loopPositionB < 0) {
                    DJ_Mixer.this.loopPositionB++;
                    return;
                }
                DJ_Mixer.this.binding.loopCountB.setText(DJ_Mixer.this.loopArray[DJ_Mixer.this.loopPositionB]);
            }
        });
        final Runnable runnable = new Runnable() { 
            @Override 
            public void run() {
                if (DJ_Mixer.this.loopStartTimeA + DJ_Mixer.this.loopTimeArray[DJ_Mixer.this.loopPositionA] <= DJ_Mixer.this.mediaPlayerA.getDuration()) {
                    DJ_Mixer.this.mediaPlayerA.seekTo(DJ_Mixer.this.loopStartTimeA);
                    DJ_Mixer.this.handlerLoopA.postDelayed(this, DJ_Mixer.this.loopTimeArray[DJ_Mixer.this.loopPositionA]);
                }
            }
        };
        this.binding.loopINA.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.mediaPlayerA.isPlaying()) {
                    DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                    gRWINFT_DJ_Mixer.loopStartTimeA = gRWINFT_DJ_Mixer.mediaPlayerA.getCurrentPosition();
                    DJ_Mixer.this.handlerLoopA.removeCallbacksAndMessages(null);
                    DJ_Mixer.this.handlerLoopA.postDelayed(runnable, DJ_Mixer.this.loopTimeArray[DJ_Mixer.this.loopPositionA]);
                }
            }
        });
        this.binding.loopOutA.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.handlerLoopA.removeCallbacksAndMessages(null);
            }
        });
        final Runnable runnable2 = new Runnable() { 
            @Override 
            public void run() {
                if (DJ_Mixer.this.loopStartTimeB + DJ_Mixer.this.loopTimeArray[DJ_Mixer.this.loopPositionB] <= DJ_Mixer.this.mediaPlayerB.getDuration()) {
                    DJ_Mixer.this.mediaPlayerB.seekTo(DJ_Mixer.this.loopStartTimeB);
                    DJ_Mixer.this.handlerLoopB.postDelayed(this, DJ_Mixer.this.loopTimeArray[DJ_Mixer.this.loopPositionB]);
                }
            }
        };
        this.binding.loopINB.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (DJ_Mixer.this.mediaPlayerB.isPlaying()) {
                    DJ_Mixer gRWINFT_DJ_Mixer = DJ_Mixer.this;
                    gRWINFT_DJ_Mixer.loopStartTimeB = gRWINFT_DJ_Mixer.mediaPlayerB.getCurrentPosition();
                    DJ_Mixer.this.handlerLoopB.removeCallbacksAndMessages(null);
                    DJ_Mixer.this.handlerLoopB.postDelayed(runnable2, DJ_Mixer.this.loopTimeArray[DJ_Mixer.this.loopPositionB]);
                }
            }
        });
        this.binding.loopOutB.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                DJ_Mixer.this.handlerLoopB.removeCallbacksAndMessages(null);
            }
        });
    }

    
    public void startRecording() {
        if (CheckPermissions()) {
            String create_folder = MyUtils.create_folder("DJ_Mixer");
            File file = new File(create_folder, "Mixer" + System.currentTimeMillis() + MyUtils.AUDIO_FORMAT);
            MediaScannerConnection.scanFile(this, new String[]{file.getAbsolutePath()}, null, null);
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                Log.d("TAG", "createFile: " + e.getMessage());
            }
            String file2 = file.toString();
            MediaRecorder mediaRecorder = new MediaRecorder();
            this.mRecorder = mediaRecorder;
            mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            this.mRecorder.setOutputFormat(1);
            this.mRecorder.setAudioEncoder(1);
            this.mRecorder.setOutputFile(file2);
            this.mRecorder.setOnErrorListener(null);
            this.mRecorder.setOnInfoListener(null);
            try {
                this.mRecorder.prepare();
                this.mRecorder.start();
            } catch (IOException e2) {
                Log.d("TAG", "prepare() failed" + e2.getMessage());
            }
            Toasty.success(this, "Recording Started", 0).show();
            return;
        }
        RequestPermissions();
    }

    public boolean CheckPermissions() {

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            return   ContextCompat.checkSelfPermission(getApplicationContext(), "android.permission.RECORD_AUDIO") == 0;


        }else{
            return ContextCompat.checkSelfPermission(getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0 && ContextCompat.checkSelfPermission(getApplicationContext(), "android.permission.RECORD_AUDIO") == 0;

        }


    }

    private void RequestPermissions() {

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){

            ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 111);

        }else{
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE"}, 111);

        }
    }

    public void pauseRecording() {
        this.mRecorder.stop();
        this.mRecorder.release();
        this.mRecorder = null;
        Toasty.success(this, "Recording Stopped", 0).show();
    }

    @Override
    
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 11 && iArr.length > 0) {
            boolean z = false;
            boolean z2 = iArr[0] == 0;
            if (iArr[1] == 0) {
                z = true;
            }
            if (!z2 || !z) {
                Toast.makeText(getApplicationContext(), "Permission Denied", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getApplicationContext(), "Permission Granted", Toast.LENGTH_LONG).show();
            }
        }
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer1.getheightandwidth(this);
        HelperResizer1.setSize(this.binding.topLay, 1920, 170);
        HelperResizer1.setSize(this.binding.bottomLay, 1920, 170);
        HelperResizer1.setSize(this.binding.back, 90, 90);
        HelperResizer1.setSize(this.binding.record, 90, 90);
        HelperResizer1.setSize(this.binding.equlizerBtn, 90, 90);
        HelperResizer1.setSize(this.binding.cuseBtn, 90, 90);
        HelperResizer1.setSize(this.binding.repeatBtn, 90, 90);
        HelperResizer1.setSize(this.binding.otherBtn, 90, 90);
        HelperResizer1.setSize(this.binding.musicA, 90, 90);
        HelperResizer1.setSize(this.binding.musicB, 90, 90);
        HelperResizer1.setSize(this.binding.playA, 90, 90);
        HelperResizer1.setSize(this.binding.playB, 90, 90);
        HelperResizer1.setSize(this.binding.resetA, 90, 90);
        HelperResizer1.setSize(this.binding.resetB, 90, 90);
        HelperResizer1.setSize(this.binding.A1, 130, 100);
        HelperResizer1.setSize(this.binding.A2, 130, 100);
        HelperResizer1.setSize(this.binding.A3, 130, 100);
        HelperResizer1.setSize(this.binding.A4, 130, 100);
        HelperResizer1.setSize(this.binding.A5, 130, 100);
        HelperResizer1.setSize(this.binding.A6, 130, 100);
        HelperResizer1.setSize(this.binding.A7, 130, 100);
        HelperResizer1.setSize(this.binding.A8, 130, 100);
        HelperResizer1.setSize(this.binding.B1, 130, 100);
        HelperResizer1.setSize(this.binding.B2, 130, 100);
        HelperResizer1.setSize(this.binding.B3, 130, 100);
        HelperResizer1.setSize(this.binding.B4, 130, 100);
        HelperResizer1.setSize(this.binding.B5, 130, 100);
        HelperResizer1.setSize(this.binding.B6, 130, 100);
        HelperResizer1.setSize(this.binding.B7, 130, 100);
        HelperResizer1.setSize(this.binding.B8, 130, 100);
        HelperResizer1.setSize(this.binding.clearA, 282, 116);
        HelperResizer1.setSize(this.binding.clearB, 282, 116);
        HelperResizer1.setSize(this.binding.closeA1, 91, 91);
        HelperResizer1.setSize(this.binding.closeA2, 91, 91);
        HelperResizer1.setSize(this.binding.closeA3, 91, 91);
        HelperResizer1.setSize(this.binding.closeA4, 91, 91);
        HelperResizer1.setSize(this.binding.closeA5, 91, 91);
        HelperResizer1.setSize(this.binding.closeA6, 91, 91);
        HelperResizer1.setSize(this.binding.closeA7, 91, 91);
        HelperResizer1.setSize(this.binding.closeA8, 91, 91);
        HelperResizer1.setSize(this.binding.closeB1, 91, 91);
        HelperResizer1.setSize(this.binding.closeB2, 91, 91);
        HelperResizer1.setSize(this.binding.closeB3, 91, 91);
        HelperResizer1.setSize(this.binding.closeB4, 91, 91);
        HelperResizer1.setSize(this.binding.closeB5, 91, 91);
        HelperResizer1.setSize(this.binding.closeB6, 91, 91);
        HelperResizer1.setSize(this.binding.closeB7, 91, 91);
        HelperResizer1.setSize(this.binding.closeB8, 91, 91);
        HelperResizer1.setSize(this.binding.previousA, 116, 116);
        HelperResizer1.setSize(this.binding.previousB, 116, 116);
        HelperResizer1.setSize(this.binding.nextA, 116, 116);
        HelperResizer1.setSize(this.binding.nextB, 116, 116);
        HelperResizer1.setSize(this.binding.countLayA, 266, 116);
        HelperResizer1.setSize(this.binding.countLayB, 266, 116);
        HelperResizer1.setSize(this.binding.repeatimgA, 73, 73);
        HelperResizer1.setSize(this.binding.repeatimgB, 73, 73);
        HelperResizer1.setSize(this.binding.loop8A, 130, 100);
        HelperResizer1.setSize(this.binding.loop8B, 130, 100);
        HelperResizer1.setSize(this.binding.loop4A, 130, 100);
        HelperResizer1.setSize(this.binding.loop4B, 130, 100);
        HelperResizer1.setSize(this.binding.loop2A, 130, 100);
        HelperResizer1.setSize(this.binding.loop2B, 130, 100);
        HelperResizer1.setSize(this.binding.loop1A, 130, 100);
        HelperResizer1.setSize(this.binding.loop1B, 130, 100);
        HelperResizer1.setSize(this.binding.loop12A, 130, 100);
        HelperResizer1.setSize(this.binding.loop12B, 130, 100);
        HelperResizer1.setSize(this.binding.loop14A, 130, 100);
        HelperResizer1.setSize(this.binding.loop14B, 130, 100);
        HelperResizer1.setSize(this.binding.loopINA, 130, 100);
        HelperResizer1.setSize(this.binding.loopINB, 130, 100);
        HelperResizer1.setSize(this.binding.loopOutA, 130, 100);
        HelperResizer1.setSize(this.binding.loopOutB, 130, 100);
        HelperResizer1.setSize(this.binding.disk1, 462, 462);
        HelperResizer1.setSize(this.binding.disk2, 462, 462);
        HelperResizer1.setSize(this.binding.dubstep, 282, 116);
        HelperResizer1.setSize(this.binding.vocals, 282, 116);
        HelperResizer1.setSize(this.binding.groov, 200, 200);
        HelperResizer1.setSize(this.binding.letsGo, 200, 200);
        HelperResizer1.setSize(this.binding.ohYeah, 200, 200);
        HelperResizer1.setSize(this.binding.ahYeah, 200, 200);
        HelperResizer1.setSize(this.binding.crowd, 200, 200);
        HelperResizer1.setSize(this.binding.wassup, 200, 200);
        HelperResizer1.setSize(this.binding.vocalWub, 200, 200);
        HelperResizer1.setSize(this.binding.dirtyWub, 200, 200);
        HelperResizer1.setSize(this.binding.drop, 200, 200);
        HelperResizer1.setSize(this.binding.dubSiren, 200, 200);
        HelperResizer1.setSize(this.binding.filthWobble, 200, 200);
        HelperResizer1.setSize(this.binding.wobble, 200, 200);
        setThumb(this.binding.seekbarA);
        setThumb(this.binding.seekbarB);
        setThumb(this.binding.tempoA);
        setThumb(this.binding.tempoB);
        setThumb(this.binding.btmSeekbar);
        setThumb(this.binding.volumeA);
        setThumb(this.binding.volumeB);
        setThumb(this.binding.SeekbarEqA1);
        setThumb(this.binding.SeekbarEqA2);
        setThumb(this.binding.SeekbarEqA3);
        setThumb(this.binding.SeekbarEqA4);
        setThumb(this.binding.SeekbarEqA5);
        setThumb(this.binding.SeekbarEqB1);
        setThumb(this.binding.SeekbarEqB2);
        setThumb(this.binding.SeekbarEqB3);
        setThumb(this.binding.SeekbarEqB4);
        setThumb(this.binding.SeekbarEqB5);
    }

    public void setThumb(final SeekBar seekBar) {
        seekBar.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { 
            @Override 
            public boolean onPreDraw() {
                Resources resources = DJ_Mixer.this.getResources();
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, Bitmap.createScaledBitmap(((BitmapDrawable) resources.getDrawable(R.drawable.thumb1)).getBitmap(), 100, 70, true));
                bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
                seekBar.setThumb(bitmapDrawable);
                seekBar.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        });
    }
}
