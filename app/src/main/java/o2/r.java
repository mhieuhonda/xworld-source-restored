package o2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r {
    public static Executor c(s sVar) {
        return (Executor) sVar.retrieveOption(s.OPTION_BACKGROUND_EXECUTOR);
    }

    public static Executor d(s sVar, Executor executor) {
        return (Executor) sVar.retrieveOption(s.OPTION_BACKGROUND_EXECUTOR, executor);
    }
}
