package p241;

import io.ktor.client.engine.AbstractC3878;
import io.ktor.client.plugins.C3925;
import io.ktor.http.content.AbstractC3986;
import io.ktor.util.C4203;
import java.util.Map;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.C5421;
import kotlinx.coroutines.InterfaceC5451;
import p236.C8088;
import p236.C8094;
import p236.C8112;

/* JADX INFO: renamed from: 飘花落叶言楪兰世苏子哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8134 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C4203 f22449;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC5451 f22450;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AbstractC3986 f22451;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8112 f22452;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8094 f22453;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8088 f22454;

    public C8134(C8088 c8088, C8094 c8094, C8112 c8112, AbstractC3986 abstractC3986, C5421 c5421, C4203 c4203) {
        c8094.getClass();
        c5421.getClass();
        c4203.getClass();
        this.f22454 = c8088;
        this.f22453 = c8094;
        this.f22452 = c8112;
        this.f22451 = abstractC3986;
        this.f22450 = c5421;
        this.f22449 = c4203;
        Map map = (Map) c4203.m8597(AbstractC3878.f12088);
        if (map == null || map.keySet() == null) {
            EmptySet emptySet = EmptySet.INSTANCE;
        }
    }

    public final String toString() {
        return "HttpRequestData(url=" + this.f22454 + ", method=" + this.f22453 + ')';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object m13551() {
        Map map = (Map) this.f22449.m8597(AbstractC3878.f12088);
        if (map != null) {
            return map.get(C3925.f12133);
        }
        return null;
    }
}
