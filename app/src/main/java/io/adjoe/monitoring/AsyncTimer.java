package io.adjoe.monitoring;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0006H&¨\u0006\n"}, d2 = {"Lio/adjoe/monitoring/AsyncTimer;", "", "cancel", "", "finish", "isError", "", "getElapsedNanos", "", "isFinished", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AsyncTimer {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void finish$default(AsyncTimer asyncTimer, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finish");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            asyncTimer.finish(z10);
        }
    }

    void cancel();

    void finish(boolean isError);

    long getElapsedNanos();

    boolean isFinished();
}
