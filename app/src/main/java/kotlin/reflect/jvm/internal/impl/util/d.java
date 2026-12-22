package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends c {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f32329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32330b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b extends kotlin.collections.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32331c = -1;

        public b() {
        }

        @Override // kotlin.collections.c
        public void computeNext() {
            do {
                int i10 = this.f32331c + 1;
                this.f32331c = i10;
                if (i10 >= d.this.f32329a.length) {
                    break;
                }
            } while (d.this.f32329a[this.f32331c] == null);
            if (this.f32331c >= d.this.f32329a.length) {
                done();
                return;
            }
            Object obj = d.this.f32329a[this.f32331c];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            setNext(obj);
        }
    }

    public d(Object[] objArr, int i10) {
        super(null);
        this.f32329a = objArr;
        this.f32330b = i10;
    }

    private final void c(int i10) {
        Object[] objArr = this.f32329a;
        if (objArr.length <= i10) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f32329a = objArrCopyOf;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c
    public Object get(int i10) {
        return z.getOrNull(this.f32329a, i10);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c
    public int getSize() {
        return this.f32330b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c, java.lang.Iterable
    @NotNull
    public Iterator<Object> iterator() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c
    public void set(int i10, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        c(i10);
        if (this.f32329a[i10] == null) {
            this.f32330b = getSize() + 1;
        }
        this.f32329a[i10] = value;
    }

    public d() {
        this(new Object[20], 0);
    }
}
