package rn;

import com.bumptech.glide.Glide;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.model.GlideUrl;
import fe.o;
import fe.p0;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    public static final d INSTANCE = new d();

    public static final class a implements InterfaceC0649d {

        @NotNull
        public static final C0648a Companion = new C0648a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Map f45290a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Map f45291b = new HashMap();

        /* JADX INFO: renamed from: rn.d$a$a, reason: collision with other inner class name */
        public static final class C0648a {
            public /* synthetic */ C0648a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a(String str) {
                return ((String[]) new Regex("\\?").split(str, 0).toArray(new String[0]))[0];
            }

            public final void expect(@NotNull String url, c cVar) {
                Intrinsics.checkNotNullParameter(url, "url");
                a.f45290a.put(a(url), cVar);
            }

            public final void forget(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                a.f45290a.remove(a(url));
                a.f45291b.remove(a(url));
            }

            public C0648a() {
            }
        }

        @Override // rn.d.InterfaceC0649d
        public void update(@NotNull HttpUrl url, long j10, long j11) {
            Intrinsics.checkNotNullParameter(url, "url");
            C0648a c0648a = Companion;
            String strA = c0648a.a(url.getUrl());
            c cVar = (c) f45290a.get(strA);
            if (cVar == null) {
                return;
            }
            Map map = f45291b;
            Integer num = (Integer) map.get(strA);
            if (num == null) {
                cVar.onDownloadStart();
            }
            if (j11 <= j10) {
                cVar.onDownloadFinish();
                c0648a.forget(strA);
                return;
            }
            int i10 = (int) ((j10 / j11) * 100);
            if (num == null || i10 != num.intValue()) {
                map.put(strA, Integer.valueOf(i10));
                cVar.onProgress(i10);
            }
        }
    }

    public static final class b extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HttpUrl f45292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ResponseBody f45293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC0649d f45294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public fe.f f45295d;

        public static final class a extends o {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f45296a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f45297b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Source source, b bVar) {
                super(source);
                this.f45297b = bVar;
            }

            @Override // fe.o, okio.Source
            public long read(fe.d sink, long j10) throws IOException {
                Intrinsics.checkNotNullParameter(sink, "sink");
                long j11 = super.read(sink, j10);
                ResponseBody responseBody = this.f45297b.f45293b;
                Intrinsics.checkNotNull(responseBody);
                long jContentLength = responseBody.contentLength();
                if (j11 == -1) {
                    this.f45296a = jContentLength;
                } else {
                    this.f45296a += j11;
                }
                this.f45297b.f45294c.update(this.f45297b.f45292a, this.f45296a, jContentLength);
                return j11;
            }
        }

        public b(@NotNull HttpUrl mUrl, ResponseBody responseBody, @NotNull InterfaceC0649d mProgressListener) {
            Intrinsics.checkNotNullParameter(mUrl, "mUrl");
            Intrinsics.checkNotNullParameter(mProgressListener, "mProgressListener");
            this.f45292a = mUrl;
            this.f45293b = responseBody;
            this.f45294c = mProgressListener;
        }

        public final Source a(Source source) {
            return new a(source, this);
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            ResponseBody responseBody = this.f45293b;
            Intrinsics.checkNotNull(responseBody);
            return responseBody.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            ResponseBody responseBody = this.f45293b;
            Intrinsics.checkNotNull(responseBody);
            return responseBody.contentType();
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public fe.f source() {
            if (this.f45295d == null) {
                ResponseBody responseBody = this.f45293b;
                Intrinsics.checkNotNull(responseBody);
                this.f45295d = p0.buffer(a(responseBody.source()));
            }
            fe.f fVar = this.f45295d;
            Intrinsics.checkNotNull(fVar);
            return fVar;
        }
    }

    public interface c {
        void onDownloadFinish();

        void onDownloadStart();

        void onProgress(int i10);
    }

    /* JADX INFO: renamed from: rn.d$d, reason: collision with other inner class name */
    public interface InterfaceC0649d {
        void update(@NotNull HttpUrl httpUrl, long j10, long j11);
    }

    public static final Response c(InterfaceC0649d interfaceC0649d, Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        return responseProceed.newBuilder().body(new b(request.url(), responseProceed.body(), interfaceC0649d)).build();
    }

    public static final void expect(@NotNull String url, c cVar) {
        Intrinsics.checkNotNullParameter(url, "url");
        a.Companion.expect(url, cVar);
    }

    public static final void forget(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        a.Companion.forget(url);
    }

    public final Interceptor b(final InterfaceC0649d interfaceC0649d) {
        return new Interceptor() { // from class: rn.c
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return d.c(interfaceC0649d, chain);
            }
        };
    }

    public final void init(@NotNull Glide glide, OkHttpClient okHttpClient) {
        OkHttpClient.Builder builder;
        Intrinsics.checkNotNullParameter(glide, "glide");
        if (okHttpClient == null || (builder = okHttpClient.newBuilder()) == null) {
            builder = new OkHttpClient.Builder();
        }
        builder.addNetworkInterceptor(b(new a()));
        glide.getRegistry().replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(builder.build()));
    }
}
