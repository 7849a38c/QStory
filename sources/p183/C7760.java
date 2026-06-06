package p183;

import java.util.Map;

/* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7760 implements Map.Entry {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public C7760 f21059;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f21060;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C7760 f21061;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object f21062;

    public C7760(Object obj, Object obj2) {
        this.f21062 = obj;
        this.f21060 = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7760)) {
            return false;
        }
        C7760 c7760 = (C7760) obj;
        return this.f21062.equals(c7760.f21062) && this.f21060.equals(c7760.f21060);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f21062;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21060;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f21060.hashCode() ^ this.f21062.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f21062 + "=" + this.f21060;
    }
}
