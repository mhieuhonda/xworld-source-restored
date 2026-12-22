package af;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.conn.util.DomainType;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f335b;

    public e(Collection<String> collection, Collection<String> collection2) {
        this(DomainType.UNKNOWN, collection, collection2);
    }

    public static DomainType a(Map map, String str) {
        if (map == null) {
            return null;
        }
        return (DomainType) map.get(str);
    }

    public static boolean b(DomainType domainType, DomainType domainType2) {
        if (domainType != null) {
            return domainType2 == null || domainType.equals(domainType2);
        }
        return false;
    }

    public String getDomainRoot(String str) {
        return getDomainRoot(str, null);
    }

    public boolean matches(String str) {
        return matches(str, null);
    }

    public e(DomainType domainType, Collection<String> collection, Collection<String> collection2) {
        jf.a.notNull(domainType, "Domain type");
        jf.a.notNull(collection, "Domain suffix rules");
        this.f334a = new ConcurrentHashMap(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            this.f334a.put(it.next(), domainType);
        }
        this.f335b = new ConcurrentHashMap();
        if (collection2 != null) {
            Iterator<String> it2 = collection2.iterator();
            while (it2.hasNext()) {
                this.f335b.put(it2.next(), domainType);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getDomainRoot(java.lang.String r7, org.apache.http.conn.util.DomainType r8) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "."
            boolean r1 = r7.startsWith(r1)
            if (r1 == 0) goto Ld
            return r0
        Ld:
            java.lang.String r7 = af.a.normalize(r7)
            r1 = r0
        L12:
            if (r7 == 0) goto L72
            java.lang.String r2 = java.net.IDN.toUnicode(r7)
            java.util.Map r3 = r6.f335b
            org.apache.http.conn.util.DomainType r3 = a(r3, r2)
            boolean r3 = b(r3, r8)
            if (r3 == 0) goto L25
            goto L6e
        L25:
            java.util.Map r3 = r6.f334a
            org.apache.http.conn.util.DomainType r2 = a(r3, r2)
            boolean r3 = b(r2, r8)
            if (r3 == 0) goto L36
            org.apache.http.conn.util.DomainType r8 = org.apache.http.conn.util.DomainType.PRIVATE
            if (r2 != r8) goto L7a
            goto L6e
        L36:
            r2 = 46
            int r2 = r7.indexOf(r2)
            r3 = -1
            if (r2 == r3) goto L46
            int r2 = r2 + 1
            java.lang.String r2 = r7.substring(r2)
            goto L47
        L46:
            r2 = r0
        L47:
            if (r2 == 0) goto L6f
            java.util.Map r3 = r6.f334a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "*."
            r4.append(r5)
            java.lang.String r5 = java.net.IDN.toUnicode(r2)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            org.apache.http.conn.util.DomainType r3 = a(r3, r4)
            boolean r4 = b(r3, r8)
            if (r4 == 0) goto L6f
            org.apache.http.conn.util.DomainType r8 = org.apache.http.conn.util.DomainType.PRIVATE
            if (r3 != r8) goto L7a
        L6e:
            return r7
        L6f:
            r1 = r7
            r7 = r2
            goto L12
        L72:
            if (r8 == 0) goto L7a
            org.apache.http.conn.util.DomainType r7 = org.apache.http.conn.util.DomainType.UNKNOWN
            if (r8 != r7) goto L79
            goto L7a
        L79:
            return r0
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: af.e.getDomainRoot(java.lang.String, org.apache.http.conn.util.DomainType):java.lang.String");
    }

    public boolean matches(String str, DomainType domainType) {
        if (str == null) {
            return false;
        }
        if (str.startsWith(v8.a.JWT_DELIMITER)) {
            str = str.substring(1);
        }
        return getDomainRoot(str, domainType) == null;
    }

    public e(Collection<c> collection) {
        jf.a.notNull(collection, "Domain suffix lists");
        this.f334a = new ConcurrentHashMap();
        this.f335b = new ConcurrentHashMap();
        for (c cVar : collection) {
            DomainType type = cVar.getType();
            Iterator<String> it = cVar.getRules().iterator();
            while (it.hasNext()) {
                this.f334a.put(it.next(), type);
            }
            List<String> exceptions = cVar.getExceptions();
            if (exceptions != null) {
                Iterator<String> it2 = exceptions.iterator();
                while (it2.hasNext()) {
                    this.f335b.put(it2.next(), type);
                }
            }
        }
    }
}
