package rxhttp.wrapper.parse;

import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.Response;
import rxhttp.wrapper.utils.o;

/* JADX INFO: loaded from: classes8.dex */
public class c<T> extends f {
    public c() {
    }

    public static <T> b wrap(Type type) {
        Type actualType = o.getActualType(type);
        if (actualType == null) {
            actualType = type;
        }
        c cVar = new c(actualType);
        return actualType == type ? cVar : new a(cVar);
    }

    @Override // rxhttp.wrapper.parse.f, rxhttp.wrapper.parse.b
    public T onParse(Response response) throws IOException {
        return (T) rxhttp.wrapper.utils.c.convert(response, this.types[0]);
    }

    public c(Type type) {
        super(type);
    }
}
