package com.funchal.djmashup.Adapter;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.funchal.djmashup.R;

import com.funchal.djmashup.databinding.AddSongToPlaylistDialogBinding;
import com.funchal.djmashup.databinding.AllSongRowBinding;
import com.funchal.djmashup.databinding.NewPlaylistDialogBinding;
import com.funchal.djmashup.databinding.RemoveFromListDialogBinding;
import com.funchal.djmashup.Activity.Beat_Music;
import com.funchal.djmashup.Activity.DJ_Mixer;
import com.funchal.djmashup.Activity.SelectMusic;
import com.funchal.djmashup.Activity.Single_Catagory;
import com.funchal.djmashup.Activity.Splash_Screen;
import com.funchal.djmashup.Interface.PlayListClick;
import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.Model.Playlist;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;

import es.dmoral.toasty.Toasty;
import java.io.File;
import java.util.ArrayList;
import java.util.List;


public class All_Rclv_Adapter extends RecyclerView.Adapter<All_Rclv_Adapter.allholder> {
    public List<AudioModel> audioList;
    Context context;
    String key;
    int pos;
    ArrayList<Playlist> playlists = new ArrayList<>();
    private long mLastClickTime = 0;

    public All_Rclv_Adapter(Context context, List<AudioModel> list, String str) {
        this.context = context;
        this.audioList = list;
        this.key = str;
    }

