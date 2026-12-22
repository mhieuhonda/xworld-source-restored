package pe;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes7.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f37529a = new d();

    public static d getInstance() {
        return f37529a;
    }

    @Override // pe.e
    public InputStream create(InputStream inputStream) throws IOException {
        return new GZIPInputStream(inputStream);
    }
}
