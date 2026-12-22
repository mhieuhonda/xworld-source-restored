package pro.xworld.app.utils;

/* JADX INFO: loaded from: classes8.dex */
public class d1 {
    public static boolean isGif(String str) {
        return str.endsWith(".gif");
    }

    public static boolean isImage(String str) {
        return str.endsWith(".jpg") || str.endsWith(".png") || str.endsWith(".jpeg") || str.endsWith(".bmp");
    }

    public static boolean isVideo(String str) {
        return str.endsWith(".mp4");
    }
}
