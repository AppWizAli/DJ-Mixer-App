package com.funchal.djmashup.AudioViews;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

import com.funchal.djmashup.R;


public class WaveformView extends View {
    private Paint mBorderLinePaint;
    private GestureDetector mGestureDetector;
    private Paint mGridPaint;
    private float mInitialScaleSpan;
    private WaveformListener mListener;
    private int mNumZoomLevels;
    private Paint mPlaybackLinePaint;
    private int mSampleRate;
    private int mSamplesPerFrame;
    private ScaleGestureDetector mScaleGestureDetector;
    private Paint mSelectedLinePaint;
    private Paint mTimecodePaint;
    private Paint mUnselectedBkgndLinePaint;
    private Paint mUnselectedLinePaint;
    private double[] mZoomFactorByZoomLevel;
    private int mZoomLevel;
    private boolean isDrawBorder = true;
    private SoundFile mSoundFile = null;
    private int[] mLenByZoomLevel = null;
    private double[][] mValuesByZoomLevel = null;
    private int[] mHeightsAtThisZoomLevel = null;
    private int mOffset = 0;
    private int mPlaybackPos = -1;
    private int mSelectionStart = 0;
    private int mSelectionEnd = 0;
    private float mDensity = 1.0f;
    private boolean mInitialized = false;

    
    public interface WaveformListener {
        void waveformDraw();

        void waveformFling(float f);

        void waveformTouchEnd();

        void waveformTouchMove(float f);

        void waveformTouchStart(float f);

        void waveformZoomIn();

        void waveformZoomOut();
    }

    public boolean isDrawBorder() {
        return this.isDrawBorder;
    }

    public void setIsDrawBorder(boolean z) {
        this.isDrawBorder = z;
    }

