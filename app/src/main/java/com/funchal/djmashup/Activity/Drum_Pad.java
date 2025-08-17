package com.funchal.djmashup.Activity;

import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.ItemTouchHelper;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.R;

import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.HelperResizer1;
import com.funchal.djmashup.Utils.MyUtils;
import com.funchal.djmashup.Utils.SharePrefs;
import com.funchal.djmashup.databinding.ActivityDrumPadBinding;

import es.dmoral.toasty.Toasty;
import java.io.File;
import java.io.IOException;


public class Drum_Pad extends AppCompatActivity {
    public static final String LOCAL_PATH;
    public static final String REC_PATH;
    public static final int REQUEST_AUDIO_PERMISSION_CODE = 1;
    private static String mFileName;
    MediaPlayer bass_pad_mp;
    ActivityDrumPadBinding binding;
    MediaPlayer cymbal1_pad_mp;
    MediaPlayer cymbal2_pad_mp;
    Animation drum1;
    Animation drum10;
    Animation drum11;
    Animation drum12;
    Animation drum2;
    Animation drum3;
    Animation drum4;
    Animation drum5;
    Animation drum6;
    Animation drum7;
    Animation drum8;
    Animation drum9;
    MediaPlayer hihat1_pad_mp;
    MediaPlayer hihat2_pad_mp;
    private MediaPlayer mPlayer;
    private MediaRecorder mRecorder;
    MediaPlayer mp;
    SharePrefs sharePrefs;
    MediaPlayer snare_pad_mp;
    MediaPlayer tom1_pad_mp;
    MediaPlayer tom2_pad_mp;
    float count = 1.0f;
    boolean isRecording = false;
    private long mLastClickTime = 0;
    int rate = 0;

