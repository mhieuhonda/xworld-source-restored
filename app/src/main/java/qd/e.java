package qd;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import net.mikaelzero.mojito.view.sketch.core.decode.NotFoundGifLibraryException;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import od.c;

/* JADX INFO: loaded from: classes7.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c.b f43457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageFrom f43458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f43459c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43460d;

    public e(@NonNull c.b bVar, @NonNull ImageFrom imageFrom) {
        this.f43457a = bVar;
        this.f43458b = imageFrom;
    }

    @NonNull
    public c.b getDiskCacheEntry() {
        return this.f43457a;
    }

    @Override // qd.d
    public File getFile(File file, String str) {
        return this.f43457a.getFile();
    }

    @Override // qd.d
    @NonNull
    public ImageFrom getImageFrom() {
        return this.f43458b;
    }

    @Override // qd.d
    @NonNull
    public InputStream getInputStream() throws IOException {
        return this.f43457a.newInputStream();
    }

    @Override // qd.d
    public long getLength() throws IOException {
        long j10 = this.f43459c;
        if (j10 >= 0) {
            return j10;
        }
        long length = this.f43457a.getFile().length();
        this.f43459c = length;
        return length;
    }

    public boolean isFromProcessedCache() {
        return this.f43460d;
    }

    @Override // qd.d
    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.drawable.d makeGifDrawable(@NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar, @NonNull od.a aVar) throws NotFoundGifLibraryException, IOException {
        return net.mikaelzero.mojito.view.sketch.core.drawable.f.createGifDrawable(str, str2, gVar, getImageFrom(), aVar, this.f43457a.getFile());
    }

    @NonNull
    public e setFromProcessedCache(boolean z10) {
        this.f43460d = z10;
        return this;
    }
}
