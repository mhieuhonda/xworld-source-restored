package io.opencensus.contrib.http;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import io.opencensus.tags.TagContext;
import io.opencensus.tags.TagMetadata;
import io.opencensus.trace.Span;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class HttpRequestContext {

    @VisibleForTesting
    static final long INVALID_STARTTIME = -1;
    static final TagMetadata METADATA_NO_PROPAGATION = TagMetadata.create(TagMetadata.TagTtl.NO_PROPAGATION);

    @VisibleForTesting
    final long requestStartTime;

    @VisibleForTesting
    final Span span;

    @VisibleForTesting
    final TagContext tagContext;

    @VisibleForTesting
    AtomicLong sentMessageSize = new AtomicLong();

    @VisibleForTesting
    AtomicLong receiveMessageSize = new AtomicLong();

    @VisibleForTesting
    AtomicLong sentSeqId = new AtomicLong();

    @VisibleForTesting
    AtomicLong receviedSeqId = new AtomicLong();

    public HttpRequestContext(Span span, TagContext tagContext) {
        Preconditions.checkNotNull(span, "span");
        Preconditions.checkNotNull(tagContext, "tagContext");
        this.span = span;
        this.tagContext = tagContext;
        this.requestStartTime = System.nanoTime();
    }
}
