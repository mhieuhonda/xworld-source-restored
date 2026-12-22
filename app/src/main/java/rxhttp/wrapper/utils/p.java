package rxhttp.wrapper.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p {
    public static final String displayName(@NotNull Uri uri, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(uri.getScheme(), ShareInternalUtility.STAGING_PARAM)) {
            return uri.getLastPathSegment();
        }
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return getColumnValue(uri, contentResolver, "_display_name");
    }

    public static final String getColumnValue(@NotNull Uri uri, @NotNull ContentResolver contentResolver, @NotNull String columnName) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        Cursor cursorQuery = contentResolver.query(uri, new String[]{columnName}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            String string = cursor2.moveToFirst() ? cursor2.getString(0) : null;
            kotlin.io.b.closeFinally(cursor, null);
            return string;
        } finally {
        }
    }

    public static final long length(Uri uri, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return length(uri, contentResolver);
    }

    public static final Uri query(@NotNull Uri uri, @NotNull Context context, String str, String str2) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (z.startsWith$default(str2, "/", false, 2, null)) {
                str2 = str2.substring(1);
                Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
            }
            if (!z.endsWith$default(str2, "/", false, 2, null)) {
                str2 = str2 + '/';
            }
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_id"}, "relative_path=? AND _display_name=?", new String[]{str2, str}, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    Uri uriWithAppendedId = cursor2.moveToFirst() ? ContentUris.withAppendedId(uri, cursor2.getLong(0)) : null;
                    kotlin.io.b.closeFinally(cursor, null);
                    return uriWithAppendedId;
                } finally {
                }
            }
        }
        return null;
    }

    public static final long length(Uri uri, @NotNull ContentResolver contentResolver) throws IllegalAccessException, IOException, InvocationTargetException {
        long statSize;
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        if (uri == null) {
            return -1L;
        }
        if (Intrinsics.areEqual(uri.getScheme(), ShareInternalUtility.STAGING_PARAM)) {
            return new File(uri.getPath()).length();
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                } finally {
                }
            } else {
                statSize = -1;
            }
            kotlin.io.b.closeFinally(parcelFileDescriptorOpenFileDescriptor, null);
            return statSize;
        } catch (FileNotFoundException unused) {
            return -1L;
        }
    }
}
