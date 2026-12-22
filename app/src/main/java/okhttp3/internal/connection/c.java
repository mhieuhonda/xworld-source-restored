package okhttp3.internal.connection;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ boolean a(RoutePlanner routePlanner, RealConnection realConnection, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hasNext");
        }
        if ((i10 & 1) != 0) {
            realConnection = null;
        }
        return routePlanner.hasNext(realConnection);
    }
}
