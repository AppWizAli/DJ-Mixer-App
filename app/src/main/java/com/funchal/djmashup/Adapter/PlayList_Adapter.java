package com.funchal.djmashup.Adapter;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

import com.funchal.djmashup.databinding.PlaylistRowBinding;
import com.funchal.djmashup.Activity.Single_Catagory;
import com.funchal.djmashup.Model.Playlist;
import com.funchal.djmashup.Utils.HelperResizer;
import java.util.ArrayList;


public class PlayList_Adapter extends RecyclerView.Adapter<PlayList_Adapter.Myholder> {
    public static Playlist playlist;
    Context context;
    private long mLastClickTime = 0;
    ArrayList<Playlist> playlists;

    public PlayList_Adapter(Context context, ArrayList<Playlist> arrayList) {
        this.context = context;
        this.playlists = arrayList;
    }

    @Override 
    public Myholder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new Myholder(PlaylistRowBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    
    
    
    public class AnonymousClass1 implements View.OnClickListener {
        final  int val$position;

        AnonymousClass1(int i) {
            this.val$position = i;
        }

        @Override 
        public void onClick(View view) {
            PlayList_Adapter.playlist = PlayList_Adapter.this.playlists.get(this.val$position);
            if (SystemClock.elapsedRealtime() - PlayList_Adapter.this.mLastClickTime >= 2000) {
                PlayList_Adapter.this.mLastClickTime = SystemClock.elapsedRealtime();
                    Intent intent2 = new Intent(PlayList_Adapter.this.context, Single_Catagory.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("name", PlayList_Adapter.this.playlists.get(this.val$position).getName());
                    intent2.putExtra("key", "playlist");
                    PlayList_Adapter.this.context.startActivity(intent2);

            }
        }
    }

    public void onBindViewHolder(Myholder myholder, int i) {
        myholder.binding.name.setText(this.playlists.get(i).getName());
        myholder.itemView.setOnClickListener(new AnonymousClass1(i));
    }

    @Override 
    public int getItemCount() {
        return this.playlists.size();
    }

    
    public class Myholder extends RecyclerView.ViewHolder {
        PlaylistRowBinding binding;

        public Myholder(PlaylistRowBinding grwinftPlaylistRowBinding) {
            super(grwinftPlaylistRowBinding.getRoot());
            this.binding = grwinftPlaylistRowBinding;
            HelperResizer.getheightandwidth(PlayList_Adapter.this.context);
            HelperResizer.setSize(this.binding.mainlay, 920, 150, true);
            HelperResizer.setSize(this.binding.music, 116, 116, true);
        }
    }
}
