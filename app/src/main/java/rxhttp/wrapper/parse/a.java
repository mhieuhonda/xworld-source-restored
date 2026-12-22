package rxhttp.wrapper.parse;

import java.io.IOException;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a implements b {
    public final b parser;

    public a(b bVar) {
        this.parser = bVar;
    }

    @Override // rxhttp.wrapper.parse.b
    public ko.f onParse(@NotNull Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new ko.b(responseBodyBody.get$contentType(), responseBodyBody.get$contentLength())).build();
        if (!responseBuild.getIsSuccessful()) {
            try {
                return ko.f.error(fo.d.buffer(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        int iCode = responseBuild.code();
        if (iCode != 204 && iCode != 205) {
            return ko.f.success(this.parser.onParse(response), responseBuild);
        }
        responseBodyBody.close();
        return ko.f.success(null, responseBuild);
    }
}
