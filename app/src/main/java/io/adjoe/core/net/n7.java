package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.utils.ActivityTracker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActivityTracker f26359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o5 f26360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i6 f26361d;

    public n7(Context context, ActivityTracker activityTracker, o5 experimentService, i6 inlineInstallConfigProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityTracker, "activityTracker");
        Intrinsics.checkNotNullParameter(experimentService, "experimentService");
        Intrinsics.checkNotNullParameter(inlineInstallConfigProvider, "inlineInstallConfigProvider");
        this.f26358a = context;
        this.f26359b = activityTracker;
        this.f26360c = experimentService;
        this.f26361d = inlineInstallConfigProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r6, java.lang.String r7, kotlin.jvm.functions.Function1 r8) {
        /*
            r5 = this;
            java.lang.String r0 = "onResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            io.adjoe.core.net.o5 r0 = r5.f26360c
            r0.getClass()
            io.adjoe.core.net.m5[] r1 = io.adjoe.core.net.m5.f26319a
            io.adjoe.core.net.n5 r1 = r0.f26379a
            io.adjoe.core.net.cf r1 = r1.f26357a
            java.lang.String r2 = "tg"
            java.lang.Class r3 = java.lang.Integer.TYPE
            r4 = 0
            java.lang.Object r1 = r1.a(r2, r3, r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L1e
            goto L25
        L1e:
            int r2 = r1.intValue()
            r3 = -1
            if (r2 == r3) goto L26
        L25:
            r4 = r1
        L26:
            if (r4 == 0) goto L6c
            int r1 = r4.intValue()
            io.adjoe.core.net.n5 r2 = r0.f26379a
            io.adjoe.core.net.cf r2 = r2.f26357a
            r2.getClass()
            java.lang.String r3 = "config_ExperimentTestGroup"
            java.lang.String r4 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
            io.adjoe.storage.Storage r2 = r2.f25970a
            java.lang.String r2 = r2.get(r3)
            if (r2 == 0) goto L6c
            java.lang.Integer r2 = kotlin.text.y.toIntOrNull(r2)
            if (r2 == 0) goto L6c
            int r2 = r2.intValue()
            if (r2 != 0) goto L4f
            goto L51
        L4f:
            if (r1 != r2) goto L6c
        L51:
            io.adjoe.core.net.n5 r0 = r0.f26379a
            io.adjoe.core.net.cf r0 = r0.f26357a
            r0.getClass()
            java.lang.String r1 = "config_ExperimentID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            io.adjoe.storage.Storage r0 = r0.f25970a
            java.lang.String r0 = r0.get(r1)
            java.lang.String r1 = "useInlineInstalls"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6c
            goto L79
        L6c:
            io.adjoe.core.net.i6 r0 = r5.f26361d
            io.adjoe.storage.Storage r0 = r0.f26204a
            java.lang.String r1 = "config_UseInlineInstalls"
            r2 = 0
            boolean r0 = r0.get(r1, r2)
            if (r0 == 0) goto L8d
        L79:
            if (r6 == 0) goto L8d
            int r0 = r6.length()
            if (r0 != 0) goto L82
            goto L8d
        L82:
            io.adjoe.utils.ActivityTracker r0 = r5.f26359b
            io.adjoe.core.net.m7 r1 = new io.adjoe.core.net.m7
            r1.<init>(r6, r5, r8, r7)
            r0.runWithActivity(r1)
            return
        L8d:
            android.content.Context r6 = r5.f26358a
            boolean r6 = io.adjoe.core.net.yf.b(r6, r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r8.invoke(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.core.net.n7.a(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
