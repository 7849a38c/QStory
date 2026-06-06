package androidx.compose.foundation.layout;

import androidx.compose.ui.C2115;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0598 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C2115 f1677;

    public C0598(C2115 c2115) {
        this.f1677 = c2115;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0598) && AbstractC4394.m8917(this.f1677, ((C0598) obj).f1677);
    }

    public final int hashCode() {
        return Float.hashCode(this.f1677.f6253);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.f1677 + ')';
    }
}
