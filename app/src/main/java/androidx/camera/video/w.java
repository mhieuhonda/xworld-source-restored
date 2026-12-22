package androidx.camera.video;

import android.util.Size;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final w FHD;
    public static final w HD;
    public static final w HIGHEST;
    public static final w LOWEST;
    public static final int QUALITY_SOURCE_HIGH_SPEED = 2;
    public static final int QUALITY_SOURCE_REGULAR = 1;
    public static final w SD;
    public static final w UHD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f4031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f4032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f4033c;

    public static abstract class b extends w {
        public b() {
            super();
        }

        public static b d(int i10, int i11, String str, List list) {
            return new i(i10, i11, str, list);
        }

        public abstract int b();

        public abstract int c();

        public abstract String getName();

        public int getQualityValue(int i10) {
            if (i10 == 1) {
                return c();
            }
            if (i10 == 2) {
                return b();
            }
            throw new AssertionError("Unknown quality source: " + i10);
        }

        public abstract List<Size> getTypicalSizes();
    }

    static {
        b bVarD = b.d(4, 2002, "SD", DesugarCollections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        SD = bVarD;
        b bVarD2 = b.d(5, 2003, "HD", Collections.singletonList(new Size(1280, 720)));
        HD = bVarD2;
        b bVarD3 = b.d(6, 2004, "FHD", Collections.singletonList(new Size(1920, 1080)));
        FHD = bVarD3;
        b bVarD4 = b.d(8, 2005, "UHD", Collections.singletonList(new Size(3840, 2160)));
        UHD = bVarD4;
        List list = Collections.EMPTY_LIST;
        b bVarD5 = b.d(0, androidx.credentials.o.PRIORITY_DEFAULT, "LOWEST", list);
        LOWEST = bVarD5;
        b bVarD6 = b.d(1, 2001, "HIGHEST", list);
        HIGHEST = bVarD6;
        f4031a = b.d(-1, -1, nd.e.LEVEL_NAME_NONE, list);
        f4032b = new HashSet(Arrays.asList(bVarD5, bVarD6, bVarD, bVarD2, bVarD3, bVarD4));
        f4033c = Arrays.asList(bVarD4, bVarD3, bVarD2, bVarD);
    }

    public static boolean a(w wVar) {
        return f4032b.contains(wVar);
    }

    public static List<w> getSortedQualities() {
        return new ArrayList(f4033c);
    }

    public w() {
    }
}
