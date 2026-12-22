package b0;

import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final AtomicInteger Sudint = new AtomicInteger();

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final b f16020Suddo;
    public int Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final e0 f16021Sudif;

    public a(b bVar, Uri uri) {
        this.f16020Suddo = bVar;
        this.f16021Sudif = new e0(uri);
    }
}
