package androidx.compose.material3;

import androidx.compose.runtime.saveable.ListSaverKt;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TopAppBarState {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.runtime.saveable.d f7313d = ListSaverKt.listSaver(new Function2<androidx.compose.runtime.saveable.e, TopAppBarState, List<? extends Float>>() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        @NotNull
        public final List<Float> invoke(@NotNull androidx.compose.runtime.saveable.e eVar, @NotNull TopAppBarState topAppBarState) {
            return kotlin.collections.f0.listOf((Object[]) new Float[]{Float.valueOf(topAppBarState.getHeightOffsetLimit()), Float.valueOf(topAppBarState.getHeightOffset()), Float.valueOf(topAppBarState.getContentOffset())});
        }
    }, new Function1<List<? extends Float>, TopAppBarState>() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TopAppBarState invoke(List<? extends Float> list) {
            return invoke2((List<Float>) list);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final TopAppBarState invoke2(@NotNull List<Float> list) {
            return new TopAppBarState(list.get(0).floatValue(), list.get(1).floatValue(), list.get(2).floatValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.m1 f7314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.m1 f7315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.m1 f7316c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final androidx.compose.runtime.saveable.d getSaver() {
            return TopAppBarState.f7313d;
        }

        public a() {
        }
    }

    public TopAppBarState(float f10, float f11, float f12) {
        this.f7314a = androidx.compose.runtime.z1.mutableFloatStateOf(f10);
        this.f7315b = androidx.compose.runtime.z1.mutableFloatStateOf(f12);
        this.f7316c = androidx.compose.runtime.z1.mutableFloatStateOf(f11);
    }

    public final float getCollapsedFraction() {
        if (getHeightOffsetLimit() == 0.0f) {
            return 0.0f;
        }
        return getHeightOffset() / getHeightOffsetLimit();
    }

    public final float getContentOffset() {
        return this.f7315b.getFloatValue();
    }

    public final float getHeightOffset() {
        return this.f7316c.getFloatValue();
    }

    public final float getHeightOffsetLimit() {
        return this.f7314a.getFloatValue();
    }

    public final float getOverlappedFraction() {
        if (getHeightOffsetLimit() == 0.0f) {
            return 0.0f;
        }
        return 1 - (kotlin.ranges.f.coerceIn(getHeightOffsetLimit() - getContentOffset(), getHeightOffsetLimit(), 0.0f) / getHeightOffsetLimit());
    }

    public final void setContentOffset(float f10) {
        this.f7315b.setFloatValue(f10);
    }

    public final void setHeightOffset(float f10) {
        this.f7316c.setFloatValue(kotlin.ranges.f.coerceIn(f10, getHeightOffsetLimit(), 0.0f));
    }

    public final void setHeightOffsetLimit(float f10) {
        this.f7314a.setFloatValue(f10);
    }
}
