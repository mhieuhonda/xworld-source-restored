package ah;

import java.security.spec.AlgorithmParameterSpec;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes7.dex */
public class e implements AlgorithmParameterSpec, Destroyable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile byte[] f379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile AlgorithmParameterSpec f380d;

    public e(byte[] bArr, AlgorithmParameterSpec algorithmParameterSpec) {
        this(bArr, false, algorithmParameterSpec);
    }

    public final void a() {
        if (isDestroyed()) {
            throw new IllegalStateException("spec has been destroyed");
        }
    }

    @Override // javax.security.auth.Destroyable
    public void destroy() {
        if (this.f377a.getAndSet(true)) {
            return;
        }
        org.bouncycastle.util.a.clear(this.f379c);
        this.f379c = null;
        this.f380d = null;
    }

    public AlgorithmParameterSpec getBaseParameterSpec() {
        AlgorithmParameterSpec algorithmParameterSpec = this.f380d;
        a();
        return algorithmParameterSpec;
    }

    public byte[] getT() {
        byte[] bArr = this.f379c;
        a();
        return bArr;
    }

    @Override // javax.security.auth.Destroyable
    public boolean isDestroyed() {
        return this.f377a.get();
    }

    public boolean isPrependedT() {
        return this.f378b;
    }

    public e(byte[] bArr, boolean z10, AlgorithmParameterSpec algorithmParameterSpec) {
        this.f377a = new AtomicBoolean(false);
        this.f379c = bArr;
        this.f380d = algorithmParameterSpec;
        this.f378b = z10;
    }
}
