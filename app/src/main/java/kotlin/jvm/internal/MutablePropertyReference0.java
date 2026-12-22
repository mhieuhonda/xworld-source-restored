package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.j;
import kotlin.reflect.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements j {
    public MutablePropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return Reflection.mutableProperty0(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // kotlin.reflect.j, kotlin.reflect.n
    public Object getDelegate() {
        return ((j) getReflected()).getDelegate();
    }

    @Override // kotlin.reflect.j, kotlin.reflect.n, kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    public abstract /* synthetic */ void set(Object obj);

    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference, kotlin.reflect.m, kotlin.reflect.i
    public n.a getGetter() {
        return ((j) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.i
    public j.a getSetter() {
        return ((j) getReflected()).getSetter();
    }

    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
