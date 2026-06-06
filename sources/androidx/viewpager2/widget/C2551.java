package androidx.viewpager2.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.viewpager2.widget.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2551 implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ViewPager2$SavedState viewPager2$SavedState = new ViewPager2$SavedState(parcel, null);
        viewPager2$SavedState.f7648 = parcel.readInt();
        viewPager2$SavedState.f7646 = parcel.readInt();
        viewPager2$SavedState.f7647 = parcel.readParcelable(null);
        return viewPager2$SavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ViewPager2$SavedState[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        ViewPager2$SavedState viewPager2$SavedState = new ViewPager2$SavedState(parcel, classLoader);
        viewPager2$SavedState.f7648 = parcel.readInt();
        viewPager2$SavedState.f7646 = parcel.readInt();
        viewPager2$SavedState.f7647 = parcel.readParcelable(classLoader);
        return viewPager2$SavedState;
    }
}
