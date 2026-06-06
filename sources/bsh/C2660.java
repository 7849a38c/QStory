package bsh;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQMsgService;
import p000.AbstractC6084;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p322.C8722;
import p322.C8724;
import p337.C8803;
import p350.C8863;
import p392.AbstractC9118;
import p392.C9114;
import p392.C9116;
import p392.C9122;
import top.suzhelan.qstory.hook.item.C5920;

/* JADX INFO: renamed from: bsh.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2660 implements InvocationHandler {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f7966;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f7967;

    public /* synthetic */ C2660(Object obj, int i) {
        this.f7967 = i;
        this.f7966 = obj;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v16 int, still in use, count: 1, list:
      (r4v16 int) from 0x00bc: INVOKE (r0v23 飘花落叶言苏哲子楪世兰.飘花落叶言子楪世苏兰哲), (r4v16 int), (r2v72 java.lang.String), (r1v50 java.util.ArrayList) VIRTUAL call: 飘花落叶言苏哲子楪世兰.飘花落叶言子楪世苏兰哲.飘花落叶言子楪世苏哲兰(int, java.lang.String, java.util.ArrayList):void A[MD:(int, java.lang.String, java.util.ArrayList):void (m), REMOVE] (LINE:189)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:271)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.markCodeForRemoval(SwitchOverStringVisitor.java:160)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:124)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:71)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object obj2;
        int i = this.f7967;
        Class cls = Integer.TYPE;
        Object obj3 = this.f7966;
        switch (i) {
            case 0:
                AbstractC2650 abstractC2650 = (AbstractC2650) obj3;
                abstractC2650.getClass();
                if (method.getDeclaringClass() == Object.class) {
                    String name = method.getName();
                    name.getClass();
                    switch (name) {
                        case "toString":
                            return "BshLambdaProxy[" + abstractC2650 + "]";
                        case "equals":
                            return Boolean.valueOf(objArr != null && objArr.length == 1 && obj == objArr[0]);
                        case "hashCode":
                            return Integer.valueOf(System.identityHashCode(obj));
                    }
                }
                return abstractC2650.invoke(objArr != null ? objArr : AbstractC2666.f8000, method.getExceptionTypes(), method.getReturnType());
            case 1:
                return QQMsgService.lambda$getMsgsByMsgId$1((QQMsgService.IMsgOperateCallback) obj3, obj, method, objArr);
            case 2:
                C8724 c8724 = (C8724) obj3;
                AbstractC3056.m6668(-3540420927112367795L);
                method.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                objArr.getClass();
                Object obj4 = objArr[2];
                AbstractC3056.m6668(-3540554144112987827L);
                obj4.getClass();
                byte[] byteArray = ((Bundle) obj4).getByteArray(AbstractC3056.m6668(-3540480343689940659L));
                byteArray.getClass();
                Object objM14652 = C9116.m14652(AbstractC9118.m14655(AbstractC3056.m6668(-3540480317920136883L)), new Object[0]);
                AbstractC3056.m6668(-3540551653031956147L);
                objM14652.getClass();
                int i2 = C9122.f25498;
                C9122 c9122M14677 = C9122.m14677(objM14652.getClass());
                c9122M14677.f25499 = AbstractC3056.m6668(-3540480648632618675L);
                c9122M14677.m14682(byte[].class);
                Object objM14681 = c9122M14677.m14681(objM14652, byteArray);
                AbstractC3056.m6668(-3540551597197381299L);
                objM14681.getClass();
                int i3 = C9114.f25483;
                C9114 c9114M14646 = C9114.m14646(objM14681.getClass());
                c9114M14646.f25485 = AbstractC3056.m6668(-3540480622862814899L);
                Object objM14649 = c9114M14646.m14649(objM14681);
                C9122 c9122M14679 = C9122.m14679(objM14649);
                c9122M14679.f25499 = AbstractC3056.m6668(-3540480592798043827L);
                c9122M14679.f25501 = String.class;
                String str = (String) c9122M14679.m14681(objM14649, new Object[0]);
                C9114 c9114M146462 = C9114.m14646(objM14681.getClass());
                c9114M146462.f25485 = AbstractC3056.m6668(-3540480575618174643L);
                Object objM146492 = c9114M146462.m14649(objM14681);
                C9122 c9122M146792 = C9122.m14679(objM146492);
                c9122M146792.f25501 = null;
                c9122M146792.f25499 = AbstractC3056.m6668(-3540480592798043827L);
                String str2 = (String) c9122M146792.m14681(objM146492, new Object[0]);
                C9114 c9114M146463 = C9114.m14646(objM14681.getClass());
                c9114M146463.f25485 = AbstractC3056.m6668(-3540480541258436275L);
                Object objM146493 = c9114M146463.m14649(objM14681);
                C9122 c9122M146793 = C9122.m14679(objM146493);
                c9122M146793.f25499 = AbstractC3056.m6668(-3540480592798043827L);
                Object objM146812 = c9122M146793.m14681(objM146493, new Object[0]);
                objM146812.getClass();
                String str3 = (String) AbstractC5061.m10031(objM146812, AbstractC3056.m6668(-3540480506898697907L), new Object[0]);
                str.getClass();
                str2.getClass();
                Object obj5 = c8724.f24607;
                if (obj5 == null) {
                    AbstractC4394.m8918(AbstractC3056.m6668(-3540551524182937267L));
                    throw null;
                }
                Object obj6 = c8724.f24608;
                if (obj6 == null) {
                    AbstractC4394.m8918(AbstractC3056.m6668(-3540481503331110579L));
                    throw null;
                }
                Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540476319305584307L));
                Class clsM146552 = AbstractC9118.m14655(AbstractC3056.m6668(-3540476147506892467L));
                Class clsM146553 = AbstractC9118.m14655(AbstractC3056.m6668(-3540476491104276147L));
                Class clsM146554 = AbstractC9118.m14655(AbstractC3056.m6668(-3540476860471463603L));
                C9122 c9122M146772 = C9122.m14677(obj6.getClass());
                c9122M146772.f25499 = AbstractC3056.m6668(-3540476645723098803L);
                c9122M146772.f25501 = clsM146553;
                Object objM146813 = c9122M146772.m14681(obj6, new Object[0]);
                Object obj7 = c8724.f24610;
                C9122 c9122M146794 = C9122.m14679(obj7);
                c9122M146794.f25499 = AbstractC3056.m6668(-3540479338667593395L);
                c9122M146794.f25501 = clsM146554;
                Class cls2 = Boolean.TYPE;
                c9122M146794.m14682(cls2, cls2, clsM14655, clsM146553, clsM146552, String.class);
                Boolean bool = Boolean.TRUE;
                Object objM146814 = c9122M146794.m14681(obj7, bool, bool, obj5, objM146813, null, str3);
                C9122 c9122M146795 = C9122.m14679(objM146814);
                c9122M146795.f25499 = AbstractC3056.m6668(-3540479257063214771L);
                c9122M146795.f25501 = String.class;
                String str4 = (String) c9122M146795.m14681(objM146814, new Object[0]);
                if (JSONObject.parseObject(str4).getIntValue(AbstractC3056.m6668(-3540479188343738035L), -1) == 0 && !TextUtils.isEmpty(str4)) {
                    c8724.f24604.complete(str4);
                }
                return null;
            case 3:
                C8722 c8722 = (C8722) obj3;
                AbstractC3056.m6668(-3540420927112367795L);
                method.getClass();
                AbstractC3056.m6668(-3540608187686473395L);
                objArr.getClass();
                Object obj8 = objArr[2];
                AbstractC3056.m6668(-3540554144112987827L);
                obj8.getClass();
                byte[] byteArray2 = ((Bundle) obj8).getByteArray(AbstractC3056.m6668(-3540480343689940659L));
                byteArray2.getClass();
                Object objM146522 = C9116.m14652(AbstractC9118.m14655(AbstractC3056.m6668(-3540480317920136883L)), new Object[0]);
                AbstractC3056.m6668(-3540551653031956147L);
                objM146522.getClass();
                int i4 = C9122.f25498;
                C9122 c9122M146773 = C9122.m14677(objM146522.getClass());
                c9122M146773.f25499 = AbstractC3056.m6668(-3540480648632618675L);
                c9122M146773.m14682(byte[].class);
                Object objM146815 = c9122M146773.m14681(objM146522, byteArray2);
                AbstractC3056.m6668(-3540551597197381299L);
                objM146815.getClass();
                int i5 = C9114.f25483;
                C9114 c9114M146464 = C9114.m14646(objM146815.getClass());
                c9114M146464.f25485 = AbstractC3056.m6668(-3540480622862814899L);
                Object objM146494 = c9114M146464.m14649(objM146815);
                C9122 c9122M146796 = C9122.m14679(objM146494);
                c9122M146796.f25499 = AbstractC3056.m6668(-3540480592798043827L);
                c9122M146796.f25501 = String.class;
                c9122M146796.m14681(objM146494, new Object[0]);
                C9114 c9114M146465 = C9114.m14646(objM146815.getClass());
                c9114M146465.f25485 = AbstractC3056.m6668(-3540480575618174643L);
                Object objM146495 = c9114M146465.m14649(objM146815);
                C9122 c9122M146797 = C9122.m14679(objM146495);
                c9122M146797.f25501 = null;
                c9122M146797.f25499 = AbstractC3056.m6668(-3540480592798043827L);
                c9122M146797.m14681(objM146495, new Object[0]);
                C9114 c9114M146466 = C9114.m14646(objM146815.getClass());
                c9114M146466.f25485 = AbstractC3056.m6668(-3540484492628348595L);
                Object objM146496 = c9114M146466.m14649(objM146815);
                C9122 c9122M146798 = C9122.m14679(objM146496);
                c9122M146798.f25501 = String.class;
                c9122M146798.f25499 = AbstractC3056.m6668(-3540480592798043827L);
                String str5 = (String) c9122M146798.m14681(objM146496, new Object[0]);
                str5.getClass();
                String currentUin = QQEnvTool.getCurrentUin();
                Object objM14653 = C9116.m14653(new Object[]{AbstractC6336.f17458}, new Class[]{Context.class}, AbstractC9118.m14655(AbstractC3056.m6668(-3540474369390431923L)));
                AbstractC3056.m6668(-3540551653031956147L);
                objM14653.getClass();
                C9122 c9122M146774 = C9122.m14677(objM14653.getClass());
                c9122M146774.m14682(String.class, String.class, cls, String.class);
                c9122M146774.f25501 = AbstractC9118.m14655(AbstractC3056.m6668(-3540402836710117043L));
                c9122M146774.f25499 = AbstractC3056.m6668(-3540477062334926515L);
                String str6 = (String) C9114.m14648(String.class, AbstractC3056.m6668(-3540477049450024627L), c9122M146774.m14681(objM14653, currentUin, AbstractC3056.m6668(-3540479729509617331L), Integer.valueOf(c8722.f24589), str5));
                str6.getClass();
                c8722.f24595.complete(str6);
                return null;
            case 4:
                ((Boolean) objArr[1]).getClass();
                Object objM11812 = AbstractC6310.m11812(AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540480317920136883L)), new Object[0]), AbstractC3056.m6668(-3540480648632618675L), new Class[]{byte[].class}, ((Bundle) objArr[2]).getByteArray(AbstractC3056.m6668(-3540480343689940659L)));
                String str7 = (String) AbstractC6310.m11813(String.class, AbstractC3056.m6668(-3540480592798043827L), AbstractC6313.m11827(objM11812.getClass(), AbstractC3056.m6668(-3540484492628348595L)).get(objM11812));
                C5920 c5920 = ((C8803) obj3).f24777;
                String currentUin2 = QQEnvTool.getCurrentUin();
                Object objM11389 = AbstractC6084.m11389(new Object[]{AbstractC6336.f17458}, new Class[]{Context.class}, AbstractC6314.m11833(AbstractC3056.m6668(-3540474369390431923L)));
                C6312 c6312M11821 = C6312.m11821(objM11389.getClass());
                c6312M11821.f17407.f3618 = new Class[]{String.class, String.class, cls, String.class};
                c6312M11821.f17407.f3616 = AbstractC6314.m11833(AbstractC3056.m6668(-3540402836710117043L));
                c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540477062334926515L);
                c5920.m11258((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540477049450024627L), c6312M11821.m11823(objM11389, currentUin2, AbstractC3056.m6668(-3540479729509617331L), Integer.valueOf(C8803.f24776), str7)));
                return null;
            default:
                C8863 c8863 = (C8863) obj3;
                if (AbstractC4394.m8917(method.getName(), AbstractC3056.m6668(-3540458980522610355L)) && objArr != null && objArr.length >= 1 && (obj2 = objArr[0]) != null) {
                    String strM6668 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540567892303302323L), obj2);
                    if (strM6668 == null) {
                        strM6668 = AbstractC3056.m6668(-3540498958078201523L);
                    }
                    ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540642551719808691L), obj2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    c8863.m14511(r4, strM6668, arrayList);
                }
                return null;
        }
    }
}
