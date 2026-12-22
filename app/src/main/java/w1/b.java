package w1;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Integer navigationBarColor;
    public final Integer navigationBarDividerColor;
    public final Integer secondaryToolbarColor;
    public final Integer toolbarColor;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f47236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f47237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f47238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f47239d;

        @NonNull
        public b build() {
            return new b(this.f47236a, this.f47237b, this.f47238c, this.f47239d);
        }

        @NonNull
        public a setNavigationBarColor(int i10) {
            this.f47238c = Integer.valueOf(i10 | (-16777216));
            return this;
        }

        @NonNull
        public a setNavigationBarDividerColor(int i10) {
            this.f47239d = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public a setSecondaryToolbarColor(int i10) {
            this.f47237b = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public a setToolbarColor(int i10) {
            this.f47236a = Integer.valueOf(i10 | (-16777216));
            return this;
        }
    }

    public b(Integer num, Integer num2, Integer num3, Integer num4) {
        this.toolbarColor = num;
        this.secondaryToolbarColor = num2;
        this.navigationBarColor = num3;
        this.navigationBarDividerColor = num4;
    }

    public static b a(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        return new b((Integer) bundle.get(e.EXTRA_TOOLBAR_COLOR), (Integer) bundle.get(e.EXTRA_SECONDARY_TOOLBAR_COLOR), (Integer) bundle.get(e.EXTRA_NAVIGATION_BAR_COLOR), (Integer) bundle.get(e.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        Integer num = this.toolbarColor;
        if (num != null) {
            bundle.putInt(e.EXTRA_TOOLBAR_COLOR, num.intValue());
        }
        Integer num2 = this.secondaryToolbarColor;
        if (num2 != null) {
            bundle.putInt(e.EXTRA_SECONDARY_TOOLBAR_COLOR, num2.intValue());
        }
        Integer num3 = this.navigationBarColor;
        if (num3 != null) {
            bundle.putInt(e.EXTRA_NAVIGATION_BAR_COLOR, num3.intValue());
        }
        Integer num4 = this.navigationBarDividerColor;
        if (num4 != null) {
            bundle.putInt(e.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR, num4.intValue());
        }
        return bundle;
    }

    public b c(b bVar) {
        Integer num = this.toolbarColor;
        if (num == null) {
            num = bVar.toolbarColor;
        }
        Integer num2 = this.secondaryToolbarColor;
        if (num2 == null) {
            num2 = bVar.secondaryToolbarColor;
        }
        Integer num3 = this.navigationBarColor;
        if (num3 == null) {
            num3 = bVar.navigationBarColor;
        }
        Integer num4 = this.navigationBarDividerColor;
        if (num4 == null) {
            num4 = bVar.navigationBarDividerColor;
        }
        return new b(num, num2, num3, num4);
    }
}
