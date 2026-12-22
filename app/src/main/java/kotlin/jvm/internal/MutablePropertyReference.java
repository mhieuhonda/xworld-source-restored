package kotlin.jvm.internal;

import kotlin.reflect.i;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MutablePropertyReference extends PropertyReference implements i {
    public MutablePropertyReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.m, kotlin.reflect.i
    @NotNull
    public abstract /* synthetic */ m.b getGetter();

    @Override // kotlin.reflect.i
    @NotNull
    public abstract /* synthetic */ i.a getSetter();

    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
