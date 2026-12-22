package androidx.activity.result;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResultCallerLauncher$resultContract$2;
import kotlin.Unit;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultCallerLauncher extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1.a f579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n1.a f582e;

    public ActivityResultCallerLauncher(@NotNull c launcher, @NotNull n1.a callerContract, Object obj) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(callerContract, "callerContract");
        this.f578a = launcher;
        this.f579b = callerContract;
        this.f580c = obj;
        this.f581d = j.lazy(new Function0<ActivityResultCallerLauncher$resultContract$2.a>() { // from class: androidx.activity.result.ActivityResultCallerLauncher$resultContract$2

            public static final class a extends n1.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ActivityResultCallerLauncher f583a;

                public a(ActivityResultCallerLauncher activityResultCallerLauncher) {
                    this.f583a = activityResultCallerLauncher;
                }

                @Override // n1.a
                public Object parseResult(int i10, Intent intent) {
                    return this.f583a.getCallerContract().parseResult(i10, intent);
                }

                @Override // n1.a
                public Intent createIntent(Context context, Unit input) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(input, "input");
                    return this.f583a.getCallerContract().createIntent(context, this.f583a.getCallerInput());
                }
            }

            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final a invoke() {
                return new a(this.this$0);
            }
        });
        this.f582e = a();
    }

    public final n1.a a() {
        return (n1.a) this.f581d.getValue();
    }

    @NotNull
    public final n1.a getCallerContract() {
        return this.f579b;
    }

    public final Object getCallerInput() {
        return this.f580c;
    }

    @Override // androidx.activity.result.c
    @NotNull
    public n1.a getContract() {
        return this.f582e;
    }

    @Override // androidx.activity.result.c
    public void unregister() {
        this.f578a.unregister();
    }

    @Override // androidx.activity.result.c
    public void launch(@NotNull Unit input, androidx.core.app.c cVar) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.f578a.launch(this.f580c, cVar);
    }
}
