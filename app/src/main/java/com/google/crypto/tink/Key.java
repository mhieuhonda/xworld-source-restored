package com.google.crypto.tink;

import com.google.crypto.tink.annotations.Alpha;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@Alpha
public abstract class Key {
    public abstract boolean equalsKey(Key key);

    public abstract Integer getIdRequirementOrNull();

    public abstract Parameters getParameters();
}
