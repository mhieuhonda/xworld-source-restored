package uj;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.error.NoParameterFoundException;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f46714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f46715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46716c;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Object a(d dVar) {
        Object next;
        Iterator it = this.f46714a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (dVar.isInstance(next)) {
                break;
            }
        }
        if (next == null) {
            return null;
        }
        return next;
    }

    @NotNull
    public final a add(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f46714a.add(value);
        return this;
    }

    public final Object b(d dVar) {
        Object obj = this.f46714a.get(this.f46716c);
        if (!dVar.isInstance(obj)) {
            obj = null;
        }
        Object obj2 = obj != null ? obj : null;
        if (obj2 != null) {
            increaseIndex();
        }
        return obj2;
    }

    public final /* synthetic */ <T> T component1() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) elementAt(0, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component2() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) elementAt(1, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component3() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) elementAt(2, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component4() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) elementAt(3, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component5() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) elementAt(4, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public <T> T elementAt(int i10, @NotNull d clazz) throws NoParameterFoundException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (i10 < this.f46714a.size()) {
            return (T) this.f46714a.get(i10);
        }
        throw new NoParameterFoundException("Can't get injected parameter #" + i10 + " from " + this + " for type '" + bk.a.getFullName(clazz) + '\'');
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(getValues(), aVar.getValues()) && Intrinsics.areEqual(this.f46715b, aVar.f46715b);
    }

    public final <T> T get(int i10) {
        return (T) this.f46714a.get(i10);
    }

    public final int getIndex() {
        return this.f46716c;
    }

    public final /* synthetic */ <T> T getOrNull() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) getOrNull(Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final Boolean getUseIndexedValues() {
        return this.f46715b;
    }

    @NotNull
    public final List<Object> getValues() {
        return this.f46714a;
    }

    @NotNull
    public final List<Object> get_values() {
        return this.f46714a;
    }

    public int hashCode() {
        int iHashCode = getValues().hashCode() * 31;
        Boolean bool = this.f46715b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final void increaseIndex() {
        if (this.f46716c < f0.getLastIndex(this.f46714a)) {
            this.f46716c++;
        }
    }

    @NotNull
    public final a insert(int i10, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f46714a.add(i10, value);
        return this;
    }

    public final boolean isEmpty() {
        return this.f46714a.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !this.f46714a.isEmpty();
    }

    public final <T> void set(int i10, T t10) {
        List list = this.f46714a;
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type kotlin.Any");
        list.set(i10, t10);
    }

    public final void setIndex(int i10) {
        this.f46716c = i10;
    }

    public final int size() {
        return this.f46714a.size();
    }

    @NotNull
    public String toString() {
        return "DefinitionParameters" + p0.toList(this.f46714a);
    }

    public a(@NotNull List<Object> _values, Boolean bool) {
        Intrinsics.checkNotNullParameter(_values, "_values");
        this.f46714a = _values;
        this.f46715b = bool;
    }

    public final /* synthetic */ <T> T get() throws DefinitionParameterException {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        T t10 = (T) getOrNull(Reflection.getOrCreateKotlinClass(Object.class));
        if (t10 != null) {
            return t10;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No value found for type '");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        sb2.append(bk.a.getFullName(Reflection.getOrCreateKotlinClass(Object.class)));
        sb2.append('\'');
        throw new DefinitionParameterException(sb2.toString());
    }

    public <T> T getOrNull(@NotNull d clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.f46714a.isEmpty()) {
            return null;
        }
        Boolean bool = this.f46715b;
        if (bool != null) {
            return Intrinsics.areEqual(bool, Boolean.TRUE) ? (T) b(clazz) : (T) a(clazz);
        }
        T t10 = (T) b(clazz);
        return t10 == null ? (T) a(clazz) : t10;
    }

    public /* synthetic */ a(List list, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList() : list, (i10 & 2) != 0 ? null : bool);
    }

    public static /* synthetic */ void get_values$annotations() {
    }
}
