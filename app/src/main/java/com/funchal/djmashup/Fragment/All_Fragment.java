package com.funchal.djmashup.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.funchal.djmashup.databinding.AlbumsFragmentBinding;
import com.funchal.djmashup.Activity.SelectMusic;
import com.funchal.djmashup.Adapter.All_Rclv_Adapter;


public class All_Fragment extends Fragment {
    AlbumsFragmentBinding binding;

    @Override 
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = AlbumsFragmentBinding.inflate(getLayoutInflater());
        All_Rclv_Adapter all_Rclv_Adapter = new All_Rclv_Adapter(getContext(), SelectMusic.list, "");
        this.binding.albumRclv.setLayoutManager(new LinearLayoutManager(getContext()));
        this.binding.albumRclv.setAdapter(all_Rclv_Adapter);
        return this.binding.getRoot();
    }
}
