package com.funchal.djmashup.AudioViews;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import com.funchal.djmashup.R;

import java.util.Random;


public class VuMeterView extends View {
    @SuppressWarnings("unused")
    public static final String LOG_TAG = "VuMeterView";

    public static final int DEFAULT_NUMBER_BLOCK = 3;
    public static final int DEFAULT_NUMBER_RANDOM_VALUES = 10;
    public static final int DEFAULT_BLOCK_SPACING = 20;
    public static final int DEFAULT_SPEED = 10;
    public static final int DEFAULT_STOP_SIZE = 30;
    public static final boolean DEFAULT_START_OFF = false;
    public static final int FPS = 60;

    public static final int STATE_PAUSE = 0;
    public static final int STATE_STOP = 1;
    public static final int STATE_PLAYING = 2;

    private int mColor;
    private int mBlockNumber;
    private float mBlockSpacing;
    private int mSpeed;
    private float mStopSize;

    private Paint mPaint = new Paint();
    private Random mRandom = new Random();

    private int mState;

    
    private int mBlockWidth;
    private int mDrawPass;
    private int mBlockPass;
    private int mContentHeight;
    private int mContentWidth;
    private int mPaddingLeft;
    private int mPaddingTop;
    private int mPaddingRight;
    private int mPaddingBottom;
    private int mLeft;
    private int mTop;
    private int mRight;
    private float[][] mBlockValues;
    private Dynamics[] mDestinationValues;

    public VuMeterView(Context context) {
        super(context);
        init(null, 0);
    }

