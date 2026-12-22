package androidx.core.app;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Configuration f12304b;

    public l0(boolean z10) {
        this.f12303a = z10;
    }

    @NotNull
    public final Configuration getNewConfig() {
        Configuration configuration = this.f12304b;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("PictureInPictureModeChangedInfo must be constructed with the constructor that takes a Configuration to access the newConfig. Are you running on an API 26 or higher device that makes this information available?");
    }

    public final boolean isInPictureInPictureMode() {
        return this.f12303a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l0(boolean z10, @NotNull Configuration newConfig) {
        this(z10);
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.f12304b = newConfig;
    }
}
