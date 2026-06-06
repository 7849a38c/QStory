package lin.xposed.hook.util.qq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Stack;
import p000.AbstractC6084;
import p010.AbstractC6154;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p037.C6359;
import p053.AbstractC6557;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQSessionUtils {

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    /* JADX INFO: loaded from: classes.dex */
    public static class LegacyQQ {
        public static Parcelable createSessionInfo(String str, int i) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInt(i);
            parcelObtain.writeString(str);
            parcelObtain.writeString(null);
            parcelObtain.writeString(null);
            parcelObtain.writeString(null);
            parcelObtain.writeInt(3999);
            parcelObtain.writeBundle(null);
            parcelObtain.setDataPosition(0);
            try {
                try {
                    Constructor declaredConstructor = AbstractC6314.m11833(AbstractC3056.m6668(-3540467737960926899L)).getDeclaredConstructor(Parcel.class);
                    declaredConstructor.setAccessible(true);
                    return (Parcelable) declaredConstructor.newInstance(parcelObtain);
                } catch (ReflectiveOperationException e) {
                    throw new RuntimeException(e);
                }
            } finally {
                parcelObtain.recycle();
            }
        }

        public static Object getAppInterface() {
            return C6359.f17488;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class QSContact {
        public int chatType;
        public String peerUid;

        public QSContact(int i, String str) {
            this.chatType = i;
            this.peerUid = str;
        }
    }

    public static QSContact AIOContactToQSContact(Object obj) {
        int i = AbstractC6336.f17459;
        Class cls = Integer.TYPE;
        if (i >= 9898) {
            String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540525217508249267L), obj);
            int iIntValue = ((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540517460797312691L), obj)).intValue();
            return new QSContact(iIntValue, str);
        }
        if (i >= 8496) {
            String str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540462708554223283L), obj);
            int iIntValue2 = ((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540525217508249267L), obj)).intValue();
            return new QSContact(iIntValue2, str2);
        }
        String str3 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540462708554223283L), obj);
        int iIntValue3 = ((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540525217508249267L), obj)).intValue();
        return new QSContact(iIntValue3, str3);
    }

    public static Object getContactFromAIOContact(Object obj) {
        int i = AbstractC6336.f17459;
        Class cls = Integer.TYPE;
        if (i >= 9898) {
            String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540525217508249267L), obj);
            int iIntValue = ((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540517460797312691L), obj)).intValue();
            String str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540462708554223283L), obj);
            return QQNT.getContact(iIntValue, str, str2);
        }
        if (i >= 8496) {
            String str3 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540462708554223283L), obj);
            int iIntValue2 = ((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540525217508249267L), obj)).intValue();
            String str4 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540517452207378099L), obj);
            return QQNT.getContact(iIntValue2, str3, str4);
        }
        String str5 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540462708554223283L), obj);
        int iIntValue3 = ((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540525217508249267L), obj)).intValue();
        String str6 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540396213870546611L), obj);
        return QQNT.getContact(iIntValue3, str5, str6);
    }

    public static Object getCurrentContact() {
        Object obj = C6359.f17490;
        return AbstractC6557.m12012() ? getContactFromAIOContact(obj) : obj;
    }

    public static Object getCurrentSessionInfo() {
        Stack stack = C6359.f17491;
        return AbstractC6557.m12012() ? C6359.f17490 : C6359.f17489;
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class QQNT {
        public static Object getAIOContact(int i, String str, String str2, String str3) {
            try {
                Class<?> aIOContactClass = CommonQQMethodTools.getAIOContactClass();
                Class[] clsArr = {Integer.TYPE, String.class, String.class, String.class};
                Integer numValueOf = Integer.valueOf(i);
                if (i != 2 && i != 4 && isNumericUin(str)) {
                    str = QQEnvTool.getUidFromUin(str);
                }
                return AbstractC6084.m11389(new Object[]{numValueOf, str, str2, str3}, clsArr, aIOContactClass);
            } catch (Exception e) {
                C5880.m11235(e);
                return null;
            }
        }

        public static Object getContact(int i, String str, String str2) {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540513286089100979L));
            if (i != 2 && i != 4) {
                try {
                    if (isNumericUin(str)) {
                        str = QQEnvTool.getUidFromUin(str);
                    }
                } catch (Exception e) {
                    C5880.m11235(e);
                    return null;
                }
            }
            return AbstractC6084.m11389(new Object[]{Integer.valueOf(i), str, str2}, new Class[]{Integer.TYPE, String.class, String.class}, clsM11833);
        }

        public static Object getFriendContact(String str) {
            return getContact(1, str);
        }

        public static String getFriendNickName(String str, String str2) {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540395956172508851L));
            Object qRouteApi = QQEnvTool.getQRouteApi(clsM11833);
            C6312 c6312M11821 = C6312.m11821(clsM11833);
            String strM6668 = AbstractC3056.m6668(-3540453031992905395L);
            C1245 c1245 = c6312M11821.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{String.class, String.class};
            c1245.f3616 = String.class;
            return (String) c6312M11821.m11823(qRouteApi, str, str2);
        }

        public static Object getGroupContact(String str) {
            return getContact(2, str);
        }

        private static boolean isNumericUin(String str) {
            char cCharAt;
            if (str == null || str.isEmpty() || str.length() > 10) {
                return false;
            }
            int length = str.length();
            do {
                length--;
                if (length < 0) {
                    return true;
                }
                cCharAt = str.charAt(length);
                if (cCharAt < '0') {
                    break;
                }
            } while (cCharAt <= '9');
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object lambda$prepareTroopMemberStrangerTempChat$0(Object obj, Method method, Object[] objArr) {
            int iIntValue = ((Integer) objArr[0]).intValue();
            String str = (String) objArr[1];
            if (iIntValue == 0) {
                return null;
            }
            AbstractC6154.m11573(str, AbstractC3056.m6668(-3540395840208391859L));
            return null;
        }

        public static void prepareTroopMemberStrangerTempChat(String str, String str2) {
            try {
                Object msgServiceOfKernel = QQServiceTool.getMsgServiceOfKernel();
                Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540393241753177779L));
                AbstractC6310.m11814(msgServiceOfKernel, AbstractC3056.m6668(-3540396024891985587L), Void.TYPE, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540393241753177779L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L))}, AbstractC6084.m11389(new Object[]{100, str2, AbstractC3056.m6668(-3540498958078201523L), str, new byte[0], QQEnvTool.getUidFromUin(QQEnvTool.getCurrentUin()), AbstractC3056.m6668(-3540498958078201523L), AbstractC6314.m11833(AbstractC3056.m6668(-3540395732834209459L)).newInstance()}, new Class[]{Integer.TYPE, String.class, String.class, String.class, byte[].class, String.class, String.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540395732834209459L))}, clsM11833), Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L))}, new C5556(1)));
            } catch (Exception e) {
                C5880.m11235(e);
            }
        }

        public static Object getContact(int i, String str) {
            return getContact(i, str, AbstractC3056.m6668(-3540498958078201523L));
        }
    }
}
