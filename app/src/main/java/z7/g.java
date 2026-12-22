package z7;

/* JADX INFO: loaded from: classes5.dex */
public interface g {

    public static final class a {
        public static /* synthetic */ byte byteValue$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: byteValue");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.byteValue(z10);
        }

        public static /* synthetic */ double doubleValue$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doubleValue");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.doubleValue(z10);
        }

        public static /* synthetic */ float floatValue$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: floatValue");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.floatValue(z10);
        }

        public static /* synthetic */ int intValue$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: intValue");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.intValue(z10);
        }

        public static /* synthetic */ long longValue$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: longValue");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.longValue(z10);
        }

        public static /* synthetic */ short shortValue$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shortValue");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.shortValue(z10);
        }

        /* JADX INFO: renamed from: ubyteValue-Wa3L5BU$default, reason: not valid java name */
        public static /* synthetic */ byte m6938ubyteValueWa3L5BU$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ubyteValue-Wa3L5BU");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.mo3830ubyteValueWa3L5BU(z10);
        }

        /* JADX INFO: renamed from: uintValue-OGnWXxg$default, reason: not valid java name */
        public static /* synthetic */ int m6939uintValueOGnWXxg$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uintValue-OGnWXxg");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.mo3831uintValueOGnWXxg(z10);
        }

        /* JADX INFO: renamed from: ulongValue-I7RO_PI$default, reason: not valid java name */
        public static /* synthetic */ long m6940ulongValueI7RO_PI$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ulongValue-I7RO_PI");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.mo3832ulongValueI7RO_PI(z10);
        }

        /* JADX INFO: renamed from: ushortValue-BwKQO78$default, reason: not valid java name */
        public static /* synthetic */ short m6941ushortValueBwKQO78$default(g gVar, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ushortValue-BwKQO78");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return gVar.mo3833ushortValueBwKQO78(z10);
        }
    }

    byte byteValue(boolean z10);

    double doubleValue(boolean z10);

    float floatValue(boolean z10);

    int intValue(boolean z10);

    long longValue(boolean z10);

    short shortValue(boolean z10);

    /* JADX INFO: renamed from: ubyteValue-Wa3L5BU */
    byte mo3830ubyteValueWa3L5BU(boolean z10);

    /* JADX INFO: renamed from: uintValue-OGnWXxg */
    int mo3831uintValueOGnWXxg(boolean z10);

    /* JADX INFO: renamed from: ulongValue-I7RO_PI */
    long mo3832ulongValueI7RO_PI(boolean z10);

    /* JADX INFO: renamed from: ushortValue-BwKQO78 */
    short mo3833ushortValueBwKQO78(boolean z10);
}
