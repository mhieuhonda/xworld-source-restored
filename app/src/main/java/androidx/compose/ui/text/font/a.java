package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements l {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0.e f10405b;

    /* JADX INFO: renamed from: androidx.compose.ui.text.font.a$a, reason: collision with other inner class name */
    public interface InterfaceC0156a {
    }

    public /* synthetic */ a(int i10, InterfaceC0156a interfaceC0156a, a0.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, interfaceC0156a, eVar);
    }

    @Override // androidx.compose.ui.text.font.l
    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ, reason: not valid java name */
    public final int mo3392getLoadingStrategyPKNRLFQ() {
        return this.f10404a;
    }

    @Override // androidx.compose.ui.text.font.l
    /* JADX INFO: renamed from: getStyle-_-LCdwA, reason: not valid java name */
    public abstract /* synthetic */ int mo3393getStyle_LCdwA();

    @NotNull
    public final InterfaceC0156a getTypefaceLoader() {
        return null;
    }

    @NotNull
    public final a0.e getVariationSettings() {
        return this.f10405b;
    }

    @Override // androidx.compose.ui.text.font.l
    @NotNull
    public abstract /* synthetic */ b0 getWeight();

    public /* synthetic */ a(int i10, InterfaceC0156a interfaceC0156a, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, interfaceC0156a);
    }

    public a(int i10, InterfaceC0156a interfaceC0156a, a0.e eVar) {
        this.f10404a = i10;
        this.f10405b = eVar;
    }

    public a(int i10, InterfaceC0156a interfaceC0156a) {
        this(i10, interfaceC0156a, new a0.e(new a0.a[0]), null);
    }
}
