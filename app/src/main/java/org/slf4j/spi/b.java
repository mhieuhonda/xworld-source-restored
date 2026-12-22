package org.slf4j.spi;

import java.util.Iterator;
import java.util.function.Supplier;
import org.apache.http.message.r;
import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
public class b implements c, org.slf4j.spi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f36578a = "org.slf4j.spi.b";
    protected hk.d logger;
    protected org.slf4j.event.a loggingEvent;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36579a;

        static {
            int[] iArr = new int[Level.values().length];
            f36579a = iArr;
            try {
                iArr[Level.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36579a[Level.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36579a[Level.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36579a[Level.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36579a[Level.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b(hk.d dVar, Level level) {
        this.logger = dVar;
        this.loggingEvent = new org.slf4j.event.a(level, dVar);
    }

    public final void a(org.slf4j.event.d dVar) {
        Object[] argumentArray = dVar.getArgumentArray();
        int length = argumentArray == null ? 0 : argumentArray.length;
        Throwable throwable = dVar.getThrowable();
        int i10 = throwable == null ? 0 : 1;
        String message = dVar.getMessage();
        Object[] objArr = new Object[i10 + length];
        if (argumentArray != null) {
            System.arraycopy(argumentArray, 0, objArr, 0, length);
        }
        if (throwable != null) {
            objArr[length] = throwable;
        }
        String strB = b(dVar, message);
        int i11 = a.f36579a[dVar.getLevel().ordinal()];
        if (i11 == 1) {
            this.logger.trace(strB, objArr);
            return;
        }
        if (i11 == 2) {
            this.logger.debug(strB, objArr);
            return;
        }
        if (i11 == 3) {
            this.logger.info(strB, objArr);
        } else if (i11 == 4) {
            this.logger.warn(strB, objArr);
        } else {
            if (i11 != 5) {
                return;
            }
            this.logger.error(strB, objArr);
        }
    }

    @Override // org.slf4j.spi.c
    public c addArgument(Object obj) {
        this.loggingEvent.addArgument(obj);
        return this;
    }

    @Override // org.slf4j.spi.c
    public c addKeyValue(String str, Object obj) {
        this.loggingEvent.addKeyValue(str, obj);
        return this;
    }

    @Override // org.slf4j.spi.c
    public c addMarker(Marker marker) {
        this.loggingEvent.addMarker(marker);
        return this;
    }

    public final String b(org.slf4j.event.d dVar, String str) {
        StringBuilder sb2;
        if (dVar.getMarkers() != null) {
            sb2 = new StringBuilder();
            Iterator<Marker> it = dVar.getMarkers().iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(r.SP);
            }
        } else {
            sb2 = null;
        }
        if (dVar.getKeyValuePairs() != null) {
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            for (org.slf4j.event.b bVar : dVar.getKeyValuePairs()) {
                sb2.append(bVar.key);
                sb2.append('=');
                sb2.append(bVar.value);
                sb2.append(r.SP);
            }
        }
        if (sb2 == null) {
            return str;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // org.slf4j.spi.c
    public void log(String str) {
        this.loggingEvent.setMessage(str);
        log(this.loggingEvent);
    }

    @Override // org.slf4j.spi.a
    public void setCallerBoundary(String str) {
        this.loggingEvent.setCallerBoundary(str);
    }

    @Override // org.slf4j.spi.c
    public c setCause(Throwable th2) {
        this.loggingEvent.setThrowable(th2);
        return this;
    }

    @Override // org.slf4j.spi.c
    public c addArgument(Supplier<?> supplier) {
        this.loggingEvent.addArgument(supplier.get());
        return this;
    }

    @Override // org.slf4j.spi.c
    public c addKeyValue(String str, Supplier<Object> supplier) {
        this.loggingEvent.addKeyValue(str, supplier.get());
        return this;
    }

    @Override // org.slf4j.spi.c
    public void log(String str, Object obj) {
        this.loggingEvent.setMessage(str);
        this.loggingEvent.addArgument(obj);
        log(this.loggingEvent);
    }

    @Override // org.slf4j.spi.c
    public void log(String str, Object obj, Object obj2) {
        this.loggingEvent.setMessage(str);
        this.loggingEvent.addArgument(obj);
        this.loggingEvent.addArgument(obj2);
        log(this.loggingEvent);
    }

    @Override // org.slf4j.spi.c
    public void log(String str, Object... objArr) {
        this.loggingEvent.setMessage(str);
        this.loggingEvent.addArguments(objArr);
        log(this.loggingEvent);
    }

    @Override // org.slf4j.spi.c
    public void log(Supplier<String> supplier) {
        if (supplier == null) {
            log((String) null);
        } else {
            log(supplier.get());
        }
    }

    public void log(org.slf4j.event.d dVar) {
        setCallerBoundary(f36578a);
        a(dVar);
    }
}
