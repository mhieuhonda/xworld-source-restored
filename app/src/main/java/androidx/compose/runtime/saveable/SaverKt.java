package androidx.compose.runtime.saveable;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class SaverKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8197a = Saver(new Function2<e, Object, Object>() { // from class: androidx.compose.runtime.saveable.SaverKt$AutoSaver$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull e eVar, Object obj) {
            return obj;
        }
    }, new Function1<Object, Object>() { // from class: androidx.compose.runtime.saveable.SaverKt$AutoSaver$2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(@NotNull Object obj) {
            return obj;
        }
    });

    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function2 f8198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f8199b;

        public a(Function2 function2, Function1 function1) {
            this.f8198a = function2;
            this.f8199b = function1;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [Original, java.lang.Object] */
        @Override // androidx.compose.runtime.saveable.d
        public Original restore(@NotNull Saveable saveable) {
            return this.f8199b.invoke(saveable);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [Saveable, java.lang.Object] */
        @Override // androidx.compose.runtime.saveable.d
        public Saveable save(@NotNull e eVar, Original original) {
            return this.f8198a.invoke(eVar, original);
        }
    }

    @NotNull
    public static final <Original, Saveable> d Saver(@NotNull Function2<? super e, ? super Original, ? extends Saveable> function2, @NotNull Function1<? super Saveable, ? extends Original> function1) {
        return new a(function2, function1);
    }

    @NotNull
    public static final <T> d autoSaver() {
        d dVar = f8197a;
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return dVar;
    }
}
