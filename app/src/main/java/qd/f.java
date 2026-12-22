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
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f43463c = -1;

    public f(@NonNull Context context, int i10) {
        this.f43461a = context;
        this.f43462b = i10;
    }

    @Override // qd.d
    public File getFile(File file, String str) throws IOException {
        if (file == null) {
            return null;
        }
        if (!file.exists() && !file.getParentFile().mkdirs()) {
            return null;
        }
        File file2 = !TextUtils.isEmpty(str) ? new File(file, str) : new File(file, yd.f.generatorTempFileName(this, String.valueOf(this.f43462b)));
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
        return this.f43461a.getResources().openRawResource(this.f43462b);
    }

    @Override // qd.d
    public long getLength() throws IOException {
        long j10 = this.f43463c;
        if (j10 >= 0) {
            return j10;
        }
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = null;
        try {
            assetFileDescriptorOpenRawResourceFd = this.f43461a.getResources().openRawResourceFd(this.f43462b);
            this.f43463c = assetFileDescriptorOpenRawResourceFd != null ? assetFileDescriptorOpenRawResourceFd.getLength() : 0L;
            yd.f.close(assetFileDescriptorOpenRawResourceFd);
            return this.f43463c;
        } catch (Throwable th2) {
            yd.f.close(assetFileDescriptorOpenRawResourceFd);
            throw th2;
        }
    }

    @Override // qd.d
    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.drawable.d makeGifDrawable(@NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar, @NonNull od.a aVar) throws NotFoundGifLibraryException, IOException {
        return net.mikaelzero.mojito.view.sketch.core.drawable.f.createGifDrawable(str, str2, gVar, getImageFrom(), aVar, this.f43461a.getResources(), this.f43462b);
    }
}
