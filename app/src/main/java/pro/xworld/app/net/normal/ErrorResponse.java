package pro.xworld.app.net.normal;

import androidx.core.app.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lpro/xworld/app/net/normal/ErrorResponse;", o5.a.GPS_DIRECTION_TRUE, "Lpro/xworld/app/net/normal/BaseResponse;", ru.ok.android.sdk.d.PARAM_CODE, "", v.CATEGORY_MESSAGE, "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "setCode", "(I)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ErrorResponse<T> extends BaseResponse<T> {
    private int code;
    private String msg;

    /* JADX WARN: Multi-variable type inference failed */
    public ErrorResponse() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    @Override // pro.xworld.app.net.normal.BaseResponse
    public int getCode() {
        return this.code;
    }

    @Override // pro.xworld.app.net.normal.BaseResponse
    public String getMsg() {
        return this.msg;
    }

    @Override // pro.xworld.app.net.normal.BaseResponse
    public void setCode(int i10) {
        this.code = i10;
    }

    @Override // pro.xworld.app.net.normal.BaseResponse
    public void setMsg(String str) {
        this.msg = str;
    }

    public ErrorResponse(int i10, String str) {
        this.code = i10;
        this.msg = str;
    }

    public /* synthetic */ ErrorResponse(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? -1 : i10, (i11 & 2) != 0 ? null : str);
    }
}
