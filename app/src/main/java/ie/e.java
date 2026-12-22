package ie;

import j$.util.Objects;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    public static class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC0394e f25616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC0394e f25617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC0394e f25618c;

        public b(InterfaceC0394e interfaceC0394e, InterfaceC0394e interfaceC0394e2, InterfaceC0394e interfaceC0394e3) {
            this.f25616a = interfaceC0394e;
            this.f25617b = interfaceC0394e2;
            this.f25618c = interfaceC0394e3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f25616a, bVar.f25616a) && Objects.equals(this.f25617b, bVar.f25617b) && Objects.equals(this.f25618c, bVar.f25618c);
        }

        @Override // ie.e.h
        public InterfaceC0394e getByteCounter() {
            return this.f25616a;
        }

        @Override // ie.e.h
        public InterfaceC0394e getDirectoryCounter() {
            return this.f25617b;
        }

        @Override // ie.e.h
        public InterfaceC0394e getFileCounter() {
            return this.f25618c;
        }

        public int hashCode() {
            return Objects.hash(this.f25616a, this.f25617b, this.f25618c);
        }

        public String toString() {
            return String.format("%,d files, %,d directories, %,d bytes", Long.valueOf(this.f25618c.get()), Long.valueOf(this.f25617b.get()), Long.valueOf(this.f25616a.get()));
        }
    }

    public static class c implements InterfaceC0394e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BigInteger f25619a;

        public c() {
            this.f25619a = BigInteger.ZERO;
        }

        @Override // ie.e.InterfaceC0394e
        public void add(long j10) {
            this.f25619a = this.f25619a.add(BigInteger.valueOf(j10));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof InterfaceC0394e) {
                return Objects.equals(this.f25619a, ((InterfaceC0394e) obj).getBigInteger());
            }
            return false;
        }

        @Override // ie.e.InterfaceC0394e
        public long get() {
            return this.f25619a.longValueExact();
        }

        @Override // ie.e.InterfaceC0394e
        public BigInteger getBigInteger() {
            return this.f25619a;
        }

        @Override // ie.e.InterfaceC0394e
        public Long getLong() {
            return Long.valueOf(this.f25619a.longValueExact());
        }

        public int hashCode() {
            return Objects.hash(this.f25619a);
        }

        @Override // ie.e.InterfaceC0394e
        public void increment() {
            this.f25619a = this.f25619a.add(BigInteger.ONE);
        }

        public String toString() {
            return this.f25619a.toString();
        }
    }

    public static class d extends b {
        public d() {
            super(e.bigIntegerCounter(), e.bigIntegerCounter(), e.bigIntegerCounter());
        }
    }

    /* JADX INFO: renamed from: ie.e$e, reason: collision with other inner class name */
    public interface InterfaceC0394e {
        void add(long j10);

        long get();

        BigInteger getBigInteger();

        Long getLong();

        void increment();
    }

    public static class f implements InterfaceC0394e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f25620a;

        public f() {
        }

        @Override // ie.e.InterfaceC0394e
        public void add(long j10) {
            this.f25620a += j10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InterfaceC0394e) && this.f25620a == ((InterfaceC0394e) obj).get();
        }

        @Override // ie.e.InterfaceC0394e
        public long get() {
            return this.f25620a;
        }

        @Override // ie.e.InterfaceC0394e
        public BigInteger getBigInteger() {
            return BigInteger.valueOf(this.f25620a);
        }

        @Override // ie.e.InterfaceC0394e
        public Long getLong() {
            return Long.valueOf(this.f25620a);
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f25620a));
        }

        @Override // ie.e.InterfaceC0394e
        public void increment() {
            this.f25620a++;
        }

        public String toString() {
            return Long.toString(this.f25620a);
        }
    }

    public static class g extends b {
        public g() {
            super(e.longCounter(), e.longCounter(), e.longCounter());
        }
    }

    public interface h {
        InterfaceC0394e getByteCounter();

        InterfaceC0394e getDirectoryCounter();

        InterfaceC0394e getFileCounter();
    }

    public static InterfaceC0394e bigIntegerCounter() {
        return new c();
    }

    public static h bigIntegerPathCounters() {
        return new d();
    }

    public static InterfaceC0394e longCounter() {
        return new f();
    }

    public static h longPathCounters() {
        return new g();
    }
}
