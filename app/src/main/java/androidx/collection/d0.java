package androidx.collection;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Map.Entry, KMutableMap.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f4182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f4183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4184c;

    public d0(@NotNull Object[] keys, @NotNull Object[] values, int i10) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(values, "values");
        this.f4182a = keys;
        this.f4183b = values;
        this.f4184c = i10;
    }

    public static /* synthetic */ void getKey$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    public final int getIndex() {
        return this.f4184c;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f4182a[this.f4184c];
    }

    @NotNull
    public final Object[] getKeys() {
        return this.f4182a;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f4183b[this.f4184c];
    }

    @NotNull
    public final Object[] getValues() {
        return this.f4183b;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        Object[] objArr = this.f4183b;
        int i10 = this.f4184c;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }
}
