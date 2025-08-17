package com.funchal.djmashup.Adapter;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

import com.funchal.djmashup.databinding.MusicCutterRowBinding;
import com.funchal.djmashup.Activity.Music_Cutter;
import com.funchal.djmashup.Model.AudioModel;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import java.io.File;
import java.util.List;


public class MusicCutterAdapter extends RecyclerView.Adapter<MusicCutterAdapter.musicHoder> {
    List<AudioModel> audioList;
    Activity context;
    private long mLastClickTime = 0;

    public MusicCutterAdapter(Activity activity, List<AudioModel> list) {
        this.context = activity;
        this.audioList = list;
    }

    @Override 
    public musicHoder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new musicHoder(MusicCutterRowBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void onBindViewHolder(musicHoder musichoder, int i) {
        musichoder.binding.name.setText(this.audioList.get(i).getaName());
        musichoder.binding.album.setText(this.audioList.get(i).getaAlbum());
        musichoder.binding.duration.setText(MyUtils.getDuration(new File(this.audioList.get(i).getaPath())));
        musichoder.itemView.setOnClickListener(new AnonymousClass1(i));
    }

    
    
    
    public class AnonymousClass1 implements View.OnClickListener {
        final  int val$position;

        AnonymousClass1(int i) {
            this.val$position = i;
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - MusicCutterAdapter.this.mLastClickTime >= 2000) {
                MusicCutterAdapter.this.mLastClickTime = SystemClock.elapsedRealtime();

                    Intent intent2 = new Intent(MusicCutterAdapter.this.context, Music_Cutter.class);
                    intent2.putExtra("mp", MusicCutterAdapter.this.audioList.get(this.val$position).getaPath());
                    MusicCutterAdapter.this.context.startActivityForResult(intent2, 111);
                MusicCutterAdapter.this.context.finish();
                MusicCutterAdapter.this.context.overridePendingTransition(0, 0);
            }
        }
    }

    @Override 
    public int getItemCount() {
        return this.audioList.size();
    }

    
    public class musicHoder extends RecyclerView.ViewHolder {
        MusicCutterRowBinding binding;

        public musicHoder(MusicCutterRowBinding grwinftMusicCutterRowBinding) {
            super(grwinftMusicCutterRowBinding.getRoot());
            this.binding = grwinftMusicCutterRowBinding;
            HelperResizer.getheightandwidth(MusicCutterAdapter.this.context);
            HelperResizer.setSize(this.binding.mainLay, 920, 190, true);
            HelperResizer.setSize(this.binding.musicImg, 116, 116, true);
        }
    }
}
