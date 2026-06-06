package androidx.activity;

import p052.InterfaceC6539;
import p144.C7548;

/* JADX INFO: renamed from: androidx.activity.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0051 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f105;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f106;

    public /* synthetic */ C0051(Object obj, int i) {
        this.f106 = i;
        this.f105 = obj;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f106;
        Object obj = this.f105;
        switch (i) {
            case 0:
                C7548 c7548 = new C7548();
                ((DialogC0043) obj).getNavigationEventDispatcher().m12744(c7548);
                return c7548;
            case 1:
                return new C0023(new RunnableC0049((DialogC0043) obj, 1));
            default:
                return new C0030((C0023) obj);
        }
    }
}
