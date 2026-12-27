package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
abstract class zbjz implements Iterator {

    @CheckForNull
    private Object zba;
    private int zbb = 2;

    protected zbjz() {
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.zbb = 2;
        Object obj = this.zba;
        this.zba = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @CheckForNull
    protected abstract Object zba();

    @CheckForNull
    protected final Object zbb() {
        this.zbb = 3;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zbb;
        if (i == 4) {
            throw new IllegalStateException();
        }
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        switch (i2) {
            case 0:
                return true;
            case 1:
            default:
                this.zbb = 4;
                this.zba = zba();
                if (this.zbb == 3) {
                    return false;
                }
                this.zbb = 1;
                return true;
            case 2:
                return false;
        }
    }
}
