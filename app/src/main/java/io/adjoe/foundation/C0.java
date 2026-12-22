package io.adjoe.foundation;

import android.content.Context;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.LogConfig;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
public final class C0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Time f26898h = TimeKt.seconds(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c1 f26900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JoExecutorScope f26901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LogConfig f26902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Time f26903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f26904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f26905g;

    public C0(Context appContext, c1 logEncryptorProvider, JoExecutorScope executorScope, LogConfig logConfig) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(logEncryptorProvider, "logEncryptorProvider");
        Intrinsics.checkNotNullParameter(executorScope, "executorScope");
        this.f26899a = appContext;
        this.f26900b = logEncryptorProvider;
        this.f26901c = executorScope;
        this.f26902d = logConfig;
        this.f26904f = new HashMap();
        this.f26905g = new AtomicBoolean(false);
    }

    public final void a() {
        this.f26903e = null;
        synchronized (this) {
            if (this.f26905g.get()) {
                return;
            }
            for (Map.Entry entry : this.f26904f.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                try {
                    FileOutputStream fileOutputStreamOpenFileOutput = this.f26899a.openFileOutput(str, 32768);
                    try {
                        byte[] bytes = str2.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        fileOutputStreamOpenFileOutput.write(bytes);
                        Unit unit = Unit.INSTANCE;
                        kotlin.io.b.closeFinally(fileOutputStreamOpenFileOutput, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            kotlin.io.b.closeFinally(fileOutputStreamOpenFileOutput, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            this.f26904f.clear();
        }
    }
}
