package androidx.core.view;

import android.view.ViewStructure;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12641a;

    public static class a {
        public static void a(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        public static void b(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        public static void c(ViewStructure viewStructure, int i10, int i11, int i12, int i13, int i14, int i15) {
            viewStructure.setDimens(i10, i11, i12, i13, i14, i15);
        }

        public static void d(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }
    }

    public d2(ViewStructure viewStructure) {
        this.f12641a = viewStructure;
    }

    @NonNull
    public static d2 toViewStructureCompat(@NonNull ViewStructure viewStructure) {
        return new d2(viewStructure);
    }

    public void setClassName(@NonNull String str) {
        a.a((ViewStructure) this.f12641a, str);
    }

    public void setContentDescription(@NonNull CharSequence charSequence) {
        a.b((ViewStructure) this.f12641a, charSequence);
    }

    public void setDimens(int i10, int i11, int i12, int i13, int i14, int i15) {
        a.c((ViewStructure) this.f12641a, i10, i11, i12, i13, i14, i15);
    }

    public void setText(@NonNull CharSequence charSequence) {
        a.d((ViewStructure) this.f12641a, charSequence);
    }

    @NonNull
    public ViewStructure toViewStructure() {
        return (ViewStructure) this.f12641a;
    }
}
