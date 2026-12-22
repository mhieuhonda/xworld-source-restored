package io.adjoe.core.net;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeCatalogListener;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class aa implements q9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25851a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PlaytimeCatalogListener f25853c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.i f25852b = kotlin.j.lazy(w9.f26672a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.i f25854d = kotlin.j.lazy(x9.f26727a);

    public static void a(Context context, PlaytimeParams playtimeParams) {
        try {
            ((z4) z3.G.getValue()).a(context, new c9("first_impression", (d9) null, (Map) null, (HashMap) null, playtimeParams, 46), new r5(q5.f26482b));
        } catch (Exception unused) {
        }
    }

    public final void a(Activity activity, PlaytimeOptions playtimeOptions) {
        Context contextX = io.adjoe.sdk.internal.o.x(activity);
        if (!d6.f25985b.get()) {
            ((JoeLogger) e7.f26033a.getValue()).info("Cannot show catalog because the SDK is not initialized.").withTag(f7.f26059a).log();
            throw PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m4890getThrowable();
        }
        if (contextX != null) {
            w.a(playtimeOptions.getParams());
            cf cfVar = (cf) z3.Z.getValue();
            cfVar.getClass();
            Intrinsics.checkNotNullParameter("c", v8.a.DID_METHOD_KEY);
            Intrinsics.checkNotNullParameter("", "defaultValue");
            String str = cfVar.f25970a.get("c", "");
            Intrinsics.checkNotNullParameter("h", v8.a.DID_METHOD_KEY);
            Intrinsics.checkNotNullParameter("", "defaultValue");
            if (!Cif.a(str, cfVar.f25970a.get("h", ""))) {
                Intrinsics.checkNotNullParameter("ba", v8.a.DID_METHOD_KEY);
                boolean z10 = cfVar.f25970a.get("ba", false);
                Intrinsics.checkNotNullParameter("config_UseHostedBundle", v8.a.DID_METHOD_KEY);
                boolean z11 = cfVar.f25970a.get("config_UseHostedBundle", false);
                a(contextX, playtimeOptions.getParams());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(contextX.getFilesDir().getAbsolutePath() + "/adjoe/ow");
                sb2.append("/index.html");
                if (!new File(sb2.toString()).exists() && !z10 && !z11) {
                    ((JoeLogger) e7.f26033a.getValue()).info("Cannot show the catalog because it is not available.").withTag(f7.f26059a).log();
                    throw PlaytimeException.Errors.CATALOG_NOT_AVAILABLE.m4887getThrowable();
                }
                try {
                    LogTag logTag = m1.f26315a;
                    l1.a(contextX);
                    z3.b().f25929a = playtimeOptions;
                    Intent intent = new Intent(contextX, (Class<?>) AdjoeActivity.class);
                    intent.putExtra("suppress-campaign-cutoff", this.f25851a);
                    activity.startActivity(intent);
                    return;
                } catch (Exception e10) {
                    kotlin.i iVar = e7.f26033a;
                    JoeLogger.Log logWarn = ((JoeLogger) iVar.getValue()).warn("Error launching catalog");
                    LogTag logTag2 = f7.f26059a;
                    logWarn.withTag(logTag2).withError(e10).log();
                    ((JoeLogger) iVar.getValue()).info("Could not create catalog Intent.").withTag(logTag2).log();
                    throw new PlaytimeException(e10);
                }
            }
            throw PlaytimeException.Errors.DEVICE_ERROR.m4887getThrowable();
        }
        ((JoeLogger) e7.f26033a.getValue()).info("Cannot retrieve the catalog intent because the context is null.").withTag(f7.f26059a).log();
        throw PlaytimeException.Errors.CONTEXT_IS_NULL.m4887getThrowable();
    }
}
