package hn;

import android.content.Context;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.annotations.NonNull;
import io.reactivex.functions.Cancellable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import pro.xworld.app.net.base.AddHeadersInterceptor;
import pro.xworld.app.net.base.RequestException;
import pro.xworld.app.net.base.ResultParse;
import pro.xworld.app.net.normal.logging.Level;
import pro.xworld.app.net.normal.logging.LoggingInterceptor;
import pro.xworld.app.notify.SAUtils;
import ub.o;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static OkHttpClient f25534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MediaType f25535b = MediaType.INSTANCE.parse("application/json; charset=utf-8");

    public class a implements ObservableOnSubscribe {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f25536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f25537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f25538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ResultParse f25539d;

        /* JADX INFO: renamed from: hn.c$a$a, reason: collision with other inner class name */
        public class C0389a implements Cancellable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Call f25540a;

            public C0389a(Call call) {
                this.f25540a = call;
            }

            @Override // io.reactivex.functions.Cancellable
            public void cancel() throws Exception {
                this.f25540a.cancel();
            }
        }

        public a(String str, String str2, Map map, ResultParse resultParse) {
            this.f25536a = str;
            this.f25537b = str2;
            this.f25538c = map;
            this.f25539d = resultParse;
        }

        @Override // io.reactivex.ObservableOnSubscribe
        public void subscribe(@NonNull ObservableEmitter<T> observableEmitter) throws Exception {
            Request.Builder builderUrl = new Request.Builder().url(this.f25536a);
            Map map = this.f25538c;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    builderUrl.header((String) entry.getKey(), (String) entry.getValue());
                }
            }
            Call callNewCall = c.f25534a.newCall(builderUrl.post(RequestBody.create(c.f25535b, this.f25537b)).build());
            observableEmitter.setCancellable(new C0389a(callNewCall));
            try {
                Response responseExecute = callNewCall.execute();
                int iCode = responseExecute.code();
                ResponseBody responseBodyBody = responseExecute.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                HashMap map2 = new HashMap();
                for (String str : responseExecute.headers().names()) {
                    map2.put(str, Arrays.asList(responseExecute.headers().get(str)));
                }
                if (observableEmitter.isDisposed()) {
                    return;
                }
                if (iCode == 200) {
                    observableEmitter.onNext(this.f25539d.parse(strString));
                } else {
                    observableEmitter.onError(new RequestException(iCode, "request error."));
                }
            } catch (Exception e10) {
                if (observableEmitter.isDisposed()) {
                    e10.printStackTrace();
                } else {
                    observableEmitter.onError(e10);
                }
            }
        }
    }

    public static /* synthetic */ Unit a(String str, Integer num, Long l10, String str2) {
        SAUtils.INSTANCE.reportApi(str, num, l10, str2);
        return null;
    }

    public static <T> ObservableOnSubscribe<T> getPostObservable(String str, String str2, Map<String, String> map, ResultParse<T> resultParse) {
        return new a(str, str2, map, resultParse);
    }

    public static void init(Context context) {
        f25534a = new OkHttpClient.Builder().addInterceptor(new AddHeadersInterceptor(context)).addInterceptor(new LoggingInterceptor.Builder().loggable(false).setLevel(Level.BASIC).log(4).request("Request").response("Response").addHeader("log-header", "This is a log of request about header.").call(new o() { // from class: hn.b
            @Override // ub.o
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return c.a((String) obj, (Integer) obj2, (Long) obj3, (String) obj4);
            }
        }).build()).build();
    }
}
