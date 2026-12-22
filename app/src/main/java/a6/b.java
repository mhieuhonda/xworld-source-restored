package a6;

import android.adservices.signals.ProtectedSignalsManager;
import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi"})
        public final b obtain(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (z5.a.INSTANCE.adServicesVersion() < 12) {
                return null;
            }
            ProtectedSignalsManager protectedSignalsManager = ProtectedSignalsManager.get(context);
            Intrinsics.checkNotNullExpressionValue(protectedSignalsManager, "get(context)");
            return new g(protectedSignalsManager);
        }

        public a() {
        }
    }

    @SuppressLint({"NewApi"})
    public static final b obtain(@NotNull Context context) {
        return Companion.obtain(context);
    }

    public abstract Object updateSignals(@NotNull h hVar, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
