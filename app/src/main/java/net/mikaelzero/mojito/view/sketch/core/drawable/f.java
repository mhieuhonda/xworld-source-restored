package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import net.mikaelzero.mojito.view.sketch.core.decode.NotFoundGifLibraryException;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import pl.droidsonroids.gif.GifDrawable;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f33607a;

    public static void assetExistGifLibrary() throws NotFoundGifLibraryException {
        if (!isExistGifLibrary()) {
            throw new NotFoundGifLibraryException();
        }
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, AssetFileDescriptor assetFileDescriptor) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, assetFileDescriptor);
    }

    public static boolean isExistGifLibrary() {
        if (f33607a == 0) {
            synchronized (f.class) {
                if (f33607a == 0) {
                    try {
                        int i10 = GifDrawable.f37605r;
                        f33607a = 1;
                    } catch (ClassNotFoundException e10) {
                        e10.printStackTrace();
                        f33607a = -1;
                    }
                }
            }
        }
        return f33607a == 1;
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, AssetManager assetManager, String str3) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, assetManager, str3);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, ByteBuffer byteBuffer) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, byteBuffer);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, byte[] bArr) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, bArr);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, FileDescriptor fileDescriptor) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, fileDescriptor);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, File file) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, file);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, String str3) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, str3);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, Resources resources, int i10) throws NotFoundGifLibraryException, Resources.NotFoundException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, resources, i10);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, ContentResolver contentResolver, Uri uri) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, contentResolver, uri);
    }

    public static d createGifDrawable(String str, String str2, net.mikaelzero.mojito.view.sketch.core.decode.g gVar, ImageFrom imageFrom, od.a aVar, InputStream inputStream) throws NotFoundGifLibraryException, IOException {
        assetExistGifLibrary();
        return new e(str, str2, gVar, imageFrom, aVar, inputStream);
    }
}
