package io.opencensus.trace.export;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import io.opencensus.common.Timestamp;
import io.opencensus.internal.Utils;
import io.opencensus.trace.Annotation;
import io.opencensus.trace.AttributeValue;
import io.opencensus.trace.BaseMessageEvent;
import io.opencensus.trace.Link;
import io.opencensus.trace.MessageEvent;
import io.opencensus.trace.NetworkEvent;
import io.opencensus.trace.Span;
import io.opencensus.trace.SpanContext;
import io.opencensus.trace.SpanId;
import io.opencensus.trace.Status;
import io.opencensus.trace.internal.BaseMessageEventUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SpanData {

    public static abstract class Attributes {
        public static Attributes create(Map<String, AttributeValue> map, int i10) {
            return new AutoValue_SpanData_Attributes(DesugarCollections.unmodifiableMap(new HashMap((Map) Utils.checkNotNull(map, "attributeMap"))), i10);
        }

        public abstract Map<String, AttributeValue> getAttributeMap();

        public abstract int getDroppedAttributesCount();
    }

    public static abstract class Links {
        public static Links create(List<Link> list, int i10) {
            return new AutoValue_SpanData_Links(DesugarCollections.unmodifiableList(new ArrayList((Collection) Utils.checkNotNull(list, "links"))), i10);
        }

        public abstract int getDroppedLinksCount();

        public abstract List<Link> getLinks();
    }

    public static abstract class TimedEvent<T> {
        public static <T> TimedEvent<T> create(Timestamp timestamp, T t10) {
            return new AutoValue_SpanData_TimedEvent(timestamp, t10);
        }

        public abstract T getEvent();

        public abstract Timestamp getTimestamp();
    }

    public static abstract class TimedEvents<T> {
        public static <T> TimedEvents<T> create(List<TimedEvent<T>> list, int i10) {
            return new AutoValue_SpanData_TimedEvents(DesugarCollections.unmodifiableList(new ArrayList((Collection) Utils.checkNotNull(list, DbParams.TABLE_EVENTS))), i10);
        }

        public abstract int getDroppedEventsCount();

        public abstract List<TimedEvent<T>> getEvents();
    }

    @Deprecated
    public static SpanData create(SpanContext spanContext, SpanId spanId, Boolean bool, String str, Timestamp timestamp, Attributes attributes, TimedEvents<Annotation> timedEvents, TimedEvents<? extends BaseMessageEvent> timedEvents2, Links links, Integer num, Status status, Timestamp timestamp2) {
        return create(spanContext, spanId, bool, str, null, timestamp, attributes, timedEvents, timedEvents2, links, num, status, timestamp2);
    }

    public abstract TimedEvents<Annotation> getAnnotations();

    public abstract Attributes getAttributes();

    public abstract Integer getChildSpanCount();

    public abstract SpanContext getContext();

    public abstract Timestamp getEndTimestamp();

    public abstract Boolean getHasRemoteParent();

    public abstract Span.Kind getKind();

    public abstract Links getLinks();

    public abstract TimedEvents<MessageEvent> getMessageEvents();

    public abstract String getName();

    @Deprecated
    public TimedEvents<NetworkEvent> getNetworkEvents() {
        TimedEvents<MessageEvent> messageEvents = getMessageEvents();
        ArrayList arrayList = new ArrayList();
        for (TimedEvent<MessageEvent> timedEvent : messageEvents.getEvents()) {
            arrayList.add(TimedEvent.create(timedEvent.getTimestamp(), BaseMessageEventUtils.asNetworkEvent(timedEvent.getEvent())));
        }
        return TimedEvents.create(arrayList, messageEvents.getDroppedEventsCount());
    }

    public abstract SpanId getParentSpanId();

    public abstract Timestamp getStartTimestamp();

    public abstract Status getStatus();

    public static SpanData create(SpanContext spanContext, SpanId spanId, Boolean bool, String str, Span.Kind kind, Timestamp timestamp, Attributes attributes, TimedEvents<Annotation> timedEvents, TimedEvents<? extends BaseMessageEvent> timedEvents2, Links links, Integer num, Status status, Timestamp timestamp2) {
        Utils.checkNotNull(timedEvents2, "messageOrNetworkEvents");
        ArrayList arrayList = new ArrayList();
        for (TimedEvent<? extends BaseMessageEvent> timedEvent : timedEvents2.getEvents()) {
            BaseMessageEvent event = timedEvent.getEvent();
            if (event instanceof MessageEvent) {
                arrayList.add(timedEvent);
            } else {
                arrayList.add(TimedEvent.create(timedEvent.getTimestamp(), BaseMessageEventUtils.asMessageEvent(event)));
            }
        }
        return new AutoValue_SpanData(spanContext, spanId, bool, str, kind, timestamp, attributes, timedEvents, TimedEvents.create(arrayList, timedEvents2.getDroppedEventsCount()), links, num, status, timestamp2);
    }
}
