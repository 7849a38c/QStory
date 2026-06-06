package kotlin.reflect.jvm.internal.impl.km;

import androidx.activity.AbstractC0053;
import p000.AbstractC6084;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4530 extends AbstractC6084 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f13196;

    public C4530(int i) {
        this.f13196 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4530) && this.f13196 == ((C4530) obj).f13196;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13196);
    }

    public final String toString() {
        return AbstractC0053.m154(new StringBuilder("TypeParameter(id="), this.f13196, ')');
    }
}
