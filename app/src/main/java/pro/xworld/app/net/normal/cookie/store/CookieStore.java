package pro.xworld.app.net.normal.cookie.store;

import java.util.List;
import kotlin.Metadata;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H&J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\bH&J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0010\u001a\u00020\u000fH&R\u001c\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lpro/xworld/app/net/normal/cookie/store/CookieStore;", "", "saveCookie", "", "url", "Lokhttp3/HttpUrl;", "cookie", "", "Lokhttp3/Cookie;", "loadCookie", "allCookie", "getAllCookie", "()Ljava/util/List;", "getCookie", "removeCookie", "", "removeAllCookie", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CookieStore {
    List<Cookie> getAllCookie();

    List<Cookie> getCookie(HttpUrl url);

    @NotNull
    List<Cookie> loadCookie(HttpUrl url);

    boolean removeAllCookie();

    boolean removeCookie(HttpUrl url);

    boolean removeCookie(HttpUrl url, Cookie cookie);

    void saveCookie(HttpUrl url, List<Cookie> cookie);

    void saveCookie(HttpUrl url, Cookie cookie);
}
