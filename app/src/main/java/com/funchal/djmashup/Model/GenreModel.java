package com.funchal.djmashup.Model;


public class GenreModel {
    String album;
    String genre;
    String size;

    public GenreModel(String str, String str2, String str3) {
        this.album = str;
        this.genre = str2;
        this.size = str3;
    }

    public GenreModel() {
    }

    public String getSize() {
        return this.size;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public String getAlbum() {
        return this.album;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public String getGenre() {
        return this.genre;
    }

    public void setGenre(String str) {
        this.genre = str;
    }
}
