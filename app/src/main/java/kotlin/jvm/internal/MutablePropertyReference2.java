package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.l;
import kotlin.reflect.p;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MutablePropertyReference2 extends MutablePropertyReference implements l {
    public MutablePropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return Reflection.mutableProperty2(this);
    }

    @Override // kotlin.reflect.l, kotlin.reflect.p
    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // kotlin.reflect.l, kotlin.reflect.p
    public Object getDelegate(Object obj, Object obj2) {
        return ((l) getReflected()).getDelegate(obj, obj2);
    }

    @Override // kotlin.reflect.l, kotlin.reflect.p, kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    @Override // kotlin.reflect.l
    public abstract /* synthetic */ void set(Object obj, Object obj2, Object obj3);

    public MutablePropertyReference2(Class cls, String str, String str2, int i10) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference, kotlin.reflect.m, kotlin.reflect.i
    public p.a getGetter() {
        return ((l) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.i
    public l.a getSetter() {
        return ((l) getReflected()).getSetter();
    }
}
