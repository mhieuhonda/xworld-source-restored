package androidx.camera.core.impl.utils;

import u2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static u2.c overrideResolutionSelectors(u2.c cVar, u2.c cVar2) {
        if (cVar2 == null) {
            return cVar;
        }
        if (cVar == null) {
            return cVar2;
        }
        c.a aVarFromResolutionSelector = c.a.fromResolutionSelector(cVar);
        if (cVar2.getAspectRatioStrategy() != null) {
            aVarFromResolutionSelector.setAspectRatioStrategy(cVar2.getAspectRatioStrategy());
        }
        if (cVar2.getResolutionStrategy() != null) {
            aVarFromResolutionSelector.setResolutionStrategy(cVar2.getResolutionStrategy());
        }
        if (cVar2.getResolutionFilter() != null) {
            aVarFromResolutionSelector.setResolutionFilter(cVar2.getResolutionFilter());
        }
        if (cVar2.getAllowedResolutionMode() != 0) {
            aVarFromResolutionSelector.setAllowedResolutionMode(cVar2.getAllowedResolutionMode());
        }
        return aVarFromResolutionSelector.build();
    }
}
