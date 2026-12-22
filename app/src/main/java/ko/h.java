package ko;

import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f30253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30255d;

    public h(String str, String str2) {
        this(str, new File(str2));
    }

    public File getFile() {
        return this.f30253b;
    }

    public String getFilename() {
        return this.f30254c;
    }

    public String getKey() {
        return this.f30252a;
    }

    public long getSkipSize() {
        return this.f30255d;
    }

    public h(String str, File file) {
        this(str, file, file.getName());
    }

    public h(String str, File file, String str2) {
        this(str, file, str2, 0L);
    }

    public h(@NotNull String str, @NotNull File file, String str2, long j10) {
        this.f30252a = str;
        this.f30253b = file;
        this.f30254c = str2;
        this.f30255d = j10;
    }
}
