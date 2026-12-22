package pi;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.util.io.pem.PemGenerationException;

/* JADX INFO: loaded from: classes7.dex */
public class b implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f37583d = DesugarCollections.unmodifiableList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f37585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f37586c;

    public b(String str, List list, byte[] bArr) {
        this.f37584a = str;
        this.f37585b = DesugarCollections.unmodifiableList(list);
        this.f37586c = bArr;
    }

    public byte[] getContent() {
        return this.f37586c;
    }

    public List getHeaders() {
        return this.f37585b;
    }

    public String getType() {
        return this.f37584a;
    }

    public b(String str, byte[] bArr) {
        this(str, f37583d, bArr);
    }

    @Override // pi.c
    public b generate() throws PemGenerationException {
        return this;
    }
}
