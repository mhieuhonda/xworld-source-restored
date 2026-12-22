package ad;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f213h;

    public a(@NotNull String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f206a = serialName;
        this.f208c = f0.emptyList();
        this.f209d = new ArrayList();
        this.f210e = new HashSet();
        this.f211f = new ArrayList();
        this.f212g = new ArrayList();
        this.f213h = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void element$default(a aVar, String str, f fVar, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = f0.emptyList();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        aVar.element(str, fVar, list, z10);
    }

    public final void element(@NotNull String elementName, @NotNull f descriptor, @NotNull List<? extends Annotation> annotations, boolean z10) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (this.f210e.add(elementName)) {
            this.f209d.add(elementName);
            this.f211f.add(descriptor);
            this.f212g.add(annotations);
            this.f213h.add(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered in " + this.f206a).toString());
    }

    @NotNull
    public final List<Annotation> getAnnotations() {
        return this.f208c;
    }

    @NotNull
    public final List<List<Annotation>> getElementAnnotations$kotlinx_serialization_core() {
        return this.f212g;
    }

    @NotNull
    public final List<f> getElementDescriptors$kotlinx_serialization_core() {
        return this.f211f;
    }

    @NotNull
    public final List<String> getElementNames$kotlinx_serialization_core() {
        return this.f209d;
    }

    @NotNull
    public final List<Boolean> getElementOptionality$kotlinx_serialization_core() {
        return this.f213h;
    }

    @NotNull
    public final String getSerialName() {
        return this.f206a;
    }

    public final boolean isNullable() {
        return this.f207b;
    }

    public final void setAnnotations(@NotNull List<? extends Annotation> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f208c = list;
    }

    public final void setNullable(boolean z10) {
        this.f207b = z10;
    }

    public static /* synthetic */ void getAnnotations$annotations() {
    }

    public static /* synthetic */ void isNullable$annotations() {
    }
}
