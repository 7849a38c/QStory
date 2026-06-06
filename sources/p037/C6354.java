package p037;

import android.text.TextUtils;
import de.robv.android.xposed.XC_MethodHook;
import java.util.Iterator;
import lin.xposed.hook.util.qq.CommonQQMethodTools;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p032.AbstractC6313;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6354 extends XC_MethodHook {
    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        if (TextUtils.isEmpty(QQSessionUtils.AIOContactToQSContact(AbstractC6313.m11825(CommonQQMethodTools.getAIOContactClass(), methodHookParam.thisObject)).peerUid)) {
            return;
        }
        Iterator it = C6361.f17495.iterator();
        while (it.hasNext()) {
            ((InterfaceC6352) it.next()).show();
        }
    }
}
