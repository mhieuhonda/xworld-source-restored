package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class IntrinsicMeasureBlocks {

    @NotNull
    public static final IntrinsicMeasureBlocks INSTANCE = new IntrinsicMeasureBlocks();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ub.n f5093a = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            AnonymousClass1 anonymousClass1 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.minIntrinsicWidth(i12));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicHeight(i12));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
            return Integer.valueOf(m0.g(list, anonymousClass1, anonymousClass2, i10, i11, layoutOrientation, layoutOrientation));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.n f5094b = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            return Integer.valueOf(m0.g(list, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.minIntrinsicWidth(i12));
                }
            }, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicHeight(i12));
                }
            }, i10, i11, LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.n f5095c = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            return Integer.valueOf(m0.g(list, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.minIntrinsicHeight(i12));
                }
            }, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicWidth(i12));
                }
            }, i10, i11, LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.n f5096d = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            AnonymousClass1 anonymousClass1 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.minIntrinsicHeight(i12));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicWidth(i12));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
            return Integer.valueOf(m0.g(list, anonymousClass1, anonymousClass2, i10, i11, layoutOrientation, layoutOrientation));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.n f5097e = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            AnonymousClass1 anonymousClass1 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicWidth(i12));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicHeight(i12));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
            return Integer.valueOf(m0.g(list, anonymousClass1, anonymousClass2, i10, i11, layoutOrientation, layoutOrientation));
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ub.n f5098f = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            return Integer.valueOf(m0.g(list, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicWidth(i12));
                }
            }, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicHeight(i12));
                }
            }, i10, i11, LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ub.n f5099g = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            return Integer.valueOf(m0.g(list, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicHeight(i12));
                }
            }, new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicWidth(i12));
                }
            }, i10, i11, LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ub.n f5100h = new ub.n() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1
        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((List<? extends androidx.compose.ui.layout.n>) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }

        @NotNull
        public final Integer invoke(@NotNull List<? extends androidx.compose.ui.layout.n> list, int i10, int i11) {
            AnonymousClass1 anonymousClass1 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicHeight(i12));
                }
            };
            AnonymousClass2 anonymousClass2 = new Function2<androidx.compose.ui.layout.n, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.n nVar, Integer num) {
                    return invoke(nVar, num.intValue());
                }

                @NotNull
                public final Integer invoke(@NotNull androidx.compose.ui.layout.n nVar, int i12) {
                    return Integer.valueOf(nVar.maxIntrinsicWidth(i12));
                }
            };
            LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
            return Integer.valueOf(m0.g(list, anonymousClass1, anonymousClass2, i10, i11, layoutOrientation, layoutOrientation));
        }
    };

    @NotNull
    public final ub.n getHorizontalMaxHeight() {
        return f5099g;
    }

    @NotNull
    public final ub.n getHorizontalMaxWidth() {
        return f5097e;
    }

    @NotNull
    public final ub.n getHorizontalMinHeight() {
        return f5095c;
    }

    @NotNull
    public final ub.n getHorizontalMinWidth() {
        return f5093a;
    }

    @NotNull
    public final ub.n getVerticalMaxHeight() {
        return f5100h;
    }

    @NotNull
    public final ub.n getVerticalMaxWidth() {
        return f5098f;
    }

    @NotNull
    public final ub.n getVerticalMinHeight() {
        return f5096d;
    }

    @NotNull
    public final ub.n getVerticalMinWidth() {
        return f5094b;
    }
}
