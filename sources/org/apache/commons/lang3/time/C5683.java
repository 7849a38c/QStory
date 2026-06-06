package org.apache.commons.lang3.time;

/* JADX INFO: renamed from: org.apache.commons.lang3.time.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5683 extends C5672 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ int f15614;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5683(int i, int i2) {
        super(i);
        this.f15614 = i2;
    }

    @Override // org.apache.commons.lang3.time.C5672
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final int mo10991(FastDateParser fastDateParser, int i) {
        switch (this.f15614) {
            case 0:
                if (i < 100) {
                }
                break;
            case 1:
                break;
            case 2:
                if (i != 7) {
                    break;
                }
                break;
            case 3:
                if (i == 24) {
                }
                break;
            default:
                if (i == 12) {
                }
                break;
        }
        return 0;
    }
}
