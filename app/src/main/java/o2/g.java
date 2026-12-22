package o2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g {
    public static Executor c(h hVar) {
        return (Executor) hVar.retrieveOption(h.OPTION_IO_EXECUTOR);
    }

    public static Executor d(h hVar, Executor executor) {
        return (Executor) hVar.retrieveOption(h.OPTION_IO_EXECUTOR, executor);
    }
}
