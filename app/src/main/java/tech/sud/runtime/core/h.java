package tech.sud.runtime.core;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private tech.sud.runtime.a.b f46485a;

    public h(tech.sud.runtime.a.b bVar) {
        this.f46485a = bVar;
    }

    public void onLog(int i10, int i11, String str, String str2, String str3) {
        if (this.f46485a != null) {
            this.f46485a.a(i10, i11, str == null ? null : new String(str), str2 == null ? null : new String(str2), str3 != null ? new String(str3) : null);
        }
    }
}
