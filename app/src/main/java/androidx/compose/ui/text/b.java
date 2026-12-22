package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final boolean DefaultIncludeFontPadding = false;

    @NotNull
    public static final x createPlatformTextStyle(v vVar, u uVar) {
        return new x(vVar, uVar);
    }

    @NotNull
    public static final v lerp(@NotNull v vVar, @NotNull v vVar2, float f10) {
        return vVar;
    }

    @NotNull
    public static final u lerp(@NotNull u uVar, @NotNull u uVar2, float f10) {
        return uVar.getIncludeFontPadding() == uVar2.getIncludeFontPadding() ? uVar : new u(((e) SpanStyleKt.lerpDiscrete(e.m3334boximpl(uVar.m3778getEmojiSupportMatch_3YsG6Y()), e.m3334boximpl(uVar2.m3778getEmojiSupportMatch_3YsG6Y()), f10)).m3339unboximpl(), ((Boolean) SpanStyleKt.lerpDiscrete(Boolean.valueOf(uVar.getIncludeFontPadding()), Boolean.valueOf(uVar2.getIncludeFontPadding()), f10)).booleanValue(), (DefaultConstructorMarker) null);
    }
}
