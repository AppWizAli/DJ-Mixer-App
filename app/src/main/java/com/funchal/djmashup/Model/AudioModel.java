package com.funchal.djmashup.Model;

import android.graphics.Bitmap;


public class AudioModel {
    String aAlbum;
    String aArtist;
    String aName;
    String aPath;
    Bitmap image;

    public Bitmap getImage() {
        return this.image;
    }

    public void setImage(Bitmap bitmap) {
        this.image = bitmap;
    }

    public AudioModel(String str, String str2, String str3, String str4, Bitmap bitmap) {
        this.aPath = str;
        this.aName = str2;
        this.aAlbum = str3;
        this.aArtist = str4;
        this.image = bitmap;
    }

    public String getaPath() {
        return this.aPath;
    }

    public void setaPath(String str) {
        this.aPath = str;
    }

    public String getaName() {
        return this.aName;
    }

    public void setaName(String str) {
        this.aName = str;
    }

    public String getaAlbum() {
        return this.aAlbum;
    }

    public void setaAlbum(String str) {
        this.aAlbum = str;
    }

    public String getaArtist() {
        return this.aArtist;
    }

    public void setaArtist(String str) {
        this.aArtist = str;
    }
}
