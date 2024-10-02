package com.example.a1127;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {



    @Override
    public void onReceive(Context context, Intent intent) {
        // TODO: This method is called when the BroadcastReceiver is receiving
        // an Intent broadcast.
//        throw new UnsupportedOperationException("Not yet implemented");

        if (intent.getAction().equals(Intent.ACTION_BOOT_COMPLETED)) {
            Toast.makeText(context,"Toast", Toast.LENGTH_LONG).show();
//            Intent intent01 = new Intent(context,MainActivity.class);
//            intent01.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK
//            | Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            context.startActivity(intent01);

            Intent intent02 = new Intent(context, MyService.class);
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                context.startService(intent02);
            }
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.O) {
                context.startForegroundService(intent02);
            }
        }
        if(intent.getAction().equals(Intent.ACTION_SCREEN_ON)){
            Toast.makeText(context,"SCREEN ON",Toast.LENGTH_LONG).show();
        }

    }

}