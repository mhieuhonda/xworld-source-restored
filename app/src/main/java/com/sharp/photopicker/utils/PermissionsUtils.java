package com.sharp.photopicker.utils;

import android.app.Activity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes3.dex */
public class PermissionsUtils {
    public static boolean checkCameraPermission(Activity activity) {
        boolean z10 = ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") == 0;
        if (!z10) {
            ActivityCompat.requestPermissions(activity, PermissionsConstant.PERMISSIONS_CAMERA, 1);
        }
        return z10;
    }

    public static boolean checkReadStoragePermission(Activity activity) {
        boolean z10 = ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") == 0;
        if (!z10) {
            ActivityCompat.requestPermissions(activity, PermissionsConstant.PERMISSIONS_EXTERNAL_READ, 2);
        }
        return z10;
    }

    public static boolean checkWriteStoragePermission(Activity activity) {
        boolean z10 = ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (!z10) {
            ActivityCompat.requestPermissions(activity, PermissionsConstant.PERMISSIONS_EXTERNAL_WRITE, 3);
        }
        return z10;
    }
}
