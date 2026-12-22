package zg;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.PublicKey;
import qf.d;
import wf.d0;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    PrivateKey generatePrivate(d dVar) throws IOException;

    PublicKey generatePublic(d0 d0Var) throws IOException;
}
