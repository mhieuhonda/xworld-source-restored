package hi;

import java.io.IOException;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.y;
import qf.d;
import wf.d0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends KeyFactorySpi implements zg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f25514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f25515b;

    public a(Set<u> set) {
        this.f25515b = null;
        this.f25514a = set;
    }

    public final void a(u uVar) throws InvalidKeySpecException {
        u uVar2 = this.f25515b;
        if (uVar2 != null) {
            if (uVar2.equals((y) uVar)) {
                return;
            }
            throw new InvalidKeySpecException("incorrect algorithm OID for key: " + uVar);
        }
        if (this.f25514a.contains(uVar)) {
            return;
        }
        throw new InvalidKeySpecException("incorrect algorithm OID for key: " + uVar);
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                d dVar = d.getInstance(((PKCS8EncodedKeySpec) keySpec).getEncoded());
                a(dVar.getPrivateKeyAlgorithm().getAlgorithm());
                return generatePrivate(dVar);
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + v8.a.JWT_DELIMITER);
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                d0 d0Var = d0.getInstance(((X509EncodedKeySpec) keySpec).getEncoded());
                a(d0Var.getAlgorithm().getAlgorithm());
                return generatePublic(d0Var);
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + keySpec + v8.a.JWT_DELIMITER);
    }

    public abstract /* synthetic */ PrivateKey generatePrivate(d dVar) throws IOException;

    public abstract /* synthetic */ PublicKey generatePublic(d0 d0Var) throws IOException;

    public a(u uVar) {
        this.f25515b = uVar;
        this.f25514a = null;
    }
}
