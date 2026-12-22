package pro.xworld.app.views;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends androidx.fragment.app.m0 {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f42201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function2 f42202i;
    public c mCreator;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FragmentManager f42203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42204b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Function2 f42205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f42206d;

        @NotNull
        public final a behavior(int i10) {
            this.f42204b = i10;
            return this;
        }

        @NotNull
        public final d0 build() {
            FragmentManager fragmentManager = this.f42203a;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (fragmentManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fm");
                fragmentManager = null;
            }
            d0 d0Var = new d0(fragmentManager, this.f42204b, defaultConstructorMarker);
            c cVar = this.f42206d;
            if (cVar == null) {
                throw new RuntimeException("Fragment Creator must not be null!");
            }
            d0Var.setMCreator(cVar);
            d0Var.f42202i = this.f42205c;
            return d0Var;
        }

        @NotNull
        public final a creator(@NotNull c creator) {
            Intrinsics.checkNotNullParameter(creator, "creator");
            this.f42206d = creator;
            return this;
        }

        @NotNull
        public final a manager(@NotNull FragmentManager fm2) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            this.f42203a = fm2;
            return this;
        }

        @NotNull
        public final a pageTitle(@NotNull Function2<? super Fragment, ? super Integer, String> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f42205c = listener;
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a newBuilder() {
            return new a();
        }

        public b() {
        }
    }

    public interface c {
        @NotNull
        Fragment createFragment(int i10);

        int getCount();
    }

    public /* synthetic */ d0(FragmentManager fragmentManager, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, i10);
    }

    @NotNull
    public static final a newBuilder() {
        return Companion.newBuilder();
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return getMCreator().getCount();
    }

    @Override // androidx.fragment.app.m0
    @NotNull
    public Fragment getItem(int i10) {
        if (!this.f42201h.containsKey(Integer.valueOf(i10))) {
            Fragment fragmentCreateFragment = getMCreator().createFragment(i10);
            this.f42201h.put(Integer.valueOf(i10), fragmentCreateFragment);
            return fragmentCreateFragment;
        }
        Fragment fragment = (Fragment) this.f42201h.get(Integer.valueOf(i10));
        if (fragment != null) {
            return fragment;
        }
        Fragment fragmentCreateFragment2 = getMCreator().createFragment(i10);
        this.f42201h.put(Integer.valueOf(i10), fragmentCreateFragment2);
        return fragmentCreateFragment2;
    }

    @NotNull
    public final c getMCreator() {
        c cVar = this.mCreator;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCreator");
        return null;
    }

    @Override // androidx.fragment.app.m0, androidx.viewpager.widget.a
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup container, int i10) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i10);
        Intrinsics.checkNotNull(objInstantiateItem, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) objInstantiateItem;
        this.f42201h.put(Integer.valueOf(i10), fragment);
        return fragment;
    }

    public final void setMCreator(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.mCreator = cVar;
    }

    public d0(FragmentManager fragmentManager, int i10) {
        super(fragmentManager, i10);
        this.f42201h = new HashMap();
    }

    @Override // androidx.viewpager.widget.a
    public String getPageTitle(int i10) {
        Function2 function2 = this.f42202i;
        if (function2 != null) {
            return (String) function2.invoke(getItem(i10), Integer.valueOf(i10));
        }
        return null;
    }
}
