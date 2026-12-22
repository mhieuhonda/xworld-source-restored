package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f13483b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile o f13484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f13485d = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f13486a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Class f13487a = a();

        public static Class a() {
            try {
                return Class.forName("androidx.datastore.preferences.protobuf.Extension");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f13488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13489b;

        public b(Object obj, int i10) {
            this.f13488a = obj;
            this.f13489b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f13488a == bVar.f13488a && this.f13489b == bVar.f13489b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f13488a) * 65535) + this.f13489b;
        }
    }

    public o() {
        this.f13486a = new HashMap();
    }

    public static o getEmptyRegistry() {
        o oVarCreateEmpty;
        if (e1.f13356d) {
            return f13485d;
        }
        o oVar = f13484c;
        if (oVar != null) {
            return oVar;
        }
        synchronized (o.class) {
            try {
                oVarCreateEmpty = f13484c;
                if (oVarCreateEmpty == null) {
                    oVarCreateEmpty = n.createEmpty();
                    f13484c = oVarCreateEmpty;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oVarCreateEmpty;
    }

    public static boolean isEagerlyParseMessageSets() {
        return f13483b;
    }

    public static o newInstance() {
        return e1.f13356d ? new o() : n.create();
    }

    public static void setEagerlyParseMessageSets(boolean z10) {
        f13483b = z10;
    }

    public final void add(GeneratedMessageLite.g gVar) {
        this.f13486a.put(new b(gVar.getContainingTypeDefaultInstance(), gVar.getNumber()), gVar);
    }

    public <ContainingType extends t0> GeneratedMessageLite.g findLiteExtensionByNumber(ContainingType containingtype, int i10) {
        return (GeneratedMessageLite.g) this.f13486a.get(new b(containingtype, i10));
    }

    public o getUnmodifiable() {
        return new o(this);
    }

    public o(o oVar) {
        if (oVar == f13485d) {
            this.f13486a = Collections.EMPTY_MAP;
        } else {
            this.f13486a = DesugarCollections.unmodifiableMap(oVar.f13486a);
        }
    }

    public final void add(m mVar) {
        if (GeneratedMessageLite.g.class.isAssignableFrom(mVar.getClass())) {
            add((GeneratedMessageLite.g) mVar);
        }
        if (e1.f13356d || !n.b(this)) {
            return;
        }
        try {
            getClass().getMethod("add", a.f13487a).invoke(this, mVar);
        } catch (Exception e10) {
            throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", mVar), e10);
        }
    }

    public o(boolean z10) {
        this.f13486a = Collections.EMPTY_MAP;
    }
}