    public WaveformView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setFocusable(false);
        Resources resources = getResources();
        Paint paint = new Paint();
        this.mGridPaint = paint;
        paint.setAntiAlias(false);
        this.mGridPaint.setColor(resources.getColor(R.color.colorGridLine));
        Paint paint2 = new Paint();
        this.mSelectedLinePaint = paint2;
        paint2.setAntiAlias(false);
        this.mSelectedLinePaint.setColor(resources.getColor(R.color.waveformSelected));
        Paint paint3 = new Paint();
        this.mUnselectedLinePaint = paint3;
        paint3.setAntiAlias(false);
        this.mUnselectedLinePaint.setColor(resources.getColor(R.color.select));
        Paint paint4 = new Paint();
        this.mUnselectedBkgndLinePaint = paint4;
        paint4.setAntiAlias(false);
        this.mUnselectedBkgndLinePaint.setColor(resources.getColor(R.color.waveformUnselectedBackground));
        Paint paint5 = new Paint();
        this.mBorderLinePaint = paint5;
        paint5.setAntiAlias(true);
        this.mBorderLinePaint.setStrokeWidth(6.0f);
        this.mBorderLinePaint.setPathEffect(new DashPathEffect(new float[]{3.0f, 2.0f}, 0.0f));
        Paint paint6 = new Paint();
        this.mPlaybackLinePaint = paint6;
        paint6.setAntiAlias(false);
        this.mPlaybackLinePaint.setStrokeWidth(3.0f);
        this.mPlaybackLinePaint.setColor(resources.getColor(R.color.colorPlaybackIndicator));
        Paint paint7 = new Paint();
        this.mTimecodePaint = paint7;
        paint7.setTextSize(12.0f);
        this.mTimecodePaint.setAntiAlias(true);
        this.mTimecodePaint.setColor(resources.getColor(R.color.colorTimeCode));
        this.mTimecodePaint.setShadowLayer(2.0f, 1.0f, 1.0f, resources.getColor(R.color.colorTimeCodeShadow));
        this.mGestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { 
            @Override 
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                WaveformView.this.mListener.waveformFling(f);
                return true;
            }
        });
        this.mScaleGestureDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { 
            @Override 
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                Log.v("Ringdroid", "ScaleBegin " + scaleGestureDetector.getCurrentSpanX());
                WaveformView.this.mInitialScaleSpan = Math.abs(scaleGestureDetector.getCurrentSpanX());
                return true;
            }

            @Override 
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float abs = Math.abs(scaleGestureDetector.getCurrentSpanX());
                Log.v("Ringdroid", "Scale " + (abs - WaveformView.this.mInitialScaleSpan));
                if (abs - WaveformView.this.mInitialScaleSpan > 40.0f) {
                    WaveformView.this.mListener.waveformZoomIn();
                    WaveformView.this.mInitialScaleSpan = abs;
                }
                if (abs - WaveformView.this.mInitialScaleSpan >= -40.0f) {
                    return true;
                }
                WaveformView.this.mListener.waveformZoomOut();
                WaveformView.this.mInitialScaleSpan = abs;
                return true;
            }

            @Override 
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
                Log.v("Ringdroid", "ScaleEnd " + scaleGestureDetector.getCurrentSpanX());
            }
        });
    }

    @Override 
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mScaleGestureDetector.onTouchEvent(motionEvent);
        if (this.mGestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mListener.waveformTouchStart(motionEvent.getX());
        } else if (action == 1) {
            this.mListener.waveformTouchEnd();
        } else if (action == 2) {
            this.mListener.waveformTouchMove(motionEvent.getX());
        }
        return true;
    }

    public boolean hasSoundFile() {
        return this.mSoundFile != null;
    }

    public void setSoundFile(SoundFile soundFile) {
        this.mSoundFile = soundFile;
        this.mSampleRate = soundFile.getSampleRate();
        this.mSamplesPerFrame = this.mSoundFile.getSamplesPerFrame();
        computeDoublesForAllZoomLevels();
        this.mHeightsAtThisZoomLevel = null;
    }

    public boolean isInitialized() {
        return this.mInitialized;
    }

    public int getZoomLevel() {
        return this.mZoomLevel;
    }

    public void setZoomLevel(int i) {
        while (this.mZoomLevel > i) {
            zoomIn();
        }
        while (this.mZoomLevel < i) {
            zoomOut();
        }
    }

    public boolean canZoomIn() {
        return this.mZoomLevel > 0;
    }

    public void zoomIn() {
        if (canZoomIn()) {
            this.mZoomLevel--;
            this.mSelectionStart *= 2;
            this.mSelectionEnd *= 2;
            this.mHeightsAtThisZoomLevel = null;
            int measuredWidth = ((this.mOffset + (getMeasuredWidth() / 2)) * 2) - (getMeasuredWidth() / 2);
            this.mOffset = measuredWidth;
            if (measuredWidth < 0) {
                this.mOffset = 0;
            }
            invalidate();
        }
    }

    public boolean canZoomOut() {
        return this.mZoomLevel < this.mNumZoomLevels - 1;
    }

    public void zoomOut() {
        if (canZoomOut()) {
            this.mZoomLevel++;
            this.mSelectionStart /= 2;
            this.mSelectionEnd /= 2;
            int measuredWidth = ((this.mOffset + (getMeasuredWidth() / 2)) / 2) - (getMeasuredWidth() / 2);
            this.mOffset = measuredWidth;
            if (measuredWidth < 0) {
                this.mOffset = 0;
            }
            this.mHeightsAtThisZoomLevel = null;
            invalidate();
        }
    }

    public int maxPos() {
        return this.mLenByZoomLevel[this.mZoomLevel];
    }

    public int secondsToFrames(double d) {
        return (int) ((((d * 1.0d) * this.mSampleRate) / this.mSamplesPerFrame) + 0.5d);
    }

    public int secondsToPixels(double d) {
        return (int) ((((this.mZoomFactorByZoomLevel[this.mZoomLevel] * d) * this.mSampleRate) / this.mSamplesPerFrame) + 0.5d);
    }

    public double pixelsToSeconds(int i) {
        return (i * this.mSamplesPerFrame) / (this.mSampleRate * this.mZoomFactorByZoomLevel[this.mZoomLevel]);
    }

    public int millisecsToPixels(int i) {
        return (int) (((((i * 1.0d) * this.mSampleRate) * this.mZoomFactorByZoomLevel[this.mZoomLevel]) / (this.mSamplesPerFrame * 1000.0d)) + 0.5d);
    }

    public int pixelsToMillisecs(int i) {
        return (int) (((i * (this.mSamplesPerFrame * 1000.0d)) / (this.mSampleRate * this.mZoomFactorByZoomLevel[this.mZoomLevel])) + 0.5d);
    }

    public void setParameters(int i, int i2, int i3) {
        this.mSelectionStart = i;
        this.mSelectionEnd = i2;
        this.mOffset = i3;
    }

    public int getStart() {
        return this.mSelectionStart;
    }

    public int getEnd() {
        return this.mSelectionEnd;
    }

    public int getOffset() {
        return this.mOffset;
    }

    public void setPlayback(int i) {
        this.mPlaybackPos = i;
    }

    public void setListener(WaveformListener waveformListener) {
        this.mListener = waveformListener;
    }

    public void recomputeHeights(float f) {
        this.mHeightsAtThisZoomLevel = null;
        this.mDensity = f;
        this.mTimecodePaint.setTextSize((int) (f * 12.0f));
        invalidate();
    }

    protected void drawWaveformLine(Canvas canvas, int i, int i2, int i3, Paint paint) {
        float f = i;
        canvas.drawLine(f, i2, f, i3, paint);
    }

    @Override 
    protected void onDraw(Canvas canvas) {
        Paint paint;
        super.onDraw(canvas);
        if (this.mSoundFile != null) {
            if (this.mHeightsAtThisZoomLevel == null) {
                computeIntsForThisZoomLevel();
            }
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int i = this.mOffset;
            int length = this.mHeightsAtThisZoomLevel.length - i;
            int i2 = measuredHeight / 2;
            int i3 = length > measuredWidth ? measuredWidth : length;
            double pixelsToSeconds = pixelsToSeconds(1);
            boolean z = pixelsToSeconds > 0.02d;
            double d = this.mOffset * pixelsToSeconds;
            int i4 = (int) d;
            int i5 = 0;
            while (i5 < i3) {
                i5++;
                d += pixelsToSeconds;
                int i6 = (int) d;
                if (i6 != i4) {
                    if (!z || i6 % 5 == 0) {
                        float f = i5;
                        canvas.drawLine(f, 0.0f, f, measuredHeight, this.mGridPaint);
                    }
                    i4 = i6;
                }
            }
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = i7 + i;
                if (i8 < this.mSelectionStart || i8 >= this.mSelectionEnd) {
                    drawWaveformLine(canvas, i7, 0, measuredHeight, this.mUnselectedBkgndLinePaint);
                    paint = this.mUnselectedLinePaint;
                } else {
                    paint = this.mSelectedLinePaint;
                }
                Paint paint2 = paint;
                int[] iArr = this.mHeightsAtThisZoomLevel;
                drawWaveformLine(canvas, i7, i2 - iArr[i8], i2 + 1 + iArr[i8], paint2);
                if (i8 == this.mPlaybackPos) {
                    float f2 = i7;
                    canvas.drawLine(f2, 0.0f, f2, measuredHeight, this.mPlaybackLinePaint);
                }
            }
            while (i3 < measuredWidth) {
                drawWaveformLine(canvas, i3, 0, measuredHeight, this.mUnselectedBkgndLinePaint);
                i3++;
            }
            if (isDrawBorder()) {
                int i9 = this.mSelectionStart;
                int i10 = this.mOffset;
                float f3 = (i9 - i10) + 0.5f;
                float f4 = measuredHeight;
                canvas.drawLine((i9 - i10) + 0.5f, 0.0f, f3, f4, this.mBorderLinePaint);
                int i11 = this.mSelectionEnd;
                int i12 = this.mOffset;
                canvas.drawLine((i11 - i12) + 0.5f, 0.0f, (i11 - i12) + 0.5f, f4, this.mBorderLinePaint);
            }
            WaveformListener waveformListener = this.mListener;
            if (waveformListener != null) {
                waveformListener.waveformDraw();
            }
        }
    }

    private void computeDoublesForAllZoomLevels() {
        int i;
        int i2 = 0;
        int numFrames = this.mSoundFile.getNumFrames();
        int[] frameGains = this.mSoundFile.getFrameGains();
        double[] dArr = new double[numFrames];
        if (numFrames == 1) {
            dArr[0] = frameGains[0];
        } else if (numFrames == 2) {
            dArr[0] = frameGains[0];
            dArr[1] = frameGains[1];
        } else if (numFrames > 2) {
            dArr[0] = (frameGains[0] / 2.0d) + (frameGains[1] / 2.0d);
            int i3 = 1;
            while (true) {
                i = numFrames - 1;
                if (i3 >= i) {
                    break;
                }
                dArr[i3] = (frameGains[i3 - 1] / 3.0d) + (frameGains[i3] / 3.0d) + (frameGains[i2] / 3.0d);
                i3++;
            }
            dArr[i] = (frameGains[numFrames - 2] / 2.0d) + (frameGains[i] / 2.0d);
        }
        double d = 1.0d;
        for (int i4 = 0; i4 < numFrames; i4++) {
            if (dArr[i4] > d) {
                d = dArr[i4];
            }
        }
        double d2 = d > 255.0d ? 255.0d / d : 1.0d;
        int[] iArr = new int[256];
        double d3 = 0.0d;
        for (int i5 = 0; i5 < numFrames; i5++) {
            int i6 = (int) (dArr[i5] * d2);
            if (i6 < 0) {
                i6 = 0;
            }
            if (i6 > 255) {
                i6 = 255;
            }
            double d4 = i6;
            if (d4 > d3) {
                d3 = d4;
            }
            iArr[i6] = iArr[i6] + 1;
        }
        int i7 = 0;
        double d5 = 0.0d;
        while (d5 < 255.0d && i7 < numFrames / 20) {
            i7 += iArr[(int) d5];
            d5 += 1.0d;
        }
        double d6 = d3;
        int i8 = 0;
        while (d6 > 2.0d && i8 < numFrames / 100) {
            i8 += iArr[(int) d6];
            d6 -= 1.0d;
        }
        double[] dArr2 = new double[numFrames];
        double d7 = d6 - d5;
        for (int i9 = 0; i9 < numFrames; i9++) {
            double d8 = ((dArr[i9] * d2) - d5) / d7;
            if (d8 < 0.0d) {
                d8 = 0.0d;
            }
            if (d8 > 1.0d) {
                d8 = 1.0d;
            }
            dArr2[i9] = d8 * d8;
        }
        this.mNumZoomLevels = 5;
        int[] iArr2 = new int[5];
        this.mLenByZoomLevel = iArr2;
        double[] dArr3 = new double[5];
        this.mZoomFactorByZoomLevel = dArr3;
        double[][] dArr4 = new double[5][];
        this.mValuesByZoomLevel = dArr4;
        char c = 0;
        iArr2[0] = numFrames * 2;
        dArr3[0] = 2.0d;
        dArr4[0] = new double[iArr2[0]];
        if (numFrames > 0) {
            dArr4[0][0] = dArr2[0] * 0.5d;
            dArr4[0][1] = dArr2[0];
        }
        int i10 = 1;
        while (i10 < numFrames) {
            double[][] dArr5 = this.mValuesByZoomLevel;
            int i11 = i10 * 2;
            dArr5[c][i11] = (dArr2[i10 - 1] + dArr2[i10]) * 0.5d;
            dArr5[c][i11 + 1] = dArr2[i10];
            i10++;
            c = 0;
        }
        int[] iArr3 = this.mLenByZoomLevel;
        iArr3[1] = numFrames;
        this.mValuesByZoomLevel[1] = new double[iArr3[1]];
        this.mZoomFactorByZoomLevel[1] = 1.0d;
        for (int i12 = 0; i12 < this.mLenByZoomLevel[1]; i12++) {
            this.mValuesByZoomLevel[1][i12] = dArr2[i12];
        }
        for (int i13 = 2; i13 < 5; i13++) {
            int[] iArr4 = this.mLenByZoomLevel;
            int i14 = i13 - 1;
            iArr4[i13] = iArr4[i14] / 2;
            this.mValuesByZoomLevel[i13] = new double[iArr4[i13]];
            double[] dArr6 = this.mZoomFactorByZoomLevel;
            dArr6[i13] = dArr6[i14] / 2.0d;
            for (int i15 = 0; i15 < this.mLenByZoomLevel[i13]; i15++) {
                double[][] dArr7 = this.mValuesByZoomLevel;
                int i16 = i15 * 2;
                dArr7[i13][i15] = (dArr7[i14][i16] + dArr7[i14][i16 + 1]) * 0.5d;
            }
        }
        if (numFrames > 5000) {
            this.mZoomLevel = 3;
        } else if (numFrames > 1000) {
            this.mZoomLevel = 2;
        } else if (numFrames > 300) {
            this.mZoomLevel = 1;
        } else {
            this.mZoomLevel = 0;
        }
        this.mInitialized = true;
    }

    private void computeIntsForThisZoomLevel() {
        int measuredHeight = (getMeasuredHeight() / 2) - 1;
        this.mHeightsAtThisZoomLevel = new int[this.mLenByZoomLevel[this.mZoomLevel]];
        int i = 0;
        while (true) {
            int[] iArr = this.mLenByZoomLevel;
            int i2 = this.mZoomLevel;
            if (i < iArr[i2]) {
                this.mHeightsAtThisZoomLevel[i] = (int) (this.mValuesByZoomLevel[i2][i] * measuredHeight);
                i++;
            } else {
                return;
            }
        }
    }
}
