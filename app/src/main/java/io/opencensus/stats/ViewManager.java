package io.opencensus.stats;

import io.opencensus.stats.View;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ViewManager {
    public abstract Set<View> getAllExportedViews();

    public abstract ViewData getView(View.Name name);

    public abstract void registerView(View view);
}
