package wi;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public Object run() throws Throwable {
        try {
            return runReflectiveCall();
        } catch (InvocationTargetException e10) {
            throw e10.getTargetException();
        }
    }

    public abstract Object runReflectiveCall() throws Throwable;
}
