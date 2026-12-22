package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PropertyReference0 extends PropertyReference implements n {
    public PropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return Reflection.property0(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // kotlin.reflect.n
    public Object getDelegate() {
        return ((n) getReflected()).getDelegate();
    }

    @Override // kotlin.reflect.n, kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.m, kotlin.reflect.i
    public n.a getGetter() {
        return ((n) getReflected()).getGetter();
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
