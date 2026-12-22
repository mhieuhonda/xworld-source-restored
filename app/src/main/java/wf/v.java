package wf;

import org.bouncycastle.asn1.x509.NameConstraintValidatorException;

/* JADX INFO: loaded from: classes7.dex */
public interface v {
    void addExcludedSubtree(r rVar);

    void checkExcluded(p pVar) throws NameConstraintValidatorException;

    void checkPermitted(p pVar) throws NameConstraintValidatorException;

    void intersectEmptyPermittedSubtree(int i10);

    void intersectPermittedSubtree(r rVar);

    void intersectPermittedSubtree(r[] rVarArr);
}
