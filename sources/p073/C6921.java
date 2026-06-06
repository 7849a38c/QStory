package p073;

import androidx.activity.AbstractC0053;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6921 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C6921 f18479 = new C6921(null, false);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f18480;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f18481;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f18482;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final MutabilityQualifier f18483;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final NullabilityQualifier f18484;

    public C6921(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z, boolean z2, boolean z3) {
        this.f18484 = nullabilityQualifier;
        this.f18483 = mutabilityQualifier;
        this.f18482 = z;
        this.f18481 = z2;
        this.f18480 = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6921)) {
            return false;
        }
        C6921 c6921 = (C6921) obj;
        return this.f18484 == c6921.f18484 && this.f18483 == c6921.f18483 && this.f18482 == c6921.f18482 && this.f18481 == c6921.f18481 && this.f18480 == c6921.f18480;
    }

    public final int hashCode() {
        NullabilityQualifier nullabilityQualifier = this.f18484;
        int iHashCode = (nullabilityQualifier == null ? 0 : nullabilityQualifier.hashCode()) * 31;
        MutabilityQualifier mutabilityQualifier = this.f18483;
        return Boolean.hashCode(this.f18480) + AbstractC0053.m140(AbstractC0053.m140((iHashCode + (mutabilityQualifier != null ? mutabilityQualifier.hashCode() : 0)) * 31, 31, this.f18482), 31, this.f18481);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb.append(this.f18484);
        sb.append(", mutability=");
        sb.append(this.f18483);
        sb.append(", definitelyNotNull=");
        sb.append(this.f18482);
        sb.append(", isNullabilityQualifierForWarning=");
        sb.append(this.f18481);
        sb.append(", isMutabilityQualifierForWarning=");
        return AbstractC0053.m150(sb, this.f18480, ')');
    }

    public /* synthetic */ C6921(NullabilityQualifier nullabilityQualifier, boolean z) {
        this(nullabilityQualifier, null, z, false, false);
    }
}
