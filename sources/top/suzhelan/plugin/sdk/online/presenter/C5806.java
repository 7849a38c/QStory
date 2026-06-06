package top.suzhelan.plugin.sdk.online.presenter;

import androidx.compose.foundation.C1060;
import androidx.compose.runtime.internal.C1251;
import kotlinx.coroutines.AbstractC5394;
import kotlinx.coroutines.AbstractC5398;
import kotlinx.coroutines.C5416;
import kotlinx.coroutines.internal.C5350;
import p052.InterfaceC6554;
import p095.C7203;
import p095.ExecutorC7204;
import p388.C9102;

/* JADX INFO: renamed from: top.suzhelan.plugin.sdk.online.presenter.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5806 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C9102 f15924;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C5350 f15925;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f15926;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C1251 f15927;

    public C5806(C1251 c1251) {
        this.f15927 = c1251;
        C5807 c5807 = new C5807(this);
        C7203 c7203 = AbstractC5394.f15030;
        this.f15925 = AbstractC5398.m10485(ExecutorC7204.f19229.plus(c5807));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C5416 m11164(String str, InterfaceC6554 interfaceC6554) {
        str.getClass();
        return AbstractC5398.m10473(this.f15925, null, null, new CommentPresenter$getComments$2(str, this, interfaceC6554, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11165(String str, String str2, C1060 c1060) {
        str.getClass();
        str2.getClass();
        AbstractC5398.m10473(this.f15925, null, null, new CommentPresenter$addComment$1(this, str2, str, c1060, null), 3);
    }
}
