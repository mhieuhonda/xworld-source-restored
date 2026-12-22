package io.adjoe.johttp;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.joshi.Joshi;
import io.adjoe.utils.EnvironmentKt;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001:\u0001CBW\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013Jm\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\n\b\u0000\u0010\u0016\u0018\u0001*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017H\u0086\b¢\u0006\u0004\b\u0018\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020&¢\u0006\u0004\b'\u0010(J!\u0010-\u001a\u00020\u00002\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u00104R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b6\u00107R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b8\u00107R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\r\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\b<\u0010;R\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010@\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lio/adjoe/johttp/JoHttp;", "", "Lio/adjoe/executor/JoExecutorScope;", "executor", "Lio/adjoe/joshi/Joshi;", "joshi", "", "Lio/adjoe/johttp/r;", "requestSteps", "Lio/adjoe/johttp/u;", "responseSteps", "Lio/adjoe/utils/Time;", "asyncInterceptorDefaultTimeout", "defaultTimeout", "", "curlLoggingEnabled", "Lio/adjoe/johttp/BaseUrl;", "baseUrl", "<init>", "(Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/joshi/Joshi;Ljava/util/List;Ljava/util/List;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;ZLio/adjoe/johttp/BaseUrl;)V", "copy", "(Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/joshi/Joshi;Ljava/util/List;Ljava/util/List;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;ZLio/adjoe/johttp/BaseUrl;)Lio/adjoe/johttp/JoHttp;", o5.a.GPS_DIRECTION_TRUE, "Lio/adjoe/johttp/Request;", "request", "Lio/adjoe/johttp/Call;", "(Lio/adjoe/johttp/Request;)Lio/adjoe/johttp/Call;", "timeout", "Lio/adjoe/johttp/a;", "interceptor", "withAsyncRequestInterceptor", "(Lio/adjoe/utils/Time;Lio/adjoe/johttp/a;)Lio/adjoe/johttp/JoHttp;", "Lio/adjoe/johttp/b;", "withAsyncResponseInterceptor", "(Lio/adjoe/utils/Time;Lio/adjoe/johttp/b;)Lio/adjoe/johttp/JoHttp;", "Lio/adjoe/johttp/RequestInterceptor;", "withRequestInterceptor", "(Lio/adjoe/johttp/RequestInterceptor;)Lio/adjoe/johttp/JoHttp;", "Lio/adjoe/johttp/ResponseInterceptor;", "withResponseInterceptor", "(Lio/adjoe/johttp/ResponseInterceptor;)Lio/adjoe/johttp/JoHttp;", "Lkotlin/Function1;", "Lio/adjoe/joshi/Joshi$Builder;", "", "configure", "enhanceJoshi", "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/JoHttp;", "Lio/adjoe/executor/JoExecutorScope;", "getExecutor$johttp_productionRelease", "()Lio/adjoe/executor/JoExecutorScope;", "Lio/adjoe/joshi/Joshi;", "getJoshi$johttp_productionRelease", "()Lio/adjoe/joshi/Joshi;", "Ljava/util/List;", "getRequestSteps$johttp_productionRelease", "()Ljava/util/List;", "getResponseSteps$johttp_productionRelease", "Lio/adjoe/utils/Time;", "getAsyncInterceptorDefaultTimeout$johttp_productionRelease", "()Lio/adjoe/utils/Time;", "getDefaultTimeout$johttp_productionRelease", "Z", "getCurlLoggingEnabled$johttp_productionRelease", "()Z", "Lio/adjoe/johttp/BaseUrl;", "getBaseUrl", "()Lio/adjoe/johttp/BaseUrl;", "Builder", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoHttp {
    private final Time asyncInterceptorDefaultTimeout;
    private final BaseUrl baseUrl;
    private final boolean curlLoggingEnabled;
    private final Time defaultTimeout;
    private final JoExecutorScope executor;
    private final Joshi joshi;
    private final List<AbstractC1154r> requestSteps;
    private final List<u> responseSteps;

    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010!\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b!\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00101\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00102R\u0018\u0010!\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00103R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00104¨\u00065"}, d2 = {"Lio/adjoe/johttp/JoHttp$Builder;", "", "Lio/adjoe/executor/JoExecutorScope;", "executor", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/joshi/Joshi;)V", "Lio/adjoe/johttp/RequestInterceptor;", "interceptor", "addRequestInterceptor", "(Lio/adjoe/johttp/RequestInterceptor;)Lio/adjoe/johttp/JoHttp$Builder;", "Lio/adjoe/johttp/ResponseInterceptor;", "addResponseInterceptor", "(Lio/adjoe/johttp/ResponseInterceptor;)Lio/adjoe/johttp/JoHttp$Builder;", "Lio/adjoe/utils/Time;", "timeout", "Lio/adjoe/johttp/a;", "addAsyncRequestInterceptor", "(Lio/adjoe/utils/Time;Lio/adjoe/johttp/a;)Lio/adjoe/johttp/JoHttp$Builder;", "Lio/adjoe/johttp/b;", "addAsyncResponseInterceptor", "(Lio/adjoe/utils/Time;Lio/adjoe/johttp/b;)Lio/adjoe/johttp/JoHttp$Builder;", "time", "defaultTimeout", "(Lio/adjoe/utils/Time;)Lio/adjoe/johttp/JoHttp$Builder;", "asyncInterceptorDefaultTimeout", "", "enabled", "curlLoggingEnabled", "(Z)Lio/adjoe/johttp/JoHttp$Builder;", "", "url", "baseUrl", "(Ljava/lang/String;)Lio/adjoe/johttp/JoHttp$Builder;", "Lio/adjoe/johttp/BaseUrl;", "base", "(Lio/adjoe/johttp/BaseUrl;)Lio/adjoe/johttp/JoHttp$Builder;", "Lio/adjoe/johttp/JoHttp;", r7.e.DEFAULT_BUILD_METHOD, "()Lio/adjoe/johttp/JoHttp;", "Lio/adjoe/executor/JoExecutorScope;", "Lio/adjoe/joshi/Joshi;", "", "Lio/adjoe/johttp/r;", "requestSteps", "Ljava/util/List;", "Lio/adjoe/johttp/u;", "responseSteps", "asyncInterceptorsDefaultTimeout", "Lio/adjoe/utils/Time;", "Lio/adjoe/johttp/BaseUrl;", "Z", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        private Time asyncInterceptorsDefaultTimeout;
        private BaseUrl baseUrl;
        private boolean curlLoggingEnabled;
        private Time defaultTimeout;
        private final JoExecutorScope executor;
        private final Joshi joshi;
        private final List<AbstractC1154r> requestSteps;
        private final List<u> responseSteps;

        public Builder(JoExecutorScope executor, Joshi joshi) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(joshi, "joshi");
            this.executor = executor;
            this.joshi = joshi;
            this.requestSteps = new ArrayList();
            this.responseSteps = new ArrayList();
            this.asyncInterceptorsDefaultTimeout = TimeKt.seconds(5L);
            this.defaultTimeout = TimeKt.seconds(30L);
            this.curlLoggingEnabled = EnvironmentKt.getDebug();
        }

        public static /* synthetic */ Builder addAsyncRequestInterceptor$default(Builder builder, Time time, a aVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                time = builder.asyncInterceptorsDefaultTimeout;
            }
            return builder.addAsyncRequestInterceptor(time, aVar);
        }

        public static /* synthetic */ Builder addAsyncResponseInterceptor$default(Builder builder, Time time, b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                time = builder.asyncInterceptorsDefaultTimeout;
            }
            return builder.addAsyncResponseInterceptor(time, bVar);
        }

        public final Builder addAsyncRequestInterceptor(Time timeout, a interceptor) {
            Intrinsics.checkNotNullParameter(timeout, "timeout");
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.requestSteps.add(new p(timeout));
            return this;
        }

        public final Builder addAsyncResponseInterceptor(Time timeout, b interceptor) {
            Intrinsics.checkNotNullParameter(timeout, "timeout");
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.responseSteps.add(new s(timeout));
            return this;
        }

        public final Builder addRequestInterceptor(RequestInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.requestSteps.add(new q(interceptor));
            return this;
        }

        public final Builder addResponseInterceptor(ResponseInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.responseSteps.add(new t(interceptor));
            return this;
        }

        public final Builder asyncInterceptorDefaultTimeout(Time time) {
            Intrinsics.checkNotNullParameter(time, "time");
            this.asyncInterceptorsDefaultTimeout = time;
            return this;
        }

        public final Builder baseUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.baseUrl = new BaseUrl(url);
            return this;
        }

        public final JoHttp build() {
            return new JoHttp(this.executor, this.joshi, p0.toList(this.requestSteps), p0.toList(this.responseSteps), this.asyncInterceptorsDefaultTimeout, this.defaultTimeout, this.curlLoggingEnabled, this.baseUrl, null);
        }

        public final Builder curlLoggingEnabled(boolean enabled) {
            this.curlLoggingEnabled = enabled;
            return this;
        }

        public final Builder defaultTimeout(Time time) {
            Intrinsics.checkNotNullParameter(time, "time");
            this.defaultTimeout = time;
            return this;
        }

        public final Builder baseUrl(BaseUrl base) {
            Intrinsics.checkNotNullParameter(base, "base");
            this.baseUrl = base;
            return this;
        }
    }

    public /* synthetic */ JoHttp(JoExecutorScope joExecutorScope, Joshi joshi, List list, List list2, Time time, Time time2, boolean z10, BaseUrl baseUrl, DefaultConstructorMarker defaultConstructorMarker) {
        this(joExecutorScope, joshi, list, list2, time, time2, z10, baseUrl);
    }

    private final JoHttp copy(JoExecutorScope executor, Joshi joshi, List<? extends AbstractC1154r> requestSteps, List<? extends u> responseSteps, Time defaultTimeout, Time asyncInterceptorDefaultTimeout, boolean curlLoggingEnabled, BaseUrl baseUrl) {
        return new JoHttp(executor, joshi, requestSteps, responseSteps, asyncInterceptorDefaultTimeout, defaultTimeout, curlLoggingEnabled, baseUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JoHttp copy$default(JoHttp joHttp, JoExecutorScope joExecutorScope, Joshi joshi, List list, List list2, Time time, Time time2, boolean z10, BaseUrl baseUrl, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            joExecutorScope = joHttp.executor;
        }
        if ((i10 & 2) != 0) {
            joshi = joHttp.joshi;
        }
        if ((i10 & 4) != 0) {
            list = joHttp.requestSteps;
        }
        if ((i10 & 8) != 0) {
            list2 = joHttp.responseSteps;
        }
        if ((i10 & 16) != 0) {
            time = joHttp.defaultTimeout;
        }
        if ((i10 & 32) != 0) {
            time2 = joHttp.asyncInterceptorDefaultTimeout;
        }
        if ((i10 & 64) != 0) {
            z10 = joHttp.curlLoggingEnabled;
        }
        if ((i10 & 128) != 0) {
            baseUrl = joHttp.baseUrl;
        }
        boolean z11 = z10;
        BaseUrl baseUrl2 = baseUrl;
        Time time3 = time;
        Time time4 = time2;
        return joHttp.copy(joExecutorScope, joshi, list, list2, time3, time4, z11, baseUrl2);
    }

    public static /* synthetic */ JoHttp withAsyncRequestInterceptor$default(JoHttp joHttp, Time time, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            time = joHttp.asyncInterceptorDefaultTimeout;
        }
        return joHttp.withAsyncRequestInterceptor(time, aVar);
    }

    public static /* synthetic */ JoHttp withAsyncResponseInterceptor$default(JoHttp joHttp, Time time, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            time = joHttp.asyncInterceptorDefaultTimeout;
        }
        return joHttp.withAsyncResponseInterceptor(time, bVar);
    }

    public final JoHttp enhanceJoshi(Function1<? super Joshi.Builder, Unit> configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Joshi.Builder builderNewBuilder = this.joshi.newBuilder();
        configure.invoke(builderNewBuilder);
        return copy$default(this, null, builderNewBuilder.build(), null, null, null, null, false, null, 253, null);
    }

    /* JADX INFO: renamed from: getAsyncInterceptorDefaultTimeout$johttp_productionRelease, reason: from getter */
    public final Time getAsyncInterceptorDefaultTimeout() {
        return this.asyncInterceptorDefaultTimeout;
    }

    public final BaseUrl getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: getCurlLoggingEnabled$johttp_productionRelease, reason: from getter */
    public final boolean getCurlLoggingEnabled() {
        return this.curlLoggingEnabled;
    }

    /* JADX INFO: renamed from: getDefaultTimeout$johttp_productionRelease, reason: from getter */
    public final Time getDefaultTimeout() {
        return this.defaultTimeout;
    }

    /* JADX INFO: renamed from: getExecutor$johttp_productionRelease, reason: from getter */
    public final JoExecutorScope getExecutor() {
        return this.executor;
    }

    /* JADX INFO: renamed from: getJoshi$johttp_productionRelease, reason: from getter */
    public final Joshi getJoshi() {
        return this.joshi;
    }

    public final List<AbstractC1154r> getRequestSteps$johttp_productionRelease() {
        return this.requestSteps;
    }

    public final List<u> getResponseSteps$johttp_productionRelease() {
        return this.responseSteps;
    }

    public final /* synthetic */ <T> Call<T> request(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return new Call<>(this, request, Object.class, null, 8, null);
    }

    public final JoHttp withAsyncRequestInterceptor(Time timeout, a interceptor) {
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return copy$default(this, null, null, p0.plus((Collection<? extends p>) this.requestSteps, new p(timeout)), null, null, null, false, null, 251, null);
    }

    public final JoHttp withAsyncResponseInterceptor(Time timeout, b interceptor) {
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return copy$default(this, null, null, null, p0.plus((Collection<? extends s>) this.responseSteps, new s(timeout)), null, null, false, null, 247, null);
    }

    public final JoHttp withRequestInterceptor(RequestInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return copy$default(this, null, null, p0.plus((Collection<? extends q>) this.requestSteps, new q(interceptor)), null, null, null, false, null, 251, null);
    }

    public final JoHttp withResponseInterceptor(ResponseInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return copy$default(this, null, null, null, p0.plus((Collection<? extends t>) this.responseSteps, new t(interceptor)), null, null, false, null, 247, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private JoHttp(JoExecutorScope joExecutorScope, Joshi joshi, List<? extends AbstractC1154r> list, List<? extends u> list2, Time time, Time time2, boolean z10, BaseUrl baseUrl) {
        this.executor = joExecutorScope;
        this.joshi = joshi;
        this.requestSteps = list;
        this.responseSteps = list2;
        this.asyncInterceptorDefaultTimeout = time;
        this.defaultTimeout = time2;
        this.curlLoggingEnabled = z10;
        this.baseUrl = baseUrl;
    }
}
