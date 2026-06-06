package p232;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.compose.foundation.lazy.layout.C0734;
import com.bumptech.glide.C3062;
import com.bumptech.glide.load.engine.C3003;
import java.util.HashSet;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8055 implements InterfaceC8056 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C3062 f22240;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Context f22241;

    public C8055(Context context, C3062 c3062) {
        this.f22241 = context.getApplicationContext();
        this.f22240 = c3062;
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo6730() {
        C8060 c8060M13506 = C8060.m13506(this.f22241);
        C3062 c3062 = this.f22240;
        synchronized (c8060M13506) {
            ((HashSet) c8060M13506.f22244).add(c3062);
            c8060M13506.m13511();
        }
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6732() {
        C8060 c8060M13506 = C8060.m13506(this.f22241);
        C3062 c3062 = this.f22240;
        synchronized (c8060M13506) {
            ((HashSet) c8060M13506.f22244).remove(c3062);
            if (c8060M13506.f22245 && ((HashSet) c8060M13506.f22244).isEmpty()) {
                C0734 c0734 = (C0734) c8060M13506.f22246;
                ((ConnectivityManager) ((C3003) c0734.f2069).get()).unregisterNetworkCallback((C8063) c0734.f2068);
                c8060M13506.f22245 = false;
            }
        }
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo6734() {
    }
}
