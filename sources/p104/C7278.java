package p104;

import kotlin.collections.AbstractC4333;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7278 extends AbstractC4333 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ C7277 f19386;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f19387 = -1;

    public C7278(C7277 c7277) {
        this.f19386 = c7277;
    }

    @Override // kotlin.collections.AbstractC4333
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo8770() {
        int i;
        Object[] objArr;
        do {
            i = this.f19387 + 1;
            this.f19387 = i;
            objArr = this.f19386.f19385;
            if (i >= objArr.length) {
                break;
            }
        } while (objArr[i] == null);
        if (i >= objArr.length) {
            this.f12914 = 2;
            return;
        }
        Object obj = objArr[i];
        obj.getClass();
        this.f12913 = obj;
        this.f12914 = 1;
    }
}
