package androidx.compose.ui.text.font;

import androidx.compose.runtime.r3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface u0 extends r3 {

    public static final class a implements u0, r3 {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AsyncFontListLoader f10471a;

        public a(@NotNull AsyncFontListLoader asyncFontListLoader) {
            this.f10471a = asyncFontListLoader;
        }

        @Override // androidx.compose.ui.text.font.u0
        public boolean getCacheable() {
            return this.f10471a.getCacheable$ui_text_release();
        }

        @NotNull
        public final AsyncFontListLoader getCurrent$ui_text_release() {
            return this.f10471a;
        }

        @Override // androidx.compose.ui.text.font.u0, androidx.compose.runtime.r3
        @NotNull
        public Object getValue() {
            return this.f10471a.getValue();
        }
    }

    boolean getCacheable();

    @Override // androidx.compose.runtime.r3
    /* synthetic */ Object getValue();

    public static final class b implements u0 {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10473b;

        public b(@NotNull Object obj, boolean z10) {
            this.f10472a = obj;
            this.f10473b = z10;
        }

        @Override // androidx.compose.ui.text.font.u0
        public boolean getCacheable() {
            return this.f10473b;
        }

        @Override // androidx.compose.ui.text.font.u0, androidx.compose.runtime.r3
        @NotNull
        public Object getValue() {
            return this.f10472a;
        }

        public /* synthetic */ b(Object obj, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i10 & 2) != 0 ? true : z10);
        }
    }
}
