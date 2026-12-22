package pro.xworld.app.net.normal;

import androidx.core.app.v;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0005\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014¨\u0006\u001f"}, d2 = {"Lpro/xworld/app/net/normal/BaseResponse;", o5.a.GPS_DIRECTION_TRUE, "Ljava/io/Serializable;", "<init>", "()V", ru.ok.android.sdk.d.PARAM_CODE, "", "getCode", "()I", "setCode", "(I)V", "data", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", v.CATEGORY_MESSAGE, "", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "msg1", "getMsg1", "setMsg1", "isSuccess", "", "()Z", "message", "getMessage", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class BaseResponse<T> implements Serializable {

    @SerializedName(alternate = {"ret"}, value = ru.ok.android.sdk.d.PARAM_CODE)
    private int code;

    @SerializedName("data")
    private T data;

    @SerializedName(alternate = {v.CATEGORY_MESSAGE}, value = "message")
    private String msg;

    @SerializedName(alternate = {"error"}, value = "user_msg")
    private String msg1;

    public int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMessage() {
        String msg = getMsg();
        if (msg != null && msg.length() != 0) {
            return getMsg();
        }
        String str = this.msg1;
        return (str == null || str.length() == 0) ? "" : this.msg1;
    }

    public String getMsg() {
        return this.msg;
    }

    public final String getMsg1() {
        return this.msg1;
    }

    public final boolean isSuccess() {
        return getCode() == 0 || getCode() == 200;
    }

    public void setCode(int i10) {
        this.code = i10;
    }

    public final void setData(T t10) {
        this.data = t10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public final void setMsg1(String str) {
        this.msg1 = str;
    }
}
