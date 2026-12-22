package io.adjoe.protection;

/* JADX INFO: loaded from: classes6.dex */
public final class AdjoeProtectionNativeException extends AdjoeProtectionException {
    public AdjoeProtectionNativeException(Throwable th2) {
        super("Init error", th2);
    }

    @Override // io.adjoe.protection.AdjoeProtectionException, java.lang.Throwable
    public String getMessage() {
        return "AdjoeProtectionNative: " + super.getMessage();
    }
}
