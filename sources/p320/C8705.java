package p320;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import lin.xposed.hook.util.qq.QQEnvTool;
import p010.AbstractC6154;
import p331.C8795;
import p336.AbstractC8801;
import p346.C8845;
import p391.C9111;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8705 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C9111 f24563 = new C9111(AbstractC3056.m6668(-3540414811078938291L), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public ScheduledExecutorService f24564;

    public C8705() {
        AbstractC3056.m6668(-3540414342927503027L);
        AbstractC3056.m6668(-3540414652165148339L);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        this.f24564 = Executors.newSingleThreadScheduledExecutor();
        String str = new SimpleDateFormat(AbstractC3056.m6668(-3540415137496452787L), Locale.getDefault()).format(new Date());
        String strM6668 = AbstractC3056.m6668(-3540415098841747123L);
        String strM66682 = AbstractC3056.m6668(-3540498958078201523L);
        C9111 c9111 = this.f24563;
        if (c9111.m14639(strM6668, strM66682).isEmpty()) {
            c9111.m14638(str, AbstractC3056.m6668(-3540415098841747123L));
        }
        final int i = 0;
        new Thread(new Runnable(this) { // from class: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世兰苏哲

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C8705 f24565;

            {
                this.f24565 = this;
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
                C8705 c8705 = this.f24565;
                switch (i2) {
                    case 0:
                        C9111 c91112 = c8705.f24563;
                        ArrayList<String> arrayListM14641 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                        if (!arrayListM14641.isEmpty()) {
                            ArrayList arrayListM146412 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L));
                            for (String str2 : arrayListM14641) {
                                if (!arrayListM146412.contains(str2)) {
                                    C8845.m14479(str2, QQEnvTool.getCurrentUin());
                                    arrayListM146412.add(str2);
                                }
                            }
                            c91112.m14638(arrayListM146412, AbstractC3056.m6668(-3540414652165148339L));
                            break;
                        }
                        break;
                    default:
                        C9111 c91113 = c8705.f24563;
                        try {
                            String str3 = new SimpleDateFormat(AbstractC3056.m6668(-3540415137496452787L), Locale.getDefault()).format(Calendar.getInstance().getTime());
                            if (!str3.equals(c91113.m14639(AbstractC3056.m6668(-3540415098841747123L), AbstractC3056.m6668(-3540498958078201523L)))) {
                                c8705.m14386();
                                c91113.m14638(str3, AbstractC3056.m6668(-3540415098841747123L));
                            }
                        } catch (Exception e) {
                            AbstractC6154.m11574(AbstractC3056.m6668(-3540417770311405235L), AbstractC3056.m6668(-3540413221941038771L), e, true);
                        }
                        break;
                }
            }
        }).start();
        final int i2 = 1;
        this.f24564.scheduleWithFixedDelay(new Runnable(this) { // from class: 飘花落叶言苏世兰哲楪子.飘花落叶言子楪世兰苏哲

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C8705 f24565;

            {
                this.f24565 = this;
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
                C8705 c8705 = this.f24565;
                switch (i22) {
                    case 0:
                        C9111 c91112 = c8705.f24563;
                        ArrayList<String> arrayListM14641 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L));
                        if (!arrayListM14641.isEmpty()) {
                            ArrayList arrayListM146412 = c91112.m14641(String.class, AbstractC3056.m6668(-3540414652165148339L));
                            for (String str2 : arrayListM14641) {
                                if (!arrayListM146412.contains(str2)) {
                                    C8845.m14479(str2, QQEnvTool.getCurrentUin());
                                    arrayListM146412.add(str2);
                                }
                            }
                            c91112.m14638(arrayListM146412, AbstractC3056.m6668(-3540414652165148339L));
                            break;
                        }
                        break;
                    default:
                        C9111 c91113 = c8705.f24563;
                        try {
                            String str3 = new SimpleDateFormat(AbstractC3056.m6668(-3540415137496452787L), Locale.getDefault()).format(Calendar.getInstance().getTime());
                            if (!str3.equals(c91113.m14639(AbstractC3056.m6668(-3540415098841747123L), AbstractC3056.m6668(-3540498958078201523L)))) {
                                c8705.m14386();
                                c91113.m14638(str3, AbstractC3056.m6668(-3540415098841747123L));
                            }
                        } catch (Exception e) {
                            AbstractC6154.m11574(AbstractC3056.m6668(-3540417770311405235L), AbstractC3056.m6668(-3540413221941038771L), e, true);
                        }
                        break;
                }
            }
        }, 0L, 1L, TimeUnit.SECONDS);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540415274935406259L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 22);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m14386() {
        String strM6668 = AbstractC3056.m6668(-3540414342927503027L);
        C9111 c9111 = this.f24563;
        ArrayList arrayListM14641 = c9111.m14641(String.class, strM6668);
        if (arrayListM14641.isEmpty()) {
            return;
        }
        c9111.m14638(new ArrayList(), AbstractC3056.m6668(-3540414652165148339L));
        Iterator it = arrayListM14641.iterator();
        while (it.hasNext()) {
            C8845.m14479((String) it.next(), QQEnvTool.getCurrentUin());
        }
        c9111.m14638(arrayListM14641, AbstractC3056.m6668(-3540414652165148339L));
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