    @Override 
    public allholder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new allholder(AllSongRowBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    @Override 
    public int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override 
    public long getItemId(int i) {
        return super.getItemId(i);
    }

    public void onBindViewHolder(final allholder allholderVar, final int i) {
        allholderVar.allRclvRowBinding.songName.setText(this.audioList.get(i).getaName());
        allholderVar.allRclvRowBinding.album.setText(this.audioList.get(i).getaAlbum());
        allholderVar.allRclvRowBinding.duration.setText(MyUtils.getDuration(new File(this.audioList.get(i).getaPath())));
        allholderVar.allRclvRowBinding.more.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - All_Rclv_Adapter.this.mLastClickTime >= 2000) {
                    All_Rclv_Adapter.this.mLastClickTime = SystemClock.elapsedRealtime();
                    All_Rclv_Adapter.this.pos = i;
                    All_Rclv_Adapter all_Rclv_Adapter = All_Rclv_Adapter.this;
                    all_Rclv_Adapter.showpopup(allholderVar, all_Rclv_Adapter.audioList.get(i));
                }
            }
        });
        allholderVar.itemView.setOnClickListener(new AnonymousClass2(i));
    }

    
    
    
    public class AnonymousClass2 implements View.OnClickListener {
        final  int val$position;

        AnonymousClass2(int i) {
            this.val$position = i;
        }

        @Override 
        public void onClick(View view) {
            if (!All_Rclv_Adapter.this.key.equals("")) {
                SelectMusic.isback = true;
            }
            if (SelectMusic.key == null || SelectMusic.key.isEmpty()) {
                Beat_Music.audioModel = All_Rclv_Adapter.this.audioList.get(this.val$position);
                Beat_Music.isChange = true;
            } else if (SelectMusic.key.equals("musicA")) {
                DJ_Mixer.audioModelA = All_Rclv_Adapter.this.audioList.get(this.val$position);
                DJ_Mixer.isChangeA = true;
            } else if (SelectMusic.key.equals("musicB")) {
                DJ_Mixer.audioModelB = All_Rclv_Adapter.this.audioList.get(this.val$position);
                DJ_Mixer.isChangeB = true;
            }
            if (Splash_Screen.isShowInterestialSplash.equalsIgnoreCase("0")) {
                if (HelperResizer.show) {
                        ((Activity) All_Rclv_Adapter.this.context).onBackPressed();

                } else {
                    ((Activity) All_Rclv_Adapter.this.context).onBackPressed();
                }
            } else if (!HelperResizer.show) {
                    ((Activity) All_Rclv_Adapter.this.context).onBackPressed();

            } else {
                ((Activity) All_Rclv_Adapter.this.context).onBackPressed();
            }
        }
    }

    @Override 
    public int getItemCount() {
        return this.audioList.size();
    }

    
    public class allholder extends RecyclerView.ViewHolder {
        AllSongRowBinding allRclvRowBinding;

        public allholder(AllSongRowBinding allSongRowBinding) {
            super(allSongRowBinding.getRoot());
            this.allRclvRowBinding = allSongRowBinding;
            HelperResizer.getheightandwidth(All_Rclv_Adapter.this.context);
            HelperResizer.setSize(this.allRclvRowBinding.mainbg, 920, 190, true);
            HelperResizer.setSize(this.allRclvRowBinding.musicImg, 116, 116, true);
        }
    }

    public void showpopup(allholder allholderVar, final AudioModel audioModel) {
        int i;
        int i2;
        LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (this.key.equals("playlist")) {
            i2 = 600;
            i = 200;
        } else {
            i2 = 400;
            i = 100;
        }
        View inflate = layoutInflater.inflate(R.layout.add_playlist_popup, (ViewGroup) null);
        final PopupWindow popupWindow = new PopupWindow(inflate, i2, i, true);
        TextView textView = (TextView) inflate.findViewById(R.id.remove);
        ((TextView) inflate.findViewById(R.id.add)).setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                All_Rclv_Adapter.this.showDialog(audioModel);
                popupWindow.dismiss();
            }
        });
        if (this.key.equals("playlist")) {
            textView.setVisibility(View.VISIBLE);
        } else {
            textView.setVisibility(View.GONE);
        }
        textView.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                All_Rclv_Adapter.this.showRemoveDialog(audioModel);
                popupWindow.dismiss();
            }
        });
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) this.context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int[] iArr = new int[2];
        allholderVar.allRclvRowBinding.more.getLocationOnScreen(iArr);
        int i3 = displayMetrics.heightPixels - iArr[1];
        Log.d("TAG", "showPopupWindow:distance  " + i3);
        if (i3 > 100) {
            popupWindow.showAsDropDown(allholderVar.allRclvRowBinding.more, 0, 0, GravityCompat.END);
        } else {
            popupWindow.showAsDropDown(allholderVar.allRclvRowBinding.more, 0, 0, GravityCompat.START);
        }
    }

    public void showDialog(AudioModel audioModel) {
        final Dialog dialog = new Dialog(this.context);
        AddSongToPlaylistDialogBinding inflate = AddSongToPlaylistDialogBinding.inflate((LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE));
        dialog.setContentView(inflate.getRoot());
        dialog.show();
        dialog.getWindow().setLayout(-1, -1);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        HelperResizer.getheightandwidth(this.context);
        HelperResizer.setWidth(this.context, inflate.mainbg, 743);
        HelperResizer.setSize(inflate.newplaylist, 657, 115, true);
        inflate.newplaylist.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                All_Rclv_Adapter.this.showNewDialog();
                dialog.dismiss();
            }
        });
        new ArrayList();
        ArrayList<Playlist> loadData = MyUtils.loadData(this.context);
        if (loadData != null && !loadData.isEmpty()) {
            inflate.playlistRclv.setLayoutManager(new LinearLayoutManager(this.context));
            inflate.playlistRclv.setAdapter(new AddToPlaylist_Adapter(this.context, loadData, audioModel, new PlayListClick() { 
                @Override 
                public void Added() {
                    dialog.dismiss();
                    Toasty.success(All_Rclv_Adapter.this.context, (CharSequence) "Added Successfully", 0, true).show();
                }
            }));
        }
    }

    public void showNewDialog() {
        final Dialog dialog = new Dialog(this.context);
        final NewPlaylistDialogBinding inflate = NewPlaylistDialogBinding.inflate((LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE));
        dialog.setContentView(inflate.getRoot());
        dialog.show();
        dialog.getWindow().setLayout(-1, -1);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        HelperResizer.getheightandwidth(this.context);
        HelperResizer.setSize(inflate.mainlay, 743, 502, true);
        HelperResizer.setSize(inflate.name, 657, 117, true);
        HelperResizer.setSize(inflate.cancle, 282, 114, true);
        HelperResizer.setSize(inflate.create, 282, 114, true);
        inflate.cancle.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.create.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                String obj = inflate.name.getText().toString();
                if (obj == null || obj.isEmpty()) {
                    Toasty.error(All_Rclv_Adapter.this.context, "Enter Your PlayList Name", 0).show();
                    return;
                }
                new ArrayList();
                ArrayList<Playlist> loadData = MyUtils.loadData(All_Rclv_Adapter.this.context);
                if (loadData == null || loadData.isEmpty()) {
                    All_Rclv_Adapter.this.playlists.add(new Playlist(obj, null));
                } else {
                    All_Rclv_Adapter.this.playlists.add(new Playlist(obj, null));
                    All_Rclv_Adapter.this.playlists.addAll(loadData);
                }
                MyUtils.saveData(All_Rclv_Adapter.this.context, All_Rclv_Adapter.this.playlists);
                dialog.dismiss();
                All_Rclv_Adapter.this.playlists.clear();
                Context context = All_Rclv_Adapter.this.context;
                Toasty.success(context, (CharSequence) ("Created " + obj + " Playlist"), 0, true).show();
            }
        });
    }

    public void showRemoveDialog(final AudioModel audioModel) {
        final Dialog dialog = new Dialog(this.context);
        RemoveFromListDialogBinding inflate = RemoveFromListDialogBinding.inflate((LayoutInflater) this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE));
        dialog.setContentView(inflate.getRoot());
        dialog.show();
        dialog.getWindow().setLayout(-1, -1);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        dialog.setCanceledOnTouchOutside(false);
        HelperResizer.getheightandwidth(this.context);
        HelperResizer.setSize(inflate.mainbg, 743, 502, true);
        HelperResizer.setSize(inflate.cancle, 282, 116, true);
        HelperResizer.setSize(inflate.reove, 282, 116, true);
        inflate.name.setText(audioModel.getaName());
        inflate.cancle.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.reove.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                new ArrayList();
                new ArrayList();
                ArrayList<Playlist> loadData = MyUtils.loadData(All_Rclv_Adapter.this.context);
                for (int i = 0; i < loadData.size(); i++) {
                    if (loadData.get(i).getName().equals(Single_Catagory.plalist)) {
                        ArrayList<AudioModel> audioModelList = loadData.get(i).getAudioModelList();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= audioModelList.size()) {
                                break;
                            } else if (audioModelList.get(i2).getaName().equals(audioModel.getaName())) {
                                audioModelList.remove(i2);
                                break;
                            } else {
                                i2++;
                            }
                        }
                        loadData.get(i).setAudioModelList(audioModelList);
                    }
                }
                MyUtils.saveData(All_Rclv_Adapter.this.context, loadData);
                All_Rclv_Adapter.this.audioList.remove(audioModel);
                All_Rclv_Adapter.this.notifyDataSetChanged();
                Toasty.success(All_Rclv_Adapter.this.context, (CharSequence) "Removed Successfully", 0, true).show();
                dialog.dismiss();
            }
        });
    }
}
