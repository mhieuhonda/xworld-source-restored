package org.spongycastle.jce.provider;

import j$.util.DesugarCollections;
import java.security.Permission;
import java.security.spec.ECParameterSpec;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import org.spongycastle.jcajce.provider.config.ProviderConfigurationPermission;

/* JADX INFO: loaded from: classes7.dex */
public class a implements nl.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Permission f36927g = new ProviderConfigurationPermission("SC", "threadLocalEcImplicitlyCa");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Permission f36928h = new ProviderConfigurationPermission("SC", "ecImplicitlyCa");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Permission f36929i = new ProviderConfigurationPermission("SC", "threadLocalDhDefaultParams");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Permission f36930j = new ProviderConfigurationPermission("SC", "DhDefaultParams");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Permission f36931k = new ProviderConfigurationPermission("SC", "acceptableEcCurves");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Permission f36932l = new ProviderConfigurationPermission("SC", "additionalEcParameters");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile sl.d f36935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Object f36936d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadLocal f36933a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ThreadLocal f36934b = new ThreadLocal();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Set f36937e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Map f36938f = new HashMap();

    public void a(String str, Object obj) {
        SecurityManager securityManager = System.getSecurityManager();
        if (str.equals("threadLocalEcImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36927g);
            }
            sl.d dVarConvertSpec = ((obj instanceof sl.d) || obj == null) ? (sl.d) obj : org.spongycastle.jcajce.provider.asymmetric.util.c.convertSpec((ECParameterSpec) obj, false);
            if (dVarConvertSpec == null) {
                this.f36933a.remove();
                return;
            } else {
                this.f36933a.set(dVarConvertSpec);
                return;
            }
        }
        if (str.equals("ecImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36928h);
            }
            if ((obj instanceof sl.d) || obj == null) {
                this.f36935c = (sl.d) obj;
                return;
            } else {
                this.f36935c = org.spongycastle.jcajce.provider.asymmetric.util.c.convertSpec((ECParameterSpec) obj, false);
                return;
            }
        }
        if (str.equals("threadLocalDhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36929i);
            }
            if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec");
            }
            if (obj == null) {
                this.f36934b.remove();
                return;
            } else {
                this.f36934b.set(obj);
                return;
            }
        }
        if (str.equals("DhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36930j);
            }
            if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec or DHParameterSpec[]");
            }
            this.f36936d = obj;
            return;
        }
        if (str.equals("acceptableEcCurves")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36931k);
            }
            this.f36937e = (Set) obj;
        } else if (str.equals("additionalEcParameters")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36932l);
            }
            this.f36938f = (Map) obj;
        }
    }

    @Override // nl.b
    public Set getAcceptableNamedCurves() {
        return DesugarCollections.unmodifiableSet(this.f36937e);
    }

    @Override // nl.b
    public Map getAdditionalECParameters() {
        return DesugarCollections.unmodifiableMap(this.f36938f);
    }

    @Override // nl.b
    public DHParameterSpec getDHDefaultParameters(int i10) {
        Object obj = this.f36934b.get();
        if (obj == null) {
            obj = this.f36936d;
        }
        if (obj instanceof DHParameterSpec) {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) obj;
            if (dHParameterSpec.getP().bitLength() == i10) {
                return dHParameterSpec;
            }
            return null;
        }
        if (!(obj instanceof DHParameterSpec[])) {
            return null;
        }
        DHParameterSpec[] dHParameterSpecArr = (DHParameterSpec[]) obj;
        for (int i11 = 0; i11 != dHParameterSpecArr.length; i11++) {
            if (dHParameterSpecArr[i11].getP().bitLength() == i10) {
                return dHParameterSpecArr[i11];
            }
        }
        return null;
    }

    @Override // nl.b
    public sl.d getEcImplicitlyCa() {
        sl.d dVar = (sl.d) this.f36933a.get();
        return dVar != null ? dVar : this.f36935c;
    }
}
