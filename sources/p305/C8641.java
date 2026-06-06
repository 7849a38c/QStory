package p305;

import p033.AbstractC6321;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8641 extends AbstractC6321 {
    @Override // p033.AbstractC6321
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo11876(C8625 c8625, float f, float f2) {
        float f3 = f2 * f;
        c8625.m14281(f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        C8639 c8639 = new C8639(0.0f, 0.0f, f4, f4);
        c8639.f24242 = 180.0f;
        c8639.f24247 = 90.0f;
        c8625.f24213.add(c8639);
        C8634 c8634 = new C8634(c8639);
        c8625.m14284(180.0f);
        c8625.f24219.add(c8634);
        c8625.f24215 = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        c8625.f24217 = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f5;
        c8625.f24216 = (f6 * ((float) Math.sin(Math.toRadians(270.0d)))) + f5;
    }
}
