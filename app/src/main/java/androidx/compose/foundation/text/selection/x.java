package androidx.compose.foundation.text.selection;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface x {

    @NotNull
    public static final a Companion = a.f6398a;
    public static final long InvalidSelectableId = 0;

    public static final class a {
        public static final long InvalidSelectableId = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f6398a = new a();
    }

    @NotNull
    Map<Long, l> getSubselections();

    long nextSelectableId();

    void notifyPositionChange(long j10);

    void notifySelectableChange(long j10);

    /* JADX INFO: renamed from: notifySelectionUpdate-njBpvok */
    boolean mo974notifySelectionUpdatenjBpvok(@NotNull androidx.compose.ui.layout.s sVar, long j10, long j11, boolean z10, @NotNull r rVar, boolean z11);

    void notifySelectionUpdateEnd();

    void notifySelectionUpdateSelectAll(long j10, boolean z10);

    /* JADX INFO: renamed from: notifySelectionUpdateStart-ubNVwUQ */
    void mo975notifySelectionUpdateStartubNVwUQ(@NotNull androidx.compose.ui.layout.s sVar, long j10, @NotNull r rVar, boolean z10);

    @NotNull
    j subscribe(@NotNull j jVar);

    void unsubscribe(@NotNull j jVar);
}
