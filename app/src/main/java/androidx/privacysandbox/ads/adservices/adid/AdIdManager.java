package androidx.privacysandbox.ads.adservices.adid;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AdIdManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final AdIdManager obtain(@NotNull final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            z5.a aVar = z5.a.INSTANCE;
            if (aVar.adServicesVersion() >= 4) {
                return new f(context);
            }
            if (aVar.extServicesVersionS() >= 9) {
                return (AdIdManager) z5.b.INSTANCE.getManager(context, "AdIdManager", new Function1<Context, c>() { // from class: androidx.privacysandbox.ads.adservices.adid.AdIdManager$Companion$obtain$1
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
    public static final AdIdManager obtain(@NotNull Context context) {
        return Companion.obtain(context);
    }

    public abstract Object getAdId(@NotNull kotlin.coroutines.e<? super a> eVar);
}
