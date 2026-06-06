package p222;

import androidx.profileinstaller.AbstractC2442;

/* JADX INFO: renamed from: 飘花落叶言楪世哲兰苏子.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7986 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public Class f22075;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public Class f22076;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Class f22077;

    public C7986(Class cls, Class cls2, Class cls3) {
        this.f22077 = cls;
        this.f22076 = cls2;
        this.f22075 = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7986.class != obj.getClass()) {
            return false;
        }
        C7986 c7986 = (C7986) obj;
        return this.f22077.equals(c7986.f22077) && this.f22076.equals(c7986.f22076) && AbstractC7984.m13432(this.f22075, c7986.f22075);
    }

    public final int hashCode() {
        int iM4559 = AbstractC2442.m4559(this.f22077.hashCode() * 31, 31, this.f22076);
        Class cls = this.f22075;
        return iM4559 + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f22077 + ", second=" + this.f22076 + '}';
    }
}
