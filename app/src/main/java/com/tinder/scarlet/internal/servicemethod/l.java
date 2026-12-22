package com.tinder.scarlet.internal.servicemethod;

import fa.l;
import io.reactivex.exceptions.CompositeException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f23573a;

    public l(@NotNull List<? extends l.a> streamAdapterFactories) {
        Intrinsics.checkNotNullParameter(streamAdapterFactories, "streamAdapterFactories");
        this.f23573a = streamAdapterFactories;
    }

    @NotNull
    public final fa.l resolve(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f23573a.iterator();
        while (it.hasNext()) {
            try {
                return ((l.a) it.next()).create(type);
            } catch (Throwable th2) {
                arrayList.add(th2);
            }
        }
        Throwable[] thArr = (Throwable[]) arrayList.toArray(new Throwable[0]);
        throw new IllegalStateException("Cannot resolve stream adapter for type " + type + he.e.EXTENSION_SEPARATOR, new CompositeException((Throwable[]) Arrays.copyOf(thArr, thArr.length)));
    }
}
