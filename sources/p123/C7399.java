package p123;

import androidx.compose.ui.graphics.vector.C1541;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7399 extends AbstractC7404 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C1541 f20077;

    public C7399(C1541 c1541) {
        this.f20077 = c1541;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f20086;
        this.f20086 = i + 2;
        Object[] objArr = this.f20087;
        return new C7398(this.f20077, objArr[i], objArr[i + 1]);
    }
}
