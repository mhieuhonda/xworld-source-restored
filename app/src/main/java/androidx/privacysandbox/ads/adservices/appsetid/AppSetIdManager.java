package androidx.privacysandbox.ads.adservices.appsetid;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AppSetIdManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final AppSetIdManager obtain(@NotNull final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            z5.a aVar = z5.a.INSTANCE;
            if (aVar.adServicesVersion() >= 4) {
                return new f(context);
            }
            if (aVar.extServicesVersionS() >= 9) {
                return (AppSetIdManager) z5.b.INSTANCE.getManager(context, "AppSetIdManager", new Function1<Context, c>() { // from class: androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager$Companion$obtain$1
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
    public static final AppSetIdManager obtain(@NotNull Context context) {
        return Companion.obtain(context);
    }

    public abstract Object getAppSetId(@NotNull kotlin.coroutines.e<? super a> eVar);
}
