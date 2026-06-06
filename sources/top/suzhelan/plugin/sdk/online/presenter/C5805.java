package top.suzhelan.plugin.sdk.online.presenter;

import androidx.activity.compose.C0004;
import kotlinx.coroutines.AbstractC5394;
import kotlinx.coroutines.AbstractC5398;
import kotlinx.coroutines.internal.C5350;
import p052.InterfaceC6554;
import p095.C7203;
import p095.ExecutorC7204;
import p116.C7338;
import p385.C9085;

/* JADX INFO: renamed from: top.suzhelan.plugin.sdk.online.presenter.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5805 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C5350 f15921;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f15922;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C9085 f15923;

    public C5805(C9085 c9085) {
        this.f15923 = c9085;
        C5807 c5807 = new C5807(this);
        C7203 c7203 = AbstractC5394.f15030;
        this.f15921 = AbstractC5398.m10485(ExecutorC7204.f19229.plus(c5807));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11161(int i, C0004 c0004) {
        AbstractC5398.m10473(this.f15921, null, null, new MessagePresenter$markAsRead$1(i, this, c0004, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11162(C7338 c7338) {
        AbstractC5398.m10473(this.f15921, null, null, new MessagePresenter$markAllAsRead$1(this, c7338, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11163(int i, int i2, InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542) {
        AbstractC5398.m10473(this.f15921, null, null, new MessagePresenter$getMessages$2(i, i2, this, interfaceC6554, interfaceC65542, null), 3);
    }
}
