package io.ktor.server.routing;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p236.C8113;
import p236.InterfaceC8090;

/* JADX INFO: renamed from: io.ktor.server.routing.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4160 extends AbstractC4159 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final double f12603;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final InterfaceC8090 f12604;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final int f12605;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4160(double d, int i, int i2) {
        this(d, C8113.f22414, (i2 & 4) != 0 ? 0 : i);
        InterfaceC8090.f22338.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4160)) {
            return false;
        }
        C4160 c4160 = (C4160) obj;
        return Double.compare(this.f12603, c4160.f12603) == 0 && AbstractC4394.m8917(this.f12604, c4160.f12604) && this.f12605 == c4160.f12605;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12605) + ((this.f12604.hashCode() + (Double.hashCode(this.f12603) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(quality=");
        sb.append(this.f12603);
        sb.append(", parameters=");
        sb.append(this.f12604);
        sb.append(", segmentIncrement=");
        return AbstractC0053.m154(sb, this.f12605, ')');
    }

    public C4160(double d, InterfaceC8090 interfaceC8090, int i) {
        this.f12603 = d;
        this.f12604 = interfaceC8090;
        this.f12605 = i;
    }
}
