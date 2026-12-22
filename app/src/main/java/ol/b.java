package ol;

import bl.x;
import java.io.IOException;
import java.security.PrivateKey;
import java.security.PublicKey;
import uk.d;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    PrivateKey generatePrivate(d dVar) throws IOException;

    PublicKey generatePublic(x xVar) throws IOException;
}
