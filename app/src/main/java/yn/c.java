package yn;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import j$.util.Objects;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import pro.xworld.app.webview.jsbridge.JSBridgeParseException;
import pro.xworld.app.webview.jsbridge.JsMethod;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f48022e = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f48023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f48024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f48025c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f48026d = new HashMap();

    public c(h hVar, b bVar) {
        this.f48023a = hVar;
        this.f48024b = bVar;
        a();
    }

    public final void a() {
        for (Class<?> superclass = this.f48023a.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            b(superclass);
        }
    }

    public final void b(Class cls) {
        for (Method method : cls.getMethods()) {
            JsMethod jsMethod = (JsMethod) method.getAnnotation(JsMethod.class);
            if (jsMethod != null) {
                String strName = jsMethod.name();
                long jPermission = jsMethod.permission();
                if (!TextUtils.isEmpty(strName) && !this.f48025c.containsKey(strName)) {
                    this.f48025c.put(strName, method);
                    this.f48026d.put(strName, Long.valueOf(jPermission));
                }
            }
        }
    }

    public boolean handle(Activity activity, WebView webView, String str, String str2) {
        String message;
        try {
            e eVar = this.f48024b.parse(activity, webView, str, str2);
            String str3 = f48022e;
            Objects.toString(eVar);
            String methodName = eVar.getMethodName();
            Long l10 = (Long) this.f48026d.get(methodName);
            long jLongValue = l10 != null ? l10.longValue() : 255L;
            Long lValueOf = Long.valueOf(jLongValue);
            boolean zHasVisitPermission = zn.a.getInstance().hasVisitPermission(str, jLongValue);
            String.format("%s, handle, permission: %s", str, Boolean.valueOf(zHasVisitPermission));
            if (!zHasVisitPermission) {
                eVar.getJsCall().callback(f.failedResponse(20, "no permission access method, need: " + lValueOf));
                return false;
            }
            Method method = (Method) this.f48025c.get(methodName);
            if (method != null) {
                try {
                    method.invoke(this.f48023a, eVar);
                    return true;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    try {
                        message = e10.getCause().getMessage();
                    } catch (Exception unused) {
                        message = e10.getMessage();
                    }
                    eVar.getJsCall().callback(f.failedResponse(11, message));
                }
            } else {
                Log.w(str3, "not found method: " + methodName);
                eVar.getJsCall().callback(f.failedResponse(10, "method not found."));
            }
            return false;
        } catch (JSBridgeParseException e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
