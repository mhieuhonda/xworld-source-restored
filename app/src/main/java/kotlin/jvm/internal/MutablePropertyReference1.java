package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.k;
import kotlin.reflect.o;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements k {
    public MutablePropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return Reflection.mutableProperty1(this);
    }

    @Override // kotlin.reflect.k, kotlin.reflect.o
    public abstract /* synthetic */ Object get(Object obj);

    @Override // kotlin.reflect.k, kotlin.reflect.o
    public Object getDelegate(Object obj) {
        return ((k) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.reflect.k, kotlin.reflect.o, kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // kotlin.reflect.k
    public abstract /* synthetic */ void set(Object obj, Object obj2);

    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference, kotlin.reflect.m, kotlin.reflect.i
    public o.a getGetter() {
        return ((k) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.reflect.i
    public k.a getSetter() {
        return ((k) getReflected()).getSetter();
    }

    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
