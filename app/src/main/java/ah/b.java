package ah;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class b extends DHPrivateKeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DHParameterSpec f371a;

    public b(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        super(bigInteger, dHParameterSpec.getP(), dHParameterSpec.getG());
        this.f371a = dHParameterSpec;
    }

    public DHParameterSpec getParams() {
        return this.f371a;
    }
}
