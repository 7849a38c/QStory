package top.suzhelan.qstory.hook.item;

import android.view.View;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.lang.reflect.Method;
import java.time.LocalDate;
import kotlin.Metadata;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQNTTroopTool;
import lin.xposed.hook.util.qq.QQSessionUtils;
import net.bytebuddy.description.method.MethodDescription;
import p007.AbstractC6133;
import p009.InterfaceC6149;
import p035.AbstractC6336;
import p322.C8721;
import p331.C8795;
import p336.AbstractC8801;
import p392.AbstractC9118;
import p392.AbstractC9121;
import p392.C9114;
import p392.C9122;
import p394.C9128;
import top.suzhelan.qstory.hook.api.C5815;
import top.suzhelan.qstory.hook.api.C5816;
import top.suzhelan.qstory.hook.api.C5820;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子苏楪世哲兰;", "L飘花落叶言苏世楪兰哲子/飘花落叶言子楪世苏兰哲;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5944 extends AbstractC8801 implements InterfaceC6149 {
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static void m11262(String str, String str2, String str3, String str4) {
        QQNTSendMsgUtils.sendText(QQSessionUtils.QQNT.getContact(1, QQEnvTool.getCurrentUin()), m11263(str, str2, str3, str4));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static String m11263(String str, String str2, String str3, String str4) {
        String groupName = QQNTTroopTool.getGroupName(str4);
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540634305382600371L) + str + '\n');
        sb.append(AbstractC3056.m6668(-3540634258137960115L));
        sb.append(str2);
        AbstractC6133.m11547(-3540498219343826611L, sb, -3540409382240276147L);
        AbstractC6133.m11531(sb, str3, -3540498219343826611L);
        AbstractC6133.m11544(-3540634249548025523L, sb, groupName);
        AbstractC6133.m11544(-3540526136631250611L, sb, str4);
        sb.append(AbstractC3056.m6668(-3540524461594005171L));
        String string = sb.toString();
        AbstractC3056.m6668(-3540421163335569075L);
        return string;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        C8721.f24588.getClass();
        if (AbstractC6336.f17459 > 14030) {
            C2632.m5294(AbstractC3056.m6668(-3540554504890240691L));
            return;
        }
        int i = 1;
        if (LocalDate.now().isAfter(LocalDate.of(2026, 7, 1))) {
            C2632.m5294(AbstractC3056.m6668(-3540397132993547955L));
            return;
        }
        C5820 c5820 = C5816.f15946;
        C5904 c5904 = new C5904(this, i);
        AbstractC3056.m6668(-3540664713751056051L);
        AbstractC3056.m6668(-3540662802490609331L);
        C5816.f15943.add(new C5815(this, c5904));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540635881635598003L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) throws ClassNotFoundException {
        C8721.f24588.getClass();
        C9128 c9128 = new C9128();
        c9128.m14696(AbstractC3056.m6668(-3540554955861806771L));
        Class clsM14698 = c9128.m14698();
        AbstractC3056.m6668(-3540660693661666995L);
        clsM14698.getClass();
        C8721.m14398();
        String strM6668 = AbstractC3056.m6668(-3540399843117911731L);
        int i = C9114.f25483;
        C9114 c9114M14646 = C9114.m14646(AbstractC9118.m14655(strM6668));
        c9114M14646.f25485 = AbstractC3056.m6668(-3540481778209017523L);
        C9122 c9122M14677 = C9122.m14677(c9114M14646.m14649(null).getClass());
        c9122M14677.f25499 = AbstractC3056.m6668(-3540402364263714483L);
        c9122M14677.m14682(String.class, String.class, AbstractC9121.class, AbstractC9121.class, AbstractC9121.class, AbstractC9121.class);
        Class<?> cls = ((Method) c9122M14677.m14683()).getParameterTypes()[r6.getParameterTypes().length - 1];
        AbstractC3056.m6668(-3540660732316372659L);
        cls.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0148  */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11264(java.lang.Object r18, java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: top.suzhelan.qstory.hook.item.C5944.m11264(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11265(java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: top.suzhelan.qstory.hook.item.C5944.m11265(java.lang.String, java.lang.String, java.lang.String, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC5532(9);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        AbstractC3056.m6668(-3540653654210268851L);
        return c8795.f24756.intValue() >= 1;
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
    }
}
