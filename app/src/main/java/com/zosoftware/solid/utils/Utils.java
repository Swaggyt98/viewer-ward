package com.zosoftware.solid.utils;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

public class Utils {
    private static String TAG  = " solideapp ";

    public static void toastinfo(Context context, String info) {
        Toast.makeText(context,info,Toast.LENGTH_SHORT).show();
        Log.d(TAG, "debug: " + info);
    }
    public static void loginfo(String info) {
        Log.d(TAG, "debug: " + info);
    }
}
