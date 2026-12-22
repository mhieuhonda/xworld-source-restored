package qd;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import net.mikaelzero.mojito.view.sketch.core.decode.NotFoundGifLibraryException;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f43464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f43465b = -1;

    public g(@NonNull File file) {
        this.f43464a = file;
    }

    @Override // qd.d
    public File getFile(File file, String str) {
        return this.f43464a;
    }

    @Override // qd.d
    @NonNull
    public ImageFrom getImageFrom() {
        return ImageFrom.LOCAL;
    }

    @Override // qd.d
    @NonNull
    public InputStream getInputStream() throws IOException {
        return new FileInputStream(this.f43464a);
    }

    @Override // qd.d
    public synchronized long getLength() throws IOException {
        long j10 = this.f43465b;
        if (j10 >= 0) {
            return j10;
        }
        long length = this.f43464a.length();
        this.f43465b = length;
        return length;
    }

    @Override // qd.d
    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.drawable.d makeGifDrawable(@NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar, @NonNull od.a aVar) throws NotFoundGifLibraryException, IOException {
        return net.mikaelzero.mojito.view.sketch.core.drawable.f.createGifDrawable(str, str2, gVar, getImageFrom(), aVar, this.f43464a);
    }
}
