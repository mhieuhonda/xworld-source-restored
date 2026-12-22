package org.slf4j.event;

import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    Object[] getArgumentArray();

    List<Object> getArguments();

    String getCallerBoundary();

    List<b> getKeyValuePairs();

    Level getLevel();

    String getLoggerName();

    List<Marker> getMarkers();

    String getMessage();

    String getThreadName();

    Throwable getThrowable();

    long getTimeStamp();
}
