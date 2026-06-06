package p048;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪苏哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6515 extends C6508 implements InterfaceC6509 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final C6515 f17830 = new C6515(1, 0, 1);

    @Override // p048.C6508
    public final boolean equals(Object obj) {
        if (!(obj instanceof C6515)) {
            return false;
        }
        if (isEmpty() && ((C6515) obj).isEmpty()) {
            return true;
        }
        C6515 c6515 = (C6515) obj;
        return this.f17821 == c6515.f17821 && this.f17819 == c6515.f17819;
    }

    @Override // p048.C6508
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f17821 * 31) + this.f17819;
    }

    @Override // p048.C6508
    public final boolean isEmpty() {
        return this.f17821 > this.f17819;
    }

    @Override // p048.C6508
    public final String toString() {
        return this.f17821 + ".." + this.f17819;
    }
}
