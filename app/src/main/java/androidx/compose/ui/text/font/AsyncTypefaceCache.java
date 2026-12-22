package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AsyncTypefaceCache {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10384a = a.m3384constructorimpl(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m4.b f10385b = new m4.b(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m4.c f10386c = new m4.c(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.platform.r f10387d = androidx.compose.ui.text.platform.q.createSynchronizedObject();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10388a;

        public /* synthetic */ a(Object obj) {
            this.f10388a = obj;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m3383boximpl(Object obj) {
            return new a(obj);
        }

        @NotNull
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static Object m3384constructorimpl(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3385equalsimpl(Object obj, Object obj2) {
            return (obj2 instanceof a) && Intrinsics.areEqual(obj, ((a) obj2).m3390unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3386equalsimpl0(Object obj, Object obj2) {
            return Intrinsics.areEqual(obj, obj2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3387hashCodeimpl(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* JADX INFO: renamed from: isPermanentFailure-impl, reason: not valid java name */
        public static final boolean m3388isPermanentFailureimpl(Object obj) {
            return obj == null;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3389toStringimpl(Object obj) {
            return "AsyncTypefaceResult(result=" + obj + ')';
        }

        public boolean equals(Object obj) {
            return m3385equalsimpl(this.f10388a, obj);
        }

        public final Object getResult() {
            return this.f10388a;
        }

        public int hashCode() {
            return m3387hashCodeimpl(this.f10388a);
        }

        public String toString() {
            return m3389toStringimpl(this.f10388a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Object m3390unboximpl() {
            return this.f10388a;
        }
    }

    public static final class b {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f10389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f10390b;

        public b(@NotNull l lVar, Object obj) {
            this.f10389a = lVar;
            this.f10390b = obj;
        }

        public static /* synthetic */ b copy$default(b bVar, l lVar, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                lVar = bVar.f10389a;
            }
            if ((i10 & 2) != 0) {
                obj = bVar.f10390b;
            }
            return bVar.copy(lVar, obj);
        }

        @NotNull
        public final l component1() {
            return this.f10389a;
        }

        public final Object component2() {
            return this.f10390b;
        }

        @NotNull
        public final b copy(@NotNull l lVar, Object obj) {
            return new b(lVar, obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f10389a, bVar.f10389a) && Intrinsics.areEqual(this.f10390b, bVar.f10390b);
        }

        @NotNull
        public final l getFont() {
            return this.f10389a;
        }

        public final Object getLoaderKey() {
            return this.f10390b;
        }

        public int hashCode() {
            int iHashCode = this.f10389a.hashCode() * 31;
            Object obj = this.f10390b;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        @NotNull
        public String toString() {
            return "Key(font=" + this.f10389a + ", loaderKey=" + this.f10390b + ')';
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.ui.text.font.AsyncTypefaceCache", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0, 0}, l = {398}, m = "runCached", n = {"this", v8.a.DID_METHOD_KEY, "forever"}, s = {"L$0", "L$1", "Z$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AsyncTypefaceCache.this.runCached(null, null, false, null, this);
        }
    }

    public static /* synthetic */ void put$default(AsyncTypefaceCache asyncTypefaceCache, l lVar, g0 g0Var, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        asyncTypefaceCache.put(lVar, g0Var, obj, z10);
    }

    /* JADX INFO: renamed from: get-1ASDuI8, reason: not valid java name */
    public final a m3382get1ASDuI8(@NotNull l lVar, @NotNull g0 g0Var) {
        a aVar;
        b bVar = new b(lVar, g0Var.getCacheKey());
        synchronized (this.f10387d) {
            aVar = (a) this.f10385b.get(bVar);
            if (aVar == null) {
                aVar = (a) this.f10386c.get(bVar);
            }
        }
        return aVar;
    }

    public final void put(@NotNull l lVar, @NotNull g0 g0Var, Object obj, boolean z10) {
        b bVar = new b(lVar, g0Var.getCacheKey());
        synchronized (this.f10387d) {
            try {
                if (obj == null) {
                } else if (z10) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runCached(@org.jetbrains.annotations.NotNull androidx.compose.ui.text.font.l r5, @org.jetbrains.annotations.NotNull androidx.compose.ui.text.font.g0 r6, boolean r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.e<java.lang.Object>, ? extends java.lang.Object> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<java.lang.Object> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            boolean r7 = r0.Z$0
            java.lang.Object r5 = r0.L$1
            androidx.compose.ui.text.font.AsyncTypefaceCache$b r5 = (androidx.compose.ui.text.font.AsyncTypefaceCache.b) r5
            java.lang.Object r6 = r0.L$0
            androidx.compose.ui.text.font.AsyncTypefaceCache r6 = (androidx.compose.ui.text.font.AsyncTypefaceCache) r6
            kotlin.l.throwOnFailure(r9)
            goto L7d
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.l.throwOnFailure(r9)
            androidx.compose.ui.text.font.AsyncTypefaceCache$b r9 = new androidx.compose.ui.text.font.AsyncTypefaceCache$b
            java.lang.Object r6 = r6.getCacheKey()
            r9.<init>(r5, r6)
            androidx.compose.ui.text.platform.r r5 = r4.f10387d
            monitor-enter(r5)
            m4.b r6 = r4.f10385b     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r6 = r6.get(r9)     // Catch: java.lang.Throwable -> L5d
            androidx.compose.ui.text.font.AsyncTypefaceCache$a r6 = (androidx.compose.ui.text.font.AsyncTypefaceCache.a) r6     // Catch: java.lang.Throwable -> L5d
            if (r6 != 0) goto L5f
            m4.c r6 = r4.f10386c     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r6 = r6.get(r9)     // Catch: java.lang.Throwable -> L5d
            androidx.compose.ui.text.font.AsyncTypefaceCache$a r6 = (androidx.compose.ui.text.font.AsyncTypefaceCache.a) r6     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r6 = move-exception
            goto Lb3
        L5f:
            if (r6 == 0) goto L67
            java.lang.Object r6 = r6.m3390unboximpl()     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r5)
            return r6
        L67:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r5)
            r0.L$0 = r4
            r0.L$1 = r9
            r0.Z$0 = r7
            r0.label = r3
            java.lang.Object r5 = r8.invoke(r0)
            if (r5 != r1) goto L79
            return r1
        L79:
            r6 = r9
            r9 = r5
            r5 = r6
            r6 = r4
        L7d:
            androidx.compose.ui.text.platform.r r8 = r6.f10387d
            monitor-enter(r8)
            if (r9 != 0) goto L90
            m4.c r7 = r6.f10386c     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r6 = r6.f10384a     // Catch: java.lang.Throwable -> L8e
            androidx.compose.ui.text.font.AsyncTypefaceCache$a r6 = androidx.compose.ui.text.font.AsyncTypefaceCache.a.m3383boximpl(r6)     // Catch: java.lang.Throwable -> L8e
            r7.put(r5, r6)     // Catch: java.lang.Throwable -> L8e
            goto Lad
        L8e:
            r5 = move-exception
            goto Lb1
        L90:
            if (r7 == 0) goto La0
            m4.c r6 = r6.f10386c     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r7 = androidx.compose.ui.text.font.AsyncTypefaceCache.a.m3384constructorimpl(r9)     // Catch: java.lang.Throwable -> L8e
            androidx.compose.ui.text.font.AsyncTypefaceCache$a r7 = androidx.compose.ui.text.font.AsyncTypefaceCache.a.m3383boximpl(r7)     // Catch: java.lang.Throwable -> L8e
            r6.put(r5, r7)     // Catch: java.lang.Throwable -> L8e
            goto Lad
        La0:
            m4.b r6 = r6.f10385b     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r7 = androidx.compose.ui.text.font.AsyncTypefaceCache.a.m3384constructorimpl(r9)     // Catch: java.lang.Throwable -> L8e
            androidx.compose.ui.text.font.AsyncTypefaceCache$a r7 = androidx.compose.ui.text.font.AsyncTypefaceCache.a.m3383boximpl(r7)     // Catch: java.lang.Throwable -> L8e
            r6.put(r5, r7)     // Catch: java.lang.Throwable -> L8e
        Lad:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r8)
            return r9
        Lb1:
            monitor-exit(r8)
            throw r5
        Lb3:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.AsyncTypefaceCache.runCached(androidx.compose.ui.text.font.l, androidx.compose.ui.text.font.g0, boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.e):java.lang.Object");
    }

    public final Object runCachedBlocking(@NotNull l lVar, @NotNull g0 g0Var, @NotNull Function0<? extends Object> function0) {
        synchronized (this.f10387d) {
            try {
                b bVar = new b(lVar, g0Var.getCacheKey());
                a aVar = (a) this.f10385b.get(bVar);
                if (aVar == null) {
                    aVar = (a) this.f10386c.get(bVar);
                }
                if (aVar != null) {
                    Object objM3390unboximpl = aVar.m3390unboximpl();
                    InlineMarker.finallyStart(2);
                    InlineMarker.finallyEnd(2);
                    return objM3390unboximpl;
                }
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                Object objInvoke = function0.invoke();
                put$default(this, lVar, g0Var, objInvoke, false, 8, null);
                return objInvoke;
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
    }
}
