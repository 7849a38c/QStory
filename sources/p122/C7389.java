package p122;

import androidx.collection.C0276;
import bsh.C2632;
import kotlin.sequences.C5122;
import p123.C7395;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7389 extends C5122 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final C7390 f20043;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int f20044;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public Object f20045;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public boolean f20046;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7389(C7390 c7390) {
        Object obj = c7390.f20048;
        C7395 c7395 = c7390.f20047;
        super(obj, c7395);
        this.f20043 = c7390;
        this.f20044 = c7395.f20063;
    }

    @Override // kotlin.sequences.C5122, java.util.Iterator
    public final Object next() {
        if (this.f20043.f20047.f20063 != this.f20044) {
            C0276.m839();
            return null;
        }
        Object next = super.next();
        this.f20045 = next;
        this.f20046 = true;
        return next;
    }

    @Override // kotlin.sequences.C5122, java.util.Iterator
    public final void remove() {
        if (!this.f20046) {
            C2632.m5296();
            return;
        }
        Object obj = this.f20045;
        C7390 c7390 = this.f20043;
        c7390.remove(obj);
        this.f20045 = null;
        this.f20046 = false;
        this.f20044 = c7390.f20047.f20063;
        this.f14659--;
    }
}
