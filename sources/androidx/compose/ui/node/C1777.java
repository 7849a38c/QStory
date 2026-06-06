package androidx.compose.ui.node;

import androidx.activity.AbstractC0053;
import p205.C7888;

/* JADX INFO: renamed from: androidx.compose.ui.node.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1777 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1777) && C7888.m13277(10.0f, 10.0f) && C7888.m13277(40.0f, 40.0f) && C7888.m13277(10.0f, 10.0f) && C7888.m13277(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0053.m144(AbstractC0053.m144(AbstractC0053.m144(Float.hashCode(10.0f) * 31, 40.0f, 31), 10.0f, 31), 40.0f, 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) C7888.m13276(10.0f)) + ", top=" + ((Object) C7888.m13276(40.0f)) + ", end=" + ((Object) C7888.m13276(10.0f)) + ", bottom=" + ((Object) C7888.m13276(40.0f)) + ", isLayoutDirectionAware=true)";
    }
}
