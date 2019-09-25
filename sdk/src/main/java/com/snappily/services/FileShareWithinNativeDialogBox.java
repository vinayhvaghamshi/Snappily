package com.snappily.services;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.StrictMode;

import java.io.File;

public class FileShareWithinNativeDialogBox {
    public void ShareWithinCreatedVideoFromSnappily(Context context, String fileName, String filePath) {
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
        sharingIntent.setType("image/jpeg");
        sharingIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        sharingIntent.putExtra(Intent.EXTRA_TITLE, "Made with Snappily");
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, "Snappily pro video magic editor, Download from Google play store. https://play.google.com/store/apps/details?id=com.reload.snappily");
        sharingIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(new File(filePath)));
        sharingIntent.putExtra(Intent.EXTRA_TEXT, "Made with Snappily \n Snappily pro video magic editor,\n Download from Google play store. https://play.google.com/store/apps/details?id=com.reload.snappily");
        context.startActivity(Intent.createChooser(sharingIntent, "Share with"));
    }
}
