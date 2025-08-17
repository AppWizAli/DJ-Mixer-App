package com.funchal.djmashup.Activity;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

import com.funchal.djmashup.R;
import com.funchal.djmashup.Utils.HelperResizer;
import com.funchal.djmashup.Utils.MyUtils;
import com.funchal.djmashup.databinding.ActivityExitScreenBinding;

import es.dmoral.toasty.Toasty;


public class ExitScreen extends AppCompatActivity {
    ActivityExitScreenBinding binding;
    int rate;

    
    @Override 
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityExitScreenBinding inflate = ActivityExitScreenBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());
        resize();
        this.binding.exit.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                ExitScreen.this.finishAffinity();
            }
        });
        this.binding.one.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                ExitScreen.this.binding.one.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.two.setImageResource(R.drawable.star);
                ExitScreen.this.binding.three.setImageResource(R.drawable.star);
                ExitScreen.this.binding.four.setImageResource(R.drawable.star);
                ExitScreen.this.binding.five.setImageResource(R.drawable.star);
                ExitScreen.this.rate = 1;
            }
        });
        this.binding.two.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                ExitScreen.this.binding.one.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.two.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.three.setImageResource(R.drawable.star);
                ExitScreen.this.binding.four.setImageResource(R.drawable.star);
                ExitScreen.this.binding.five.setImageResource(R.drawable.star);
                ExitScreen.this.rate = 2;
            }
        });
        this.binding.three.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                ExitScreen.this.binding.one.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.two.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.three.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.four.setImageResource(R.drawable.star);
                ExitScreen.this.binding.five.setImageResource(R.drawable.star);
                ExitScreen.this.rate = 3;
            }
        });
        this.binding.four.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                ExitScreen.this.binding.one.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.two.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.three.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.four.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.five.setImageResource(R.drawable.star);
                ExitScreen.this.rate = 4;
            }
        });
        this.binding.five.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                ExitScreen.this.binding.one.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.two.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.three.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.four.setImageResource(R.drawable.star_fill);
                ExitScreen.this.binding.five.setImageResource(R.drawable.star_fill);
                ExitScreen.this.rate = 5;
            }
        });
        this.binding.later.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                ExitScreen.this.finishAffinity();
            }
        });
        this.binding.submit.setOnClickListener(new View.OnClickListener() { 
            @Override 
            public void onClick(View view) {
                if (ExitScreen.this.rate == 0) {
                    Toasty.info(ExitScreen.this.getApplicationContext(), "Please select rating", 0).show();
                    return;
                }
                if (ExitScreen.this.rate > 3) {
                    MyUtils.rate_app(ExitScreen.this);
                } else {
                    Intent intent = new Intent("android.intent.action.SEND");

                    intent.putExtra("android.intent.extra.TEXT", "Write Your Review Here.");
                    intent.setType("message/rfc822");
                    intent.setPackage("com.google.android.gm");
                    try {
                        ExitScreen.this.startActivity(Intent.createChooser(intent, "Send email using..."));
                    } catch (ActivityNotFoundException unused) {
                        Toasty.error(ExitScreen.this, "No email clients installed.", 0).show();
                    }
                }
                ExitScreen.this.binding.one.setImageResource(R.drawable.star);
                ExitScreen.this.binding.two.setImageResource(R.drawable.star);
                ExitScreen.this.binding.three.setImageResource(R.drawable.star);
                ExitScreen.this.binding.four.setImageResource(R.drawable.star);
                ExitScreen.this.binding.five.setImageResource(R.drawable.star);
                ExitScreen.this.rate = 0;
            }
        });
    }

    @Override 
    public void onBackPressed() {
        finish();
    }

    public void resize() {
        HelperResizer.FS(this);
        HelperResizer.getheightandwidth(this);
        HelperResizer.setSize(this.binding.exit, 673, 123, true);
        HelperResizer.setSize(this.binding.submit, 331, 118, true);
        HelperResizer.setSize(this.binding.later, 331, 118, true);
        HelperResizer.setSize(this.binding.one, 76, 72, true);
        HelperResizer.setSize(this.binding.two, 76, 72, true);
        HelperResizer.setSize(this.binding.three, 76, 72, true);
        HelperResizer.setSize(this.binding.four, 76, 72, true);
        HelperResizer.setSize(this.binding.five, 76, 72, true);
        HelperResizer.setSize(this.binding.rateLay, 1080, 530, true);
    }
}
