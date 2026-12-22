package pro.xworld.app.net.http;

import he.f;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import pro.xworld.app.net.base.HttpResult;

/* JADX INFO: loaded from: classes7.dex */
public class Response {
    private final HttpResult<InputStream> result;

    public Response(HttpResult<InputStream> httpResult) {
        this.result = httpResult;
    }

    public InputStream byteStream() {
        return this.result.data;
    }

    public byte[] bytes() throws IOException {
        InputStream inputStream = this.result.data;
        if (inputStream != null) {
            return f.toByteArray(inputStream);
        }
        return null;
    }

    public void close() {
        InputStream inputStream = this.result.data;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public int code() {
        return this.result.code;
    }

    public int contentLength() {
        InputStream inputStream = this.result.data;
        if (inputStream == null) {
            return 0;
        }
        try {
            return inputStream.available();
        } catch (IOException e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public Map<String, List<String>> headers() {
        return this.result.header;
    }
}
