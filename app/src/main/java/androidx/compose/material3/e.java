package androidx.compose.material3;

import androidx.compose.material3.b2;
import androidx.compose.ui.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b2.b {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.InterfaceC0137c f7410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.InterfaceC0137c f7411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7412c;

    public e(@NotNull c.InterfaceC0137c interfaceC0137c, @NotNull c.InterfaceC0137c interfaceC0137c2, int i10) {
        this.f7410a = interfaceC0137c;
        this.f7411b = interfaceC0137c2;
        this.f7412c = i10;
    }

    public static /* synthetic */ e copy$default(e eVar, c.InterfaceC0137c interfaceC0137c, c.InterfaceC0137c interfaceC0137c2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC0137c = eVar.f7410a;
        }
        if ((i11 & 2) != 0) {
            interfaceC0137c2 = eVar.f7411b;
        }
        if ((i11 & 4) != 0) {
            i10 = eVar.f7412c;
        }
        return eVar.copy(interfaceC0137c, interfaceC0137c2, i10);
    }

    @NotNull
    public final e copy(@NotNull c.InterfaceC0137c interfaceC0137c, @NotNull c.InterfaceC0137c interfaceC0137c2, int i10) {
        return new e(interfaceC0137c, interfaceC0137c2, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f7410a, eVar.f7410a) && Intrinsics.areEqual(this.f7411b, eVar.f7411b) && this.f7412c == eVar.f7412c;
    }

    public int hashCode() {
        return (((this.f7410a.hashCode() * 31) + this.f7411b.hashCode()) * 31) + this.f7412c;
    }

    @Override // androidx.compose.material3.b2.b
    /* JADX INFO: renamed from: position-JVtK1S4 */
    public int mo1554positionJVtK1S4(@NotNull o4.s sVar, long j10, int i10) {
        int iAlign = this.f7411b.align(0, sVar.getHeight());
        return sVar.getTop() + iAlign + (-this.f7410a.align(0, i10)) + this.f7412c;
    }

    @NotNull
    public String toString() {
        return "Vertical(menuAlignment=" + this.f7410a + ", anchorAlignment=" + this.f7411b + ", offset=" + this.f7412c + ')';
    }
}
