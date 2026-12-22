package h4;

import android.view.ViewStructure;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25433a;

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

        public static void e(ViewStructure viewStructure, float f10, int i10, int i11, int i12) {
            viewStructure.setTextStyle(f10, i10, i11, i12);
        }
    }

    public f(ViewStructure viewStructure) {
        this.f25433a = viewStructure;
    }

    @NonNull
    public static f toViewStructureCompat(@NonNull ViewStructure viewStructure) {
        return new f(viewStructure);
    }

    public void setClassName(@NonNull String str) {
        a.a((ViewStructure) this.f25433a, str);
    }

    public void setContentDescription(@NonNull CharSequence charSequence) {
        a.b((ViewStructure) this.f25433a, charSequence);
    }

    public void setDimens(int i10, int i11, int i12, int i13, int i14, int i15) {
        a.c((ViewStructure) this.f25433a, i10, i11, i12, i13, i14, i15);
    }

    public void setText(@NonNull CharSequence charSequence) {
        a.d((ViewStructure) this.f25433a, charSequence);
    }

    public void setTextStyle(float f10, int i10, int i11, int i12) {
        a.e((ViewStructure) this.f25433a, f10, i10, i11, i12);
    }

    @NonNull
    public ViewStructure toViewStructure() {
        return (ViewStructure) this.f25433a;
    }
}
