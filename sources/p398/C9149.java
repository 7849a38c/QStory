package p398;

import androidx.appcompat.widget.C0131;
import com.google.gson.C3252;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import p230.C8048;
import p260.C8242;
import retrofit2.AbstractC5789;
import retrofit2.InterfaceC5788;

/* JADX INFO: renamed from: 飘花落叶言苏楪子兰哲世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9149 extends AbstractC5789 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C3252 f25550;

    public C9149(C3252 c3252) {
        this.f25550 = c3252;
    }

    @Override // retrofit2.AbstractC5789
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC5788 mo11113(Type type, Annotation[] annotationArr, C0131 c0131) {
        C8242 c8242 = new C8242(type);
        C3252 c3252 = this.f25550;
        return new C8048(c3252, c3252.m7353(c8242));
    }

    @Override // retrofit2.AbstractC5789
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC5788 mo11114(Type type) {
        C8242 c8242 = new C8242(type);
        C3252 c3252 = this.f25550;
        return new C9148(c3252, c3252.m7353(c8242));
    }
}
