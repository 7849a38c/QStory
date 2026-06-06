package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3248;
import org.slf4j.Marker;
import p260.C8242;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8328 implements InterfaceC3248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Class f22991;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3250 f22992;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ Class f22993;

    public C8328(Class cls, Class cls2, AbstractC3250 abstractC3250) {
        this.f22993 = cls;
        this.f22991 = cls2;
        this.f22992 = abstractC3250;
    }

    public final String toString() {
        return "Factory[type=" + this.f22991.getName() + Marker.ANY_NON_NULL_MARKER + this.f22993.getName() + ",adapter=" + this.f22992 + "]";
    }

    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        Class cls = c8242.f22814;
        if (cls == this.f22993 || cls == this.f22991) {
            return this.f22992;
        }
        return null;
    }
}
