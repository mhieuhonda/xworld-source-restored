package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements k1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f10030a;

    public m(@NotNull ClipboardManager clipboardManager) {
        this.f10030a = clipboardManager;
    }

    @Override // androidx.compose.ui.platform.k1
    public androidx.compose.ui.text.c getText() {
        ClipData primaryClip = this.f10030a.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        return n.convertToAnnotatedString(itemAt != null ? itemAt.getText() : null);
    }

    @Override // androidx.compose.ui.platform.k1
    public boolean hasText() {
        ClipDescription primaryClipDescription = this.f10030a.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    @Override // androidx.compose.ui.platform.k1
    public void setText(@NotNull androidx.compose.ui.text.c cVar) {
        this.f10030a.setPrimaryClip(ClipData.newPlainText("plain text", n.convertToCharSequence(cVar)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(@NotNull Context context) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this((ClipboardManager) systemService);
    }
}
