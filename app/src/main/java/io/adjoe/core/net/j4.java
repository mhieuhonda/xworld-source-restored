package io.adjoe.core.net;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.localization.Localization;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import io.adjoe.storage.Storage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j4 implements cd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q4 f26224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Localization f26225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f26226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Storage f26227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x1 f26228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z4 f26229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0 f26230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dd f26231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile BottomSheetDialog f26232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f26234k;

    public j4(q4 registerService, Localization localization, j0 authenticationStateHolder, Storage storage, x1 configStateHolder, z4 eventManager, i0 authenticationFinishedHolder, dd registrationNotificationManager, SDKMonitor sdkMonitor) {
        Intrinsics.checkNotNullParameter(registerService, "registerService");
        Intrinsics.checkNotNullParameter(localization, "localization");
        Intrinsics.checkNotNullParameter(authenticationStateHolder, "authenticationStateHolder");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(configStateHolder, "configStateHolder");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(authenticationFinishedHolder, "authenticationFinishedHolder");
        Intrinsics.checkNotNullParameter(registrationNotificationManager, "registrationNotificationManager");
        Intrinsics.checkNotNullParameter(sdkMonitor, "sdkMonitor");
        this.f26224a = registerService;
        this.f26225b = localization;
        this.f26226c = authenticationStateHolder;
        this.f26227d = storage;
        this.f26228e = configStateHolder;
        this.f26229f = eventManager;
        this.f26230g = authenticationFinishedHolder;
        this.f26231h = registrationNotificationManager;
        this.f26234k = new ArrayList();
    }

    public final void a() {
        List list = kotlin.collections.p0.toList(this.f26234k);
        this.f26234k.clear();
        RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException = new RewardsConnectRegistrationFailureException(new IllegalStateException("Playtime SDK de-initialized"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((RewardsConnectRegistrationListener) it.next()).onFailure(rewardsConnectRegistrationFailureException);
            } catch (Exception unused) {
            }
        }
        b();
    }

    public final void b() {
        this.f26233j = false;
        i4 t10 = new i4(this);
        kotlin.i iVar = g9.f26138a;
        Intrinsics.checkNotNullParameter(t10, "t");
        ((JoExecutorScope) g9.f26138a.getValue()).ui(t10);
    }
}
