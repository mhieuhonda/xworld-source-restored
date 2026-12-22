package androidx.compose.foundation.lazy.grid;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface h {

    @NotNull
    public static final a Companion = a.f5477a;
    public static final int UnknownColumn = -1;
    public static final int UnknownRow = -1;

    public static final class a {
        public static final int UnknownColumn = -1;
        public static final int UnknownRow = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5477a = new a();
    }

    int getColumn();

    Object getContentType();

    int getIndex();

    @NotNull
    Object getKey();

    /* JADX INFO: renamed from: getOffset-nOcc-ac, reason: not valid java name */
    long mo707getOffsetnOccac();

    int getRow();

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    long mo708getSizeYbymL2g();
}
