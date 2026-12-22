package tech.sud.runtime.component.g;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f46331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f46332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f46333c;

    public d() {
        this.f46331a = new byte[4];
    }

    public long a() {
        return this.f46332b;
    }

    public String toString() {
        return "Read dir tab [" + ((int) this.f46331a[0]) + " " + ((int) this.f46331a[1]) + " " + ((int) this.f46331a[2]) + " " + ((int) this.f46331a[3]) + "] offset: " + this.f46332b + " bytesToUpload: " + this.f46333c + " name: " + this.f46331a;
    }

    public String a(b bVar) {
        this.f46331a[0] = bVar.b();
        this.f46331a[1] = bVar.b();
        this.f46331a[2] = bVar.b();
        this.f46331a[3] = bVar.b();
        bVar.b(4L);
        this.f46332b = bVar.e();
        this.f46333c = bVar.e();
        return new String(this.f46331a, "ISO-8859-1");
    }

    public d(long j10, long j11) {
        this.f46331a = new byte[4];
        this.f46332b = j10;
        this.f46333c = j11;
    }
}
