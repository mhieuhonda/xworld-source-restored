package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class o {
    public static void a(JoeLogger.Log log, LogTag[] logTagArr, Exception exc) {
        log.withTag(logTagArr).withError(exc).log();
    }
}
