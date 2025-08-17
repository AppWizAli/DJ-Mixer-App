package com.funchal.djmashup.Activity;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.Adapter.MusicCutterAdapter;
import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.R;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.databinding.ActivityMusicCutterListBinding;

import java.io.File;
import java.util.ArrayList;
import java.util.List;


public class MusicCutter_List extends AppCompatActivity {
    public static List<AudioModel> list;
    private FrameLayout adContainerView;
    ActivityMusicCutterListBinding binding;
    private long mLastClickTime = 0;
    ProgressDialog progressDialog;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityMusicCutterListBinding inflate = ActivityMusicCutterListBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());



        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);


        this.progressDialog = new ProgressDialog(this);
        new getSong().execute(new Void[0]);
        resize();
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - MusicCutter_List.this.mLastClickTime >= 2000) {
                    MusicCutter_List.this.mLastClickTime = SystemClock.elapsedRealtime();
                    MusicCutter_List.this.onBackPressed();
                }
            }
        });
    }

    
    public class getSong extends AsyncTask<Void, Void, Void> {
        public getSong() {
        }

        @Override 
        protected void onPreExecute() {
            super.onPreExecute();
            MusicCutter_List.this.progressDialog.setTitle("Fatchig All Songs");
            MusicCutter_List.this.progressDialog.setMessage("Please wait...");
            MusicCutter_List.this.progressDialog.setCanceledOnTouchOutside(false);
            MusicCutter_List.this.progressDialog.show();
        }

        
        public void onPostExecute(Void r4) {
            super.onPostExecute( r4);
            MusicCutter_List.this.progressDialog.dismiss();
            MusicCutterAdapter musicCutterAdapter = new MusicCutterAdapter(MusicCutter_List.this, MusicCutter_List.list);
            MusicCutter_List.this.binding.rclv.setLayoutManager(new LinearLayoutManager(MusicCutter_List.this));
            MusicCutter_List.this.binding.rclv.setAdapter(musicCutterAdapter);
        }

        
        public Void doInBackground(Void... voidArr) {
            MusicCutter_List gRWINFT_MusicCutter_List = MusicCutter_List.this;
            MusicCutter_List.list = gRWINFT_MusicCutter_List.getAllAudioFromDevice(gRWINFT_MusicCutter_List);
            return null;
        }
    }

    public List<AudioModel> getAllAudioFromDevice(Context context) {
        ArrayList arrayList = new ArrayList();
        Cursor query = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "album", "artist", "duration", "title"}, "_data like ? ", new String[]{"%.mp3"}, null);
        if (query != null) {
            while (query.moveToNext()) {
                String string = query.getString(0);
                String string2 = query.getString(1);
                String string3 = query.getString(2);
                String string4 = query.getString(3);
                String string5 = query.getString(4);
                string.substring(string.lastIndexOf("/") + 1);
                if (new File(string).length() > 0) {
                    if (string4 != null && Long.parseLong(string4) > 10000) {
                        arrayList.add(new AudioModel(string, string5, string2, string3, null));
                    }
                    new File(string).getParent();
                }
            }
            query.close();
        }
        return arrayList;
    }

    
    @Override 
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 111 && i2 == -1 && intent != null) {
            String string = intent.getExtras().getString("INTENT_AUDIO_FILE");
            Log.d("TAG", "onActivityResult: ckk " + new File(string).exists());
            Toast.makeText(this, "Audio stored at " + string, Toast.LENGTH_LONG).show();
        }
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
    }

    @Override 
    public void onBackPressed() {

            finish();

    }


}
