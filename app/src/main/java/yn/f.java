package yn;

import com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f48034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JsonObject f48035c;

    public f(int i10, String str, JsonObject jsonObject) {
        this.f48033a = i10;
        this.f48034b = str;
        this.f48035c = jsonObject;
    }

    public static f failedResponse(int i10, String str) {
        return new f(i10, str, null);
    }

    public static f successResponse(JsonObject jsonObject) {
        return new f(0, "", jsonObject);
    }

    public String getMsg() {
        return this.f48034b;
    }

    public JsonObject getParams() {
        return this.f48035c;
    }

    public int getRet() {
        return this.f48033a;
    }

    public void setMsg(String str) {
        this.f48034b = str;
    }

    public void setParams(JsonObject jsonObject) {
        this.f48035c = jsonObject;
    }

    public void setRet(int i10) {
        this.f48033a = i10;
    }
}
