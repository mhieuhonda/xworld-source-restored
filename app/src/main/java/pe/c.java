package pe;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f37528a = new c();

    public static c getInstance() {
        return f37528a;
    }

    @Override // pe.e
    public InputStream create(InputStream inputStream) throws IOException {
        return new b(inputStream);
    }
}
