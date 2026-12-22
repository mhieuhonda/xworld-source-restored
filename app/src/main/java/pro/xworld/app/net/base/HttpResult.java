package pro.xworld.app.net.base;

import com.google.common.net.HttpHeaders;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HttpResult<T> {
    public int code;
    public T data;
    public Map<String, List<String>> header;
    public String message;

    public HttpResult(T t10, int i10, Map<String, List<String>> map) {
        this.data = t10;
        this.code = i10;
        this.header = map;
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getETag() {
        List<String> list = this.header.get(HttpHeaders.ETAG);
        if ((list == null || list.size() == 0) && ((list = this.header.get("etag")) == null || list.size() == 0)) {
            return null;
        }
        return list.get(0);
    }

    public String getMessage() {
        return this.message;
    }

    public String toString() {
        return "HttpResult{data=" + this.data + ", code=" + this.code + ", message='" + this.message + "', header=" + this.header + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public HttpResult(T t10, int i10, String str, Map<String, List<String>> map) {
        this.data = t10;
        this.code = i10;
        this.message = str;
        this.header = map;
    }
}
