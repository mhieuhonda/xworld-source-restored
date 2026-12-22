package pro.xworld.app.net.normal.cookie.store;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0007\u001a\u00020\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lpro/xworld/app/net/normal/cookie/store/SerializableHttpCookie;", "Ljava/io/Serializable;", "cookie", "Lokhttp3/Cookie;", "<init>", "(Lokhttp3/Cookie;)V", "clientCookie", "getCookie", "writeObject", "", "out", "Ljava/io/ObjectOutputStream;", "readObject", "in", "Ljava/io/ObjectInputStream;", "Companion", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SerializableHttpCookie implements Serializable {
    private static final long serialVersionUID = 6374381323722046732L;
    private transient Cookie clientCookie;

    @NotNull
    private final transient Cookie cookie;

    public SerializableHttpCookie(@NotNull Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        this.cookie = cookie;
    }

    private final void readObject(ObjectInputStream in2) throws ClassNotFoundException, IOException {
        Object object = in2.readObject();
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        Object object2 = in2.readObject();
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.String");
        long j10 = in2.readLong();
        Object object3 = in2.readObject();
        Intrinsics.checkNotNull(object3, "null cannot be cast to non-null type kotlin.String");
        String str = (String) object3;
        Object object4 = in2.readObject();
        Intrinsics.checkNotNull(object4, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) object4;
        boolean z10 = in2.readBoolean();
        boolean z11 = in2.readBoolean();
        boolean z12 = in2.readBoolean();
        in2.readBoolean();
        Cookie.Builder builderExpiresAt = new Cookie.Builder().name((String) object).value((String) object2).expiresAt(j10);
        Cookie.Builder builderPath = (z12 ? builderExpiresAt.hostOnlyDomain(str) : builderExpiresAt.domain(str)).path(str2);
        if (z10) {
            builderPath = builderPath.secure();
        }
        if (z11) {
            builderPath = builderPath.httpOnly();
        }
        this.clientCookie = builderPath.build();
    }

    private final void writeObject(ObjectOutputStream out) throws IOException {
        out.writeObject(this.cookie.name());
        out.writeObject(this.cookie.value());
        out.writeLong(this.cookie.expiresAt());
        out.writeObject(this.cookie.domain());
        out.writeObject(this.cookie.path());
        out.writeBoolean(this.cookie.secure());
        out.writeBoolean(this.cookie.httpOnly());
        out.writeBoolean(this.cookie.hostOnly());
        out.writeBoolean(this.cookie.persistent());
    }

    @NotNull
    public final Cookie getCookie() {
        Cookie cookie = this.cookie;
        Cookie cookie2 = this.clientCookie;
        if (cookie2 == null) {
            return cookie;
        }
        Intrinsics.checkNotNull(cookie2, "null cannot be cast to non-null type okhttp3.Cookie");
        return cookie2;
    }
}
