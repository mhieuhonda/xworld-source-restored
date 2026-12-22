package com.sharp.photopicker.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.share.internal.ShareConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class OtherUtils {
    private static String bytesToHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static File createFile(Context context) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return new File(context.getCacheDir(), String.valueOf(new Date().getTime()) + ".jpg");
        }
        return new File(Environment.getExternalStorageDirectory() + File.separator + String.valueOf(new Date().getTime()) + ".jpg");
    }

    public static int dip2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Bitmap flip(Bitmap bitmap, boolean z10, boolean z11) {
        Matrix matrix = new Matrix();
        matrix.preScale(z10 ? -1.0f : 1.0f, z11 ? -1.0f : 1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static String formatResourceString(Context context, int i10, Object... objArr) {
        String string = context.getResources().getString(i10);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return String.format(string, objArr);
    }

    public static int getAppVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return 1;
        }
    }

    public static File getDiskCacheDir(Context context, String str) {
        File externalCacheDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalCacheDir() : context.getCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        return new File(externalCacheDir.getPath() + File.separator + str);
    }

    public static final int getHeightInDp(Context context) {
        return px2dip(context, context.getResources().getDisplayMetrics().heightPixels);
    }

    public static final int getHeightInPx(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static Uri getImageContentUri(Context context, File file) {
        String absolutePath = file.getAbsolutePath();
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_data=? ", new String[]{absolutePath}, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            if (!file.exists()) {
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", absolutePath);
            return context.getContentResolver().insert(uri, contentValues);
        }
        int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
        return Uri.withAppendedPath(Uri.parse("content://media/external/images/media"), "" + i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap getThumbVideo(android.content.Context r3, android.net.Uri r4) throws java.lang.Throwable {
        /*
            r0 = 0
            android.media.MediaMetadataRetriever r1 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r1.<init>()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r1.setDataSource(r3, r4)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            r3 = 1000(0x3e8, double:4.94E-321)
            r2 = 2
            android.graphics.Bitmap r0 = r1.getFrameAtTime(r3, r2)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
        L10:
            r1.release()     // Catch: java.io.IOException -> L14
            goto L28
        L14:
            r3 = move-exception
            r3.printStackTrace()
            goto L28
        L19:
            r3 = move-exception
            r0 = r1
            goto L29
        L1c:
            r3 = move-exception
            goto L22
        L1e:
            r3 = move-exception
            goto L29
        L20:
            r3 = move-exception
            r1 = r0
        L22:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L28
            goto L10
        L28:
            return r0
        L29:
            if (r0 == 0) goto L33
            r0.release()     // Catch: java.io.IOException -> L2f
            goto L33
        L2f:
            r4 = move-exception
            r4.printStackTrace()
        L33:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sharp.photopicker.utils.OtherUtils.getThumbVideo(android.content.Context, android.net.Uri):android.graphics.Bitmap");
    }

    public static Bitmap getVideoThumbnail(Context context, Uri uri) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        int columnIndex;
        Cursor cursor = null;
        thumbnail = null;
        Bitmap thumbnail = null;
        if (!isMediaUri(uri)) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            cursorQuery = contentResolver.query(uri, new String[]{"_id"}, null, null, null);
            try {
                if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_id")) >= 0) {
                    thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, cursorQuery.getLong(columnIndex), 1, null);
                }
                cursorQuery.close();
                return thumbnail;
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            } catch (Throwable th3) {
                th2 = th3;
                cursor = cursorQuery;
                if (cursor == null) {
                    throw th2;
                }
                cursor.close();
                throw th2;
            }
        } catch (Exception unused2) {
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public static final int getWidthInDp(Context context) {
        return px2dip(context, context.getResources().getDisplayMetrics().widthPixels);
    }

    public static final int getWidthInPx(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static String hashKeyForDisk(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return bytesToHexString(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    public static boolean isExternalStorageAvailable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static boolean isMediaUri(Uri uri) {
        return ShareConstants.WEB_DIALOG_PARAM_MEDIA.equalsIgnoreCase(uri.getAuthority());
    }

    public static boolean isVideo(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "video/mp4".equalsIgnoreCase(str);
    }

    public static Bitmap modifyOrientation(Bitmap bitmap, String str) throws IOException {
        int attributeInt = new ExifInterface(str).getAttributeInt(o5.a.TAG_ORIENTATION, 1);
        return attributeInt != 2 ? attributeInt != 3 ? attributeInt != 4 ? attributeInt != 6 ? attributeInt != 8 ? bitmap : rotate(bitmap, 270.0f) : rotate(bitmap, 90.0f) : flip(bitmap, false, true) : rotate(bitmap, 180.0f) : flip(bitmap, true, false);
    }

    public static int px2dip(Context context, float f10) {
        return (int) ((f10 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Bitmap resizeScaledBitmap(Bitmap bitmap, int i10, int i11) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMin = Math.min(i10 / width, i11 / height);
        return fMin >= 1.0f ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) (width * fMin), (int) (height * fMin), true);
    }

    public static Bitmap rotate(Bitmap bitmap, float f10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static String secToTime(int i10) {
        int i11;
        if (i10 <= 0) {
            return "00:00";
        }
        int i12 = 0;
        if (i10 >= 3600) {
            i11 = i10 / 3600;
            i10 %= 3600;
        } else {
            i11 = 0;
        }
        if (i10 >= 60) {
            i12 = i10 / 60;
            i10 %= 60;
        }
        if (i11 <= 0) {
            return timeFormat(i12) + ":" + timeFormat(i10);
        }
        return timeFormat(i11) + ":" + timeFormat(i12) + ":" + timeFormat(i10);
    }

    public static String timeFormat(int i10) {
        if (i10 < 0 || i10 >= 10) {
            return "" + i10;
        }
        return AppEventsConstants.EVENT_PARAM_VALUE_NO + Integer.toString(i10);
    }

    public static Bitmap modifyOrientation(Bitmap bitmap, Uri uri, ContentResolver contentResolver) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                b.a();
                int attributeInt = a.a(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getAttributeInt(o5.a.TAG_ORIENTATION, 1);
                if (attributeInt == 2) {
                    return flip(bitmap, true, false);
                }
                if (attributeInt == 3) {
                    return rotate(bitmap, 180.0f);
                }
                if (attributeInt == 4) {
                    return flip(bitmap, false, true);
                }
                if (attributeInt == 6) {
                    return rotate(bitmap, 90.0f);
                }
                if (attributeInt == 8) {
                    return rotate(bitmap, 270.0f);
                }
            }
            return bitmap;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }
}
