package a3;

import androidx.camera.core.e2;
import androidx.camera.video.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f131a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public f(@NotNull t outputOptions) {
        Intrinsics.checkNotNullParameter(outputOptions, "outputOptions");
    }

    @Override // a3.e
    public long getAvailableBytes() {
        try {
            throw new AssertionError("Unknown OutputOptions: " + ((Object) null));
        } catch (RuntimeException e10) {
            e2.w("OutputStorageImpl", "Fail to access the available bytes.", e10);
            return LongCompanionObject.MAX_VALUE;
        }
    }

    @Override // a3.e
    @NotNull
    public t getOutputOptions() {
        return null;
    }
}
