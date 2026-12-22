package tech.sud.runtime.component.e;

import android.widget.FrameLayout;
import org.json.JSONObject;
import tech.sud.runtime.component.e.a;
import tech.sud.runtime.core.g;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f46268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f46269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.InterfaceC0681a f46270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f46271d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f46272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f46273f;

    public b(FrameLayout frameLayout, g gVar, Integer num) {
        this.f46268a = frameLayout;
        this.f46272e = gVar;
        this.f46273f = num;
    }

    private static int d(String str) {
        str.getClass();
        switch (str) {
            case "search":
                return 2;
            case "go":
                return 3;
            case "next":
                return 1;
            case "send":
                return 4;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        this.f46272e.a(9, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        this.f46272e.a(10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str) {
        this.f46272e.a(11, str);
    }

    private void c(String str) {
        if (str.length() == 0) {
            this.f46269b.c();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f46269b.a(jSONObject.optString("defaultValue"), jSONObject.optInt("maxLength"), jSONObject.optBoolean("multiple"), jSONObject.optBoolean("confirmHold", true), d(jSONObject.optString("confirmType")));
        } catch (Exception e10) {
            e10.printStackTrace();
            b();
        }
    }

    public void b(String str) {
        a aVar = this.f46269b;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    public void a(String str) {
        if (this.f46271d == null) {
            try {
                JSONObject jSONObject = new JSONObject();
                this.f46271d = jSONObject;
                jSONObject.put("errorMsg", "ok");
            } catch (Exception unused) {
                this.f46271d = null;
                a(-5);
                return;
            }
        }
        if (this.f46270c == null) {
            this.f46270c = new a.InterfaceC0681a() { // from class: tech.sud.runtime.component.e.b.1
                @Override // tech.sud.runtime.component.e.a.InterfaceC0681a
                public void a(String str2) {
                    try {
                        b.this.g(str2);
                    } catch (Exception unused2) {
                    }
                }

                @Override // tech.sud.runtime.component.e.a.InterfaceC0681a
                public void b(String str2) {
                    try {
                        b.this.e(str2);
                    } catch (Exception unused2) {
                    }
                }

                @Override // tech.sud.runtime.component.e.a.InterfaceC0681a
                public void c(String str2) {
                    try {
                        b.this.f(str2);
                    } catch (Exception unused2) {
                    }
                }

                @Override // tech.sud.runtime.component.e.a.InterfaceC0681a
                public void a(int i10) {
                    b.this.a(i10);
                }
            };
        }
        FrameLayout frameLayout = this.f46268a;
        if (frameLayout == null) {
            a(-1);
            return;
        }
        if (this.f46269b == null) {
            this.f46269b = new a(frameLayout.getContext(), this.f46270c, this.f46273f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 80;
            frameLayout.addView(this.f46269b, layoutParams);
        }
        c(str);
    }

    private void b() {
        a(-2);
    }

    public void a() {
        a aVar = this.f46269b;
        if (aVar != null) {
            this.f46268a.removeView(aVar);
            this.f46269b.a();
            this.f46269b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        this.f46272e.b(8, i10);
    }
}
