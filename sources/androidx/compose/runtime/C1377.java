package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.AbstractC0053;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.runtime.飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1377 implements Parcelable.ClassLoaderCreator {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static ParcelableSnapshotMutableState m2498(Parcel parcel, ClassLoader classLoader) {
        C1353 c1353;
        if (classLoader == null) {
            classLoader = C1377.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            c1353 = C1353.f3919;
        } else if (i == 1) {
            c1353 = C1353.f3921;
        } else {
            if (i != 2) {
                C5880.m11233(AbstractC0053.m161(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            c1353 = C1353.f3918;
        }
        return new ParcelableSnapshotMutableState(value, c1353);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return m2498(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ParcelableSnapshotMutableState[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return m2498(parcel, classLoader);
    }
}
