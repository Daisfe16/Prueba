package com.example.prueba;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class ModoAvionRecibido extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        Toast.makeText(context,"Usted ha activado el modo avion",Toast.LENGTH_LONG).show();
        boolean c = intent.getBooleanExtra("state",false);
        if(c){
            Intent i = new Intent(Intent.ACTION_CALL);
            i.setData(Uri.parse("tel:2664553747"));
            i.addFlags(FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(i);

        }
    }

}
