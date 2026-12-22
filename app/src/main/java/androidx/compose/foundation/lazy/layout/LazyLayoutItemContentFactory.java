package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemContentFactory {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.saveable.a f5590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f5591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f5592c = new LinkedHashMap();

    public final class CachedItemContent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f5593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f5594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Function2 f5596d;

        public CachedItemContent(int i10, @NotNull Object obj, Object obj2) {
            this.f5593a = obj;
            this.f5594b = obj2;
            this.f5595c = i10;
        }

        public final Function2 a() {
            final LazyLayoutItemContentFactory lazyLayoutItemContentFactory = LazyLayoutItemContentFactory.this;
            return androidx.compose.runtime.internal.b.composableLambdaInstance(1403994769, true, new Function2<androidx.compose.runtime.k, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.k kVar, Integer num) {
                    invoke(kVar, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.k kVar, int i10) {
                    androidx.compose.runtime.k kVar2;
                    if ((i10 & 11) == 2 && kVar.getSkipping()) {
                        kVar.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.m.isTraceInProgress()) {
                        androidx.compose.runtime.m.traceEventStart(1403994769, i10, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:91)");
                    }
                    n nVarInvoke = lazyLayoutItemContentFactory.getItemProvider().invoke();
                    int index = this.getIndex();
                    if ((index >= nVarInvoke.getItemCount() || !Intrinsics.areEqual(nVarInvoke.getKey(index), this.getKey())) && (index = nVarInvoke.getIndex(this.getKey())) != -1) {
                        this.f5595c = index;
                    }
                    int i11 = index;
                    boolean z10 = i11 != -1;
                    LazyLayoutItemContentFactory lazyLayoutItemContentFactory2 = lazyLayoutItemContentFactory;
                    LazyLayoutItemContentFactory.CachedItemContent cachedItemContent = this;
                    kVar.startReusableGroup(207, Boolean.valueOf(z10));
                    boolean zChanged = kVar.changed(z10);
                    if (z10) {
                        kVar2 = kVar;
                        LazyLayoutItemContentFactoryKt.a(nVarInvoke, e0.m735constructorimpl(lazyLayoutItemContentFactory2.f5590a), i11, e0.m735constructorimpl(cachedItemContent.getKey()), kVar2, 0);
                    } else {
                        kVar2 = kVar;
                        kVar2.deactivateToEndGroup(zChanged);
                    }
                    kVar2.endReusableGroup();
                    Object key = this.getKey();
                    final LazyLayoutItemContentFactory.CachedItemContent cachedItemContent2 = this;
                    EffectsKt.DisposableEffect(key, new Function1<j0, i0>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.2

                        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$2$a */
                        public static final class a implements i0 {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ LazyLayoutItemContentFactory.CachedItemContent f5598a;

                            public a(LazyLayoutItemContentFactory.CachedItemContent cachedItemContent) {
                                this.f5598a = cachedItemContent;
                            }

                            @Override // androidx.compose.runtime.i0
                            public void dispose() {
                                this.f5598a.f5596d = null;
                            }
                        }

                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final i0 invoke(@NotNull j0 j0Var) {
                            return new a(cachedItemContent2);
                        }
                    }, kVar2, 8);
                    if (androidx.compose.runtime.m.isTraceInProgress()) {
                        androidx.compose.runtime.m.traceEventEnd();
                    }
                }
            });
        }

        @NotNull
        public final Function2<androidx.compose.runtime.k, Integer, Unit> getContent() {
            Function2<androidx.compose.runtime.k, Integer, Unit> function2 = this.f5596d;
            if (function2 != null) {
                return function2;
            }
            Function2<androidx.compose.runtime.k, Integer, Unit> function2A = a();
            this.f5596d = function2A;
            return function2A;
        }

        public final Object getContentType() {
            return this.f5594b;
        }

        public final int getIndex() {
            return this.f5595c;
        }

        @NotNull
        public final Object getKey() {
            return this.f5593a;
        }
    }

    public LazyLayoutItemContentFactory(@NotNull androidx.compose.runtime.saveable.a aVar, @NotNull Function0<? extends n> function0) {
        this.f5590a = aVar;
        this.f5591b = function0;
    }

    @NotNull
    public final Function2<androidx.compose.runtime.k, Integer, Unit> getContent(int i10, @NotNull Object obj, Object obj2) {
        CachedItemContent cachedItemContent = (CachedItemContent) this.f5592c.get(obj);
        if (cachedItemContent != null && cachedItemContent.getIndex() == i10 && Intrinsics.areEqual(cachedItemContent.getContentType(), obj2)) {
            return cachedItemContent.getContent();
        }
        CachedItemContent cachedItemContent2 = new CachedItemContent(i10, obj, obj2);
        this.f5592c.put(obj, cachedItemContent2);
        return cachedItemContent2.getContent();
    }

    public final Object getContentType(Object obj) {
        if (obj == null) {
            return null;
        }
        CachedItemContent cachedItemContent = (CachedItemContent) this.f5592c.get(obj);
        if (cachedItemContent != null) {
            return cachedItemContent.getContentType();
        }
        n nVar = (n) this.f5591b.invoke();
        int index = nVar.getIndex(obj);
        if (index != -1) {
            return nVar.getContentType(index);
        }
        return null;
    }

    @NotNull
    public final Function0<n> getItemProvider() {
        return this.f5591b;
    }
}
