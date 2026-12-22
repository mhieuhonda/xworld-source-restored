package androidx.camera.core.impl;

import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.z3;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f3012b = new LinkedHashMap();

    public interface a {
        boolean filter(b bVar);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SessionConfig f3013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b4 f3014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final o3 f3015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f3016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3017e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3018f = false;

        public b(SessionConfig sessionConfig, b4 b4Var, o3 o3Var, List list) {
            this.f3013a = sessionConfig;
            this.f3014b = b4Var;
            this.f3015c = o3Var;
            this.f3016d = list;
        }

        public boolean a() {
            return this.f3018f;
        }

        public boolean b() {
            return this.f3017e;
        }

        public void c(boolean z10) {
            this.f3018f = z10;
        }

        public void d(boolean z10) {
            this.f3017e = z10;
        }

        public List<UseCaseConfigFactory.CaptureType> getCaptureTypes() {
            return this.f3016d;
        }

        public SessionConfig getSessionConfig() {
            return this.f3013a;
        }

        public o3 getStreamSpec() {
            return this.f3015c;
        }

        public b4 getUseCaseConfig() {
            return this.f3014b;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f3013a + ", mUseCaseConfig=" + this.f3014b + ", mStreamSpec=" + this.f3015c + ", mCaptureTypes=" + this.f3016d + ", mAttached=" + this.f3017e + ", mActive=" + this.f3018f + kotlinx.serialization.json.internal.b.END_OBJ;
        }
    }

    public z3(String str) {
        this.f3011a = str;
    }

    public static /* synthetic */ boolean a(b bVar) {
        return bVar.a() && bVar.b();
    }

    public final b e(String str, SessionConfig sessionConfig, b4 b4Var, o3 o3Var, List list) {
        b bVar = (b) this.f3012b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(sessionConfig, b4Var, o3Var, list);
        this.f3012b.put(str, bVar2);
        return bVar2;
    }

    public final Collection f(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3012b.entrySet()) {
            if (aVar == null || aVar.filter((b) entry.getValue())) {
                arrayList.add(((b) entry.getValue()).getSessionConfig());
            }
        }
        return arrayList;
    }

    public final Collection g(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3012b.entrySet()) {
            if (aVar == null || aVar.filter((b) entry.getValue())) {
                arrayList.add(((b) entry.getValue()).getUseCaseConfig());
            }
        }
        return arrayList;
    }

    public SessionConfig.g getActiveAndAttachedBuilder() {
        SessionConfig.g gVar = new SessionConfig.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3012b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (bVar.a() && bVar.b()) {
                String str = (String) entry.getKey();
                gVar.add(bVar.getSessionConfig());
                arrayList.add(str);
            }
        }
        androidx.camera.core.e2.d("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f3011a);
        return gVar;
    }

    public Collection<SessionConfig> getActiveAndAttachedSessionConfigs() {
        return DesugarCollections.unmodifiableCollection(f(new a() { // from class: androidx.camera.core.impl.y3
            @Override // androidx.camera.core.impl.z3.a
            public final boolean filter(z3.b bVar) {
                return z3.a(bVar);
            }
        }));
    }

    public SessionConfig.g getAttachedBuilder() {
        SessionConfig.g gVar = new SessionConfig.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3012b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (bVar.b()) {
                gVar.add(bVar.getSessionConfig());
                arrayList.add((String) entry.getKey());
            }
        }
        androidx.camera.core.e2.d("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f3011a);
        return gVar;
    }

    public Collection<SessionConfig> getAttachedSessionConfigs() {
        return DesugarCollections.unmodifiableCollection(f(new a() { // from class: androidx.camera.core.impl.w3
            @Override // androidx.camera.core.impl.z3.a
            public final boolean filter(z3.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<b4> getAttachedUseCaseConfigs() {
        return DesugarCollections.unmodifiableCollection(g(new a() { // from class: androidx.camera.core.impl.x3
            @Override // androidx.camera.core.impl.z3.a
            public final boolean filter(z3.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<b> getAttachedUseCaseInfo() {
        return DesugarCollections.unmodifiableCollection(h(new a() { // from class: androidx.camera.core.impl.v3
            @Override // androidx.camera.core.impl.z3.a
            public final boolean filter(z3.b bVar) {
                return bVar.b();
            }
        }));
    }

    public final Collection h(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3012b.entrySet()) {
            if (aVar == null || aVar.filter((b) entry.getValue())) {
                arrayList.add((b) entry.getValue());
            }
        }
        return arrayList;
    }

    public boolean isUseCaseAttached(String str) {
        if (this.f3012b.containsKey(str)) {
            return ((b) this.f3012b.get(str)).b();
        }
        return false;
    }

    public void removeUseCase(String str) {
        this.f3012b.remove(str);
    }

    public void setUseCaseActive(String str, SessionConfig sessionConfig, b4 b4Var, o3 o3Var, List<UseCaseConfigFactory.CaptureType> list) {
        e(str, sessionConfig, b4Var, o3Var, list).c(true);
    }

    public void setUseCaseAttached(String str, SessionConfig sessionConfig, b4 b4Var, o3 o3Var, List<UseCaseConfigFactory.CaptureType> list) {
        e(str, sessionConfig, b4Var, o3Var, list).d(true);
        updateUseCase(str, sessionConfig, b4Var, o3Var, list);
    }

    public void setUseCaseDetached(String str) {
        if (this.f3012b.containsKey(str)) {
            b bVar = (b) this.f3012b.get(str);
            bVar.d(false);
            if (bVar.a()) {
                return;
            }
            this.f3012b.remove(str);
        }
    }

    public void setUseCaseInactive(String str) {
        if (this.f3012b.containsKey(str)) {
            b bVar = (b) this.f3012b.get(str);
            bVar.c(false);
            if (bVar.b()) {
                return;
            }
            this.f3012b.remove(str);
        }
    }

    public void updateUseCase(String str, SessionConfig sessionConfig, b4 b4Var, o3 o3Var, List<UseCaseConfigFactory.CaptureType> list) {
        if (this.f3012b.containsKey(str)) {
            b bVar = new b(sessionConfig, b4Var, o3Var, list);
            b bVar2 = (b) this.f3012b.get(str);
            bVar.d(bVar2.b());
            bVar.c(bVar2.a());
            this.f3012b.put(str, bVar);
        }
    }
}
