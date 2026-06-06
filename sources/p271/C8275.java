package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3248;
import p260.C8242;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8275 implements InterfaceC3248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Class f22901;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3250 f22902;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22903;

    public /* synthetic */ C8275(Class cls, AbstractC3250 abstractC3250, int i) {
        this.f22903 = i;
        this.f22901 = cls;
        this.f22902 = abstractC3250;
    }

    public final String toString() {
        int i = this.f22903;
        AbstractC3250 abstractC3250 = this.f22902;
        Class cls = this.f22901;
        switch (i) {
            case 0:
                return "Factory[type=" + cls.getName() + ",adapter=" + abstractC3250 + "]";
            default:
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + abstractC3250 + "]";
        }
    }

    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        int i = this.f22903;
        Class cls = this.f22901;
        switch (i) {
            case 0:
                if (c8242.f22814 == cls) {
                    return this.f22902;
                }
                return null;
            default:
                Class<?> cls2 = c8242.f22814;
                if (cls.isAssignableFrom(cls2)) {
                    return new C8302(this, cls2);
                }
                return null;
        }
    }
}
