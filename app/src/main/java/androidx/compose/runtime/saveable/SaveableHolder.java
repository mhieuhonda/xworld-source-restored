package androidx.compose.runtime.saveable;

import androidx.compose.runtime.o2;
import androidx.compose.runtime.saveable.b;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SaveableHolder implements e, o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f8178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f8179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f8182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b.a f8183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f8184g = new Function0<Object>() { // from class: androidx.compose.runtime.saveable.SaveableHolder$valueProvider$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            d dVar = this.this$0.f8178a;
            SaveableHolder saveableHolder = this.this$0;
            Object obj = saveableHolder.f8181d;
            if (obj != null) {
                return dVar.save(saveableHolder, obj);
            }
            throw new IllegalArgumentException("Value should be initialized");
        }
    };

    public SaveableHolder(@NotNull d dVar, b bVar, @NotNull String str, Object obj, @NotNull Object[] objArr) {
        this.f8178a = dVar;
        this.f8179b = bVar;
        this.f8180c = str;
        this.f8181d = obj;
        this.f8182e = objArr;
    }

    public final void a() {
        b bVar = this.f8179b;
        if (this.f8183f == null) {
            if (bVar != null) {
                RememberSaveableKt.b(bVar, this.f8184g.invoke());
                this.f8183f = bVar.registerProvider(this.f8180c, this.f8184g);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.f8183f + ") is not null").toString());
    }

    @Override // androidx.compose.runtime.saveable.e
    public boolean canBeSaved(@NotNull Object obj) {
        b bVar = this.f8179b;
        return bVar == null || bVar.canBeSaved(obj);
    }

    public final Object getValueIfInputsDidntChange(@NotNull Object[] objArr) {
        if (Arrays.equals(objArr, this.f8182e)) {
            return this.f8181d;
        }
        return null;
    }

    @Override // androidx.compose.runtime.o2
    public void onAbandoned() {
        b.a aVar = this.f8183f;
        if (aVar != null) {
            aVar.unregister();
        }
    }

    @Override // androidx.compose.runtime.o2
    public void onForgotten() {
        b.a aVar = this.f8183f;
        if (aVar != null) {
            aVar.unregister();
        }
    }

    @Override // androidx.compose.runtime.o2
    public void onRemembered() {
        a();
    }

    public final void update(@NotNull d dVar, b bVar, @NotNull String str, Object obj, @NotNull Object[] objArr) {
        boolean z10;
        boolean z11 = true;
        if (this.f8179b != bVar) {
            this.f8179b = bVar;
            z10 = true;
        } else {
            z10 = false;
        }
        if (Intrinsics.areEqual(this.f8180c, str)) {
            z11 = z10;
        } else {
            this.f8180c = str;
        }
        this.f8178a = dVar;
        this.f8181d = obj;
        this.f8182e = objArr;
        b.a aVar = this.f8183f;
        if (aVar == null || !z11) {
            return;
        }
        if (aVar != null) {
            aVar.unregister();
        }
        this.f8183f = null;
        a();
    }
}
