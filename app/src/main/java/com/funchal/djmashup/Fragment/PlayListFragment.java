package com.funchal.djmashup.Fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.funchal.djmashup.databinding.NewPlaylistDialogBinding;
import com.funchal.djmashup.databinding.PlaylistFragmentBinding;
import com.funchal.djmashup.Adapter.PlayList_Adapter;
import com.funchal.djmashup.Model.Playlist;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import es.dmoral.toasty.Toasty;
import java.util.ArrayList;


public class PlayListFragment extends Fragment {
    PlaylistFragmentBinding binding;
    ArrayList<Playlist> playlists = new ArrayList<>();

    @Override 
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        PlaylistFragmentBinding inflate = PlaylistFragmentBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        inflate.add.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                PlayListFragment.this.showDialog();
            }
        });
        setPlayList();
        HelperResizer.getheightandwidth(getContext());
        HelperResizer.setSize(this.binding.add, 151, 151, true);
        HelperResizer.setSize(this.binding.nomusic, 644, 693, true);
        return this.binding.getRoot();
    }

    public void showDialog() {
        final Dialog dialog = new Dialog(getContext());
        final NewPlaylistDialogBinding inflate = NewPlaylistDialogBinding.inflate(getLayoutInflater());
        dialog.setContentView(inflate.getRoot());
        dialog.show();
        dialog.getWindow().setLayout(-1, -1);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        HelperResizer.getheightandwidth(getContext());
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
                    Toasty.error(PlayListFragment.this.getContext(), "Enter Your PlayList Name", 0).show();
                    return;
                }
                new ArrayList();
                ArrayList<Playlist> loadData = MyUtils.loadData(PlayListFragment.this.getContext());
                if (loadData == null || loadData.isEmpty()) {
                    PlayListFragment.this.playlists.add(new Playlist(obj, null));
                } else {
                    PlayListFragment.this.playlists.add(new Playlist(obj, null));
                    PlayListFragment.this.playlists.addAll(loadData);
                }
                MyUtils.saveData(PlayListFragment.this.getContext(), PlayListFragment.this.playlists);
                PlayListFragment.this.setPlayList();
                dialog.dismiss();
                PlayListFragment.this.playlists.clear();
                Context context = PlayListFragment.this.getContext();
                Toasty.success(context, (CharSequence) ("Created " + obj + " Playlist"), 0, true).show();
            }
        });
    }

    public void setPlayList() {
        new ArrayList();
        ArrayList<Playlist> loadData = MyUtils.loadData(getContext());
        if (loadData == null || loadData.isEmpty()) {
            this.binding.nomusic.setVisibility(View.VISIBLE);
            return;
        }
        this.binding.nomusic.setVisibility(View.GONE);
        PlayList_Adapter playList_Adapter = new PlayList_Adapter(getContext(), loadData);
        this.binding.playlistrclv.setLayoutManager(new LinearLayoutManager(getContext()));
        this.binding.playlistrclv.setAdapter(playList_Adapter);
    }
}
