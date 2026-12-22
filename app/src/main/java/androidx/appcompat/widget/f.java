package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$drawable;
import androidx.appcompat.widget.e0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f1402b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f1403c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f1404a;

    public class a implements e0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f1405a = {R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f1406b = {R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f1407c = {R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f1408d = {R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f1409e = {R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f1410f = {R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};

        public final boolean a(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList b(Context context) {
            return c(context, 0);
        }

        public final ColorStateList c(Context context, int i10) {
            int themeAttrColor = i0.getThemeAttrColor(context, R$attr.colorControlHighlight);
            return new ColorStateList(new int[][]{i0.f1439b, i0.f1442e, i0.f1440c, i0.f1446i}, new int[]{i0.getDisabledThemeAttrColor(context, R$attr.colorButtonNormal), androidx.core.graphics.c.compositeColors(themeAttrColor, i10), androidx.core.graphics.c.compositeColors(themeAttrColor, i10), i10});
        }

        @Override // androidx.appcompat.widget.e0.f
        public Drawable createDrawableFor(@NonNull e0 e0Var, @NonNull Context context, int i10) {
            if (i10 == R$drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{e0Var.getDrawable(context, R$drawable.abc_cab_background_internal_bg), e0Var.getDrawable(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i10 == R$drawable.abc_ratingbar_material) {
                return g(e0Var, context, R$dimen.abc_star_big);
            }
            if (i10 == R$drawable.abc_ratingbar_indicator_material) {
                return g(e0Var, context, R$dimen.abc_star_medium);
            }
            if (i10 == R$drawable.abc_ratingbar_small_material) {
                return g(e0Var, context, R$dimen.abc_star_small);
            }
            return null;
        }

        public final ColorStateList d(Context context) {
            return c(context, i0.getThemeAttrColor(context, R$attr.colorAccent));
        }

        public final ColorStateList e(Context context) {
            return c(context, i0.getThemeAttrColor(context, R$attr.colorButtonNormal));
        }

        public final ColorStateList f(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList themeAttrColorStateList = i0.getThemeAttrColorStateList(context, R$attr.colorSwitchThumbNormal);
            if (themeAttrColorStateList == null || !themeAttrColorStateList.isStateful()) {
                iArr[0] = i0.f1439b;
                iArr2[0] = i0.getDisabledThemeAttrColor(context, R$attr.colorSwitchThumbNormal);
                iArr[1] = i0.f1443f;
                iArr2[1] = i0.getThemeAttrColor(context, R$attr.colorControlActivated);
                iArr[2] = i0.f1446i;
                iArr2[2] = i0.getThemeAttrColor(context, R$attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = i0.f1439b;
                iArr[0] = iArr3;
                iArr2[0] = themeAttrColorStateList.getColorForState(iArr3, 0);
                iArr[1] = i0.f1443f;
                iArr2[1] = i0.getThemeAttrColor(context, R$attr.colorControlActivated);
                iArr[2] = i0.f1446i;
                iArr2[2] = themeAttrColorStateList.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        public final LayerDrawable g(e0 e0Var, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawable = e0Var.getDrawable(context, R$drawable.abc_star_black_48dp);
            Drawable drawable2 = e0Var.getDrawable(context, R$drawable.abc_star_half_black_48dp);
            if ((drawable instanceof BitmapDrawable) && drawable.getIntrinsicWidth() == dimensionPixelSize && drawable.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawable;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawable.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawable2 instanceof BitmapDrawable) && drawable2.getIntrinsicWidth() == dimensionPixelSize && drawable2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawable2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawable2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        @Override // androidx.appcompat.widget.e0.f
        public ColorStateList getTintListForDrawableRes(@NonNull Context context, int i10) {
            if (i10 == R$drawable.abc_edit_text_material) {
                return o1.a.getColorStateList(context, R$color.abc_tint_edittext);
            }
            if (i10 == R$drawable.abc_switch_track_mtrl_alpha) {
                return o1.a.getColorStateList(context, R$color.abc_tint_switch_track);
            }
            if (i10 == R$drawable.abc_switch_thumb_material) {
                return f(context);
            }
            if (i10 == R$drawable.abc_btn_default_mtrl_shape) {
                return e(context);
            }
            if (i10 == R$drawable.abc_btn_borderless_material) {
                return b(context);
            }
            if (i10 == R$drawable.abc_btn_colored_material) {
                return d(context);
            }
            if (i10 == R$drawable.abc_spinner_mtrl_am_alpha || i10 == R$drawable.abc_spinner_textfield_background_material) {
                return o1.a.getColorStateList(context, R$color.abc_tint_spinner);
            }
            if (a(this.f1406b, i10)) {
                return i0.getThemeAttrColorStateList(context, R$attr.colorControlNormal);
            }
            if (a(this.f1409e, i10)) {
                return o1.a.getColorStateList(context, R$color.abc_tint_default);
            }
            if (a(this.f1410f, i10)) {
                return o1.a.getColorStateList(context, R$color.abc_tint_btn_checkable);
            }
            if (i10 == R$drawable.abc_seekbar_thumb_material) {
                return o1.a.getColorStateList(context, R$color.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.e0.f
        public PorterDuff.Mode getTintModeForDrawableRes(int i10) {
            if (i10 == R$drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        public final void h(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = f.f1402b;
            }
            drawableMutate.setColorFilter(f.getPorterDuffColorFilter(i10, mode));
        }

        @Override // androidx.appcompat.widget.e0.f
        public boolean tintDrawable(@NonNull Context context, int i10, @NonNull Drawable drawable) {
            if (i10 == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                h(layerDrawable.findDrawableByLayerId(R.id.background), i0.getThemeAttrColor(context, R$attr.colorControlNormal), f.f1402b);
                h(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), i0.getThemeAttrColor(context, R$attr.colorControlNormal), f.f1402b);
                h(layerDrawable.findDrawableByLayerId(R.id.progress), i0.getThemeAttrColor(context, R$attr.colorControlActivated), f.f1402b);
                return true;
            }
            if (i10 != R$drawable.abc_ratingbar_material && i10 != R$drawable.abc_ratingbar_indicator_material && i10 != R$drawable.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            h(layerDrawable2.findDrawableByLayerId(R.id.background), i0.getDisabledThemeAttrColor(context, R$attr.colorControlNormal), f.f1402b);
            h(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), i0.getThemeAttrColor(context, R$attr.colorControlActivated), f.f1402b);
            h(layerDrawable2.findDrawableByLayerId(R.id.progress), i0.getThemeAttrColor(context, R$attr.colorControlActivated), f.f1402b);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.e0.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean tintDrawableUsingColorFilter(@androidx.annotation.NonNull android.content.Context r7, int r8, @androidx.annotation.NonNull android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.f.a()
                int[] r1 = r6.f1405a
                boolean r1 = r6.a(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = androidx.appcompat.R$attr.colorControlNormal
            L11:
                r1 = r0
                r5 = r2
            L13:
                r0 = r4
                goto L4e
            L15:
                int[] r1 = r6.f1407c
                boolean r1 = r6.a(r1, r8)
                if (r1 == 0) goto L20
                int r8 = androidx.appcompat.R$attr.colorControlActivated
                goto L11
            L20:
                int[] r1 = r6.f1408d
                boolean r1 = r6.a(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r0 = r4
                r8 = r5
            L30:
                r5 = r2
                goto L4e
            L32:
                int r1 = androidx.appcompat.R$drawable.abc_list_divider_mtrl_alpha
                if (r8 != r1) goto L45
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r5 = r0
                r0 = r8
                r8 = r1
                r1 = r5
                goto L30
            L45:
                int r1 = androidx.appcompat.R$drawable.abc_dialog_material_background
                if (r8 != r1) goto L4a
                goto L2d
            L4a:
                r1 = r0
                r8 = r3
                r5 = r8
                goto L13
            L4e:
                if (r5 == 0) goto L65
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.i0.getThemeAttrColor(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.f.getPorterDuffColorFilter(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L64
                r9.setAlpha(r0)
            L64:
                return r2
            L65:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.f.a.tintDrawableUsingColorFilter(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }
    }

    public static void d(Drawable drawable, k0 k0Var, int[] iArr) {
        e0.r(drawable, k0Var, iArr);
    }

    public static synchronized f get() {
        try {
            if (f1403c == null) {
                preload();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f1403c;
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i10, PorterDuff.Mode mode) {
        return e0.getPorterDuffColorFilter(i10, mode);
    }

    public static synchronized void preload() {
        if (f1403c == null) {
            f fVar = new f();
            f1403c = fVar;
            fVar.f1404a = e0.get();
            f1403c.f1404a.setHooks(new a());
        }
    }

    public synchronized Drawable b(Context context, int i10, boolean z10) {
        return this.f1404a.i(context, i10, z10);
    }

    public synchronized ColorStateList c(Context context, int i10) {
        return this.f1404a.j(context, i10);
    }

    public synchronized Drawable getDrawable(@NonNull Context context, int i10) {
        return this.f1404a.getDrawable(context, i10);
    }

    public synchronized void onConfigurationChanged(@NonNull Context context) {
        this.f1404a.onConfigurationChanged(context);
    }
}
