package com.funchal.djmashup.Adapter;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

import com.funchal.djmashup.databinding.CreationRowBinding;
import com.funchal.djmashup.Activity.Ringtone;
import com.funchal.djmashup.Interface.CreationClick;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import java.io.File;
import java.util.ArrayList;


public class CreationAdapter extends RecyclerView.Adapter<CreationAdapter.creationHolder> {
    Context context;
    CreationClick creationClick;
    ArrayList<File> creationList;
    int pos = -1;
    private long mLastClickTime = 0;

    public CreationAdapter(Context context, ArrayList<File> arrayList, CreationClick creationClick) {
        this.context = context;
        this.creationList = arrayList;
        this.creationClick = creationClick;
    }

    @Override 
    public creationHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new creationHolder(CreationRowBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void onBindViewHolder(creationHolder creationholder, int i) {
        creationholder.binding.fileName.setText(this.creationList.get(i).getName());
        creationholder.binding.duration.setText(MyUtils.getDuration(new File(this.creationList.get(i).getPath())));
        creationholder.itemView.setOnClickListener(new AnonymousClass1(i));
    }

    
    
    
    public class AnonymousClass1 implements View.OnClickListener {
        final  int val$position;

        AnonymousClass1(int i) {
            this.val$position = i;
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - CreationAdapter.this.mLastClickTime >= 2000) {
                CreationAdapter.this.mLastClickTime = SystemClock.elapsedRealtime();
                HelperResizer.show = true;
                    Intent intent2 = new Intent(CreationAdapter.this.context, Ringtone.class);
                    intent2.putExtra("path", CreationAdapter.this.creationList.get(this.val$position).toString());
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    CreationAdapter.this.context.startActivity(intent2);

            }
        }
    }

    @Override 
    public int getItemCount() {
        return this.creationList.size();
    }

    
    public class creationHolder extends RecyclerView.ViewHolder {
        CreationRowBinding binding;

        public creationHolder(CreationRowBinding creationRowBinding) {
            super(creationRowBinding.getRoot());
            this.binding = creationRowBinding;
            HelperResizer.getheightandwidth(CreationAdapter.this.context);
            HelperResizer.setSize(this.binding.mainbg, 920, 180, true);
            HelperResizer.setSize(this.binding.musicImg, 116, 116, true);
        }
    }
}
