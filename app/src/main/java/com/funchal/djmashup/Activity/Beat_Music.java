package com.funchal.djmashup.Activity;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.media.MediaScannerConnection;
import android.media.SoundPool;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.R;

import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import com.funchal.djmashup.Utils.Stopwatch;
import com.funchal.djmashup.databinding.ActivityBeatMusicBinding;

import es.dmoral.toasty.Toasty;

import java.io.File;
import java.io.IOException;


public class Beat_Music extends AppCompatActivity {
    public static AudioModel audioModel = null;
    public static boolean isChange = false;
    ActivityBeatMusicBinding binding;
    String mFileName;
    private MediaRecorder mRecorder;
    MediaPlayer songPlayer;
    private SoundPool soundPool;
    boolean loaded = false;
    boolean isFirst = true;
    float count = 1.0f;
    boolean isRecording = false;
    final int MSG_START_TIMER = 0;
    final int MSG_STOP_TIMER = 1;
    final int MSG_UPDATE_TIMER = 2;
    Stopwatch timer = new Stopwatch();
    final int REFRESH_RATE = 1000;
    private long mLastClickTime = 0;
    Handler mHandler = new Handler() { 
        @Override 
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                Beat_Music.this.timer.start();
                Beat_Music.this.mHandler.sendEmptyMessage(2);
            } else if (i == 1) {
                Beat_Music.this.mHandler.removeMessages(2);
                Beat_Music.this.timer.stop();
                TextView textView = Beat_Music.this.binding.duration;
                textView.setText("" + Beat_Music.this.timer.toString());
            } else if (i == 2) {
                TextView textView2 = Beat_Music.this.binding.duration;
                textView2.setText("" + Beat_Music.this.timer.toString());
                Beat_Music.this.mHandler.sendEmptyMessageDelayed(2, 1000L);
            }
        }
    };

    
    @Override
    
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityBeatMusicBinding inflate = ActivityBeatMusicBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());


        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);
        adAdmob.FullscreenAd(this);

        resize();
        this.songPlayer = new MediaPlayer();
        this.soundPool = new SoundPool(20, 3, 0);
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - Beat_Music.this.mLastClickTime >= 2000) {
                    Beat_Music.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Beat_Music.this.onBackPressed();
                }
            }
        });
        this.binding.creation.setOnClickListener(new AnonymousClass3());
        this.binding.track1.setOnClickListener(new AnonymousClass4());
        this.binding.songName.setSelected(true);
        this.binding.play.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.songPlayer.isPlaying()) {
                    Beat_Music.this.songPlayer.pause();
                    Beat_Music.this.binding.play.setImageResource(R.drawable.play_beat);
                    return;
                }
                if (Beat_Music.audioModel != null) {
                    try {
                        Beat_Music.this.songPlayer = new MediaPlayer();
                        Beat_Music.this.songPlayer.setDataSource(Beat_Music.audioModel.getaPath());
                        Beat_Music.this.songPlayer.prepare();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    Beat_Music.this.songPlayer = new MediaPlayer();
                    Beat_Music gRWINFT_Beat_Music = Beat_Music.this;
                    gRWINFT_Beat_Music.songPlayer = MediaPlayer.create(gRWINFT_Beat_Music, (int) R.raw.record1_beat);
                }
                Beat_Music.this.songPlayer.setLooping(true);
                Beat_Music.this.binding.play.setImageResource(R.drawable.pause_beat);
                Beat_Music.this.songPlayer.start();
            }
        });
        this.binding.record.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (!Beat_Music.this.isRecording) {
                    Beat_Music.this.startRecording();
                    Beat_Music.this.isRecording = true;
                    Beat_Music.this.mHandler.sendEmptyMessage(0);
                    Beat_Music.this.binding.duration.setVisibility(View.VISIBLE);
                    return;
                }
                Beat_Music.this.pauseRecording();
                Beat_Music.this.isRecording = false;
                Beat_Music.this.mHandler.sendEmptyMessage(1);
                Beat_Music.this.binding.duration.setVisibility(View.GONE);
            }
        });
        this.binding.B.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                Beat_Music.this.binding.A.setImageResource(R.drawable.track_a);
                Beat_Music.this.binding.B.setImageResource(R.drawable.track_b_press_button);
                Beat_Music.this.isFirst = false;
            }
        });
        this.binding.A.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                Beat_Music.this.binding.A.setImageResource(R.drawable.track_press_button);
                Beat_Music.this.binding.B.setImageResource(R.drawable.track_b);
                Beat_Music.this.isFirst = true;
            }
        });
        this.binding.one.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/01.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/13.m4a", 1);
                }
            }
        });
        this.binding.two.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/02.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/14.m4a", 1);
                }
            }
        });
        this.binding.three.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/03.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/15.m4a", 1);
                }
            }
        });
        this.binding.four.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/04.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/16.m4a", 1);
                }
            }
        });
        this.binding.five.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/05.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/17.m4a", 1);
                }
            }
        });
        this.binding.six.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/06.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/18.m4a", 1);
                }
            }
        });
        this.binding.seven.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/07.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/19.m4a", 1);
                }
            }
        });
        this.binding.eight.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/08.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/20.m4a", 1);
                }
            }
        });
        this.binding.nine.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/09.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/21.m4a", 1);
                }
            }
        });
        this.binding.ten.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/10.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/22.m4a", 1);
                }
            }
        });
        this.binding.eleven.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/11.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/23.m4a", 1);
                }
            }
        });
        this.binding.twelve.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (Beat_Music.this.isFirst) {
                    Beat_Music.this.loadSound("Beat/12.m4a", 1);
                } else {
                    Beat_Music.this.loadSound("Beat/24.m4a", 1);
                }
            }
        });
    }

    
    
    
    public class AnonymousClass3 implements View.OnClickListener {
        AnonymousClass3() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - Beat_Music.this.mLastClickTime >= 2000) {
                Beat_Music.this.mLastClickTime = SystemClock.elapsedRealtime();
                if (Beat_Music.this.isRecording) {
                    Beat_Music.this.pauseRecording();
                    Beat_Music.this.isRecording = false;
                    Beat_Music.this.mHandler.sendEmptyMessage(1);
                    Beat_Music.this.binding.duration.setVisibility(View.GONE);
                }
                if (Beat_Music.this.songPlayer.isPlaying()) {
                    Beat_Music.this.songPlayer.pause();
                    Beat_Music.this.binding.play.setImageResource(R.drawable.play_beat);
                }

                Intent intent = new Intent(Beat_Music.this, Creation_List.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                intent.putExtra("key", "beat");
                Beat_Music.this.startActivity(intent);


            }
        }
    }

    
    
    
    public class AnonymousClass4 implements View.OnClickListener {
        AnonymousClass4() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - Beat_Music.this.mLastClickTime >= 2000) {
                Beat_Music.this.mLastClickTime = SystemClock.elapsedRealtime();

                    Intent intent2 = new Intent(Beat_Music.this, SelectMusic.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    Beat_Music.this.startActivity(intent2);

            }
        }
    }

    @Override 
    public void onBackPressed() {
            finish();
    }

    
    @Override
    
    public void onDestroy() {
        super.onDestroy();
        if (this.songPlayer.isPlaying()) {
            this.songPlayer.stop();
            this.songPlayer.release();
        }
        this.soundPool.release();
        this.soundPool = null;
    }

    
    @Override 
    public void onResume() {
        super.onResume();
        if (isChange) {
            this.binding.songName.setText(audioModel.getaName());
            if (this.songPlayer.isPlaying()) {
                this.songPlayer.stop();
                this.songPlayer.release();
                try {
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    this.songPlayer = mediaPlayer;
                    mediaPlayer.setDataSource(audioModel.getaPath());
                    this.songPlayer.prepare();
                    this.songPlayer.start();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    MediaPlayer mediaPlayer2 = new MediaPlayer();
                    this.songPlayer = mediaPlayer2;
                    mediaPlayer2.setDataSource(audioModel.getaPath());
                    this.songPlayer.prepare();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            isChange = false;
        }
    }

    
    public void startRecording() {
        if (CheckPermissions()) {
            this.mFileName = MyUtils.create_folder("Beat_Music");
            File file = new File(this.mFileName, "Beat" + System.currentTimeMillis() + MyUtils.AUDIO_FORMAT);
            MediaScannerConnection.scanFile(this, new String[]{file.getAbsolutePath()}, null, null);
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                Log.d("TAG", "createFile: " + e.getMessage());
            }
            this.mFileName = file.toString();
            MediaRecorder mediaRecorder = new MediaRecorder();
            this.mRecorder = mediaRecorder;
            mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            this.mRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
            this.mRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
            this.mRecorder.setOutputFile(this.mFileName);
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

    public void loadSound(String str, int i) {
        AssetFileDescriptor assetFileDescriptor;
        try {
            assetFileDescriptor = getAssets().openFd(str);
        } catch (IOException e) {
            e.printStackTrace();
            assetFileDescriptor = null;
        }
        final int load = this.soundPool.load(assetFileDescriptor, 1);
        this.loaded = false;
        this.soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { 
            @Override 
            public void onLoadComplete(SoundPool soundPool, int i2, int i3) {
                Beat_Music.this.loaded = true;
                soundPool.play(load, 1.0f, 1.0f, 1, 0, 1.0f);
            }
        });
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.track1, 230, 94, true);
        HelperResizer.setSize(this.binding.play, 230, 94, true);
        HelperResizer.setSize(this.binding.creation, 230, 94, true);
        HelperResizer.setSize(this.binding.record, 230, 94, true);
        HelperResizer.setSize(this.binding.btnLay, 751, 161, true);
        HelperResizer.setSize(this.binding.A, 371, 159, true);
        HelperResizer.setSize(this.binding.B, 371, 159, true);
        HelperResizer.setSize(this.binding.one, 280, 280, true);
        HelperResizer.setSize(this.binding.two, 280, 280, true);
        HelperResizer.setSize(this.binding.three, 280, 280, true);
        HelperResizer.setSize(this.binding.four, 280, 280, true);
        HelperResizer.setSize(this.binding.five, 280, 280, true);
        HelperResizer.setSize(this.binding.six, 280, 280, true);
        HelperResizer.setSize(this.binding.seven, 280, 280, true);
        HelperResizer.setSize(this.binding.eight, 280, 280, true);
        HelperResizer.setSize(this.binding.nine, 280, 280, true);
        HelperResizer.setSize(this.binding.ten, 280, 280, true);
        HelperResizer.setSize(this.binding.eleven, 280, 280, true);
        HelperResizer.setSize(this.binding.twelve, 280, 280, true);
    }
}
