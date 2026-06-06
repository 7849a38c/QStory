package p123;

import androidx.collection.C0265;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7400 extends AbstractC7404 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ int f20078;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f20078) {
            case 0:
                int i = this.f20086;
                this.f20086 = i + 2;
                Object[] objArr = this.f20087;
                return new C0265(objArr[i], 1, objArr[i + 1]);
            case 1:
                int i2 = this.f20086;
                this.f20086 = i2 + 2;
                return this.f20087[i2];
            default:
                int i3 = this.f20086;
                this.f20086 = i3 + 2;
                return this.f20087[i3 + 1];
        }
    }
}
