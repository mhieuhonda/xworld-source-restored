package pro.xworld.app.ui.main;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.TabMessage;
import pro.xworld.app.views.bottomtab.BottomTab;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a0 {

    @NotNull
    public static final String ACTION_SHOW_TAB = "action.show_tab";

    @NotNull
    public static final String EXTRA_TAB = "extra.tab";

    @NotNull
    public static final String EXTRA_TAB_EXTRA = "extra.tab_extra";

    @NotNull
    public static final String EXTRA_TAB_IDENTIFIER = "extra.tab_identifier";

    @NotNull
    public static final String EXTRA_TAB_INDEX = "extra.tab_index";

    @NotNull
    public static final String EXTRA_TAB_URL = "extra.tab_url";

    public static final class a implements androidx.lifecycle.l0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f39201a;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f39201a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.l0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final kotlin.f getFunctionDelegate() {
            return this.f39201a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.l0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f39201a.invoke(obj);
        }
    }

    public static final void handleMessage(@NotNull BottomTab bottomTab, TabMessage tabMessage) {
        Intrinsics.checkNotNullParameter(bottomTab, "<this>");
        if (tabMessage == null || !tabMessage.getVisible() || Intrinsics.areEqual("first_recharge", tabMessage.getMsgType())) {
            bottomTab.setHasMessage(false);
        } else if (tabMessage.getMsgCount() > 0) {
            bottomTab.setMessageNumber(tabMessage.getMsgCount());
        } else {
            bottomTab.setHasMessage(true);
        }
    }
}