    public VuMeterView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs, 0);
    }

    public VuMeterView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(attrs, defStyle);
    }

    private void init(AttributeSet attrs, int defStyle) {
        
        final TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.vumeter_VuMeterView, defStyle, 0);
        mColor = a.getColor(R.styleable.vumeter_VuMeterView_vumeter_backgroundColor, Color.BLACK);
        mBlockNumber = a.getInt(R.styleable.vumeter_VuMeterView_vumeter_blockNumber, DEFAULT_NUMBER_BLOCK);
        mBlockSpacing = a.getDimension(R.styleable.vumeter_VuMeterView_vumeter_blockSpacing, DEFAULT_BLOCK_SPACING);
        mSpeed = a.getInt(R.styleable.vumeter_VuMeterView_vumeter_speed, DEFAULT_SPEED);
        mStopSize = a.getDimension(R.styleable.vumeter_VuMeterView_vumeter_stopSize, DEFAULT_STOP_SIZE);
        boolean startOff = a.getBoolean(R.styleable.vumeter_VuMeterView_vumeter_startOff, DEFAULT_START_OFF);
        a.recycle();

        
        initialiseCollections();
        mPaint.setColor(mColor);

        if(startOff){
            mState = STATE_PAUSE;
        } else {
            mState = STATE_PLAYING;
        }

        mDrawPass = mBlockPass = mContentHeight = mContentWidth = mPaddingLeft = mPaddingTop = mLeft = mTop =
                mPaddingRight = mPaddingBottom = mRight = 0;

    }

    @SuppressLint("DrawAllocation")
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        mPaddingLeft = getPaddingLeft();
        mPaddingTop = getPaddingTop();
        mPaddingRight = getPaddingRight();
        mPaddingBottom = getPaddingBottom();

        mContentWidth = getWidth() - mPaddingLeft - mPaddingRight;
        mContentHeight = getHeight() - mPaddingTop - mPaddingBottom;

        if (mBlockWidth == 0) {
            mBlockWidth = (int) ((mContentWidth - (mBlockNumber - 1) * mBlockSpacing) / mBlockNumber);

            
            if(mState == STATE_PAUSE){
                int stopSize = (int) (mContentHeight - mStopSize);
                for (int i = 0; i < mBlockNumber; i++) {
                    mDestinationValues[i] = new Dynamics(mSpeed, stopSize);
                    mDestinationValues[i].setAtRest(true);
                }
            }
        }


        mBlockPass = 0;
        for (mBlockPass = 0; mBlockPass < mBlockNumber; mBlockPass++) {

            mLeft = mPaddingLeft + mBlockPass * mBlockWidth;

            
            mLeft += mBlockSpacing * mBlockPass;

            mRight = mLeft + mBlockWidth;

            if (mDestinationValues[mBlockPass] == null) {
                pickNewDynamics(mContentHeight, mContentHeight * mBlockValues[mBlockPass][mDrawPass]);
            }

            if (mDestinationValues[mBlockPass].isAtRest() && mState == STATE_PLAYING) {
                changeDynamicsTarget(mBlockPass, mContentHeight * mBlockValues[mBlockPass][mDrawPass]);
            } else if(mState != STATE_PAUSE){
                mDestinationValues[mBlockPass].update();
            }

            mTop = mPaddingTop + (int) (mDestinationValues[mBlockPass].getPosition());

            canvas.drawRect(
                    mLeft,
                    mTop,
                    mRight,
                    mContentHeight,
                    mPaint);
        }

        this.postInvalidateDelayed(1000 / FPS);
    }

    
    private void updateRandomValues() {
        for (int i = 0; i < mBlockNumber; i++) {
            for (int j = 0; j < DEFAULT_NUMBER_RANDOM_VALUES; j++) {
                mBlockValues[i][j] = mRandom.nextFloat();
                if (mBlockValues[i][j] < 0.1) {
                    mBlockValues[i][j] = 0.1f;
                }
            }
        }
    }

    
    private void pickNewDynamics(int max, float position) {
        mDestinationValues[mBlockPass] = new Dynamics(mSpeed, position);
        incrementAndGetDrawPass();
        mDestinationValues[mBlockPass].setTargetPosition(max * mBlockValues[mBlockPass][mDrawPass]);
    }

    
    private void changeDynamicsTarget(int block, float target) {
        incrementAndGetDrawPass();
        mDestinationValues[block].setTargetPosition(target);
    }

    
    private int incrementAndGetDrawPass() {
        mDrawPass++;
        if (mDrawPass >= DEFAULT_NUMBER_RANDOM_VALUES) {
            mDrawPass = 0;
        }
        return mDrawPass;
    }

    private void initialiseCollections(){
        mBlockValues = new float[mBlockNumber][DEFAULT_NUMBER_RANDOM_VALUES];
        mDestinationValues = new Dynamics[mBlockNumber];

        updateRandomValues();
    }

    
    public int getColor() {
        return mColor;
    }

    
    public void setColor(int color) {
        mColor = color;
        mPaint.setColor(mColor);
    }

    
    @SuppressWarnings("unused")
    public int getBlockNumber() {
        return mBlockNumber;
    }

    
    @SuppressWarnings("unused")
    public void setBlockNumber(int blockNumber) {
        mBlockNumber = blockNumber;
        initialiseCollections();
        mBlockPass = 0;
        mBlockWidth = 0;
    }

    
    @SuppressWarnings("unused")
    public float getBlockSpacing() {
        return mBlockSpacing;
    }

    
    @SuppressWarnings("unused")
    public void setBlockSpacing(float blockSpacing) {
        mBlockSpacing = blockSpacing;
        mBlockWidth = 0;
    }

    
    public int getSpeed() {
        return mSpeed;
    }

    
    public void setSpeed(int speed) {
        mSpeed = speed;
    }

    
    public void pause(){
        mState = STATE_PAUSE;
    }

    
    public void stop(boolean withAnimation){
        if(mDestinationValues == null){
            initialiseCollections();
        }
        mState = STATE_STOP;
        int collapseSize = (int) (mContentHeight - mStopSize);

        
        if(mDestinationValues.length <= 0){
            return;
        }

        for(int i = 0; i < mBlockNumber; i++){
            if(mDestinationValues[i] == null){
                continue;
            }
            if(withAnimation){
                mDestinationValues[i].setTargetPosition(collapseSize);
            } else {
                mDestinationValues[i].setPosition(collapseSize);
            }
        }
    }

    
    public void resume(boolean withAnimation){
        if(mState == STATE_PAUSE){
            mState = STATE_PLAYING;
            return;
        }

        mState = STATE_PLAYING;

        if(!withAnimation){
            for(int i = 0; i < mBlockNumber; i++){
                mDestinationValues[i].setPosition(mContentHeight * mBlockValues[i][mDrawPass]);
                changeDynamicsTarget(i, mContentHeight * mBlockValues[i][mDrawPass]);
            }
        }
    }
}