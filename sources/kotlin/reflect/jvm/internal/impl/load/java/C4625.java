package kotlin.reflect.jvm.internal.impl.load.java;

import androidx.activity.AbstractC0053;
import java.util.Collection;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import p073.C6927;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4625 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f13530;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f13531;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f13532;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Collection f13533;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6927 f13534;

    public C4625(C6927 c6927, Collection collection, int i) {
        this(c6927, collection, c6927.f18495 == NullabilityQualifier.NOT_NULL, (i & 8) == 0, (i & 16) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4625)) {
            return false;
        }
        C4625 c4625 = (C4625) obj;
        return AbstractC4394.m8917(this.f13534, c4625.f13534) && AbstractC4394.m8917(this.f13533, c4625.f13533) && this.f13532 == c4625.f13532 && this.f13531 == c4625.f13531 && this.f13530 == c4625.f13530;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f13530) + AbstractC0053.m140(AbstractC0053.m140((this.f13533.hashCode() + (this.f13534.hashCode() * 31)) * 31, 31, this.f13532), 31, this.f13531);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb.append(this.f13534);
        sb.append(", qualifierApplicabilityTypes=");
        sb.append(this.f13533);
        sb.append(", definitelyNotNull=");
        sb.append(this.f13532);
        sb.append(", preferQualifierOverBound=");
        sb.append(this.f13531);
        sb.append(", preferQualifierOverSupertype=");
        return AbstractC0053.m150(sb, this.f13530, ')');
    }

    public C4625(C6927 c6927, Collection collection, boolean z, boolean z2, boolean z3) {
        collection.getClass();
        this.f13534 = c6927;
        this.f13533 = collection;
        this.f13532 = z;
        this.f13531 = z2;
        this.f13530 = z3;
    }
}
