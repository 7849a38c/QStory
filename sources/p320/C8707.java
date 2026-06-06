package p320;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import lin.xposed.hook.util.qq.QQEnvTool;
import p331.C8795;
import p336.AbstractC8801;
import p346.C8845;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8707 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C9111 f24567 = new C9111(AbstractC3056.m6668(-3540415043007172275L), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public ScheduledExecutorService f24568;

    public C8707() {
        AbstractC3056.m6668(-3540414342927503027L);
        AbstractC3056.m6668(-3540414652165148339L);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        this.f24568 = Executors.newSingleThreadScheduledExecutor();
        final int i = 1;
        new Thread(new Runnable(this) { // from class: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世哲苏兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C8707 f24569;

            {
                this.f24569 = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                C8707 c8707 = this.f24569;
                switch (i2) {
                    case 0:
                        C9111 c9111 = c8707.f24567;
                        ArrayList arrayListM14641 = c9111.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                        if (!arrayListM14641.isEmpty()) {
                            c9111.m14638(new ArrayList(), AbstractC3056.m6668(-3540414652165148339L));
                            Iterator it = arrayListM14641.iterator();
                            while (it.hasNext()) {
                                C8845.m14479((String) it.next(), QQEnvTool.getCurrentUin());
                            }
                            c9111.m14638(new ArrayList(arrayListM14641), AbstractC3056.m6668(-3540414652165148339L));
                            break;
                        }
                        break;
                    default:
                        C9111 c91112 = c8707.f24567;
                        ArrayList<String> arrayListM146412 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                        if (!arrayListM146412.isEmpty()) {
                            ArrayList arrayListM146413 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L));
                            for (String str : arrayListM146412) {
                                if (!arrayListM146413.contains(str)) {
                                    C8845.m14479(str, QQEnvTool.getCurrentUin());
                                    arrayListM146413.add(str);
                                }
                            }
                            c91112.m14638(arrayListM146413, AbstractC3056.m6668(-3540414652165148339L));
                            break;
                        }
                        break;
                }
            }
        }).start();
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(6, 1);
        final int i2 = 0;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        this.f24568.scheduleWithFixedDelay(new Runnable(this) { // from class: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世哲苏兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C8707 f24569;

            {
                this.f24569 = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i2;
                C8707 c8707 = this.f24569;
                switch (i22) {
                    case 0:
                        C9111 c9111 = c8707.f24567;
                        ArrayList arrayListM14641 = c9111.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                        if (!arrayListM14641.isEmpty()) {
                            c9111.m14638(new ArrayList(), AbstractC3056.m6668(-3540414652165148339L));
                            Iterator it = arrayListM14641.iterator();
                            while (it.hasNext()) {
                                C8845.m14479((String) it.next(), QQEnvTool.getCurrentUin());
                            }
                            c9111.m14638(new ArrayList(arrayListM14641), AbstractC3056.m6668(-3540414652165148339L));
                            break;
                        }
                        break;
                    default:
                        C9111 c91112 = c8707.f24567;
                        ArrayList<String> arrayListM146412 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                        if (!arrayListM146412.isEmpty()) {
                            ArrayList arrayListM146413 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L));
                            for (String str : arrayListM146412) {
                                if (!arrayListM146413.contains(str)) {
                                    C8845.m14479(str, QQEnvTool.getCurrentUin());
                                    arrayListM146413.add(str);
                                }
                            }
                            c91112.m14638(arrayListM146413, AbstractC3056.m6668(-3540414652165148339L));
                            break;
                        }
                        break;
                }
            }
        }, calendar.getTimeInMillis() - timeInMillis, 86400000L, TimeUnit.MILLISECONDS);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540414961402793651L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 21);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
