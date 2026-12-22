package b0;

import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Uri f16038Suddo;
    public final int Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final List f16039Sudif = null;

    static {
        TimeUnit.SECONDS.toNanos(5L);
    }

    public f0(Uri uri, int i10) {
        this.f16038Suddo = uri;
        this.Sudfor = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{");
        sb2.append(this.f16038Suddo);
        List list = this.f16039Sudif;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.f16039Sudif.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                sb2.append(org.apache.http.message.r.SP);
                throw null;
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sb2.toString();
    }
}
