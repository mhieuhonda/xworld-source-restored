package km;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.spongycastle.util.io.pem.PemGenerationException;

/* JADX INFO: loaded from: classes7.dex */
public class b implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f30224d = DesugarCollections.unmodifiableList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f30226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f30227c;

    public b(String str, byte[] bArr) {
        this(str, f30224d, bArr);
    }

    public byte[] getContent() {
        return this.f30227c;
    }

    public List getHeaders() {
        return this.f30226b;
    }

    public String getType() {
        return this.f30225a;
    }

    public b(String str, List list, byte[] bArr) {
        this.f30225a = str;
        this.f30226b = DesugarCollections.unmodifiableList(list);
        this.f30227c = bArr;
    }

    @Override // km.c
    public b generate() throws PemGenerationException {
        return this;
    }
}
