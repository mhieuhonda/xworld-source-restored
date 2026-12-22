package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class c2 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorFilter f8609a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: tint-xETnrds$default, reason: not valid java name */
        public static /* synthetic */ c2 m2364tintxETnrds$default(a aVar, long j10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = i1.Companion.m2558getSrcIn0nO6VwU();
            }
            return aVar.m2367tintxETnrds(j10, i10);
        }

        @NotNull
        /* JADX INFO: renamed from: colorMatrix-jHG-Opc, reason: not valid java name */
        public final c2 m2365colorMatrixjHGOpc(@NotNull float[] fArr) {
            return new f2(fArr, (DefaultConstructorMarker) null);
        }

        @NotNull
        /* JADX INFO: renamed from: lighting--OWjLjI, reason: not valid java name */
        public final c2 m2366lightingOWjLjI(long j10, long j11) {
            return new s4(j10, j11, (DefaultConstructorMarker) null);
        }

        @NotNull
        /* JADX INFO: renamed from: tint-xETnrds, reason: not valid java name */
        public final c2 m2367tintxETnrds(long j10, int i10) {
            return new j1(j10, i10, (DefaultConstructorMarker) null);
        }

        public a() {
        }
    }

    public c2(@NotNull ColorFilter colorFilter) {
        this.f8609a = colorFilter;
    }

    @NotNull
    public final ColorFilter getNativeColorFilter$ui_graphics_release() {
        return this.f8609a;
    }
}
