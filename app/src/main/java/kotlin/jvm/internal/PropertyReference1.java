package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.o;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PropertyReference1 extends PropertyReference implements o {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public c computeReflected() {
        return Reflection.property1(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // kotlin.reflect.o
    public Object getDelegate(Object obj) {
        return ((o) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.reflect.o, kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.m, kotlin.reflect.i
    public o.a getGetter() {
        return ((o) getReflected()).getGetter();
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
