package com.funchal.djmashup.Activity;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.funchal.djmashup.Adapter.All_Rclv_Adapter;
import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.Model.Playlist;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import com.funchal.djmashup.databinding.ActivitySingleCatagoryBinding;

import java.io.File;
import java.util.ArrayList;


public class Single_Catagory extends AppCompatActivity {
    public static String plalist;
    private FrameLayout adContainerView;

    ActivitySingleCatagoryBinding binding;
    ArrayList<String> listSongs = new ArrayList<>();
    ArrayList<AudioModel> finalLIst = new ArrayList<>();
    private long mLastClickTime = 0;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivitySingleCatagoryBinding inflate = ActivitySingleCatagoryBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());
        resize();
        String stringExtra = getIntent().getStringExtra("key");
        String stringExtra2 = getIntent().getStringExtra("name");
        this.binding.name.setText(stringExtra2);
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - Single_Catagory.this.mLastClickTime >= 2000) {
                    Single_Catagory.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Single_Catagory.this.onBackPressed();
                }
            }
        });
        if (stringExtra.equals("ARTISTS")) {
            for (int i = 0; i < SelectMusic.list.size(); i++) {
                if (SelectMusic.list.get(i).getaArtist().equals(stringExtra2)) {
                    this.listSongs.add(SelectMusic.list.get(i).getaPath());
                    this.finalLIst.add(SelectMusic.list.get(i));
                }
            }
        } else if (stringExtra.equals("ALBUMS")) {
            for (int i2 = 0; i2 < SelectMusic.list.size(); i2++) {
                if (SelectMusic.list.get(i2).getaAlbum().equals(stringExtra2)) {
                    this.listSongs.add(SelectMusic.list.get(i2).getaPath());
                    this.finalLIst.add(SelectMusic.list.get(i2));
                }
            }
        } else if (stringExtra.equals("GENRES")) {
            for (int i3 = 0; i3 < SelectMusic.Genrelist.size(); i3++) {
                if (SelectMusic.Genrelist.get(i3).getAlbum().equals(stringExtra2)) {
                    this.finalLIst = getGenresdata(this, SelectMusic.Genrelist.get(i3).getGenre());
                }
            }
        } else if (stringExtra.equals("playlist")) {
            plalist = stringExtra2;
            ArrayList<Playlist> loadData = MyUtils.loadData(this);
            for (int i4 = 0; i4 < loadData.size(); i4++) {
                if (loadData.get(i4).getName().equals(plalist)) {
                    this.finalLIst = loadData.get(i4).getAudioModelList();
                }
            }
            ArrayList<AudioModel> arrayList = this.finalLIst;
            if (arrayList == null || arrayList.isEmpty()) {
                this.binding.empty.setVisibility(View.VISIBLE);
                return;
            }
            this.binding.empty.setVisibility(View.GONE);
        }
        HelperResizer.show = false;
        All_Rclv_Adapter all_Rclv_Adapter = new All_Rclv_Adapter(this, this.finalLIst, stringExtra);
        this.binding.rclv.setLayoutManager(new LinearLayoutManager(this));
        this.binding.rclv.setAdapter(all_Rclv_Adapter);
    }

    public ArrayList<AudioModel> getGenresdata(Context context, String str) {
        ArrayList<AudioModel> arrayList = new ArrayList<>();
        Uri contentUri = MediaStore.Audio.Genres.Members.getContentUri("external", Long.parseLong(str));
        Cursor query = context.getContentResolver().query(contentUri, new String[]{"_data", "album", "artist", "title"}, null, null, null);
        Log.d("TAG", "getGenresdata: ckk " + query.getCount());
        Log.d("TAG", "getGenresdata: ckk " + query.getColumnCount());
        while (query.moveToNext()) {
            String string = query.getString(0);
            String string2 = query.getString(1);
            String string3 = query.getString(2);
            String string4 = query.getString(3);
            if (new File(string).length() > 0) {
                arrayList.add(new AudioModel(string, string4, string2, string3, null));
                new File(string).getParent();
            }
        }
        query.close();
        return arrayList;
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.empty, 644, 693, true);
    }

    @Override 
    public void onBackPressed() {
            finish();

    }


}
