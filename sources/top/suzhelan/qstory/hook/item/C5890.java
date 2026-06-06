package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.interfaces.InterfaceC3742;
import de.robv.android.xposed.XC_MethodHook;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.AbstractC4343;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p010.AbstractC6151;
import p026.InterfaceC6290;
import p032.AbstractC6314;
import p391.C9111;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5890 implements InterfaceC6290, InterfaceC3742 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C5889 f16063;

    public /* synthetic */ C5890(C5889 c5889) {
        this.f16063 = c5889;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3742
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public boolean mo4475(CharSequence charSequence, Object obj, int i) {
        C5889 c5889 = this.f16063;
        c5889.f16062.m14638(Integer.valueOf(i), AbstractC3056.m6668(-3540626462772317875L));
        if (i != 0) {
            c5889.f17374 = Boolean.TRUE;
        }
        AbstractC6151.m11561(AbstractC3056.m6668(-3540627210096627379L) + ((Object) charSequence));
        return false;
    }

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj;
        Integer num;
        Class clsM11833;
        int i = 1;
        Integer num2 = 1;
        C5889 c5889 = this.f16063;
        C9111 c9111 = c5889.f16062;
        String strM6668 = AbstractC3056.m6668(-3540626462772317875L);
        c9111.getClass();
        int iIntValue = ((Number) AbstractC4343.m8787(c5889.f16061.values(), c9111.f25480.getInt(strM6668, 0))).intValue();
        if (iIntValue == 0) {
            return;
        }
        Object[] objArr = methodHookParam.args;
        Object obj2 = objArr[2];
        ArrayList arrayList = obj2 instanceof ArrayList ? (ArrayList) obj2 : null;
        if (arrayList == null || (obj = objArr[1]) == null) {
            return;
        }
        int iIntValue2 = ((Number) AbstractC5061.m10024(null, AbstractC3056.m6668(-3540513157240082099L), obj)).intValue();
        Iterator it = arrayList.iterator();
        AbstractC3056.m6668(-3540419780356099763L);
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            try {
                try {
                    clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540449634673774259L));
                } catch (Throwable unused) {
                    clsM11833 = null;
                }
            } catch (Exception unused2) {
                num = num2;
            }
            if (clsM11833 == null) {
                try {
                    clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540626952398589619L));
                } catch (Throwable unused3) {
                    clsM11833 = null;
                }
                if (clsM11833 == null) {
                }
            }
            if (clsM11833.isInstance(next)) {
                next.getClass();
                Object objM10031 = AbstractC5061.m10031(next, AbstractC3056.m6668(-3540516606098820787L), new Object[0]);
                if (objM10031 != null) {
                    if (iIntValue2 != 4) {
                        AbstractC5061.m10018(objM10031, AbstractC3056.m6668(-3540627274521136819L), 0);
                    }
                    int iIntValue3 = ((Number) AbstractC5061.m10024(null, AbstractC3056.m6668(-3540409803147071155L), objM10031)).intValue();
                    int iIntValue4 = ((Number) AbstractC5061.m10024(null, AbstractC3056.m6668(-3540409313520799411L), objM10031)).intValue();
                    if (iIntValue3 > 0 && iIntValue4 > 0) {
                        if (iIntValue == i) {
                            AbstractC5061.m10018(objM10031, AbstractC3056.m6668(-3540409803147071155L), num2);
                            AbstractC5061.m10018(objM10031, AbstractC3056.m6668(-3540409313520799411L), num2);
                        } else {
                            num = num2;
                            double d = ((double) iIntValue3) / ((double) iIntValue4);
                            if (iIntValue3 > iIntValue4) {
                                try {
                                    AbstractC5061.m10018(objM10031, AbstractC3056.m6668(-3540409803147071155L), Integer.valueOf(iIntValue));
                                    AbstractC5061.m10018(objM10031, AbstractC3056.m6668(-3540409313520799411L), Integer.valueOf((int) (((double) iIntValue) / d)));
                                } catch (Exception unused4) {
                                }
                            } else {
                                AbstractC5061.m10018(objM10031, AbstractC3056.m6668(-3540409803147071155L), Integer.valueOf((int) (((double) iIntValue) * d)));
                                AbstractC5061.m10018(objM10031, AbstractC3056.m6668(-3540409313520799411L), Integer.valueOf(iIntValue));
                            }
                            num2 = num;
                            i = 1;
                        }
                    }
                }
            }
        }
    }
}
