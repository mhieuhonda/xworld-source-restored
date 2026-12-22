package wb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f47395a;

    public c(Object obj) {
        this.f47395a = obj;
    }

    public void afterChange(@NotNull m property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
    }

    public boolean beforeChange(@NotNull m property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        return true;
    }

    @Override // wb.e, wb.d
    public Object getValue(Object obj, @NotNull m property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f47395a;
    }

    @Override // wb.e
    public void setValue(Object obj, @NotNull m property, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj3 = this.f47395a;
        if (beforeChange(property, obj3, obj2)) {
            this.f47395a = obj2;
            afterChange(property, obj3, obj2);
        }
    }

    @NotNull
    public String toString() {
        return "ObservableProperty(value=" + this.f47395a + ')';
    }
}
