package androidx.lifecycle;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x0 {
    public static final String a(String str) {
        return "StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '" + str + "', but not both.";
    }
}
