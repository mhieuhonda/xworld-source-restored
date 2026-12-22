package androidx.compose.ui.text.font;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @org.jetbrains.annotations.NotNull
    /* JADX INFO: renamed from: synthesizeTypeface-FxwP2eA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m3458synthesizeTypefaceFxwP2eA(int r5, @org.jetbrains.annotations.NotNull java.lang.Object r6, @org.jetbrains.annotations.NotNull androidx.compose.ui.text.font.l r7, @org.jetbrains.annotations.NotNull androidx.compose.ui.text.font.b0 r8, int r9) {
        /*
            boolean r0 = r6 instanceof android.graphics.Typeface
            if (r0 != 0) goto L5
            return r6
        L5:
            boolean r0 = androidx.compose.ui.text.font.y.m3451isWeightOnimpl$ui_text_release(r5)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L33
            androidx.compose.ui.text.font.b0 r0 = r7.getWeight()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 != 0) goto L33
            androidx.compose.ui.text.font.b0$a r0 = androidx.compose.ui.text.font.b0.Companion
            androidx.compose.ui.text.font.b0 r3 = androidx.compose.ui.text.font.e.getAndroidBold(r0)
            int r3 = r8.compareTo(r3)
            if (r3 < 0) goto L33
            androidx.compose.ui.text.font.b0 r3 = r7.getWeight()
            androidx.compose.ui.text.font.b0 r0 = androidx.compose.ui.text.font.e.getAndroidBold(r0)
            int r0 = r3.compareTo(r0)
            if (r0 >= 0) goto L33
            r0 = r2
            goto L34
        L33:
            r0 = r1
        L34:
            boolean r5 = androidx.compose.ui.text.font.y.m3450isStyleOnimpl$ui_text_release(r5)
            if (r5 == 0) goto L46
            int r5 = r7.mo3393getStyle_LCdwA()
            boolean r5 = androidx.compose.ui.text.font.x.m3437equalsimpl0(r9, r5)
            if (r5 != 0) goto L46
            r5 = r2
            goto L47
        L46:
            r5 = r1
        L47:
            if (r5 != 0) goto L4c
            if (r0 != 0) goto L4c
            return r6
        L4c:
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r3 >= r4) goto L6c
            if (r5 == 0) goto L61
            androidx.compose.ui.text.font.x$a r5 = androidx.compose.ui.text.font.x.Companion
            int r5 = r5.m3443getItalic_LCdwA()
            boolean r5 = androidx.compose.ui.text.font.x.m3437equalsimpl0(r9, r5)
            if (r5 == 0) goto L61
            r1 = r2
        L61:
            int r5 = androidx.compose.ui.text.font.e.getAndroidTypefaceStyle(r0, r1)
            android.graphics.Typeface r6 = (android.graphics.Typeface) r6
            android.graphics.Typeface r5 = android.graphics.Typeface.create(r6, r5)
            return r5
        L6c:
            if (r0 == 0) goto L73
            int r8 = r8.getWeight()
            goto L7b
        L73:
            androidx.compose.ui.text.font.b0 r8 = r7.getWeight()
            int r8 = r8.getWeight()
        L7b:
            if (r5 == 0) goto L88
            androidx.compose.ui.text.font.x$a r5 = androidx.compose.ui.text.font.x.Companion
            int r5 = r5.m3443getItalic_LCdwA()
            boolean r5 = androidx.compose.ui.text.font.x.m3437equalsimpl0(r9, r5)
            goto L96
        L88:
            int r5 = r7.mo3393getStyle_LCdwA()
            androidx.compose.ui.text.font.x$a r7 = androidx.compose.ui.text.font.x.Companion
            int r7 = r7.m3443getItalic_LCdwA()
            boolean r5 = androidx.compose.ui.text.font.x.m3437equalsimpl0(r5, r7)
        L96:
            androidx.compose.ui.text.font.s0 r7 = androidx.compose.ui.text.font.s0.INSTANCE
            android.graphics.Typeface r6 = (android.graphics.Typeface) r6
            android.graphics.Typeface r5 = r7.create(r6, r8, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.z.m3458synthesizeTypefaceFxwP2eA(int, java.lang.Object, androidx.compose.ui.text.font.l, androidx.compose.ui.text.font.b0, int):java.lang.Object");
    }
}
