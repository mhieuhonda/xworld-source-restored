package androidx.privacysandbox.ads.adservices.customaudience;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CustomAudienceManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final CustomAudienceManager obtain(@NotNull final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            z5.a aVar = z5.a.INSTANCE;
            if (aVar.adServicesVersion() >= 4) {
                return new f(context);
            }
            if (aVar.extServicesVersionS() >= 9) {
                return (CustomAudienceManager) z5.b.INSTANCE.getManager(context, "CustomAudienceManager", new Function1<Context, c>() { // from class: androidx.privacysandbox.ads.adservices.customaudience.CustomAudienceManager$Companion$obtain$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final c invoke(Context it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new c(context);
                    }
                });
            }
            return null;
        }

        public Companion() {
        }
    }

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final CustomAudienceManager obtain(@NotNull Context context) {
        return Companion.obtain(context);
    }

    public abstract Object fetchAndJoinCustomAudience(@NotNull n0 n0Var, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    public abstract Object joinCustomAudience(@NotNull o0 o0Var, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    public abstract Object leaveCustomAudience(@NotNull p0 p0Var, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
