package p082;

import java.util.Set;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

/* JADX INFO: renamed from: 飘花落叶言世楪苏兰子哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7030 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final AbstractC4877 f18878;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Set f18879;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f18880;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f18881;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final JavaTypeFlexibility f18882;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final TypeUsage f18883;

    public /* synthetic */ C7030(TypeUsage typeUsage, boolean z, boolean z2, Set set, int i) {
        this(typeUsage, JavaTypeFlexibility.INFLEXIBLE, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : set, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C7030 m12343(C7030 c7030, JavaTypeFlexibility javaTypeFlexibility, boolean z, Set set, AbstractC4877 abstractC4877, int i) {
        TypeUsage typeUsage = c7030.f18883;
        if ((i & 2) != 0) {
            javaTypeFlexibility = c7030.f18882;
        }
        JavaTypeFlexibility javaTypeFlexibility2 = javaTypeFlexibility;
        if ((i & 4) != 0) {
            z = c7030.f18881;
        }
        boolean z2 = z;
        boolean z3 = c7030.f18880;
        if ((i & 16) != 0) {
            set = c7030.f18879;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            abstractC4877 = c7030.f18878;
        }
        c7030.getClass();
        typeUsage.getClass();
        javaTypeFlexibility2.getClass();
        return new C7030(typeUsage, javaTypeFlexibility2, z2, z3, set2, abstractC4877);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7030)) {
            return false;
        }
        C7030 c7030 = (C7030) obj;
        return AbstractC4394.m8917(c7030.f18878, this.f18878) && c7030.f18883 == this.f18883 && c7030.f18882 == this.f18882 && c7030.f18881 == this.f18881 && c7030.f18880 == this.f18880;
    }

    public final int hashCode() {
        AbstractC4877 abstractC4877 = this.f18878;
        int iHashCode = abstractC4877 != null ? abstractC4877.hashCode() : 0;
        int iHashCode2 = this.f18883.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.f18882.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i = (iHashCode3 * 31) + (this.f18881 ? 1 : 0) + iHashCode3;
        return (i * 31) + (this.f18880 ? 1 : 0) + i;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f18883 + ", flexibility=" + this.f18882 + ", isRaw=" + this.f18881 + ", isForAnnotationParameter=" + this.f18880 + ", visitedTypeParameters=" + this.f18879 + ", defaultType=" + this.f18878 + ')';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7030 m12344(JavaTypeFlexibility javaTypeFlexibility) {
        javaTypeFlexibility.getClass();
        return m12343(this, javaTypeFlexibility, false, null, null, 61);
    }

    public C7030(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z, boolean z2, Set set, AbstractC4877 abstractC4877) {
        typeUsage.getClass();
        javaTypeFlexibility.getClass();
        this.f18883 = typeUsage;
        this.f18882 = javaTypeFlexibility;
        this.f18881 = z;
        this.f18880 = z2;
        this.f18879 = set;
        this.f18878 = abstractC4877;
    }
}
