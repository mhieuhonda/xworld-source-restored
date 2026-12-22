package androidx.compose.runtime;

import android.os.Looper;
import android.util.Log;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActualAndroid_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.i f7806a = kotlin.j.lazy(new Function0<f1>() { // from class: androidx.compose.runtime.ActualAndroid_androidKt$DefaultMonotonicFrameClock$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final f1 invoke() {
            return Looper.getMainLooper() != null ? DefaultChoreographerFrameClock.INSTANCE : SdkStubsFallbackFrameClock.INSTANCE;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7807b;

    static {
        long id2;
        try {
            id2 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id2 = -1;
        }
        f7807b = id2;
    }

    @NotNull
    public static final k1 createSnapshotMutableDoubleState(double d10) {
        return new ParcelableSnapshotMutableDoubleState(d10);
    }

    @NotNull
    public static final m1 createSnapshotMutableFloatState(float f10) {
        return new ParcelableSnapshotMutableFloatState(f10);
    }

    @NotNull
    public static final o1 createSnapshotMutableIntState(int i10) {
        return new ParcelableSnapshotMutableIntState(i10);
    }

    @NotNull
    public static final q1 createSnapshotMutableLongState(long j10) {
        return new ParcelableSnapshotMutableLongState(j10);
    }

    @NotNull
    public static final <T> androidx.compose.runtime.snapshots.r createSnapshotMutableState(T t10, @NotNull f3 f3Var) {
        return new ParcelableSnapshotMutableState(t10, f3Var);
    }

    @NotNull
    public static final f1 getDefaultMonotonicFrameClock() {
        return (f1) f7806a.getValue();
    }

    public static /* synthetic */ void getDefaultMonotonicFrameClock$annotations() {
    }

    public static final long getMainThreadId() {
        return f7807b;
    }

    public static final void logError(@NotNull String str, @NotNull Throwable th2) {
        Log.e("ComposeInternal", str, th2);
    }
}
