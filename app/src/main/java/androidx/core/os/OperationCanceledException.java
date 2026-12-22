package androidx.core.os;

/* JADX INFO: loaded from: classes3.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(String str) {
        super(androidx.core.util.d.toString(str, "The operation has been canceled."));
    }
}
