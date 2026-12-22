package cf;

import ef.i;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.HttpException;
import org.apache.http.impl.io.f;
import org.apache.http.impl.io.h;
import org.apache.http.impl.io.q;
import org.apache.http.k;
import org.apache.http.n;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.entity.d f16726a;

    public b(org.apache.http.entity.d dVar) {
        this.f16726a = (org.apache.http.entity.d) jf.a.notNull(dVar, "Content length strategy");
    }

    public OutputStream doSerialize(i iVar, n nVar) throws HttpException, IOException {
        long jDetermineLength = this.f16726a.determineLength(nVar);
        return jDetermineLength == -2 ? new f(iVar) : jDetermineLength == -1 ? new q(iVar) : new h(iVar, jDetermineLength);
    }

    public void serialize(i iVar, n nVar, k kVar) throws HttpException, IOException {
        jf.a.notNull(iVar, "Session output buffer");
        jf.a.notNull(nVar, "HTTP message");
        jf.a.notNull(kVar, "HTTP entity");
        OutputStream outputStreamDoSerialize = doSerialize(iVar, nVar);
        kVar.writeTo(outputStreamDoSerialize);
        outputStreamDoSerialize.close();
    }
}
