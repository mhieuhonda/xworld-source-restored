package rk;

import java.util.Enumeration;
import java.util.Hashtable;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.x9.i;
import org.spongycastle.util.Strings;
import wk.c;
import wk.d;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f45281a = new Hashtable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f45282b = new Hashtable();

    static {
        a("B-571", d.sect571r1);
        a("B-409", d.sect409r1);
        a("B-283", d.sect283r1);
        a("B-233", d.sect233r1);
        a("B-163", d.sect163r2);
        a("K-571", d.sect571k1);
        a("K-409", d.sect409k1);
        a("K-283", d.sect283k1);
        a("K-233", d.sect233k1);
        a("K-163", d.sect163k1);
        a("P-521", d.secp521r1);
        a("P-384", d.secp384r1);
        a("P-256", d.secp256r1);
        a("P-224", d.secp224r1);
        a("P-192", d.secp192r1);
    }

    public static void a(String str, n nVar) {
        f45281a.put(str, nVar);
        f45282b.put(nVar, str);
    }

    public static i getByName(String str) {
        n nVar = (n) f45281a.get(Strings.toUpperCase(str));
        if (nVar != null) {
            return getByOID(nVar);
        }
        return null;
    }

    public static i getByOID(n nVar) {
        return c.getByOID(nVar);
    }

    public static String getName(n nVar) {
        return (String) f45282b.get(nVar);
    }

    public static Enumeration getNames() {
        return f45281a.keys();
    }

    public static n getOID(String str) {
        return (n) f45281a.get(Strings.toUpperCase(str));
    }
}
