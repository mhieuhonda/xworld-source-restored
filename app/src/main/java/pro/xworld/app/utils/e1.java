package pro.xworld.app.utils;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes8.dex */
public class e1 {
    public static String getExtentionByMimeType(String str) {
        int iIndexOf;
        if (str != null && (iIndexOf = str.indexOf("/")) > 0) {
            return str.substring(iIndexOf + 1);
        }
        return null;
    }

    public static String getMimeType(Context context, String str) {
        if (str == null) {
            return null;
        }
        if (URLUtil.isContentUrl(str)) {
            return context.getContentResolver().getType(Uri.parse(str));
        }
        if (URLUtil.isFileUrl(str)) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
        }
        return null;
    }

    public static boolean isGif(String str) {
        return str != null && isImage(str) && str.endsWith(RichContent.RICH_TYPE_GIF);
    }

    public static boolean isImage(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith(RichContent.RICH_TYPE_IMAGE);
    }

    public static boolean isVideo(String str) {
        return str != null && str.startsWith("video") && str.endsWith("mp4");
    }

    public static boolean isGif(Context context, String str) {
        if (str == null) {
            return false;
        }
        return d1.isGif(str) || isGif(getMimeType(context, str));
    }

    public static boolean isImage(Context context, String str) {
        if (str == null) {
            return false;
        }
        return d1.isImage(str) || isImage(getMimeType(context, str));
    }

    public static boolean isVideo(Context context, String str) {
        if (str == null) {
            return false;
        }
        return d1.isVideo(str) || isVideo(getMimeType(context, str));
    }
}
