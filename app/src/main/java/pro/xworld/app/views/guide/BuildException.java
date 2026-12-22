package pro.xworld.app.views.guide;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lpro/xworld/app/views/guide/BuildException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "detailMessage", "", "<init>", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildException extends RuntimeException {

    @NotNull
    private String detailMessage;

    public BuildException(@NotNull String detailMessage) {
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        this.detailMessage = detailMessage;
        if (TextUtils.isEmpty(detailMessage)) {
            this.detailMessage = "General error.";
        }
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return "Build GuideFragment failed: " + this.detailMessage;
    }
}
