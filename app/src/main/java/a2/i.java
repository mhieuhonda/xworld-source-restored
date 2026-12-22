package a2;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f90a;

    public static final class b extends a {
        public b(Object obj) {
            super(obj);
        }

        @Override // a2.i.a, a2.i.c
        public boolean isMultiResolution() {
            return ((InputConfiguration) getInputConfiguration()).isMultiResolution();
        }

        public b(int i10, int i11, int i12) {
            super(i10, i11, i12);
        }
    }

    public interface c {
        int getFormat();

        int getHeight();

        Object getInputConfiguration();

        int getWidth();

        boolean isMultiResolution();
    }

    public i(int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 31) {
            this.f90a = new b(i10, i11, i12);
        } else {
            this.f90a = new a(i10, i11, i12);
        }
    }

    public static i wrap(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new i(new b(obj)) : new i(new a(obj));
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f90a.equals(((i) obj).f90a);
        }
        return false;
    }

    public int getFormat() {
        return this.f90a.getFormat();
    }

    public int getHeight() {
        return this.f90a.getHeight();
    }

    public int getWidth() {
        return this.f90a.getWidth();
    }

    public int hashCode() {
        return this.f90a.hashCode();
    }

    public boolean isMultiResolution() {
        return this.f90a.isMultiResolution();
    }

    public String toString() {
        return this.f90a.toString();
    }

    public Object unwrap() {
        return this.f90a.getInputConfiguration();
    }

    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputConfiguration f91a;

        public a(Object obj) {
            this.f91a = (InputConfiguration) obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f91a, ((c) obj).getInputConfiguration());
            }
            return false;
        }

        @Override // a2.i.c
        public int getFormat() {
            return this.f91a.getFormat();
        }

        @Override // a2.i.c
        public int getHeight() {
            return this.f91a.getHeight();
        }

        @Override // a2.i.c
        public Object getInputConfiguration() {
            return this.f91a;
        }

        @Override // a2.i.c
        public int getWidth() {
            return this.f91a.getWidth();
        }

        public int hashCode() {
            return this.f91a.hashCode();
        }

        @Override // a2.i.c
        public boolean isMultiResolution() {
            return false;
        }

        public String toString() {
            return this.f91a.toString();
        }

        public a(int i10, int i11, int i12) {
            this(new InputConfiguration(i10, i11, i12));
        }
    }

    public i(c cVar) {
        this.f90a = cVar;
    }
}
