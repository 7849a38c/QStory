package p073;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6927 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean f18494;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object f18495;

    public C6927(Object obj, boolean z) {
        this.f18495 = obj;
        this.f18494 = z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C6927 m12200(C6927 c6927, NullabilityQualifier nullabilityQualifier, boolean z, int i) {
        Object obj = nullabilityQualifier;
        if ((i & 1) != 0) {
            obj = c6927.f18495;
        }
        if ((i & 2) != 0) {
            z = c6927.f18494;
        }
        c6927.getClass();
        return new C6927(obj, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6927)) {
            return false;
        }
        C6927 c6927 = (C6927) obj;
        return AbstractC4394.m8917(this.f18495, c6927.f18495) && this.f18494 == c6927.f18494;
    }

    public final int hashCode() {
        Object obj = this.f18495;
        return Boolean.hashCode(this.f18494) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WithMigrationStatus(qualifier=");
        sb.append(this.f18495);
        sb.append(", isForWarningOnly=");
        return AbstractC0053.m150(sb, this.f18494, ')');
    }
}
