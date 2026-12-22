package pro.xworld.app.net.base;

import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.base.RequestResult;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JT\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\t\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0010\u0018\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\u0012J\\\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\t\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0010\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\u0012J\\\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\t\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0010\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\u0012J\\\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\t\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0010\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\u0012Jh\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\t\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0010\u0018\u00010\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\u0012Jh\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u001c\u0012\u0004\u0012\u0002H\u001d0\u001b0\t\"\u0004\b\u0000\u0010\u001c\"\u0004\b\u0001\u0010\u001d2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0010\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u001c\u0012\u0004\u0012\u0002H\u001d0\u001eJh\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u001c\u0012\u0004\u0012\u0002H\u001d0 0\t\"\u0004\b\u0000\u0010\u001c\"\u0004\b\u0001\u0010\u001d2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0010\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u001c\u0012\u0004\u0012\u0002H\u001d0!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\""}, d2 = {"Lpro/xworld/app/net/base/DataRespository;", "", "httpRespository", "Lpro/xworld/app/net/base/HttpRespository;", "<init>", "(Lpro/xworld/app/net/base/HttpRespository;)V", "getHttpRespository", "()Lpro/xworld/app/net/base/HttpRespository;", "get", "Lpro/xworld/app/net/base/RequestResult;", "Lpro/xworld/app/net/base/HttpResult;", o5.a.GPS_DIRECTION_TRUE, "url", "", "header", "", "", "responseParse", "Lpro/xworld/app/net/base/ResponseParser;", "post", PushMessagingService.KEY_BODY, "delete", "postJson", "json", "postForm", "params", "postOddJson", "Lpro/xworld/app/net/base/OddResult;", "T1", "T2", "Lpro/xworld/app/net/base/OddResponse;", "postOddJson1", "Lpro/xworld/app/net/base/OddResult1;", "Lpro/xworld/app/net/base/OddResponse1;", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DataRespository {

    @NotNull
    private final HttpRespository httpRespository;

    public DataRespository(@NotNull HttpRespository httpRespository) {
        Intrinsics.checkNotNullParameter(httpRespository, "httpRespository");
        this.httpRespository = httpRespository;
    }

    @NotNull
    public final <T> RequestResult<HttpResult<T>> delete(@NotNull String url, Map<String, ? extends List<String>> header, @NotNull String body, @NotNull ResponseParser<HttpResult<T>> responseParse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(responseParse, "responseParse");
        try {
            String strDelete = this.httpRespository.delete(url, header, body);
            if (strDelete == null) {
                return new RequestResult.Error(new Exception("request error"));
            }
            HttpResult<T> httpResult = responseParse.parse(strDelete);
            return httpResult != null ? new RequestResult.Success(httpResult) : new RequestResult.Error(new Exception("parse error"));
        } catch (Exception e10) {
            return new RequestResult.Error(e10);
        }
    }

    @NotNull
    public final <T> RequestResult<HttpResult<T>> get(@NotNull String url, Map<String, ? extends List<String>> header, @NotNull ResponseParser<HttpResult<T>> responseParse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(responseParse, "responseParse");
        try {
            String str = this.httpRespository.get(url, header);
            if (str == null) {
                return new RequestResult.Error(new Exception("request error"));
            }
            HttpResult<T> httpResult = responseParse.parse(str);
            return httpResult != null ? new RequestResult.Success(httpResult) : new RequestResult.Error(new Exception("parse error"));
        } catch (Exception e10) {
            return new RequestResult.Error(e10);
        }
    }

    @NotNull
    public final HttpRespository getHttpRespository() {
        return this.httpRespository;
    }

    @NotNull
    public final <T> RequestResult<HttpResult<T>> post(@NotNull String url, Map<String, ? extends List<String>> header, @NotNull String body, @NotNull ResponseParser<HttpResult<T>> responseParse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(responseParse, "responseParse");
        try {
            String strPost = this.httpRespository.post(url, header, body);
            if (strPost == null) {
                return new RequestResult.Error(new Exception("request error"));
            }
            HttpResult<T> httpResult = responseParse.parse(strPost);
            return httpResult != null ? new RequestResult.Success(httpResult) : new RequestResult.Error(new Exception("parse error"));
        } catch (Exception e10) {
            return new RequestResult.Error(e10);
        }
    }

    @NotNull
    public final <T> RequestResult<HttpResult<T>> postForm(@NotNull String url, Map<String, ? extends List<String>> header, @NotNull Map<String, ? extends Object> params, @NotNull ResponseParser<HttpResult<T>> responseParse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(responseParse, "responseParse");
        try {
            String strPostForm = this.httpRespository.postForm(url, header, params);
            if (strPostForm == null) {
                return new RequestResult.Error(new Exception("request error"));
            }
            HttpResult<T> httpResult = responseParse.parse(strPostForm);
            return httpResult != null ? new RequestResult.Success(httpResult) : new RequestResult.Error(new Exception("parse error"));
        } catch (Exception e10) {
            return new RequestResult.Error(e10);
        }
    }

    @NotNull
    public final <T> RequestResult<HttpResult<T>> postJson(@NotNull String url, Map<String, ? extends List<String>> header, @NotNull String json, @NotNull ResponseParser<HttpResult<T>> responseParse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(responseParse, "responseParse");
        try {
            String strPostJson = this.httpRespository.postJson(url, header, json);
            if (strPostJson == null) {
                return new RequestResult.Error(new Exception("request error"));
            }
            HttpResult<T> httpResult = responseParse.parse(strPostJson);
            return httpResult != null ? new RequestResult.Success(httpResult) : new RequestResult.Error(new Exception("parse error"));
        } catch (Exception e10) {
            return new RequestResult.Error(e10);
        }
    }

    @NotNull
    public final <T1, T2> RequestResult<OddResult<T1, T2>> postOddJson(@NotNull String url, Map<String, ? extends List<String>> header, @NotNull String json, @NotNull OddResponse<T1, T2> responseParse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(responseParse, "responseParse");
        try {
            String strPostJson = this.httpRespository.postJson(url, header, json);
            return strPostJson != null ? new RequestResult.Success(responseParse.parse(strPostJson)) : new RequestResult.Error(new Exception("request error"));
        } catch (Exception e10) {
            return new RequestResult.Error(e10);
        }
    }

    @NotNull
    public final <T1, T2> RequestResult<OddResult1<T1, T2>> postOddJson1(@NotNull String url, Map<String, ? extends List<String>> header, @NotNull String json, @NotNull OddResponse1<T1, T2> responseParse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(responseParse, "responseParse");
        try {
            String strPostJson = this.httpRespository.postJson(url, header, json);
            return strPostJson != null ? new RequestResult.Success(responseParse.parse(strPostJson)) : new RequestResult.Error(new Exception("request error"));
        } catch (Exception e10) {
            return new RequestResult.Error(e10);
        }
    }
}
