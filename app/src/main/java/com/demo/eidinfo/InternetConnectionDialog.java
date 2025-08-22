package com.demo.eidinfo;

import android.app.AlertDialog;
import android.content.Context;

public class InternetConnectionDialog {
    public static void showNoInternetDialog(Context context) {
        new AlertDialog.Builder(context)
                .setTitle(R.string.internet_connection)
                .setMessage(R.string.internet_connection_msg)
                .setCancelable(false)  // Prevent closing without action
                .setPositiveButton("Okay", (dialog, which) -> {
                   // dialog.dismiss();
                   System.exit(0);
                    // Retry button clicked -> you can recall API or recheck
                    /*if (InternetConnection.checkConnection(context)) {
                        dialog.dismiss();
                    } else {
                        showNoInternetDialog(context); // show again until connected
                    }*/
                })
               /* .setNegativeButton("Close", (dialog, which) -> {
                    dialog.dismiss();
                })*/
                .show();
    }
}
