package com.funchal.djmashup.Adapter;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.funchal.djmashup.databinding.AlbumRowBinding;
import com.funchal.djmashup.Activity.Single_Catagory;
import com.funchal.djmashup.Utils.HelperResizer;
import java.util.ArrayList;


public class Albums_Adapter extends RecyclerView.Adapter<Albums_Adapter.albumholder> {
    Context context;
    String key;
    ArrayList<String> list;
    private long mLastClickTime = 0;
    ArrayList<Integer> numberlist;

    public Albums_Adapter(Context context, ArrayList<String> arrayList, ArrayList<Integer> arrayList2, String str) {
        this.context = context;
        this.list = arrayList;
        this.numberlist = arrayList2;
        this.key = str;
    }

    @Override 
    public albumholder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new albumholder(AlbumRowBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void onBindViewHolder(albumholder albumholderVar, int i) {
        albumholderVar.binding.album.setText(this.list.get(i));
        albumholderVar.binding.album.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        albumholderVar.binding.album.setSelected(true);
        TextView textView = albumholderVar.binding.songs;
        textView.setText(this.numberlist.get(i) + " songs");
        albumholderVar.itemView.setOnClickListener(new AnonymousClass1(i));
    }

    
    
    
    public class AnonymousClass1 implements View.OnClickListener {
        final  int val$position;

        AnonymousClass1(int i) {
            this.val$position = i;
        }

        @Override 
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - Albums_Adapter.this.mLastClickTime >= 2000) {
                Albums_Adapter.this.mLastClickTime = SystemClock.elapsedRealtime();
                HelperResizer.show = false;

                    Intent intent2 = new Intent(Albums_Adapter.this.context, Single_Catagory.class);
                    intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent2.putExtra("name", Albums_Adapter.this.list.get(this.val$position));
                    intent2.putExtra("key", Albums_Adapter.this.key);
                    Albums_Adapter.this.context.startActivity(intent2);

            }
        }
    }

    @Override 
    public int getItemCount() {
        return this.list.size();
    }

    
    public class albumholder extends RecyclerView.ViewHolder {
        AlbumRowBinding binding;

        public albumholder(AlbumRowBinding albumRowBinding) {
            super(albumRowBinding.getRoot());
            this.binding = albumRowBinding;
            HelperResizer.getheightandwidth(Albums_Adapter.this.context);
            HelperResizer.setSize(this.binding.mainlay, 300, 300, true);
            HelperResizer.setSize(this.binding.musicimg, 116, 116, true);
        }
    }
}
