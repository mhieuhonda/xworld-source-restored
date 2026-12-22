package qd;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import net.mikaelzero.mojito.view.sketch.core.decode.NotFoundGifLibraryException;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f43451c = -1;

    public a(@NonNull Context context, @NonNull String str) {
        this.f43449a = context;
        this.f43450b = str;
    }

    @Override // qd.d
    public File getFile(File file, String str) throws IOException {
        if (file == null) {
            return null;
        }
        if (!file.exists() && !file.getParentFile().mkdirs()) {
            return null;
        }
        File file2 = !TextUtils.isEmpty(str) ? new File(file, str) : new File(file, yd.f.generatorTempFileName(this, this.f43450b));
        InputStream inputStream = getInputStream();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        return file2;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                } finally {
                    yd.f.close(fileOutputStream);
                    yd.f.close(inputStream);
                }
            }
        } catch (IOException e10) {
            yd.f.close(inputStream);
            throw e10;
        }
    }

    @Override // qd.d
    @NonNull
    public ImageFrom getImageFrom() {
        return ImageFrom.LOCAL;
    }

    @Override // qd.d
    @NonNull
    public InputStream getInputStream() throws IOException {
        return this.f43449a.getAssets().open(this.f43450b);
    }

    @Override // qd.d
    public synchronized long getLength() throws IOException {
        long j10 = this.f43451c;
        if (j10 >= 0) {
            return j10;
        }
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        try {
            assetFileDescriptorOpenFd = this.f43449a.getAssets().openFd(this.f43450b);
            this.f43451c = assetFileDescriptorOpenFd.getLength();
            yd.f.close(assetFileDescriptorOpenFd);
            return this.f43451c;
        } catch (Throwable th2) {
            yd.f.close(assetFileDescriptorOpenFd);
            throw th2;
        }
    }

    @Override // qd.d
    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.drawable.d makeGifDrawable(@NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar, @NonNull od.a aVar) throws NotFoundGifLibraryException, IOException {
        return net.mikaelzero.mojito.view.sketch.core.drawable.f.createGifDrawable(str, str2, gVar, getImageFrom(), aVar, this.f43449a.getAssets(), this.f43450b);
    }
}
