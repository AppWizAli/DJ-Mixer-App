package com.funchal.djmashup.Service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.audiofx.Equalizer;
import android.media.audiofx.LoudnessEnhancer;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;

import java.util.Calendar;


public class VolumeBoosterService extends Service {
    private static AlarmManager alarmManager = null;
    public static int amId = 0;
    private static Calendar calendar = null;
    private static Context context = null;
    private static Equalizer equalizer = null;
    private static boolean init = false;
    private static LoudnessEnhancer loudness = null;
    public static int mpId = 0;
    private static SharedPreferences mySettings = null;
    private static boolean useEQ = true;

    @Override 
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override 
    public void onDestroy() {
    }

    public static void init(Context context2, int i, int i2) {
        context = context2;
        if (!init) {
            alarmManager = (AlarmManager) context2.getSystemService(Context.ALARM_SERVICE);
            boolean z = false;
            mySettings = context.getSharedPreferences("VATSpkPro", 0);
            calendar = Calendar.getInstance();
            if (Build.VERSION.SDK_INT < 19) {
                z = true;
            }
            useEQ = z;
            if (z) {
                equalizer = getEqualizer();
            } else {
                loudness = getLoudnessEnhancer(i, i2);
            }
        }
        mpId = i;
        amId = i2;
    }

    @Override 
    public void onCreate() {
        init(this, mpId, amId);
    }

    @Override 
    public void onStart(Intent intent, int i) {
        checkBoost(mySettings.getInt("boost", 0));
    }

    @Override 
    public int onStartCommand(Intent intent, int i, int i2) {
        checkBoost(mySettings.getInt("boost", 0));
        return Service.START_STICKY;
    }

    private static void checkBoost(int i) {
        if (i > 0) {
            if (useEQ) {
                boostEqualizer(i);
            } else {
                boostLoudness(i);
            }
            setNextUpdate();
        } else if (useEQ) {
            Equalizer equalizer2 = equalizer;
            if (equalizer2 != null) {
                equalizer2.setEnabled(false);
                equalizer.release();
                equalizer = null;
            }
        } else {
            LoudnessEnhancer loudnessEnhancer = loudness;
            if (loudnessEnhancer != null) {
                loudnessEnhancer.setEnabled(false);
                loudness.release();
                loudness = null;
            }
        }
    }

    private static void setNextUpdate() {
        try {
            PendingIntent service = PendingIntent.getService(context.getApplicationContext(), 0, new Intent(context.getApplicationContext(), VolumeBoosterService.class), 0);
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.add(13, 5);
            alarmManager.set(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), service);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static LoudnessEnhancer getLoudnessEnhancer(int i, int i2) {
        try {
            return new LoudnessEnhancer(i);
        } catch (Exception e) {
            Log.d("TAG", "getLoudnessEnhancer: ");
            e.printStackTrace();
            return new LoudnessEnhancer(i2);
        }
    }

    public static Equalizer getEqualizer() {
        try {
            return new Equalizer(Integer.MAX_VALUE, 0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void boostEqualizer(int i) {
        if (equalizer == null) {
            equalizer = getEqualizer();
        }
        Equalizer equalizer2 = equalizer;
        if (equalizer2 != null) {
            try {
                float f = (i / 100.0f) * equalizer2.getBandLevelRange()[1];
                short numberOfBands = equalizer.getNumberOfBands();
                for (short s = 0; s < numberOfBands; s = (short) (s + 1)) {
                    equalizer.setBandLevel(s, (short) f);
                }
                equalizer.setEnabled(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void boostLoudness(int i) {
        float f = (i / 100.0f) * 8000.0f;
        if (loudness == null) {
            loudness = getLoudnessEnhancer(mpId, amId);
        }
        if (loudness != null) {
            try {
                Log.d("TAG", "boostLoudness: " + f);
                loudness.setTargetGain((int) f);
                loudness.setEnabled(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
