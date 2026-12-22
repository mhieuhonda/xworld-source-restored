package kotlin.reflect;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface r extends f {
    @NotNull
    String getName();

    @NotNull
    List<q> getUpperBounds();

    @NotNull
    KVariance getVariance();

    boolean isReified();
}
