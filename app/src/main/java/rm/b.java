package rm;

import fe.f;
import hk.e;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;
import okhttp3.CipherSuite;
import okhttp3.ConnectionSpec;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import org.web3j.protocol.d;
import org.web3j.protocol.exceptions.ClientConnectionException;

/* JADX INFO: loaded from: classes7.dex */
public class b extends d {
    private static final List<ConnectionSpec> CONNECTION_SPEC_LIST;
    public static final String DEFAULT_URL = "http://localhost:8545/";
    private static final CipherSuite[] INFURA_CIPHER_SUITES;
    private static final ConnectionSpec INFURA_CIPHER_SUITE_SPEC;
    public static final MediaType JSON_MEDIA_TYPE;
    private static final hk.d log;
    private HashMap<String, String> headers;
    private OkHttpClient httpClient;
    private final boolean includeRawResponse;
    private final String url;

    static {
        CipherSuite[] cipherSuiteArr = {CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA256};
        INFURA_CIPHER_SUITES = cipherSuiteArr;
        ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).cipherSuites(cipherSuiteArr).build();
        INFURA_CIPHER_SUITE_SPEC = connectionSpecBuild;
        CONNECTION_SPEC_LIST = Arrays.asList(connectionSpecBuild, ConnectionSpec.CLEARTEXT);
        JSON_MEDIA_TYPE = MediaType.parse("application/json; charset=utf-8");
        log = e.getLogger((Class<?>) b.class);
    }

    public b(String str, OkHttpClient okHttpClient, boolean z10) {
        super(z10);
        this.headers = new HashMap<>();
        this.url = str;
        this.httpClient = okHttpClient;
        this.includeRawResponse = z10;
    }

    public static void d(OkHttpClient.Builder builder) {
        final hk.d dVar = log;
        if (dVar.isDebugEnabled()) {
            dVar.getClass();
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: rm.a
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public final void log(String str) {
                    dVar.debug(str);
                }
            });
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            builder.addInterceptor(httpLoggingInterceptor);
        }
    }

    public static OkHttpClient e() {
        return getOkHttpClientBuilder().build();
    }

    public static OkHttpClient.Builder getOkHttpClientBuilder() {
        OkHttpClient.Builder builderConnectionSpecs = new OkHttpClient.Builder().connectionSpecs(CONNECTION_SPEC_LIST);
        d(builderConnectionSpecs);
        return builderConnectionSpecs;
    }

    public void addHeader(String str, String str2) {
        this.headers.put(str, str2);
    }

    public void addHeaders(Map<String, String> map) {
        this.headers.putAll(map);
    }

    public final Headers buildHeaders() {
        return Headers.of(this.headers);
    }

    public final InputStream c(ResponseBody responseBody) throws IOException {
        if (!this.includeRawResponse) {
            return new ByteArrayInputStream(responseBody.bytes());
        }
        f fVarSource = responseBody.source();
        fVarSource.request(LongCompanionObject.MAX_VALUE);
        long size = fVarSource.getBuffer().size();
        if (size <= 2147483647L) {
            InputStream inputStreamByteStream = responseBody.byteStream();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamByteStream, (int) size);
            bufferedInputStream.mark(inputStreamByteStream.available());
            return bufferedInputStream;
        }
        throw new UnsupportedOperationException("Non-integer input buffer size specified: " + size);
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public String getUrl() {
        return this.url;
    }

    @Override // org.web3j.protocol.d
    public InputStream performIO(String str) throws IOException {
        Response responseExecute = this.httpClient.newCall(new Request.Builder().url(this.url).headers(buildHeaders()).post(RequestBody.create(str, JSON_MEDIA_TYPE)).build()).execute();
        try {
            processHeaders(responseExecute.headers());
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseExecute.getIsSuccessful()) {
                if (responseBodyBody == null) {
                    responseExecute.close();
                    return null;
                }
                InputStream inputStreamC = c(responseBodyBody);
                responseExecute.close();
                return inputStreamC;
            }
            throw new ClientConnectionException("Invalid response received: " + responseExecute.code() + "; " + (responseBodyBody == null ? "N/A" : responseBodyBody.string()));
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (responseExecute != null) {
                    try {
                        responseExecute.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    public b(OkHttpClient okHttpClient, boolean z10) {
        this("http://localhost:8545/", okHttpClient, z10);
    }

    public b(String str, OkHttpClient okHttpClient) {
        this(str, okHttpClient, false);
    }

    public b(String str) {
        this(str, e());
    }

    public b(String str, boolean z10) {
        this(str, e(), z10);
    }

    public b(OkHttpClient okHttpClient) {
        this("http://localhost:8545/", okHttpClient);
    }

    public b(boolean z10) {
        this("http://localhost:8545/", z10);
    }

    public b() {
        this("http://localhost:8545/");
    }

    @Override // org.web3j.protocol.d, org.web3j.protocol.g
    public void close() throws IOException {
    }

    public void processHeaders(Headers headers) {
    }
}
