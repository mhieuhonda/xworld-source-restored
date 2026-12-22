package com.sharp.photopicker.utils;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ImageCaptureManager {
    private static final String CAPTURED_PHOTO_PATH_KEY = "mCurrentPhotoPath";
    public static final int REQUEST_TAKE_PHOTO = 1;
    private Context mContext;
    private Uri mCurrentPhotoUri;

    public ImageCaptureManager(Context context) {
        this.mContext = context;
    }

    private File createImageFile() throws IOException {
        String str = "JPEG_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date()) + ".jpg";
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        if (externalStoragePublicDirectory.exists() || externalStoragePublicDirectory.mkdir()) {
            return new File(externalStoragePublicDirectory, str);
        }
        Log.e("TAG", "Throwing Errors....");
        throw new IOException();
    }

    private Uri createImageUri() {
        return Environment.getExternalStorageState().equals("mounted") ? this.mContext.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues()) : this.mContext.getContentResolver().insert(MediaStore.Images.Media.INTERNAL_CONTENT_URI, new ContentValues());
    }

    public Intent dispatchTakePictureIntent() throws IOException {
        Uri uriFromFile;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(this.mContext.getPackageManager()) != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                uriFromFile = createImageUri();
            } else {
                File fileCreateImageFile = createImageFile();
                if (i10 >= 24) {
                    uriFromFile = FileProvider.getUriForFile(this.mContext.getApplicationContext(), this.mContext.getApplicationInfo().packageName + ".provider", fileCreateImageFile);
                } else {
                    uriFromFile = Uri.fromFile(fileCreateImageFile);
                }
            }
            this.mCurrentPhotoUri = uriFromFile;
            if (uriFromFile != null) {
                intent.putExtra("output", uriFromFile);
            }
        }
        return intent;
    }

    public void galleryAddPic() {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        Uri uri = this.mCurrentPhotoUri;
        if (uri == null) {
            return;
        }
        intent.setData(uri);
        this.mContext.sendBroadcast(intent);
    }

    public Uri getCurrentPhotoUri() {
        return this.mCurrentPhotoUri;
    }

    public void onRestoreInstanceState(Bundle bundle) {
        String string;
        if (bundle == null || !bundle.containsKey(CAPTURED_PHOTO_PATH_KEY) || (string = bundle.getString(CAPTURED_PHOTO_PATH_KEY)) == null) {
            return;
        }
        this.mCurrentPhotoUri = Uri.parse(string);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Uri uri;
        if (bundle == null || (uri = this.mCurrentPhotoUri) == null) {
            return;
        }
        bundle.putString(CAPTURED_PHOTO_PATH_KEY, uri.toString());
    }
}
