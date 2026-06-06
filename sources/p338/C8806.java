package p338;

import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.C4327;
import kotlin.text.C5147;
import kotlin.text.InterfaceC5149;
import kotlin.text.Regex;
import lin.xposed.hook.util.qq.QQEnvTool;
import p010.AbstractC6154;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;

/* JADX INFO: renamed from: 飘花落叶言苏世楪子兰哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8806 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8806 f24793;

    static {
        AbstractC3056.m6668(-3540668579221622451L);
        f24793 = new C8806();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static ArrayList m14450() {
        ArrayList arrayList = new ArrayList();
        try {
            Object objM14451 = m14451();
            if (objM14451 != null) {
                C6312 c6312M11821 = C6312.m11821(objM14451.getClass());
                String strM6668 = AbstractC3056.m6668(-3540665199082360499L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3616 = List.class;
                c1245.f3618 = new Class[]{String.class};
                Object objM11823 = c6312M11821.m11823(objM14451, AbstractC3056.m6668(-3540665143247785651L));
                AbstractC3056.m6668(-3540665035873603251L);
                objM11823.getClass();
                for (Object obj : (List) objM11823) {
                    Object objM11826 = AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540525234688118451L), obj);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM11826.getClass();
                    Object objM118262 = AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540665233442098867L), obj);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118262.getClass();
                    Object objM118263 = AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540665211967262387L), obj);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118263.getClass();
                    String strM66682 = AbstractC3056.m6668(-3540665731658305203L);
                    Class cls = Integer.TYPE;
                    Object objM118264 = AbstractC6313.m11826(cls, strM66682, obj);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118264.getClass();
                    int iIntValue = ((Number) objM118264).intValue();
                    Object objM118265 = AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540665714478436019L), obj);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM118265.getClass();
                    int iIntValue2 = ((Number) objM118265).intValue();
                    Integer num = (Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540665697298566835L), obj);
                    NewFriendInfo newFriendInfo = new NewFriendInfo();
                    newFriendInfo.uin = (String) objM11826;
                    newFriendInfo.nickname = (String) objM118262;
                    newFriendInfo.remark = (String) objM118263;
                    newFriendInfo.age = iIntValue;
                    newFriendInfo.sex = iIntValue2;
                    num.getClass();
                    newFriendInfo.categoryId = num.intValue();
                    arrayList.add(newFriendInfo);
                }
            }
            return arrayList;
        } catch (Exception e) {
            String strM66683 = AbstractC3056.m6668(-3540665199082360499L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66683, e.toString(), e, true);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static Object m14451() {
        try {
            return QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540457236765888179L)));
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540666960018951859L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final String m14452(String str) {
        AbstractC3056.m6668(-3540442814265708211L);
        try {
            f24793.getClass();
            Object objM14451 = m14451();
            if (objM14451 != null) {
                C6312 c6312M11821 = C6312.m11821(objM14451.getClass());
                String strM6668 = AbstractC3056.m6668(-3540665611399220915L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3616 = String.class;
                c1245.f3618 = new Class[]{String.class, String.class};
                Object objM11823 = c6312M11821.m11823(objM14451, str, AbstractC3056.m6668(-3540665667233795763L));
                if (objM11823 instanceof String) {
                    return (String) objM11823;
                }
            }
            return null;
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540665564154580659L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static LinkedHashMap m14453() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Object objM14451 = m14451();
            if (objM14451 != null) {
                C6312 c6312M11821 = C6312.m11821(objM14451.getClass());
                String strM6668 = AbstractC3056.m6668(-3540665886277127859L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3616 = List.class;
                c1245.f3618 = new Class[]{String.class};
                Object objM11823 = c6312M11821.m11823(objM14451, AbstractC3056.m6668(-3540665787492880051L));
                List list = objM11823 instanceof List ? (List) objM11823 : null;
                if (list != null) {
                    for (Object obj : list) {
                        try {
                            try {
                                Object objM11826 = AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540665697298566835L), obj);
                                AbstractC3056.m6668(-3540665310751510195L);
                                objM11826.getClass();
                                int iIntValue = ((Number) objM11826).intValue();
                                Object objM118262 = AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540668471847440051L), obj);
                                AbstractC3056.m6668(-3540665310751510195L);
                                objM118262.getClass();
                                linkedHashMap.put(Integer.valueOf(iIntValue), (String) objM118262);
                            } catch (Exception unused) {
                                String strValueOf = String.valueOf(obj);
                                InterfaceC5149 interfaceC5149Find$default = Regex.find$default(new Regex(AbstractC3056.m6668(-3540668416012865203L)), strValueOf, 0, 2, null);
                                InterfaceC5149 interfaceC5149Find$default2 = Regex.find$default(new Regex(AbstractC3056.m6668(-3540668325818551987L)), strValueOf, 0, 2, null);
                                if (interfaceC5149Find$default != null && interfaceC5149Find$default2 != null) {
                                    linkedHashMap.put(Integer.valueOf(Integer.parseInt((String) ((C4327) ((C5147) interfaceC5149Find$default).m10177()).get(1))), ((C4327) ((C5147) interfaceC5149Find$default2).m10177()).get(1));
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540668248509140659L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m14454(String str) {
        AbstractC3056.m6668(-3540525234688118451L);
        str.getClass();
        try {
            Object appRuntime = QQEnvTool.getAppRuntime();
            Object objM11824 = AbstractC6313.m11824(AbstractC6314.m11833(AbstractC3056.m6668(-3540493542124441267L)), String.class, AbstractC3056.m6668(-3540456227448573619L));
            AbstractC3056.m6668(-3540665486845169331L);
            objM11824.getClass();
            Object objCallMethod = XposedHelpers.callMethod(appRuntime, AbstractC3056.m6668(-3540493804117446323L), new Object[]{(String) objM11824});
            C6312 c6312M11821 = C6312.m11821(objCallMethod.getClass());
            String strM6668 = AbstractC3056.m6668(-3540456145844194995L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{String.class, String.class, Byte.TYPE, Integer.TYPE};
            c1245.f3616 = Void.TYPE;
            c6312M11821.m11823(objCallMethod, AbstractC3056.m6668(-3540456085714652851L), str, (byte) 2, 0);
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540456532391251635L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
    }
}
