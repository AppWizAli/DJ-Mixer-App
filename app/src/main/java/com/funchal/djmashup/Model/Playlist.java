package com.funchal.djmashup.Model;

import java.util.ArrayList;


public class Playlist {
    ArrayList<AudioModel> audioModelList;
    String name;

    public Playlist(String str, ArrayList<AudioModel> arrayList) {
        this.name = str;
        this.audioModelList = arrayList;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public ArrayList<AudioModel> getAudioModelList() {
        return this.audioModelList;
    }

    public void setAudioModelList(ArrayList<AudioModel> arrayList) {
        this.audioModelList = arrayList;
    }
}
