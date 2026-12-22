package rxhttp.wrapper.parse;

import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.Response;
import rxhttp.wrapper.utils.o;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f implements b {
    protected final Type[] types;

    public f() {
        this.types = o.getActualTypeParameters(getClass());
    }

    @Override // rxhttp.wrapper.parse.b
    public abstract /* synthetic */ Object onParse(Response response) throws IOException;

    public f(Type... typeArr) {
        this.types = typeArr;
    }
}
