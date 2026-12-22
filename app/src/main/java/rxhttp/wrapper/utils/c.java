package rxhttp.wrapper.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.Response;
import okhttp3.ResponseBody;
import rxhttp.wrapper.entity.ParameterizedTypeImpl;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    public static <T> T convert(Response response, Type type) throws IOException {
        ResponseBody responseBodyThrowIfFail = fo.d.throwIfFail(response);
        if (type == ResponseBody.class) {
            try {
                return (T) fo.d.buffer(responseBodyThrowIfFail);
            } finally {
                responseBodyThrowIfFail.close();
            }
        }
        if (rxhttp.b.get().isAndroid() && type == Bitmap.class) {
            return (T) BitmapFactory.decodeStream(responseBodyThrowIfFail.byteStream());
        }
        return (T) ((ho.e) fo.d.request(response).tag(ho.e.class)).convert(responseBodyThrowIfFail, type, fo.d.needDecodeResult(response));
    }

    public static <T> T convertTo(Response response, Type type, Type... typeArr) throws IOException {
        return (T) convert(response, ParameterizedTypeImpl.get(type, typeArr));
    }

    public static <T> T convertToParameterized(Response response, Type type, Type... typeArr) throws IOException {
        return (T) convert(response, ParameterizedTypeImpl.getParameterized(type, typeArr));
    }
}
