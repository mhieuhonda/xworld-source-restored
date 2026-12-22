package tech.sud.runtime.a;

import android.app.Activity;
import android.widget.FrameLayout;
import java.util.HashMap;
import tech.sud.runtime.a.a;
import tech.sud.runtime.component.h.f;
import tech.sud.runtime.core.g;

/* JADX INFO: loaded from: classes8.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private tech.sud.runtime.core.b f46107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f46108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final tech.sud.runtime.component.d.a f46109c;

    public c() {
        g gVar = new g();
        this.f46108b = gVar;
        this.f46109c = new tech.sud.runtime.component.d.a(gVar);
    }

    @Override // tech.sud.runtime.a.a
    public void a(Activity activity, HashMap<String, String> map) {
        this.f46107a = new tech.sud.runtime.core.b(activity, this.f46108b, map, this.f46109c);
    }

    @Override // tech.sud.runtime.a.a
    public void b() {
        this.f46107a.h();
    }

    @Override // tech.sud.runtime.a.a
    public void c() {
        this.f46107a.g();
    }

    @Override // tech.sud.runtime.a.a
    public void d() {
        this.f46107a.f();
    }

    @Override // tech.sud.runtime.a.a
    public String[] e() {
        return this.f46107a.i();
    }

    @Override // tech.sud.runtime.a.a
    public Object a() {
        return this.f46107a.f46430a;
    }

    @Override // tech.sud.runtime.a.a
    public void b(String str, String str2) {
        tech.sud.runtime.core.b bVar = this.f46107a;
        if (bVar != null) {
            bVar.b(str, str2);
        }
    }

    @Override // tech.sud.runtime.a.a
    public void a(FrameLayout frameLayout) {
        this.f46107a.a(frameLayout);
    }

    @Override // tech.sud.runtime.a.a
    public void a(boolean z10) {
        this.f46107a.a();
    }

    @Override // tech.sud.runtime.a.a
    public void a(String str, a.InterfaceC0679a interfaceC0679a) {
        this.f46109c.a(str, interfaceC0679a);
    }

    @Override // tech.sud.runtime.a.a
    public void a(String str, String str2) {
        tech.sud.runtime.core.b bVar = this.f46107a;
        if (bVar == null || bVar.f46431b) {
            return;
        }
        this.f46109c.b(str, str2);
    }

    @Override // tech.sud.runtime.a.a
    public void a(b bVar) {
        g.a(bVar);
        f.a(bVar);
    }
}
