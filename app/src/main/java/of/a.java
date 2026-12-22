package of;

import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x9.g;
import org.bouncycastle.asn1.x9.h;
import org.bouncycastle.util.Strings;
import rf.c;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f34203a = new Hashtable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f34204b = new Hashtable();

    static {
        a("B-571", c.sect571r1);
        a("B-409", c.sect409r1);
        a("B-283", c.sect283r1);
        a("B-233", c.sect233r1);
        a("B-163", c.sect163r2);
        a("K-571", c.sect571k1);
        a("K-409", c.sect409k1);
        a("K-283", c.sect283k1);
        a("K-233", c.sect233k1);
        a("K-163", c.sect163k1);
        a("P-521", c.secp521r1);
        a("P-384", c.secp384r1);
        a("P-256", c.secp256r1);
        a("P-224", c.secp224r1);
        a("P-192", c.secp192r1);
    }

    public static void a(String str, u uVar) {
        f34203a.put(str, uVar);
        f34204b.put(uVar, str);
    }

    public static g getByName(String str) {
        u oid = getOID(str);
        if (oid != null) {
            return rf.b.getByOID(oid);
        }
        return null;
    }

    public static h getByNameLazy(String str) {
        u oid = getOID(str);
        if (oid != null) {
            return rf.b.getByOIDLazy(oid);
        }
        return null;
    }

    public static g getByOID(u uVar) {
        if (f34204b.containsKey(uVar)) {
            return rf.b.getByOID(uVar);
        }
        return null;
    }

    public static h getByOIDLazy(u uVar) {
        if (f34204b.containsKey(uVar)) {
            return rf.b.getByOIDLazy(uVar);
        }
        return null;
    }

    public static String getName(u uVar) {
        return (String) f34204b.get(uVar);
    }

    public static Enumeration getNames() {
        return f34203a.keys();
    }

    public static u getOID(String str) {
        return (u) f34203a.get(Strings.toUpperCase(str));
    }
}
