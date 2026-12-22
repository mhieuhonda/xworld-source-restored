package lg;

import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u id_Ed25519;
    public static final u id_Ed448;
    public static final u id_X25519;
    public static final u id_X448;
    public static final u id_edwards_curve_algs;

    static {
        u uVar = new u("1.3.101");
        id_edwards_curve_algs = uVar;
        id_X25519 = uVar.branch("110").intern();
        id_X448 = uVar.branch("111").intern();
        id_Ed25519 = uVar.branch("112").intern();
        id_Ed448 = uVar.branch("113").intern();
    }
}
