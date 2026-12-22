package kotlin.jvm.internal;

import kotlin.reflect.d;
import kotlin.reflect.g;

/* JADX INFO: loaded from: classes6.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(g gVar, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((ClassBasedDeclarationContainer) gVar).getJClass(), str, str2, !(gVar instanceof d) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference0, kotlin.reflect.n
    public Object get() {
        return getGetter().call(new Object[0]);
    }

    public PropertyReference0Impl(Class cls, String str, String str2, int i10) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    public PropertyReference0Impl(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
