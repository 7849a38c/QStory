package p143;

import androidx.compose.animation.core.C0325;
import androidx.lifecycle.C2423;
import androidx.lifecycle.InterfaceC2388;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.InterfaceC5092;
import p160.C7632;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏世哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7539 extends AbstractC7542 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC2388 f20428;

    public C7539(InterfaceC2388 interfaceC2388, C2423 c2423) {
        this.f20428 = interfaceC2388;
        c2423.getClass();
        C7632 c7632 = C7632.f20728;
        c7632.getClass();
        C0325 c0325 = new C0325(c2423, C7540.f20429, c7632);
        InterfaceC5092 interfaceC5092Mo8927 = AbstractC4395.f12971.mo8927(C7540.class);
        String strMo8895 = interfaceC5092Mo8927.mo8895();
        if (strMo8895 != null) {
        } else {
            C5880.m11230("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public final String toString() {
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        InterfaceC2388 interfaceC2388 = this.f20428;
        if (interfaceC2388 == null) {
            sb.append("null");
        } else {
            String simpleName = interfaceC2388.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = interfaceC2388.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            sb.append(Integer.toHexString(System.identityHashCode(interfaceC2388)));
        }
        sb.append("}}");
        return sb.toString();
    }
}
