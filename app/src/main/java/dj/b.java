package dj;

import j$.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f24251a = new ConcurrentHashMap();

    public a createAnnotationValidator(f fVar) {
        ConcurrentHashMap concurrentHashMap = f24251a;
        a aVar = (a) concurrentHashMap.get(fVar);
        if (aVar != null) {
            return aVar;
        }
        Class clsValue = fVar.value();
        if (clsValue == null) {
            throw new IllegalArgumentException("Can't create validator, value is null in annotation " + fVar.getClass().getName());
        }
        try {
            concurrentHashMap.putIfAbsent(fVar, (a) clsValue.newInstance());
            return (a) concurrentHashMap.get(fVar);
        } catch (Exception e10) {
            throw new RuntimeException("Exception received when creating AnnotationValidator class " + clsValue.getName(), e10);
        }
    }
}
