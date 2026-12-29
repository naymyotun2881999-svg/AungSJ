package com.aungsj;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("AUNG SJ MAIN MENU");
        tv.setTextColor(0xFFFF0000);
        tv.setTextSize(28);
        setContentView(tv);
    }
}