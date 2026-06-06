package p026;

import android.view.View;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Member;

/* JADX INFO: renamed from: 飘花落叶言世哲兰苏楪子.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6289 extends AbstractC6292 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Boolean f17374 = Boolean.FALSE;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public String mo11177() {
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11797(Member member, InterfaceC6290 interfaceC6290) {
        XposedBridge.hookMethod(member, new C6291(this, interfaceC6290, 0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public View.OnClickListener mo11192() {
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m11798(Member member, InterfaceC6290 interfaceC6290) {
        XposedBridge.hookMethod(member, new C6291(this, interfaceC6290, 1));
    }
}
