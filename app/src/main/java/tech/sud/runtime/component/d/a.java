package tech.sud.runtime.component.d;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import tech.sud.runtime.a.a;
import tech.sud.runtime.component.h.f;
import tech.sud.runtime.core.g;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a.InterfaceC0679a> f46243a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f46244b;

    public a(g gVar) {
        this.f46244b = gVar;
    }

    public void a(String str, String str2) {
        if (str.equals("@onState") && this.f46243a.containsKey("@sudGameStarted") && str2.contains("\"state\":\"running\"")) {
            a("@sudGameStarted", "1");
        }
        if (!this.f46243a.containsKey(str)) {
            f.d("SudNative", "J: " + str + " not found");
            return;
        }
        if (this.f46243a.containsKey("@interfaceCounter2")) {
            this.f46243a.get("@interfaceCounter2").a(new JSONArray().put(str).put(str2).toString());
        } else if (this.f46243a.containsKey("@interfaceCounter")) {
            this.f46243a.get("@interfaceCounter").a(str);
        }
        try {
            this.f46243a.get(str).a(str2);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void b(String str, String str2) {
        this.f46244b.a(1, new JSONArray().put(str).put(str2).toString());
    }

    public boolean a(String str) {
        return this.f46243a.containsKey(str);
    }

    public void a(String str, a.InterfaceC0679a interfaceC0679a) {
        if (this.f46243a.containsKey(str)) {
            f.d("SudNative", "J: " + str + " has been registered");
        }
        this.f46243a.put(str, interfaceC0679a);
    }

    public void a() {
        this.f46243a.clear();
    }
}
