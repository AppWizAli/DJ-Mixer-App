package com.funchal.djmashup.Adapter;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.funchal.djmashup.R;
import com.funchal.djmashup.databinding.PlaylistRowBinding;
import com.funchal.djmashup.Interface.PlayListClick;
import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.Model.Playlist;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import java.util.ArrayList;


public class AddToPlaylist_Adapter extends RecyclerView.Adapter<AddToPlaylist_Adapter.addHolder> {
    AudioModel audioModel;
    Context context;
    private long mLastClickTime = 0;
    PlayListClick playListClick;
    ArrayList<Playlist> playlists;

    public AddToPlaylist_Adapter(Context context, ArrayList<Playlist> arrayList, AudioModel audioModel, PlayListClick playListClick) {
        this.context = context;
        this.playlists = arrayList;
        this.audioModel = audioModel;
        this.playListClick = playListClick;
    }

    @Override 
    public addHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new addHolder(PlaylistRowBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void onBindViewHolder(addHolder addholder, final int i) {
        addholder.binding.name.setText(this.playlists.get(i).getName());
        addholder.binding.name.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        addholder.itemView.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (SystemClock.elapsedRealtime() - AddToPlaylist_Adapter.this.mLastClickTime >= 2000) {
                    AddToPlaylist_Adapter.this.mLastClickTime = SystemClock.elapsedRealtime();
                    new ArrayList();
                    ArrayList<AudioModel> arrayList = new ArrayList<>();
                    ArrayList<Playlist> loadData = MyUtils.loadData(AddToPlaylist_Adapter.this.context);
                    for (int i2 = 0; i2 < AddToPlaylist_Adapter.this.playlists.size(); i2++) {
                        if (loadData.get(i2).getName().equals(AddToPlaylist_Adapter.this.playlists.get(i).getName())) {
                            if (loadData.get(i2).getAudioModelList() == null || loadData.get(i2).getAudioModelList().isEmpty()) {
                                arrayList.add(AddToPlaylist_Adapter.this.audioModel);
                            } else {
                                arrayList.add(AddToPlaylist_Adapter.this.audioModel);
                                arrayList.addAll(loadData.get(i2).getAudioModelList());
                            }
                            loadData.get(i2).setAudioModelList(arrayList);
                            MyUtils.saveData(AddToPlaylist_Adapter.this.context, loadData);
                            AddToPlaylist_Adapter.this.playListClick.Added();
                            return;
                        }
                    }
                }
            }
        });
    }

    @Override 
    public int getItemCount() {
        return this.playlists.size();
    }

    
    public class addHolder extends RecyclerView.ViewHolder {
        PlaylistRowBinding binding;

        public addHolder(PlaylistRowBinding grwinftPlaylistRowBinding) {
            super(grwinftPlaylistRowBinding.getRoot());
            this.binding = grwinftPlaylistRowBinding;
            grwinftPlaylistRowBinding.music.setVisibility(View.GONE);
            HelperResizer.getheightandwidth(AddToPlaylist_Adapter.this.context);
            HelperResizer.setSize(this.binding.mainlay, 657, 115, true);
            this.binding.mainlay.setBackgroundResource(R.drawable.play_list_box);
            this.binding.devider.setVisibility(View.GONE);
        }
    }
}
