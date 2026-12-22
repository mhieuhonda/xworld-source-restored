package com.vk.id.internal.util;

import com.vk.id.internal.util.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.vk.id.internal.util.a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f23773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal f23774b;

    public static final class a extends ThreadLocal {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        public Object initialValue() {
            return b.this.getFactory().invoke();
        }
    }

    public b(@NotNull Function0<Object> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f23773a = factory;
        this.f23774b = new a();
    }

    @Override // com.vk.id.internal.util.a
    public Object get() {
        Object obj = this.f23774b.get();
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    @NotNull
    public final Function0<Object> getFactory() {
        return this.f23773a;
    }

    @Override // com.vk.id.internal.util.a
    public Object getValue(Object obj, @NotNull m mVar) {
        return a.C0345a.getValue(this, obj, mVar);
    }
}
