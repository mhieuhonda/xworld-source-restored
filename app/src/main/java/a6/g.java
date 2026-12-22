package a6;

import android.adservices.signals.ProtectedSignalsManager;
import android.adservices.signals.UpdateSignalsRequest;
import androidx.core.os.u;
import androidx.credentials.k;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProtectedSignalsManager f161a;

    public g(@NotNull ProtectedSignalsManager protectedSignalsManager) {
        Intrinsics.checkNotNullParameter(protectedSignalsManager, "protectedSignalsManager");
        this.f161a = protectedSignalsManager;
    }

    public static /* synthetic */ Object b(g gVar, h hVar, kotlin.coroutines.e<? super Unit> eVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(eVar), 1);
        cancellableContinuationImpl.initCancellability();
        gVar.f161a.updateSignals(gVar.a(hVar), new k(), u.asOutcomeReceiver(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            pb.f.probeCoroutineSuspended(eVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final UpdateSignalsRequest a(h hVar) {
        d.a();
        UpdateSignalsRequest updateSignalsRequestBuild = c.a(hVar.getUpdateUri()).build();
        Intrinsics.checkNotNullExpressionValue(updateSignalsRequestBuild, "Builder(request.updateUri).build()");
        return updateSignalsRequestBuild;
    }

    @Override // a6.b
    public Object updateSignals(@NotNull h hVar, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        return b(this, hVar, eVar);
    }
}
