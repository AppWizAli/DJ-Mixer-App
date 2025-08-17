package com.funchal.djmashup.Activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.media.MediaScannerConnection;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.R;
import com.funchal.djmashup.databinding.ActivityRingtoneTuneBinding;
import com.funchal.djmashup.databinding.PrefixDialogLayoutBinding;
import com.funchal.djmashup.databinding.SavingRingtoneDialogBinding;
import com.funchal.djmashup.Adapter.PrefixAdapter;
import com.funchal.djmashup.Interface.PrefixClick;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;

import es.dmoral.toasty.Toasty;
import java.util.HashMap;
import java.util.Locale;


public class RingtoneTune extends AppCompatActivity {
    ActivityRingtoneTuneBinding binding;
    Dialog dialog;
    String savedPath;
    TextToSpeech t1;
    String[] prefixList = {"None", "Hey", "Hi", "Mister", "Miss", "Doctor", "Dear", "Excuse me", "Officer", "Detective", "Cornel", "Chief", "What's up"};
    String[] postfixList = {"None", "Your Phone is ringing , please answer the phone", "please answer the phone", "Your Phone is ringing", "Please pice up call", "Someone is calling you, take your phone", "Please receive your call", "Please check your phone , Call is receiving", "Your phone is ringing please take a look"};
    private long mLastClickTime = 0;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRingtoneTuneBinding inflate = ActivityRingtoneTuneBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());

        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);
        adAdmob.FullscreenAd(this);

        this.dialog = new Dialog(this);
        resize();
        initControls();
        this.t1 = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() { 
            @Override 
            public void onInit(int i) {
                if (i != -1) {
                    RingtoneTune.this.t1.setLanguage(Locale.US);
                    RingtoneTune.this.t1.setSpeechRate(1.0f);
                    RingtoneTune.this.t1.setPitch(1.0f);
                }
            }
        });
        this.binding.prefix.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - RingtoneTune.this.mLastClickTime >= 2000) {
                    RingtoneTune.this.mLastClickTime = SystemClock.elapsedRealtime();
                    RingtoneTune.this.PrefixDialog();
                }
            }
        });
        this.binding.postfix.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - RingtoneTune.this.mLastClickTime >= 2000) {
                    RingtoneTune.this.mLastClickTime = SystemClock.elapsedRealtime();
                    RingtoneTune.this.PostfixDialog();
                }
            }
        });
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - RingtoneTune.this.mLastClickTime >= 2000) {
                    RingtoneTune.this.mLastClickTime = SystemClock.elapsedRealtime();
                    RingtoneTune.this.onBackPressed();
                }
            }
        });
        this.binding.play.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (RingtoneTune.this.binding.name.getText().toString() == null || RingtoneTune.this.binding.name.getText().toString().isEmpty()) {
                    Toasty.error(RingtoneTune.this, "Please Enter the Name!", 0).show();
                    return;
                }
                String charSequence = RingtoneTune.this.binding.prefix.getText().toString();
                if (charSequence.contains("None")) {
                    charSequence = " ";
                }
                String charSequence2 = RingtoneTune.this.binding.postfix.getText().toString();
                if (charSequence2.contains("None")) {
                    charSequence2 = " ";
                }
                RingtoneTune.this.t1.setOnUtteranceProgressListener(new UtteranceProgressListener() {
                    @Override 
                    public void onStart(String str) {
                        RingtoneTune.this.binding.play.setImageResource(R.drawable.tune_pause);
                    }

                    @Override 
                    public void onDone(String str) {
                        RingtoneTune.this.binding.play.setImageResource(R.drawable.tune_play);
                    }

                    @Override 
                    public void onError(String str) {
                        RingtoneTune.this.binding.play.setImageResource(R.drawable.tune_play);
                    }
                });
                RingtoneTune.this.t1.speak(charSequence + " " + ((Object) RingtoneTune.this.binding.name.getText()) + " " + charSequence2, 0, null);
            }
        });
        this.binding.save.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - RingtoneTune.this.mLastClickTime >= 2000) {
                    RingtoneTune.this.mLastClickTime = SystemClock.elapsedRealtime();
                    HelperResizer.show = false;
                    if (RingtoneTune.this.binding.name.getText().toString() == null || RingtoneTune.this.binding.name.getText().toString().isEmpty()) {
                        Toasty.error(RingtoneTune.this, "Please Enter the Name!", 0).show();
                    } else {
                        new SaveRingtone().execute(new Object[0]);
                    }
                }
            }
        });
        this.binding.creation.setOnClickListener(new AnonymousClass7());
    }

    
    
    
    public class AnonymousClass7 implements View.OnClickListener {
        AnonymousClass7() {
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - RingtoneTune.this.mLastClickTime >= 2000) {
                RingtoneTune.this.mLastClickTime = SystemClock.elapsedRealtime();

                    Intent intent2 = new Intent(RingtoneTune.this, Creation_List.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("key", "ringtone");
                    RingtoneTune.this.startActivity(intent2);

            }
        }
    }

    
    public class SaveRingtone extends AsyncTask {
        public SaveRingtone() {
        }

        @Override 
        protected void onPreExecute() {
            super.onPreExecute();
            RingtoneTune.this.showDialog();
        }

        @Override 
        protected void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            new Handler().postDelayed(new Runnable() { 
                @Override 
                public final void run() {
                    SaveRingtone.this.m22x52b26e7f();
                }
            }, 5000L);
        }

        
        public  void m22x52b26e7f() {
            RingtoneTune.this.dialog.dismiss();
            RingtoneTune gRWINFT_RingtoneTune = RingtoneTune.this;
            MediaScannerConnection.scanFile(gRWINFT_RingtoneTune, new String[]{gRWINFT_RingtoneTune.savedPath}, null, null);
                Intent intent2 = new Intent(RingtoneTune.this, Ringtone.class);
                intent2.putExtra("path", RingtoneTune.this.savedPath);
                intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                RingtoneTune.this.startActivity(intent2);

        }

        @Override 
        protected Object doInBackground(Object[] objArr) {
            String charSequence = RingtoneTune.this.binding.prefix.getText().toString();
            if (charSequence.contains("None")) {
                charSequence = " ";
            }
            String charSequence2 = RingtoneTune.this.binding.postfix.getText().toString();
            if (charSequence2.contains("None")) {
                charSequence2 = " ";
            }
            String str = charSequence + " " + ((Object) RingtoneTune.this.binding.name.getText()) + " " + charSequence2;
            HashMap<String, String> hashMap = new HashMap<>();
            String str2 = MyUtils.create_folder("Name Ringtone") + "/" + ((Object) RingtoneTune.this.binding.name.getText()) + System.currentTimeMillis() + "tone.mp3";
            RingtoneTune.this.savedPath = str2;
            hashMap.put("utteranceId", str);
            RingtoneTune.this.t1.synthesizeToFile(str, hashMap, str2);
            return null;
        }
    }

    public void showDialog() {
        SavingRingtoneDialogBinding inflate = SavingRingtoneDialogBinding.inflate(getLayoutInflater());
        this.dialog.setContentView(inflate.getRoot());
        this.dialog.show();
        this.dialog.getWindow().setLayout(-1, -1);
        this.dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.dialog.setCanceledOnTouchOutside(false);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(inflate.cd, 200, 200, true);
        HelperResizer.setSize(inflate.bg, 808, 441, true);
    }

    public void PrefixDialog() {
        final Dialog dialog = new Dialog(this);
        PrefixDialogLayoutBinding inflate = PrefixDialogLayoutBinding.inflate(getLayoutInflater());
        dialog.setContentView(inflate.getRoot());
        dialog.show();
        dialog.getWindow().setLayout(-1, -1);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        dialog.setCanceledOnTouchOutside(false);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(inflate.bg, 808, 1092, true);
        inflate.text.setText("ADD PREFIX");
        inflate.rclv.setLayoutManager(new LinearLayoutManager(this));
        inflate.rclv.setAdapter(new PrefixAdapter(this, this.prefixList, new PrefixClick() { 
            @Override 
            public void onClick(String str) {
                RingtoneTune.this.binding.prefix.setText(str);
                dialog.dismiss();
            }
        }));
    }

    public void PostfixDialog() {
        final Dialog dialog = new Dialog(this);
        PrefixDialogLayoutBinding inflate = PrefixDialogLayoutBinding.inflate(getLayoutInflater());
        dialog.setContentView(inflate.getRoot());
        dialog.show();
        dialog.getWindow().setLayout(-1, -1);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        dialog.setCanceledOnTouchOutside(false);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(inflate.bg, 808, 1092, true);
        inflate.text.setText("ADD POSTFIX");
        inflate.rclv.setLayoutManager(new LinearLayoutManager(this));
        inflate.rclv.setAdapter(new PrefixAdapter(this, this.postfixList, new PrefixClick() { 
            @Override 
            public void onClick(String str) {
                RingtoneTune.this.binding.postfix.setText(str);
                dialog.dismiss();
            }
        }));
    }

    private void initControls() {
        try {
            final AudioManager audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
            this.binding.volumeSeekbar.setMax(audioManager.getStreamMaxVolume(3));
            this.binding.volumeSeekbar.setProgress(audioManager.getStreamVolume(3));
            int streamVolume = (audioManager.getStreamVolume(3) * 100) / audioManager.getStreamMaxVolume(3);
            TextView textView = this.binding.percentage;
            textView.setText(streamVolume + "%");
            this.binding.volumeSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { 
                @Override 
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override 
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override 
                public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                    audioManager.setStreamVolume(3, i, 0);
                    int streamVolume2 = (audioManager.getStreamVolume(3) * 100) / audioManager.getStreamMaxVolume(3);
                    TextView textView2 = RingtoneTune.this.binding.percentage;
                    textView2.setText(streamVolume2 + "%");
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override 
    public void onBackPressed() {
        if (this.t1.isSpeaking()) {
            this.t1.stop();
        }
            finish();

    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.creation, 244, 100, true);
        HelperResizer.setSize(this.binding.prifixLay, 959, 135, true);
        HelperResizer.setSize(this.binding.name, 959, 135, true);
        HelperResizer.setSize(this.binding.postLay, 959, 135, true);
        HelperResizer.setSize(this.binding.preDown, 39, 22, true);
        HelperResizer.setSize(this.binding.postDown, 39, 22, true);
        HelperResizer.setSize(this.binding.save, 282, 116, true);
        HelperResizer.setSize(this.binding.play, 282, 116, true);
    }
}
