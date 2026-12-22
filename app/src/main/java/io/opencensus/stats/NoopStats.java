package io.opencensus.stats;

import androidx.camera.video.b;
import com.facebook.internal.ServerProtocol;
import io.opencensus.common.Functions;
import io.opencensus.common.Timestamp;
import io.opencensus.internal.Utils;
import io.opencensus.stats.Measure;
import io.opencensus.stats.View;
import io.opencensus.stats.ViewData;
import io.opencensus.tags.TagContext;
import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
final class NoopStats {

    public static final class NoopMeasureMap extends MeasureMap {
        private static final Logger logger = Logger.getLogger(NoopMeasureMap.class.getName());
        private boolean hasUnsupportedValues;

        private NoopMeasureMap() {
        }

        @Override // io.opencensus.stats.MeasureMap
        public MeasureMap put(Measure.MeasureDouble measureDouble, double d10) {
            if (d10 < b.AUDIO_AMPLITUDE_NONE) {
                this.hasUnsupportedValues = true;
            }
            return this;
        }

        @Override // io.opencensus.stats.MeasureMap
        public void record() {
        }

        @Override // io.opencensus.stats.MeasureMap
        public MeasureMap put(Measure.MeasureLong measureLong, long j10) {
            if (j10 < 0) {
                this.hasUnsupportedValues = true;
            }
            return this;
        }

        @Override // io.opencensus.stats.MeasureMap
        public void record(TagContext tagContext) {
            Utils.checkNotNull(tagContext, "tags");
            if (this.hasUnsupportedValues) {
                logger.log(Level.WARNING, "Dropping values, value to record must be non-negative.");
            }
        }
    }

    public static final class NoopStatsComponent extends StatsComponent {
        private volatile boolean isRead;
        private final ViewManager viewManager;

        private NoopStatsComponent() {
            this.viewManager = NoopStats.newNoopViewManager();
        }

        @Override // io.opencensus.stats.StatsComponent
        public StatsCollectionState getState() {
            this.isRead = true;
            return StatsCollectionState.DISABLED;
        }

        @Override // io.opencensus.stats.StatsComponent
        public StatsRecorder getStatsRecorder() {
            return NoopStats.getNoopStatsRecorder();
        }

        @Override // io.opencensus.stats.StatsComponent
        public ViewManager getViewManager() {
            return this.viewManager;
        }

        @Override // io.opencensus.stats.StatsComponent
        @Deprecated
        public void setState(StatsCollectionState statsCollectionState) {
            Utils.checkNotNull(statsCollectionState, ServerProtocol.DIALOG_PARAM_STATE);
            Utils.checkState(!this.isRead, "State was already read, cannot set state.");
        }
    }

    public static final class NoopStatsRecorder extends StatsRecorder {
        static final StatsRecorder INSTANCE = new NoopStatsRecorder();

        private NoopStatsRecorder() {
        }

        @Override // io.opencensus.stats.StatsRecorder
        public MeasureMap newMeasureMap() {
            return NoopStats.newNoopMeasureMap();
        }
    }

    public static final class NoopViewManager extends ViewManager {
        private static final Timestamp ZERO_TIMESTAMP = Timestamp.create(0, 0);
        private volatile Set<View> exportedViews;
        private final Map<View.Name, View> registeredViews;

        private NoopViewManager() {
            this.registeredViews = new HashMap();
        }

        private static Set<View> filterExportedViews(Collection<View> collection) {
            HashSet hashSet = new HashSet();
            for (View view : collection) {
                if (!(view.getWindow() instanceof View.AggregationWindow.Interval)) {
                    hashSet.add(view);
                }
            }
            return DesugarCollections.unmodifiableSet(hashSet);
        }

        @Override // io.opencensus.stats.ViewManager
        public Set<View> getAllExportedViews() {
            Set<View> setFilterExportedViews;
            Set<View> set = this.exportedViews;
            if (set != null) {
                return set;
            }
            synchronized (this.registeredViews) {
                setFilterExportedViews = filterExportedViews(this.registeredViews.values());
                this.exportedViews = setFilterExportedViews;
            }
            return setFilterExportedViews;
        }

        @Override // io.opencensus.stats.ViewManager
        public ViewData getView(View.Name name) {
            Utils.checkNotNull(name, "name");
            synchronized (this.registeredViews) {
                try {
                    View view = this.registeredViews.get(name);
                    if (view == null) {
                        return null;
                    }
                    Map map = Collections.EMPTY_MAP;
                    View.AggregationWindow window = view.getWindow();
                    Timestamp timestamp = ZERO_TIMESTAMP;
                    return ViewData.create(view, map, (ViewData.AggregationWindowData) window.match(Functions.returnConstant(ViewData.AggregationWindowData.CumulativeData.create(timestamp, timestamp)), Functions.returnConstant(ViewData.AggregationWindowData.IntervalData.create(timestamp)), Functions.throwAssertionError()));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.opencensus.stats.ViewManager
        public void registerView(View view) {
            Utils.checkNotNull(view, "newView");
            synchronized (this.registeredViews) {
                try {
                    this.exportedViews = null;
                    View view2 = this.registeredViews.get(view.getName());
                    Utils.checkArgument(view2 == null || view.equals(view2), "A different view with the same name already exists.");
                    if (view2 == null) {
                        this.registeredViews.put(view.getName(), view);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private NoopStats() {
    }

    public static StatsRecorder getNoopStatsRecorder() {
        return NoopStatsRecorder.INSTANCE;
    }

    public static MeasureMap newNoopMeasureMap() {
        return new NoopMeasureMap();
    }

    public static StatsComponent newNoopStatsComponent() {
        return new NoopStatsComponent();
    }

    public static ViewManager newNoopViewManager() {
        return new NoopViewManager();
    }
}
