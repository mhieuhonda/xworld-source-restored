package com.tinder.scarlet.internal.servicemethod;

import fa.e;
import io.reactivex.exceptions.CompositeException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f23563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f23564b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f23565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Annotation[] f23566b;

        public a(@NotNull Type type, @NotNull Annotation[] annotations) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            this.f23565a = type;
            this.f23566b = annotations;
        }

        public static /* synthetic */ a copy$default(a aVar, Type type, Annotation[] annotationArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                type = aVar.f23565a;
            }
            if ((i10 & 2) != 0) {
                annotationArr = aVar.f23566b;
            }
            return aVar.copy(type, annotationArr);
        }

        @NotNull
        public final Type component1() {
            return this.f23565a;
        }

        @NotNull
        public final Annotation[] component2() {
            return this.f23566b;
        }

        @NotNull
        public final a copy(@NotNull Type type, @NotNull Annotation[] annotations) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            return new a(type, annotations);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tinder.scarlet.internal.servicemethod.MessageAdapterResolver.MessageAdapterKey");
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f23565a, aVar.f23565a) && Arrays.equals(this.f23566b, aVar.f23566b);
        }

        @NotNull
        public final Annotation[] getAnnotations() {
            return this.f23566b;
        }

        @NotNull
        public final Type getType() {
            return this.f23565a;
        }

        public int hashCode() {
            return (this.f23565a.hashCode() * 31) + Arrays.hashCode(this.f23566b);
        }

        @NotNull
        public String toString() {
            return "MessageAdapterKey(type=" + this.f23565a + ", annotations=" + Arrays.toString(this.f23566b) + ')';
        }
    }

    public h(@NotNull List<? extends e.a> messageAdapterFactories) {
        Intrinsics.checkNotNullParameter(messageAdapterFactories, "messageAdapterFactories");
        this.f23563a = messageAdapterFactories;
        this.f23564b = new LinkedHashMap();
    }

    public final fa.e a(Type type, Annotation[] annotationArr) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f23563a.iterator();
        while (it.hasNext()) {
            try {
                fa.e eVarCreate = ((e.a) it.next()).create(type, annotationArr);
                Intrinsics.checkNotNull(eVarCreate, "null cannot be cast to non-null type com.tinder.scarlet.MessageAdapter<kotlin.Any>");
                return eVarCreate;
            } catch (Throwable th2) {
                arrayList.add(th2);
            }
        }
        Throwable[] thArr = (Throwable[]) arrayList.toArray(new Throwable[0]);
        throw new IllegalStateException("Cannot resolve message adapter for type: " + type + ", annotations: " + annotationArr + he.e.EXTENSION_SEPARATOR, new CompositeException((Throwable[]) Arrays.copyOf(thArr, thArr.length)));
    }

    @NotNull
    public final fa.e resolve(@NotNull Type type, @NotNull Annotation[] annotations) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        a aVar = new a(type, annotations);
        if (this.f23564b.containsKey(aVar)) {
            Object obj = this.f23564b.get(aVar);
            Intrinsics.checkNotNull(obj);
            return (fa.e) obj;
        }
        fa.e eVarA = a(type, annotations);
        this.f23564b.put(aVar, eVarA);
        return eVarA;
    }
}
