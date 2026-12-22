package ko;

import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaType f30235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30236b;

    public b(MediaType mediaType, long j10) {
        this.f30235a = mediaType;
        this.f30236b = j10;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public long get$contentLength() {
        return this.f30236b;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        return this.f30235a;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public fe.f get$this_asResponseBody() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
