package io.adjoe.protection;

/* JADX INFO: loaded from: classes6.dex */
public class AdjoeProtectionException extends Exception {
    public AdjoeProtectionException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "AdjoeProtection: " + super.getMessage();
    }

    public AdjoeProtectionException(String str, Throwable th2) {
        super(str, th2);
    }
}
