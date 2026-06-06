package top.suzhelan.qstory.hook.item.chat;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p391.C9111;
import p394.C9124;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子楪哲世兰苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5854 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final /* synthetic */ int f16010 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C9111 f16011 = new C9111(AbstractC3056.m6668(-3540585978410585779L), 0);

    static {
        AbstractC3056.m6668(-3540585978410585779L);
        AbstractC3056.m6668(-3540586485216726707L);
        AbstractC3056.m6668(-3540586425087184563L);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1 A[Catch: Exception -> 0x00e8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e8, blocks: (B:22:0x00a2, B:24:0x00ab, B:26:0x00af, B:28:0x00b2, B:30:0x00cc, B:32:0x00e1), top: B:39:0x00a2 }] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.widget.EditText m11200(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: top.suzhelan.qstory.hook.item.chat.C5854.m11200(java.lang.Object):android.widget.EditText");
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method methodM14690;
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method methodM146902 = null;
        try {
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540521601145786035L));
            c9124.m14685(AbstractC3056.m6668(-3540421219170143923L), AbstractC3056.m6668(-3540585858151501491L));
            methodM14690 = c9124.m14690();
        } catch (Exception unused) {
            methodM14690 = null;
        }
        if (methodM14690 != null) {
            try {
                XposedBridge.hookMethod(methodM14690, new C5855(this, 0));
            } catch (Exception unused2) {
            }
        }
        try {
            C9124 c91242 = new C9124();
            c91242.m14686(AbstractC3056.m6668(-3540585832381697715L), AbstractC3056.m6668(-3540586214633787059L));
            c91242.m14685(AbstractC3056.m6668(-3540586051425029811L));
            methodM146902 = c91242.m14690();
        } catch (Exception unused3) {
        }
        if (methodM146902 != null) {
            try {
                XposedBridge.hookMethod(methodM146902, new C5855(this, 1));
            } catch (Exception unused4) {
            }
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540585935460912819L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 5);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final String m11201() {
        return this.f16011.m14639(AbstractC3056.m6668(-3540586485216726707L), AbstractC3056.m6668(-3540586425087184563L));
    }
}
