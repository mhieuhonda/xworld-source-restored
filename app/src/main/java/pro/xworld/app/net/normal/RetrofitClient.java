package pro.xworld.app.net.normal;

import androidx.core.app.v;
import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.normal.logging.Level;
import pro.xworld.app.net.normal.logging.LoggingInterceptor;
import retrofit2.Retrofit;
import ub.o;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\nJ7\u0010\u0012\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH&¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lpro/xworld/app/net/normal/RetrofitClient;", "", "<init>", "()V", "Lokhttp3/OkHttpClient$Builder;", "builder", "", "handleBuilder", "(Lokhttp3/OkHttpClient$Builder;)V", "Lretrofit2/Retrofit$Builder;", "(Lretrofit2/Retrofit$Builder;)V", "", ShareConstants.MEDIA_URI, "", "httpStatus", "", "cost", v.CATEGORY_MESSAGE, v.CATEGORY_CALL, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "Service", "Ljava/lang/Class;", v.CATEGORY_SERVICE, "create", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lokhttp3/OkHttpClient;", "client$delegate", "Lkotlin/i;", "getClient", "()Lokhttp3/OkHttpClient;", "client", "Lretrofit2/Retrofit;", "retrofit$delegate", "getRetrofit", "()Lretrofit2/Retrofit;", "retrofit", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RetrofitClient {

    /* JADX INFO: renamed from: client$delegate, reason: from kotlin metadata */
    @NotNull
    private final i client = j.lazy(new Function0() { // from class: pro.xworld.app.net.normal.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RetrofitClient.client_delegate$lambda$0(this.f38107a);
        }
    });

    /* JADX INFO: renamed from: retrofit$delegate, reason: from kotlin metadata */
    @NotNull
    private final i retrofit = j.lazy(new Function0() { // from class: pro.xworld.app.net.normal.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RetrofitClient.retrofit_delegate$lambda$0(this.f38108a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient client_delegate$lambda$0(final RetrofitClient retrofitClient) {
        OkHttpClient.Builder builderNewBuilder = ClientBuilder.INSTANCE.getDefaultClient().newBuilder();
        retrofitClient.handleBuilder(builderNewBuilder);
        builderNewBuilder.addInterceptor(new LoggingInterceptor.Builder().loggable(false).setLevel(Level.BASIC).log(4).request("Request").response("Response").addHeader("log-header", "This is a log of request about header.").call(new o() { // from class: pro.xworld.app.net.normal.d
            @Override // ub.o
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return RetrofitClient.client_delegate$lambda$0$0(this.f38106a, (String) obj, (Integer) obj2, (Long) obj3, (String) obj4);
            }
        }).build());
        return builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client_delegate$lambda$0$0(RetrofitClient retrofitClient, String str, Integer num, Long l10, String str2) {
        retrofitClient.call(str, num, l10, str2);
        return Unit.INSTANCE;
    }

    private final Retrofit getRetrofit() {
        Object value = this.retrofit.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Retrofit) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Retrofit retrofit_delegate$lambda$0(RetrofitClient retrofitClient) {
        Retrofit.Builder builderBaseUrl = ClientBuilder.INSTANCE.getDefaultRetrofit().newBuilder().client(retrofitClient.getClient()).baseUrl(retrofitClient.getBaseUrl());
        Intrinsics.checkNotNull(builderBaseUrl);
        retrofitClient.handleBuilder(builderBaseUrl);
        return builderBaseUrl.build();
    }

    public void call(String uri, Integer httpStatus, Long cost, String msg) {
    }

    public <Service> Service create(Class<Service> service) {
        if (service != null) {
            return (Service) getRetrofit().create(service);
        }
        throw new RuntimeException("Api service is null!");
    }

    @NotNull
    public abstract String getBaseUrl();

    @NotNull
    public OkHttpClient getClient() {
        return (OkHttpClient) this.client.getValue();
    }

    public abstract void handleBuilder(@NotNull OkHttpClient.Builder builder);

    public void handleBuilder(@NotNull Retrofit.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }
}
