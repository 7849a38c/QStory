package p038;

import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC4387;
import lin.xposed.hook.util.qq.QQMessageUtils;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p037.C6357;
import p075.C6957;
import p324.C8745;
import p324.CallableC8744;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6399 implements InterfaceC6290 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Method f17558;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Class f17559;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17560;

    public /* synthetic */ C6399(Class cls, Method method, int i) {
        this.f17560 = i;
        this.f17558 = method;
        this.f17559 = cls;
    }

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) throws IllegalAccessException, InvocationTargetException {
        int i = this.f17560;
        Class cls = this.f17559;
        Method method = this.f17558;
        int i2 = 0;
        switch (i) {
            case 0:
                Object objInvoke = method.invoke(methodHookParam.thisObject, null);
                C6312 c6312M11821 = C6312.m11821(cls);
                c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                Object objM11823 = c6312M11821.m11823(objInvoke, new Object[0]);
                int iIntValue = ((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540513157240082099L), objM11823)).intValue();
                ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), objM11823);
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList) {
                    C6312 c6312M118212 = C6312.m11821(obj.getClass());
                    c6312M118212.f17407.f3617 = AbstractC3056.m6668(-3540516606098820787L);
                    c6312M118212.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L));
                    Object objM118232 = c6312M118212.m11823(obj, new Object[0]);
                    if (objM118232 != null) {
                        arrayList3.add(((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540518508769332915L), objM118232)).toUpperCase());
                        arrayList2.add(QQMessageUtils.getPicElementUrl(iIntValue, objM118232));
                    }
                }
                ((List) methodHookParam.getResult()).add(0, C6357.m11914(objInvoke, AbstractC3056.m6668(-3540518448639790771L), R.mipmap.ic_launcher_round, new CallableC6382(arrayList2, arrayList3, 1)));
                break;
            default:
                C6957 c6957 = C8745.f24651;
                Object objInvoke2 = method.invoke(methodHookParam.thisObject, null);
                C6312 c6312M118213 = C6312.m11821(cls);
                c6312M118213.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                Object objM11914 = C6357.m11914(objInvoke2, AbstractC3056.m6668(-3540518448639790771L), R.mipmap.ic_launcher_round, new CallableC8744(c6312M118213.m11823(objInvoke2, new Object[0]), i2));
                Object result = methodHookParam.getResult();
                AbstractC3056.m6668(-3540568188656045747L);
                result.getClass();
                List listM8901 = AbstractC4387.m8901(result);
                objM11914.getClass();
                listM8901.add(0, objM11914);
                break;
        }
    }
}
