package pro.xworld.app.net.base;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B-\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001b\u001a\u00020\tH\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0005\u001a\u0004\u0018\u00018\u0001X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lpro/xworld/app/net/base/OddResult1;", "T1", "T2", "", "data", "data2", ru.ok.android.sdk.d.PARAM_CODE, "", "message", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/String;)V", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getData2", "setData2", "getCode", "()I", "setCode", "(I)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "toString", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OddResult1<T1, T2> {
    private int code;
    private T1 data;

    /* JADX INFO: renamed from: data2, reason: from kotlin metadata and from toString */
    private T2 last_login_type;
    private String message;

    public OddResult1(T1 t12, T2 t22, int i10, String str) {
        this.data = t12;
        this.last_login_type = t22;
        this.code = i10;
        this.message = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final T1 getData() {
        return this.data;
    }

    public final T2 getData2() {
        return this.last_login_type;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setCode(int i10) {
        this.code = i10;
    }

    public final void setData(T1 t12) {
        this.data = t12;
    }

    public final void setData2(T2 t22) {
        this.last_login_type = t22;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    @NotNull
    public String toString() {
        return "OddResult{data=" + this.data + ", last_login_type=" + this.last_login_type + ", code=" + this.code + ", message='" + this.message + "'}";
    }
}
