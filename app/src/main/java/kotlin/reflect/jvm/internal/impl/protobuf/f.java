package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f31795b = new f(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f31796a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f31797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31798b;

        public a(Object obj, int i10) {
            this.f31797a = obj;
            this.f31798b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f31797a == aVar.f31797a && this.f31798b == aVar.f31798b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f31797a) * 65535) + this.f31798b;
        }
    }

    public f() {
        this.f31796a = new HashMap();
    }

    public static f getEmptyRegistry() {
        return f31795b;
    }

    public static f newInstance() {
        return new f();
    }

    public final void add(GeneratedMessageLite.f fVar) {
        this.f31796a.put(new a(fVar.getContainingTypeDefaultInstance(), fVar.getNumber()), fVar);
    }

    public <ContainingType extends n> GeneratedMessageLite.f findLiteExtensionByNumber(ContainingType containingtype, int i10) {
        return (GeneratedMessageLite.f) this.f31796a.get(new a(containingtype, i10));
    }

    public f(boolean z10) {
        this.f31796a = Collections.EMPTY_MAP;
    }
}
