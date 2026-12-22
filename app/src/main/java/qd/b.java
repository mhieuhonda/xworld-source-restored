package qd;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import net.mikaelzero.mojito.view.sketch.core.decode.NotFoundGifLibraryException;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f43452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageFrom f43453b;

    public b(@NonNull byte[] bArr, @NonNull ImageFrom imageFrom) {
        this.f43452a = bArr;
        this.f43453b = imageFrom;
    }

    @Override // qd.d
    public File getFile(File file, String str) throws IOException {
        if (file == null) {
            return null;
        }
        if (!file.exists() && !file.getParentFile().mkdirs()) {
            return null;
        }
        File file2 = !TextUtils.isEmpty(str) ? new File(file, str) : new File(file, yd.f.generatorTempFileName(this, String.valueOf(System.currentTimeMillis())));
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
        return this.f43453b;
    }

    @Override // qd.d
    @NonNull
    public InputStream getInputStream() throws IOException {
        return new ByteArrayInputStream(this.f43452a);
    }

    @Override // qd.d
    public long getLength() throws IOException {
        return this.f43452a.length;
    }

    @Override // qd.d
    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.drawable.d makeGifDrawable(@NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar, @NonNull od.a aVar) throws NotFoundGifLibraryException, IOException {
        return net.mikaelzero.mojito.view.sketch.core.drawable.f.createGifDrawable(str, str2, gVar, getImageFrom(), aVar, this.f43452a);
    }
}
