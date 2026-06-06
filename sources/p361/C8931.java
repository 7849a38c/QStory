package p361;

import java.util.Objects;

/* JADX INFO: renamed from: 飘花落叶言苏子世楪兰哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8931 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8932 f25138;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8932 f25139;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8932 f25140;

    public C8931() {
        C8932 c8932 = new C8932();
        C8932 c89322 = new C8932();
        C8932 c89323 = new C8932();
        this.f25140 = c8932;
        this.f25139 = c89322;
        this.f25138 = c89323;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8931)) {
            return false;
        }
        C8931 c8931 = (C8931) obj;
        return this.f25140.equals(c8931.f25140) && this.f25139.equals(c8931.f25139) && this.f25138.equals(c8931.f25138);
    }

    public final int hashCode() {
        return Objects.hash(this.f25140, this.f25139, this.f25138);
    }

    public final String toString() {
        return String.format("%,d files, %,d directories, %,d bytes", Long.valueOf(this.f25138.f25141), Long.valueOf(this.f25139.f25141), Long.valueOf(this.f25140.f25141));
    }
}
