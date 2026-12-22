package io.adjoe.johttp;

import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.adjoe.johttp.HttpError;
import io.adjoe.johttp.Request;
import io.adjoe.utils.JoshiKt;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002(\u0010\u0011\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e`\u0010¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\rj\b\u0012\u0004\u0012\u00020\u0014`\u0010¢\u0006\u0004\b\u0015\u0010\u0013J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u001bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u001a\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Lio/adjoe/johttp/Call;", "", o5.a.GPS_DIRECTION_TRUE, "Lio/adjoe/johttp/JoHttp;", "client", "Lio/adjoe/johttp/Request;", "original", "Ljava/lang/Class;", "responseType", "Lio/adjoe/johttp/RetryPolicy;", "retryPolicy", "<init>", "(Lio/adjoe/johttp/JoHttp;Lio/adjoe/johttp/Request;Ljava/lang/Class;Lio/adjoe/johttp/RetryPolicy;)V", "Lkotlin/Function1;", "Lio/adjoe/johttp/Response;", "", "Lio/adjoe/utils/Action;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onSuccess", "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Call;", "Lio/adjoe/johttp/HttpError;", "onFailure", "policy", "withRetry", "(Lio/adjoe/johttp/RetryPolicy;)Lio/adjoe/johttp/Call;", "enqueue", "()V", "Lkotlin/Result;", "execute-d1pmJ48", "()Ljava/lang/Object;", "execute", "cancel", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Call<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JoHttp f27142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Request f27143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f27144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RetryPolicy f27145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f27146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Future f27147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f27148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f27149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile Function1 f27150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Function1 f27151j;

    public Call(JoHttp client, Request original, Class<T> responseType, RetryPolicy retryPolicy) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        this.f27142a = client;
        this.f27143b = original;
        this.f27144c = responseType;
        this.f27145d = retryPolicy;
        this.f27146e = new AtomicReference();
        this.f27148g = new AtomicBoolean(false);
        this.f27149h = new AtomicBoolean(false);
    }

    public static final void access$clear(Call call) {
        call.f27150i = null;
        call.f27151j = null;
        call.f27147f = null;
    }

    public final void a(final int i10, final Function1 function1, final Function1 function12) {
        if (this.f27149h.get()) {
            return;
        }
        try {
            this.f27147f = this.f27142a.getExecutor().getIo().submit(new Runnable() { // from class: io.adjoe.johttp.a0
                @Override // java.lang.Runnable
                public final void run() {
                    Call.a(this.f27161a, function1, i10, function12);
                }
            });
        } catch (RejectedExecutionException e10) {
            this.f27142a.getExecutor().cpu(new o(function12, e10, this));
        }
    }

    public final Response b() throws HttpError {
        int i10 = 1;
        while (!this.f27149h.get()) {
            try {
                return a();
            } catch (Throwable th2) {
                HttpError httpErrorA = a(th2);
                if (this.f27149h.get() || i10 >= this.f27145d.getMaxAttempts() || !this.f27145d.getShouldRetry().invoke(Integer.valueOf(i10), httpErrorA).booleanValue()) {
                    throw httpErrorA;
                }
                try {
                    Thread.sleep(this.f27145d.getBackoff().invoke(Integer.valueOf(i10)).toMillis());
                    i10++;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new HttpError.Cancelled(new CancellationException("Interrupted during backoff"));
                }
            }
        }
        throw new HttpError.Cancelled(new CancellationException(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED));
    }

    public final void cancel() {
        this.f27149h.set(true);
        Future future = this.f27147f;
        if (future != null) {
            future.cancel(true);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f27146e.getAndSet(null);
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f27150i = null;
        this.f27151j = null;
        this.f27147f = null;
    }

    public final void enqueue() {
        if (!this.f27148g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already executed");
        }
        a(1, this.f27150i, this.f27151j);
    }

    /* JADX INFO: renamed from: execute-d1pmJ48, reason: not valid java name */
    public final Object m4883executed1pmJ48() {
        Object objM4919constructorimpl;
        if (!this.f27148g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already executed");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(b());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(kotlin.l.createFailure(th2));
        }
        Throwable thM4922exceptionOrNullimpl = Result.m4922exceptionOrNullimpl(objM4919constructorimpl);
        return thM4922exceptionOrNullimpl == null ? objM4919constructorimpl : Result.m4919constructorimpl(kotlin.l.createFailure(a(thM4922exceptionOrNullimpl)));
    }

    public final Call<T> onFailure(Function1<? super HttpError, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f27148g.get()) {
            throw new IllegalStateException("Cannot set listener after execution started");
        }
        this.f27151j = listener;
        return this;
    }

    public final Call<T> onSuccess(Function1<? super Response<T>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f27148g.get()) {
            throw new IllegalStateException("Cannot set listener after execution started");
        }
        this.f27150i = listener;
        return this;
    }

    public final Call<T> withRetry(RetryPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        Call<T> call = new Call<>(this.f27142a, this.f27143b, this.f27144c, policy);
        call.f27150i = this.f27150i;
        call.f27151j = this.f27151j;
        return call;
    }

    public static final void a(Call this$0, Function1 function1, int i10, Function1 function12) {
        Object objM4919constructorimpl;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(this$0.a());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(kotlin.l.createFailure(th2));
        }
        if (this$0.f27149h.get()) {
            return;
        }
        Throwable thM4922exceptionOrNullimpl = Result.m4922exceptionOrNullimpl(objM4919constructorimpl);
        if (thM4922exceptionOrNullimpl == null) {
            this$0.f27142a.getExecutor().cpu(new l(function1, (Response) objM4919constructorimpl, this$0));
            return;
        }
        HttpError httpErrorA = a(thM4922exceptionOrNullimpl);
        if (!this$0.f27149h.get() && i10 < this$0.f27145d.getMaxAttempts() && this$0.f27145d.getShouldRetry().invoke(Integer.valueOf(i10), httpErrorA).booleanValue()) {
            this$0.f27142a.getExecutor().getIo().schedule(this$0.f27145d.getBackoff().invoke(Integer.valueOf(i10)), new m(this$0, i10, function1, function12));
        } else {
            this$0.f27142a.getExecutor().cpu(new n(function12, httpErrorA, this$0));
        }
    }

    public /* synthetic */ Call(JoHttp joHttp, Request request, Class cls, RetryPolicy retryPolicy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(joHttp, request, cls, (i10 & 8) != 0 ? RetryPolicy.INSTANCE.getNone() : retryPolicy);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String, java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.adjoe.johttp.Response a() throws io.adjoe.johttp.HttpError {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.johttp.Call.a():io.adjoe.johttp.Response");
    }

    public final void a(HttpURLConnection httpURLConnection, Request.Body body, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        BufferedOutputStream bufferedOutputStream;
        if (Intrinsics.areEqual(body, Request.Body.Empty.INSTANCE)) {
            return;
        }
        if (body instanceof Request.Body.Bytes) {
            httpURLConnection.setDoOutput(true);
            Request.Body.Bytes bytes = (Request.Body.Bytes) body;
            String contentType = bytes.getContentType();
            if (contentType != null) {
                httpURLConnection.setRequestProperty("Content-Type", contentType);
            }
            httpURLConnection.setFixedLengthStreamingMode(bytes.getBytes().length);
            bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            try {
                bufferedOutputStream.write(((Request.Body.Bytes) body).getBytes());
                Unit unit = Unit.INSTANCE;
                kotlin.io.b.closeFinally(bufferedOutputStream, null);
            } finally {
            }
        } else {
            if (!(body instanceof Request.Body.Json)) {
                return;
            }
            httpURLConnection.setDoOutput(true);
            Request.Body.Json json = (Request.Body.Json) body;
            String json2 = JoshiKt.toJson(this.f27142a.getJoshi(), json.getType(), json.getValue());
            bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            try {
                byte[] bytes2 = json2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                bufferedOutputStream.write(bytes2);
                Unit unit2 = Unit.INSTANCE;
                kotlin.io.b.closeFinally(bufferedOutputStream, null);
            } finally {
            }
        }
    }

    public static HttpError a(Throwable th2) {
        return th2 instanceof HttpError ? (HttpError) th2 : th2 instanceof CancellationException ? new HttpError.Cancelled(th2) : th2 instanceof SocketTimeoutException ? new HttpError.Timeout(th2) : new HttpError.Unknown(th2);
    }

    public final void a(Request request, HttpURLConnection httpURLConnection) {
        if (this.f27142a.getCurlLoggingEnabled()) {
            StringBuilder sb2 = new StringBuilder("curl -X " + request.getMethod().name() + org.apache.http.message.r.SP);
            Map<String, List<String>> requestProperties = httpURLConnection.getRequestProperties();
            Intrinsics.checkNotNullExpressionValue(requestProperties, "getRequestProperties(...)");
            for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                StringBuilder sb3 = new StringBuilder("-H '");
                sb3.append(key);
                sb3.append(": ");
                Intrinsics.checkNotNull(value);
                sb3.append(p0.joinToString$default(value, ",", null, null, 0, null, k.f27199a, 30, null));
                sb3.append("' ");
                sb2.append(sb3.toString());
            }
            if (request instanceof Request.WithBody) {
                Request.Body body = ((Request.WithBody) request).getBody();
                if (!Intrinsics.areEqual(body, Request.Body.Empty.INSTANCE)) {
                    if (body instanceof Request.Body.Bytes) {
                        sb2.append("--data-binary '<" + ((Request.Body.Bytes) body).getBytes().length + " bytes>' ");
                    } else if (body instanceof Request.Body.Json) {
                        Request.Body.Json json = (Request.Body.Json) body;
                        sb2.append("--data '" + kotlin.text.z.replace$default(JoshiKt.toJson(this.f27142a.getJoshi(), json.getType(), json.getValue()), "'", "\\'", false, 4, (Object) null) + "' ");
                    }
                }
            }
            sb2.append("'" + httpURLConnection.getURL() + '\'');
        }
    }

    public static Request a(JoHttp joHttp, Request request, j jVar) throws HttpError.Cancelled {
        for (AbstractC1154r abstractC1154r : joHttp.getRequestSteps$johttp_productionRelease()) {
            if (!((Boolean) jVar.invoke()).booleanValue()) {
                if (abstractC1154r instanceof q) {
                    request = ((q) abstractC1154r).f27214a.intercept(request);
                } else if (abstractC1154r instanceof p) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    AtomicReference atomicReference = new AtomicReference(request);
                    AtomicReference atomicReference2 = new AtomicReference(null);
                    p pVar = (p) abstractC1154r;
                    e eVar = new e(atomicBoolean, atomicReference2, pVar, countDownLatch);
                    joHttp.getExecutor().getCpu().schedule(pVar.f27213a, eVar);
                    new c(atomicBoolean, atomicReference, joHttp, eVar, countDownLatch);
                    new d(atomicBoolean, atomicReference2, joHttp, eVar, countDownLatch);
                    throw null;
                }
            } else {
                throw new HttpError.Cancelled(new CancellationException(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED));
            }
        }
        return request;
    }

    public static RawResponse a(JoHttp joHttp, Request request, RawResponse rawResponse, i iVar) throws HttpError.Cancelled {
        for (u uVar : joHttp.getResponseSteps$johttp_productionRelease()) {
            if (!((Boolean) iVar.invoke()).booleanValue()) {
                if (uVar instanceof t) {
                    rawResponse = ((t) uVar).f27216a.intercept(request, rawResponse);
                } else if (uVar instanceof s) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    AtomicReference atomicReference = new AtomicReference(rawResponse);
                    AtomicReference atomicReference2 = new AtomicReference(null);
                    s sVar = (s) uVar;
                    h hVar = new h(atomicBoolean, atomicReference2, sVar, countDownLatch);
                    joHttp.getExecutor().getCpu().schedule(sVar.f27215a, hVar);
                    new f(atomicBoolean, atomicReference, joHttp, hVar, countDownLatch);
                    new g(atomicBoolean, atomicReference2, joHttp, hVar, countDownLatch);
                    throw null;
                }
            } else {
                throw new HttpError.Cancelled(new CancellationException(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED));
            }
        }
        return rawResponse;
    }
}
