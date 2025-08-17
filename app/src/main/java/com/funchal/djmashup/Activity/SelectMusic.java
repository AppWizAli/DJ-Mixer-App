package com.funchal.djmashup.Activity;

import android.app.ProgressDialog;
import android.content.Context;
import android.database.Cursor;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.funchal.djmashup.AdAdmob;
import com.funchal.djmashup.R;

import com.funchal.djmashup.Adapter.Vp_Adapter;
import com.funchal.djmashup.Fragment.ARTISTS_Fragment;
import com.funchal.djmashup.Fragment.All_Fragment;
import com.funchal.djmashup.Fragment.PlayListFragment;
import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.Model.GenreModel;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.databinding.ActivitySelectMusicBinding;

import java.io.File;
import java.util.ArrayList;
import java.util.List;


public class SelectMusic extends AppCompatActivity {
    public static List<GenreModel> Genrelist;
    public static ArrayList<String> folderslist = new ArrayList<>();
    public static boolean isback = false;
    public static String key;
    public static List<AudioModel> list;
    private FrameLayout adContainerView;
    ActivitySelectMusicBinding binding;
    ProgressDialog progressDialog;
    String TAG = "tag";
    private long mLastClickTime = 0;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivitySelectMusicBinding inflate = ActivitySelectMusicBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());
        key = getIntent().getStringExtra("key");


        AdAdmob adAdmob = new AdAdmob(this);
        adAdmob.BannerAd(binding.bannerAd, this);


        resize();
        removebg();
        this.binding.songs.setBackgroundResource(R.drawable.tab_press);
        this.progressDialog = new ProgressDialog(this);
        new getSong().execute(new Void[0]);
        this.binding.backLay.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - SelectMusic.this.mLastClickTime >= 2000) {
                    SelectMusic.this.mLastClickTime = SystemClock.elapsedRealtime();
                    SelectMusic.this.onBackPressed();
                }
            }
        });
        this.binding.playlist.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                SelectMusic.this.binding.vpager.setCurrentItem(4);
                //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.GONE);
            }
        });
        this.binding.songs.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                SelectMusic.this.binding.vpager.setCurrentItem(0);
                //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.GONE);
            }
        });
        this.binding.albums.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                SelectMusic.this.binding.vpager.setCurrentItem(1);
                //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.VISIBLE);
            }
        });
        this.binding.artist.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                SelectMusic.this.binding.vpager.setCurrentItem(2);
                //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.VISIBLE);
            }
        });
        this.binding.genres.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                SelectMusic.this.binding.vpager.setCurrentItem(3);
                //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.VISIBLE);
            }
        });
    }

    
    public class getSong extends AsyncTask<Void, Void, Void> {
        public getSong() {
        }

        @Override 
        protected void onPreExecute() {
            super.onPreExecute();
            SelectMusic.this.progressDialog.setTitle("Fatchig All Songs");
            SelectMusic.this.progressDialog.setMessage("Please wait...");
            SelectMusic.this.progressDialog.setCanceledOnTouchOutside(false);
            SelectMusic.this.progressDialog.show();
        }

        
        public void onPostExecute(Void r3) {
            super.onPostExecute( r3);
            Vp_Adapter vp_Adapter = new Vp_Adapter(SelectMusic.this.getSupportFragmentManager());
            vp_Adapter.addFragment(new All_Fragment(), "ALL");
            vp_Adapter.addFragment(ARTISTS_Fragment.newInstance("ALBUMS"), "ALBUMS");
            vp_Adapter.addFragment(ARTISTS_Fragment.newInstance("ARTISTS"), "ARTISTS");
            vp_Adapter.addFragment(ARTISTS_Fragment.newInstance("GENRES"), "GENRES");
            vp_Adapter.addFragment(new PlayListFragment(), "playlist");
            SelectMusic.this.binding.vpager.setOffscreenPageLimit(1);
            SelectMusic.this.binding.vpager.setAdapter(vp_Adapter);
            SelectMusic.this.binding.vpager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                @Override 
                public void onPageScrollStateChanged(int i) {
                }

                @Override 
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override 
                public void onPageSelected(int i) {
                    SelectMusic.this.removebg();
                    if (i == 3) {
                        //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.VISIBLE);
                        SelectMusic.this.binding.playlist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.songs.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.albums.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.artist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.genres.setTextColor(SelectMusic.this.getColor(R.color.white));
                        SelectMusic.this.binding.genres.setBackgroundResource(R.drawable.tab_press);
                    } else if (i == 0) {
                        //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.GONE);
                        SelectMusic.this.binding.playlist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.songs.setTextColor(SelectMusic.this.getColor(R.color.white));
                        SelectMusic.this.binding.songs.setBackgroundResource(R.drawable.tab_press);
                        SelectMusic.this.binding.albums.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.artist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.genres.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                    } else if (i == 1) {
                        //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.VISIBLE);
                        SelectMusic.this.binding.playlist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.songs.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.albums.setTextColor(SelectMusic.this.getColor(R.color.white));
                        SelectMusic.this.binding.albums.setBackgroundResource(R.drawable.tab_press);
                        SelectMusic.this.binding.artist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.genres.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                    } else if (i == 2) {
                        //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.VISIBLE);
                        SelectMusic.this.binding.playlist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.songs.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.albums.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.artist.setTextColor(SelectMusic.this.getColor(R.color.white));
                        SelectMusic.this.binding.artist.setBackgroundResource(R.drawable.tab_press);
                        SelectMusic.this.binding.genres.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                    } else if (i == 4) {
                        //SelectMusic.this.findViewById(R.id.ad_view_container).setVisibility(View.GONE);
                        SelectMusic.this.binding.playlist.setTextColor(SelectMusic.this.getColor(R.color.white));
                        SelectMusic.this.binding.playlist.setBackgroundResource(R.drawable.tab_press);
                        SelectMusic.this.binding.songs.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.albums.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.artist.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                        SelectMusic.this.binding.genres.setTextColor(SelectMusic.this.getColor(R.color.notSelect));
                    }
                }
            });
            SelectMusic.this.progressDialog.dismiss();
        }

        
        public Void doInBackground(Void... voidArr) {
            SelectMusic gRWINFT_SelectMusic = SelectMusic.this;
            SelectMusic.list = gRWINFT_SelectMusic.getAllAudioFromDevice(gRWINFT_SelectMusic);
            SelectMusic gRWINFT_SelectMusic2 = SelectMusic.this;
            SelectMusic.Genrelist = gRWINFT_SelectMusic2.getListofGenres(gRWINFT_SelectMusic2);
            return null;
        }
    }

    public List<AudioModel> getAllAudioFromDevice(Context context) {
        ArrayList arrayList = new ArrayList();
        Cursor query = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "album", "artist", "title"}, "_data like ? ", new String[]{"%.mp3"}, null);
        if (query != null) {
            while (query.moveToNext()) {
                String string = query.getString(0);
                String string2 = query.getString(1);
                String string3 = query.getString(2);
                String string4 = query.getString(3);
                string.substring(string.lastIndexOf("/") + 1);
                if (new File(string).length() > 0) {
                    arrayList.add(new AudioModel(string, string4, string2, string3, null));
                    String parent = new File(string).getParent();
                    if (!folderslist.contains(parent)) {
                        folderslist.add(parent);
                    }
                }
            }
            query.close();
        }
        return arrayList;
    }

    public ArrayList<GenreModel> getListofGenres(Context context) {
        ArrayList<GenreModel> arrayList = new ArrayList<>();
        Cursor query = context.getContentResolver().query(MediaStore.Audio.Genres.EXTERNAL_CONTENT_URI, new String[]{"name", "_id"}, null, null, null);
        while (query.moveToNext()) {
            if (query.getString(query.getColumnIndex("name")) != null && !query.getString(query.getColumnIndex("name")).isEmpty()) {
                arrayList.add(addGenres(query));
            }
        }
        query.close();
        return arrayList;
    }

    private GenreModel addGenres(Cursor cursor) {
        GenreModel genreModel = new GenreModel();
        genreModel.setAlbum(cursor.getString(cursor.getColumnIndex("name")));
        genreModel.setGenre(cursor.getString(cursor.getColumnIndex("_id")));
        Cursor query = getContentResolver().query(MediaStore.Audio.Genres.Members.getContentUri("external", cursor.getLong(cursor.getColumnIndex("_id"))), new String[]{"title", "_id"}, null, null, null);
        genreModel.setSize("" + query.getCount());
        return genreModel;
    }

    
    @Override 
    public void onResume() {
        super.onResume();
        if (isback) {
            onBackPressed();
            isback = false;
        }
    }

    @Override 
    public void onBackPressed() {
            finish();

    }

    public void removebg() {
        this.binding.songs.setBackgroundResource(0);
        this.binding.albums.setBackgroundResource(0);
        this.binding.artist.setBackgroundResource(0);
        this.binding.genres.setBackgroundResource(0);
        this.binding.playlist.setBackgroundResource(0);
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.appbar, 1080, 150, true);
        HelperResizer.setSize(this.binding.back, 24, 42, true);
        HelperResizer.setSize(this.binding.textlay, 951, 104, true);
        HelperResizer.setSize(this.binding.songs, 190, 104, true);
        HelperResizer.setSize(this.binding.albums, 190, 104, true);
        HelperResizer.setSize(this.binding.artist, 190, 104, true);
        HelperResizer.setSize(this.binding.genres, 190, 104, true);
        HelperResizer.setSize(this.binding.playlist, 190, 104, true);
    }


}
