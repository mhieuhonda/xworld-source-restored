package androidx.compose.ui.draganddrop;

import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    /* JADX INFO: renamed from: drag-12SF9DM, reason: not valid java name */
    boolean mo2215drag12SF9DM(@NotNull h hVar, long j10, @NotNull Function1<? super a4.i, Unit> function1);

    @NotNull
    m getModifier();

    boolean isInterestedNode(@NotNull e eVar);

    void registerNodeInterest(@NotNull e eVar);
}
