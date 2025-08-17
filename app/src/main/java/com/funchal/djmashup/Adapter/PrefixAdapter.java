package com.funchal.djmashup.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

import com.funchal.djmashup.databinding.PrefixRowBinding;
import com.funchal.djmashup.Interface.PrefixClick;


public class PrefixAdapter extends RecyclerView.Adapter<PrefixAdapter.prefixHolder> {
    Context context;
    String[] list;
    PrefixClick prefixClick;

    public PrefixAdapter(Context context, String[] strArr, PrefixClick prefixClick) {
        this.context = context;
        this.list = strArr;
        this.prefixClick = prefixClick;
    }

    @Override 
    public prefixHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new prefixHolder(PrefixRowBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void onBindViewHolder(prefixHolder prefixholder, final int i) {
        prefixholder.binding.name.setText(this.list[i]);
        prefixholder.itemView.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                PrefixAdapter.this.prefixClick.onClick(PrefixAdapter.this.list[i]);
            }
        });
    }

    @Override 
    public int getItemCount() {
        return this.list.length;
    }

    
    public class prefixHolder extends RecyclerView.ViewHolder {
        PrefixRowBinding binding;

        public prefixHolder(PrefixRowBinding prefixRowBinding) {
            super(prefixRowBinding.getRoot());
            this.binding = prefixRowBinding;
        }
    }
}