    static {
        String str = Environment.getExternalStorageDirectory().getPath() + File.separator + Environment.DIRECTORY_MUSIC + File.separator;
        LOCAL_PATH = str;
        REC_PATH = str + "Drum_Pad" + File.separator;
    }

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityDrumPadBinding inflate = ActivityDrumPadBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());


        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.FullscreenAd(this);


        this.sharePrefs = new SharePrefs(this);
        resize();
        HelperResizer.FS(this);
        this.drum1 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum2 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum3 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum4 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum5 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum6 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum7 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum8 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum9 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum10 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum11 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.drum12 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.zoom_in);
        this.binding.drum1.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum1.startAnimation(Drum_Pad.this.drum1);
                if (Drum_Pad.this.bass_pad_mp != null) {
                    Drum_Pad.this.bass_pad_mp.stop();
                    Drum_Pad.this.bass_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.bass_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound1);
                Drum_Pad.this.bass_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.bass_pad_mp.start();
                return true;
            }
        });
        this.binding.drum2.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum2.startAnimation(Drum_Pad.this.drum2);
                if (Drum_Pad.this.snare_pad_mp != null) {
                    Drum_Pad.this.snare_pad_mp.stop();
                    Drum_Pad.this.snare_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.snare_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound2);
                Drum_Pad.this.snare_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.snare_pad_mp.start();
                return true;
            }
        });
        this.binding.drum3.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum3.startAnimation(Drum_Pad.this.drum3);
                if (Drum_Pad.this.hihat2_pad_mp != null) {
                    Drum_Pad.this.hihat2_pad_mp.stop();
                    Drum_Pad.this.hihat2_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.hihat2_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound9);
                Drum_Pad.this.hihat2_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.hihat2_pad_mp.start();
                return true;
            }
        });
        this.binding.drum4.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum4.startAnimation(Drum_Pad.this.drum4);
                if (Drum_Pad.this.hihat2_pad_mp != null) {
                    Drum_Pad.this.hihat2_pad_mp.stop();
                    Drum_Pad.this.hihat2_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.hihat2_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound8);
                Drum_Pad.this.hihat2_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.hihat2_pad_mp.start();
                return true;
            }
        });
        this.binding.drum5.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum5.startAnimation(Drum_Pad.this.drum5);
                if (Drum_Pad.this.hihat2_pad_mp != null) {
                    Drum_Pad.this.hihat2_pad_mp.stop();
                    Drum_Pad.this.hihat2_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.hihat2_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound11);
                Drum_Pad.this.hihat2_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.hihat2_pad_mp.start();
                return true;
            }
        });
        this.binding.drum6.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum6.startAnimation(Drum_Pad.this.drum6);
                if (Drum_Pad.this.cymbal1_pad_mp != null) {
                    Drum_Pad.this.cymbal1_pad_mp.stop();
                    Drum_Pad.this.cymbal1_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.cymbal1_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound6);
                Drum_Pad.this.cymbal1_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.cymbal1_pad_mp.start();
                return true;
            }
        });
        this.binding.drum7.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum7.startAnimation(Drum_Pad.this.drum7);
                if (Drum_Pad.this.cymbal2_pad_mp != null) {
                    Drum_Pad.this.cymbal2_pad_mp.stop();
                    Drum_Pad.this.cymbal2_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.cymbal2_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound7);
                Drum_Pad.this.cymbal2_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.cymbal2_pad_mp.start();
                return true;
            }
        });
        this.binding.drum8.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum8.startAnimation(Drum_Pad.this.drum8);
                if (Drum_Pad.this.tom1_pad_mp != null) {
                    Drum_Pad.this.tom1_pad_mp.stop();
                    Drum_Pad.this.tom1_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.tom1_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound10);
                Drum_Pad.this.tom1_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.tom1_pad_mp.start();
                return true;
            }
        });
        this.binding.drum9.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum9.startAnimation(Drum_Pad.this.drum9);
                if (Drum_Pad.this.tom2_pad_mp != null) {
                    Drum_Pad.this.tom2_pad_mp.stop();
                    Drum_Pad.this.tom2_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.tom2_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound3);
                Drum_Pad.this.tom2_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.tom2_pad_mp.start();
                return true;
            }
        });
        this.binding.drum10.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum10.startAnimation(Drum_Pad.this.drum10);
                if (Drum_Pad.this.hihat2_pad_mp != null) {
                    Drum_Pad.this.hihat2_pad_mp.stop();
                    Drum_Pad.this.hihat2_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.hihat2_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound12);
                Drum_Pad.this.hihat2_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.hihat2_pad_mp.start();
                return true;
            }
        });
        this.binding.drum11.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                Drum_Pad.this.binding.drum11.startAnimation(Drum_Pad.this.drum11);
                if (Drum_Pad.this.hihat1_pad_mp != null) {
                    Drum_Pad.this.hihat1_pad_mp.stop();
                    Drum_Pad.this.hihat1_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.hihat1_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound5);
                Drum_Pad.this.hihat1_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.hihat1_pad_mp.start();
                return true;
            }
        });
        this.binding.drum12.setOnTouchListener(new View.OnTouchListener() { 
            @Override 
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                if (Drum_Pad.this.hihat2_pad_mp != null) {
                    Drum_Pad.this.hihat2_pad_mp.stop();
                    Drum_Pad.this.hihat2_pad_mp.release();
                }
                Drum_Pad gRWINFT_Drum_Pad = Drum_Pad.this;
                gRWINFT_Drum_Pad.hihat2_pad_mp = MediaPlayer.create(gRWINFT_Drum_Pad, (int) R.raw.drum_sound4);
                Drum_Pad.this.hihat2_pad_mp.setVolume(Drum_Pad.this.count, Drum_Pad.this.count);
                Drum_Pad.this.hihat2_pad_mp.start();
                Drum_Pad.this.binding.drum12.startAnimation(Drum_Pad.this.drum12);
                return true;
            }
        });
        this.binding.back.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                Drum_Pad.this.onBackPressed();
            }
        });
        this.binding.record.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (!Drum_Pad.this.isRecording) {
                    Drum_Pad.this.startRecording();
                    Drum_Pad.this.isRecording = true;
                    Drum_Pad.this.binding.record.setImageResource(R.drawable.record_stop);
                    return;
                }
                Drum_Pad.this.pauseRecording();
                Drum_Pad.this.isRecording = false;
                Drum_Pad.this.binding.record.setImageResource(R.drawable.recorder);
            }
        });
    }

    public void showrateDialog(final Context context) {

                ((Activity) context).finish();

    }

    
    
    
    public class AnonymousClass17 implements View.OnClickListener {
        final  Context val$context;

        AnonymousClass17(Context context) {
            this.val$context = context;
        }

        @Override 
        public void onClick(View view) {
                ((Activity) this.val$context).finish();

            Drum_Pad.this.rate = 0;
        }
    }

    @Override 
    public void onBackPressed() {
        if (SystemClock.elapsedRealtime() - this.mLastClickTime >= 2000) {
            this.mLastClickTime = SystemClock.elapsedRealtime();
            showrateDialog(this);
            try {
                this.bass_pad_mp.stop();
                this.bass_pad_mp.release();
                this.snare_pad_mp.stop();
                this.snare_pad_mp.release();
                this.tom1_pad_mp.stop();
                this.tom1_pad_mp.release();
                this.tom2_pad_mp.stop();
                this.tom2_pad_mp.release();
                this.cymbal1_pad_mp.stop();
                this.cymbal1_pad_mp.release();
                this.cymbal2_pad_mp.stop();
                this.cymbal2_pad_mp.release();
                this.hihat1_pad_mp.stop();
                this.hihat1_pad_mp.release();
                this.hihat2_pad_mp.stop();
                this.hihat2_pad_mp.release();
            } catch (Exception unused) {
            }
        }
    }

    
    public void startRecording() {
        if (CheckPermissions()) {
            mFileName = MyUtils.create_folder("Drum_Pad");
            File file = new File(mFileName, "Drum" + System.currentTimeMillis() + MyUtils.AUDIO_FORMAT);
            MediaScannerConnection.scanFile(this, new String[]{file.getAbsolutePath()}, null, null);
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                Log.d("TAG", "createFile: " + e.getMessage());
            }
            mFileName = file.toString();
            MediaRecorder mediaRecorder = new MediaRecorder();
            this.mRecorder = mediaRecorder;
            mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            this.mRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
            this.mRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
            this.mRecorder.setOutputFile(mFileName);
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

    @Override 
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1 && iArr.length > 0) {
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

    public void resize() {
        HelperResizer1.getheightandwidth(this);
        HelperResizer.FS(this);
        HelperResizer1.setHeight(this, this.binding.appbar, 150);
        HelperResizer1.setSize(this.binding.back, 90, 90);
        HelperResizer1.setSize(this.binding.record, 90, 90);
        HelperResizer1.setSize(this.binding.drum1, 302, 302);
        HelperResizer1.setSize(this.binding.drum2, 302, 302);
        HelperResizer1.setSize(this.binding.drum4, 230, 230);
        HelperResizer1.setSize(this.binding.drum3, 280, 280);
        HelperResizer1.setSize(this.binding.drum11, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        HelperResizer1.setSize(this.binding.drum5, 350, 350);
        HelperResizer1.setSize(this.binding.drum6, 330, 330);
        HelperResizer1.setSize(this.binding.drum7, 394, 394);
        HelperResizer1.setSize(this.binding.drum8, 300, 300);
        HelperResizer1.setSize(this.binding.drum9, 300, 300);
        HelperResizer1.setSize(this.binding.drum10, 380, 380);
        HelperResizer1.setSize(this.binding.drum12, 200, 200);
        HelperResizer.setMargin(this.binding.secondLay, 150, 0, 0, -150);
        HelperResizer.setMargin(this.binding.drum4, -80, 50, 0, -150);
        HelperResizer.setMargin(this.binding.drum11, 0, 0, 0, -50);
        HelperResizer.setMargin(this.binding.drum5, 0, 0, 0, -90);
        HelperResizer.setMargin(this.binding.sixLay, 0, 0, -130, 0);
        HelperResizer.setMargin(this.binding.drum7, 0, 80, 0, -140);
        HelperResizer.setMargin(this.binding.eightLay, 0, 0, 0, -150);
        HelperResizer.setMargin(this.binding.drum10, -80, 0, 0, -70);
    }
}
