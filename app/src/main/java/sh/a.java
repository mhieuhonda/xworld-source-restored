package sh;

/* JADX INFO: loaded from: classes7.dex */
public class a extends eg.b {
    public static final String SHA3_256 = "SHA3-256";
    public static final String SHA512_256 = "SHA-512/256";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45647b;

    public a(boolean z10, String str) {
        super(z10);
        this.f45647b = str;
    }

    public String getTreeDigest() {
        return this.f45647b;
    }
}
