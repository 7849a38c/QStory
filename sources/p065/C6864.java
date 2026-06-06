package p065;

import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import net.bytebuddy.pool.TypePool;

/* JADX INFO: renamed from: 飘花落叶言世楪兰哲子苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6864 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18314;

    public C6864(String str) {
        if (str != null) {
            this.f18314 = str;
        } else {
            m12064(7);
            throw null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m12061(C4687 c4687) {
        C4686 c4686 = c4687.f13695;
        String strReplace = c4687.f13694.f13692.f13689.replace(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, '$');
        if (!c4686.f13692.m9324()) {
            strReplace = c4686.f13692.f13689.replace(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, '/') + "/" + strReplace;
        }
        if (strReplace != null) {
            return strReplace;
        }
        m12064(3);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C6864 m12062(String str) {
        if (str != null) {
            return new C6864(str);
        }
        m12064(0);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C6864 m12063(C4686 c4686) {
        if (c4686 != null) {
            return new C6864(c4686.f13692.f13689.replace(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, '/'));
        }
        m12064(4);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m12064(int r9) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p065.C6864.m12064(int):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6864.class != obj.getClass()) {
            return false;
        }
        return this.f18314.equals(((C6864) obj).f18314);
    }

    public final int hashCode() {
        return this.f18314.hashCode();
    }

    public final String toString() {
        return this.f18314;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String m12065() {
        String str = this.f18314;
        if (str != null) {
            return str;
        }
        m12064(10);
        throw null;
    }
}
