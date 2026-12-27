package androidx.core.os;

import android.os.Parcel;

@Deprecated
/* loaded from: classes9.dex */
public interface ParcelableCompatCreatorCallbacks<T> {
    T createFromParcel(Parcel parcel, ClassLoader classLoader);

    T[] newArray(int i);
}
