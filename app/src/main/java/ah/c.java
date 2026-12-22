package ah;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class c extends DHPublicKeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DHParameterSpec f372a;

    public c(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        super(bigInteger, dHParameterSpec.getP(), dHParameterSpec.getG());
        this.f372a = dHParameterSpec;
    }

    public DHParameterSpec getParams() {
        return this.f372a;
    }
}
