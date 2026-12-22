package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class StandardIntegrityException extends ApiException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f18539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f18542d;

    public StandardIntegrityException(int i10, boolean z10, Throwable th2) {
        super(new Status(i10, String.format(Locale.ROOT, "Standard Integrity API error (%d): %s.", Integer.valueOf(i10), com.google.android.play.core.integrity.model.b.a(i10))));
        this.f18542d = new Object();
        if (i10 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f18539a = th2;
        this.f18540b = z10;
    }

    public final void a(boolean z10) {
        synchronized (this.f18542d) {
            this.f18541c = true;
        }
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f18542d) {
            try {
                z10 = false;
                if (!this.f18541c && this.f18540b) {
                    z10 = true;
                }
            } finally {
            }
        }
        return z10;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f18539a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }

    public boolean isRemediable() {
        return this.f18540b;
    }
}
