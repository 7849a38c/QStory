package p077;

import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.pool.TypePool;
import p072.C6919;

/* JADX INFO: renamed from: 飘花落叶言世楪子哲兰苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6966 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6919 f18664;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Class f18665;

    public C6966(Class cls, C6919 c6919) {
        this.f18665 = cls;
        this.f18664 = c6919;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6966) {
            return AbstractC4394.m8917(this.f18665, ((C6966) obj).f18665);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18665.hashCode();
    }

    public final String toString() {
        return C6966.class.getName() + ": " + this.f18665;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String m12259() {
        String strReplace = this.f18665.getName().replace(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, '/');
        strReplace.getClass();
        return strReplace.concat(ClassFileLocator.CLASS_FILE_EXTENSION);
    }
}
