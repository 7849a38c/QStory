package p128;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7464 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7462 f20210;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7468 f20211;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f20211 = new C7469(15);
        } else {
            f20211 = new C7468(15);
        }
        f20210 = new C7462("translationAlpha", 5, Float.class);
        new C7462("clipBounds", 6, Rect.class);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m12659(View view, int i) {
        f20211.mo12664(view, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m12660(View view, int i, int i2, int i3, int i4) {
        f20211.mo12666(view, i, i2, i3, i4);
    }
}
