package top.suzhelan.plugin.sdk.online.presenter;

import com.bumptech.glide.load.engine.C3004;
import java.util.LinkedHashMap;
import kotlinx.coroutines.AbstractC5394;
import kotlinx.coroutines.AbstractC5398;
import kotlinx.coroutines.internal.C5350;
import p052.InterfaceC6554;
import p087.C7064;
import p095.C7203;
import p095.ExecutorC7204;
import p252.C8184;
import p388.C9096;

/* JADX INFO: renamed from: top.suzhelan.plugin.sdk.online.presenter.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5804 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final LinkedHashMap f15916;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C5350 f15917;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C5807 f15918;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f15919;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C3004 f15920;

    public C5804(C3004 c3004) {
        this.f15920 = c3004;
        C5807 c5807 = new C5807(this);
        this.f15918 = c5807;
        C7203 c7203 = AbstractC5394.f15030;
        this.f15917 = AbstractC5398.m10485(ExecutorC7204.f19229.plus(c5807));
        this.f15916 = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m11157(String str, String str2, C8184 c8184) {
        str2.getClass();
        AbstractC5398.m10473(this.f15917, null, null, new PluginPresenter$unzipPlugin$1(str, str2, c8184, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11158() {
        AbstractC5398.m10473(this.f15917, null, null, new PluginPresenter$getTags$1(this, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11159(String str, InterfaceC6554 interfaceC6554) {
        str.getClass();
        AbstractC5398.m10473(this.f15917, null, null, new PluginPresenter$getPlugins$1(str, "time", this, interfaceC6554, null), 3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11160(C9096 c9096, String str, C7064 c7064) {
        c9096.getClass();
        C7203 c7203 = AbstractC5394.f15030;
        AbstractC5398.m10473(this.f15917, ExecutorC7204.f19229.plus(this.f15918), null, new PluginPresenter$downloadPlugin$1(str, c9096, c7064, null), 2);
    }
}
