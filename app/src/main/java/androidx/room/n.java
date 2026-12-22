package androidx.room;

import f6.f;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class n implements f.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f15082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.c f15083c;

    public n(String str, File file, f.c cVar) {
        this.f15081a = str;
        this.f15082b = file;
        this.f15083c = cVar;
    }

    @Override // f6.f.c
    public f6.f create(f.b bVar) {
        return new m(bVar.context, this.f15081a, this.f15082b, bVar.callback.version, this.f15083c.create(bVar));
    }
}
