package com.example.broadcastreceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;

public class PowerReceiver extends BroadcastReceiver {
    private TextView textView;

    public PowerReceiver(TextView tv) {
        this.textView = tv;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();

        if (Intent.ACTION_POWER_CONNECTED.equals(action)) {
            textView.setText("Power Connected ⚡");
            Toast.makeText(context, "Charger Connected", Toast.LENGTH_SHORT).show();
        } else if (Intent.ACTION_POWER_DISCONNECTED.equals(action)) {
            textView.setText("Power Disconnected ❌");
            Toast.makeText(context, "Charger Disconnected", Toast.LENGTH_SHORT).show();
        }
    }

}
