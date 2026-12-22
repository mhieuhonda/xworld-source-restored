package ph;

import ni.g;
import ni.i;
import org.bouncycastle.crypto.f;

/* JADX INFO: loaded from: classes7.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f37578b;
    public static final b ntruhps2048509 = new b("ntruhps2048509", new ni.a());
    public static final b ntruhps2048677 = new b("ntruhps2048677", new ni.b());
    public static final b ntruhps4096821 = new b("ntruhps4096821", new ni.d());
    public static final b ntruhps40961229 = new b("ntruhps40961229", new ni.c());
    public static final b ntruhrss701 = new b("ntruhrss701", new g());
    public static final b ntruhrss1373 = new b("ntruhrss1373", new ni.f());

    public b(String str, i iVar) {
        this.f37577a = str;
        this.f37578b = iVar;
    }

    public String getName() {
        return this.f37577a;
    }

    public int getSessionKeySize() {
        return this.f37578b.sharedKeyBytes() * 8;
    }
}
