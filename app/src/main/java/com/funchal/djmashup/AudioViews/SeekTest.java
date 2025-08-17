package com.funchal.djmashup.AudioViews;

import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.util.Date;
import java.util.Random;


public class SeekTest {
    public static final String PREF_SEEK_TEST_DATE = "seek_test_date";
    public static final String PREF_SEEK_TEST_RESULT = "seek_test_result";
    private static byte[] SILENCE_MP3_FRAME = {-1, -5, 16, -60, 0, 3, -127, -12, 1, 38, 96, 0, 64, 32, 89, Byte.MIN_VALUE, 35, 72, 0, 9, 116, 0, 1, 18, 3, -1, -1, -1, -1, -2, -97, 99, -65, -47, 122, 63, 93, 1, -1, -1, -1, -1, -2, -115, -83, 108, 49, 66, -61, 2, -57, 12, 9, -122, -125, -88, 122, 58, 104, 76, 65, 77, 69, 51, 46, 57, 56, 46, 50, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    static long after;
    static long before;


   public static boolean CanSeekAccurately(SharedPreferences prefs) {
        Log.i("Ringdroid", "Running CanSeekAccurately");
        boolean result = false;

        result = prefs.getBoolean(PREF_SEEK_TEST_RESULT, false);
        long testDate = prefs.getLong(PREF_SEEK_TEST_DATE, 0);
        long now = (new Date()).getTime();
        long oneWeekMS = 1000 * 60 * 60 * 24 * 7;

        if (now - testDate < oneWeekMS) {
            Log.i("Ringdroid", "Fast MP3 seek result cached: " + result);
            return result;
        }

        String filename = "/sdcard/silence" + new Random().nextLong() + ".mp3";
        File file = new File(filename);
        boolean ok = false;
        try {
            RandomAccessFile f = new RandomAccessFile(file, "r");
        } catch (Exception e) {
            
            ok = true;
        }

        if (!ok) {
            Log.i("Ringdroid", "Couldn't find temporary filename");
            return false;
        }

        Log.i("Ringdroid", "Writing " + filename);

        try {
            file.createNewFile();
        } catch (Exception e) {
            
            Log.i("Ringdroid", "Couldn't output for writing");
            return false;
        }

        try {
            FileOutputStream out = new FileOutputStream(file);
            for (int i = 0; i < 80; i++) {
                out.write(SILENCE_MP3_FRAME, 0, SILENCE_MP3_FRAME.length);
            }
        } catch (Exception e) {
            Log.i("Ringdroid", "Couldn't write temp silence file");
            try {
                file.delete();
            } catch (Exception e2) {
            }
            return false;
        }

        try {
            Log.i("Ringdroid", "File written, starting to play");
            MediaPlayer player = new MediaPlayer();
            player.setAudioStreamType(AudioManager.STREAM_MUSIC);
            FileInputStream subsetInputStream = new FileInputStream(filename);
            long start = 70 * SILENCE_MP3_FRAME.length;
            long len = 10 * SILENCE_MP3_FRAME.length;
            player.setDataSource(subsetInputStream.getFD(),
                    start,
                    len);
            Log.i("Ringdroid", "Preparing");
            player.prepare();
            before = 0;
            after = 0;
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                public synchronized void onCompletion(MediaPlayer arg0) {
                    Log.i("Ringdroid", "Got callback");
                    after = System.currentTimeMillis();
                }
            });

            Log.i("Ringdroid", "Starting");
            player.start();

            for (int i = 0; i < 200 && before == 0; i++) {
                if (player.getCurrentPosition() > 0) {
                    Log.i("Ringdroid", "Started playing after " + (i * 10) +
                            " ms");
                    before = System.currentTimeMillis();
                }
                Thread.sleep(10);
            }
            if (before == 0) {
                Log.i("Ringdroid", "Never started playing.");
                Log.i("Ringdroid", "Fast MP3 seek disabled by default");
                try {
                    file.delete();
                } catch (Exception e2) {
                }

                SharedPreferences.Editor prefsEditor = prefs.edit();
                prefsEditor.putLong(PREF_SEEK_TEST_DATE, now);
                prefsEditor.putBoolean(PREF_SEEK_TEST_RESULT, result);
                prefsEditor.commit();

                return false;
            }

            Log.i("Ringdroid", "Sleeping");
            for (int i = 0; i < 300 && after == 0; i++) {
                Log.i("Ringdroid", "Pos: " + player.getCurrentPosition());
                Thread.sleep(10);
            }

            Log.i("Ringdroid", "Result: " + before + ", " + after);

            if (after > before && after < before + 2000) {
                long delta = after > before ? after - before : -1;
                Log.i("Ringdroid", "Fast MP3 seek enabled: " + delta);
                result = true;
            } else {
                Log.i("Ringdroid", "Fast MP3 seek disabled");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.i("Ringdroid", "Couldn't play: " + e.toString());
            Log.i("Ringdroid", "Fast MP3 seek disabled by default");
            try {
                file.delete();
            } catch (Exception e2) {
            }

            SharedPreferences.Editor prefsEditor = prefs.edit();
            prefsEditor.putLong(PREF_SEEK_TEST_DATE, now);
            prefsEditor.putBoolean(PREF_SEEK_TEST_RESULT, result);
            prefsEditor.commit();

            return false;
        }

        SharedPreferences.Editor prefsEditor = prefs.edit();
        prefsEditor.putLong(PREF_SEEK_TEST_DATE, now);
        prefsEditor.putBoolean(PREF_SEEK_TEST_RESULT, result);
        prefsEditor.commit();

        try {
            file.delete();
        } catch (Exception e) {
        }

        return result;
    }
}
