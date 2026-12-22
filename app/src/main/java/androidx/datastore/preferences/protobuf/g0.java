package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteString f13371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f13372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile ByteString f13373c;
    protected volatile t0 value;

    public g0(o oVar, ByteString byteString) {
        a(oVar, byteString);
        this.f13372b = oVar;
        this.f13371a = byteString;
    }

    public static void a(o oVar, ByteString byteString) {
        if (oVar == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (byteString == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static t0 b(t0 t0Var, ByteString byteString, o oVar) {
        try {
            return t0Var.toBuilder().mergeFrom(byteString, oVar).build();
        } catch (InvalidProtocolBufferException unused) {
            return t0Var;
        }
    }

    public static g0 fromValue(t0 t0Var) {
        g0 g0Var = new g0();
        g0Var.setValue(t0Var);
        return g0Var;
    }

    public void c(Writer writer, int i10) throws IOException {
        if (this.f13373c != null) {
            writer.writeBytes(i10, this.f13373c);
            return;
        }
        ByteString byteString = this.f13371a;
        if (byteString != null) {
            writer.writeBytes(i10, byteString);
        } else if (this.value != null) {
            writer.writeMessage(i10, this.value);
        } else {
            writer.writeBytes(i10, ByteString.EMPTY);
        }
    }

    public void clear() {
        this.f13371a = null;
        this.value = null;
        this.f13373c = null;
    }

    public boolean containsDefaultInstance() {
        ByteString byteString = this.f13373c;
        ByteString byteString2 = ByteString.EMPTY;
        if (byteString == byteString2) {
            return true;
        }
        if (this.value != null) {
            return false;
        }
        ByteString byteString3 = this.f13371a;
        return byteString3 == null || byteString3 == byteString2;
    }

    public void ensureInitialized(t0 t0Var) {
        if (this.value != null) {
            return;
        }
        synchronized (this) {
            if (this.value != null) {
                return;
            }
            try {
                if (this.f13371a != null) {
                    this.value = (t0) t0Var.getParserForType().parseFrom(this.f13371a, this.f13372b);
                    this.f13373c = this.f13371a;
                } else {
                    this.value = t0Var;
                    this.f13373c = ByteString.EMPTY;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.value = t0Var;
                this.f13373c = ByteString.EMPTY;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        t0 t0Var = this.value;
        t0 t0Var2 = g0Var.value;
        return (t0Var == null && t0Var2 == null) ? toByteString().equals(g0Var.toByteString()) : (t0Var == null || t0Var2 == null) ? t0Var != null ? t0Var.equals(g0Var.getValue(t0Var.getDefaultInstanceForType())) : getValue(t0Var2.getDefaultInstanceForType()).equals(t0Var2) : t0Var.equals(t0Var2);
    }

    public int getSerializedSize() {
        if (this.f13373c != null) {
            return this.f13373c.size();
        }
        ByteString byteString = this.f13371a;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.value != null) {
            return this.value.getSerializedSize();
        }
        return 0;
    }

    public t0 getValue(t0 t0Var) {
        ensureInitialized(t0Var);
        return this.value;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(g0 g0Var) {
        ByteString byteString;
        if (g0Var.containsDefaultInstance()) {
            return;
        }
        if (containsDefaultInstance()) {
            set(g0Var);
            return;
        }
        if (this.f13372b == null) {
            this.f13372b = g0Var.f13372b;
        }
        ByteString byteString2 = this.f13371a;
        if (byteString2 != null && (byteString = g0Var.f13371a) != null) {
            this.f13371a = byteString2.concat(byteString);
            return;
        }
        if (this.value == null && g0Var.value != null) {
            setValue(b(g0Var.value, this.f13371a, this.f13372b));
        } else if (this.value == null || g0Var.value != null) {
            setValue(this.value.toBuilder().mergeFrom(g0Var.value).build());
        } else {
            setValue(b(this.value, g0Var.f13371a, g0Var.f13372b));
        }
    }

    public void mergeFrom(i iVar, o oVar) throws IOException {
        if (containsDefaultInstance()) {
            setByteString(iVar.readBytes(), oVar);
            return;
        }
        if (this.f13372b == null) {
            this.f13372b = oVar;
        }
        ByteString byteString = this.f13371a;
        if (byteString != null) {
            setByteString(byteString.concat(iVar.readBytes()), this.f13372b);
        } else {
            try {
                setValue(this.value.toBuilder().mergeFrom(iVar, oVar).build());
            } catch (InvalidProtocolBufferException unused) {
            }
        }
    }

    public void set(g0 g0Var) {
        this.f13371a = g0Var.f13371a;
        this.value = g0Var.value;
        this.f13373c = g0Var.f13373c;
        o oVar = g0Var.f13372b;
        if (oVar != null) {
            this.f13372b = oVar;
        }
    }

    public void setByteString(ByteString byteString, o oVar) {
        a(oVar, byteString);
        this.f13371a = byteString;
        this.f13372b = oVar;
        this.value = null;
        this.f13373c = null;
    }

    public t0 setValue(t0 t0Var) {
        t0 t0Var2 = this.value;
        this.f13371a = null;
        this.f13373c = null;
        this.value = t0Var;
        return t0Var2;
    }

    public ByteString toByteString() {
        if (this.f13373c != null) {
            return this.f13373c;
        }
        ByteString byteString = this.f13371a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.f13373c != null) {
                    return this.f13373c;
                }
                if (this.value == null) {
                    this.f13373c = ByteString.EMPTY;
                } else {
                    this.f13373c = this.value.toByteString();
                }
                return this.f13373c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public g0() {
    }
}
