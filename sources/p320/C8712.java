package p320;

import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p009.InterfaceC6149;
import p010.C6150;
import p026.AbstractC6289;
import p251.C8173;
import p394.C9124;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"L飘花落叶言苏世兰哲楪子/飘花落叶言子楪苏世哲兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8712 extends AbstractC6289 implements InterfaceC6149 {
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Method m14390() {
        C9124 c9124 = new C9124();
        c9124.m14686(AbstractC3056.m6668(-3540565444171943603L));
        c9124.m14685(AbstractC3056.m6668(-3540565800654229171L), AbstractC3056.m6668(-3540564048307572403L));
        return c9124.m14690();
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method methodM14390 = m14390();
        if (methodM14390 != null) {
            XposedBridge.hookMethod(methodM14390, new C6150(new C8173(13)));
        } else {
            C5880.m11233(AbstractC3056.m6668(-3540643058525949619L));
        }
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        m14390();
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
    }
}
