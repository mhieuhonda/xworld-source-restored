package nl;

import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import sl.d;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    Set getAcceptableNamedCurves();

    Map getAdditionalECParameters();

    DHParameterSpec getDHDefaultParameters(int i10);

    d getEcImplicitlyCa();
}
