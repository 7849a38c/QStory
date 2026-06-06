package p325;

import androidx.compose.foundation.lazy.C0756;
import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p032.AbstractC6314;
import p032.C6312;
import p088.AbstractC7172;
import p088.C7148;
import p088.C7153;
import p089.C7176;
import p326.C8766;
import p350.AbstractC8862;
import p350.C8863;
import p350.C8864;

/* JADX INFO: renamed from: 飘花落叶言苏世哲兰子楪.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8761 implements InterfaceC8758 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7148 f24685;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final String f24686;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final String f24687;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final String f24688;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8761 f24689;

    static {
        AbstractC3056.m6668(-3540542655075471027L);
        AbstractC3056.m6668(-3540545309365259955L);
        AbstractC3056.m6668(-3540545219170946739L);
        AbstractC3056.m6668(-3540542384492531379L);
        f24689 = new C8761();
        f24688 = AbstractC3056.m6668(-3540545116091731635L);
        f24687 = AbstractC3056.m6668(-3540545588538134195L);
        f24686 = AbstractC3056.m6668(-3540545541293493939L);
        f24685 = AbstractC8754.m14431(new C7176(17));
    }

    @Override // p325.InterfaceC8758
    public final String getId() {
        return f24688;
    }

    @Override // p325.InterfaceC8758
    public final String getTitle() {
        return f24687;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Object mo14415(C7148 c7148, AbstractC7172 abstractC7172) {
        C8864 c8864;
        C7153 c7153M14430;
        C7148 c71482;
        C7148 c7148M14418 = AbstractC8754.m14418(c7148, AbstractC3056.m6668(-3540542517636517555L));
        if (c7148M14418 == null) {
            c7148M14418 = AbstractC8754.m14423();
        }
        String strM14426 = AbstractC8754.m14426(c7148M14418, AbstractC3056.m6668(-3540541452484628147L));
        String strM6668 = null;
        String string = strM14426 != null ? AbstractC5143.m10150(strM14426).toString() : null;
        String strM144262 = AbstractC8754.m14426(c7148M14418, AbstractC3056.m6668(-3540542491866713779L));
        String string2 = strM144262 != null ? AbstractC5143.m10150(strM144262).toString() : null;
        Integer num = new Integer(AbstractC8754.m14419(c7148M14418, AbstractC3056.m6668(-3540542427442204339L)));
        if (num.intValue() <= 0) {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : 20;
        if (string == null || AbstractC5143.m10164(string) || string2 == null || AbstractC5143.m10164(string2)) {
            return AbstractC3056.m6699(AbstractC3056.m6668(-3540542384492531379L), abstractC7172, true);
        }
        C8766 c8766 = C8766.f24703;
        AbstractC3056.m6668(-3540513157240082099L);
        AbstractC3056.m6668(-3540551910729993907L);
        C8766.f24703.getClass();
        String string3 = AbstractC5143.m10150(string).toString();
        String strM4563 = string3 != null ? AbstractC2442.m4563(string3, Locale.ROOT, -3540423362358824627L) : null;
        if (AbstractC4394.m8917(strM4563, AbstractC3056.m6668(-3540552486255611571L))) {
            strM6668 = AbstractC3056.m6668(-3540552486255611571L);
        } else if (AbstractC4394.m8917(strM4563, AbstractC3056.m6668(-3540551717456465587L))) {
            strM6668 = AbstractC3056.m6668(-3540551717456465587L);
        }
        int i = 0;
        if (strM6668 == null) {
            c71482 = AbstractC8754.m14423();
        } else {
            String string4 = AbstractC5143.m10150(string2).toString();
            if (AbstractC5143.m10164(string4)) {
                c71482 = AbstractC8754.m14423();
            } else {
                char c = strM6668.equals(AbstractC3056.m6668(-3540551717456465587L)) ? (char) 2 : (char) 1;
                AbstractC3056.m6668(-3540469155300134579L);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                C8863 c8863 = new C8863(ref$ObjectRef, countDownLatch, i);
                AbstractC3056.m6668(-3540469155300134579L);
                AbstractC3056.m6668(-3540643208849804979L);
                try {
                    Object objM14508 = AbstractC8862.m14508();
                    if (objM14508 == null) {
                        c8863.m14511(-1, AbstractC3056.m6668(-3540567741979446963L), new ArrayList());
                    } else {
                        Object friendContact = c == 1 ? QQSessionUtils.QQNT.getFriendContact(string4) : QQSessionUtils.QQNT.getGroupContact(string4);
                        friendContact.getClass();
                        Object objM14509 = AbstractC8862.m14509(iIntValue, friendContact);
                        Object objM14510 = AbstractC8862.m14510(c8863);
                        C6312 c6312M11821 = C6312.m11821(objM14508.getClass());
                        c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540567651785133747L);
                        c6312M11821.f17407.f3618 = new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540568171476176563L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540567965317746355L))};
                        c6312M11821.m11823(objM14508, objM14509, objM14510);
                    }
                } catch (Exception e) {
                    String str = AbstractC3056.m6668(-3540566595223178931L) + e.getMessage();
                    String str2 = AbstractC6154.f16778;
                    AbstractC6154.m11574(str, e.toString(), e, true);
                    c8863.m14511(-1, AbstractC3056.m6668(-3540566393359716019L) + e.getMessage(), new ArrayList());
                }
                try {
                    if (countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                        c8864 = (C8864) ref$ObjectRef.element;
                        if (c8864 == null) {
                            c8864 = new C8864(-1, AbstractC3056.m6668(-3540566797086641843L), new ArrayList());
                        }
                    } else {
                        String strConcat = AbstractC3056.m6668(-3540566371884879539L).concat(string4);
                        RuntimeException runtimeException = new RuntimeException(AbstractC3056.m6668(-3540500018935123635L));
                        String str3 = AbstractC6154.f16778;
                        AbstractC6154.m11574(strConcat, runtimeException.toString(), runtimeException, true);
                        c8864 = new C8864(-2, AbstractC3056.m6668(-3540566260215729843L), new ArrayList());
                    }
                } catch (InterruptedException e2) {
                    String str4 = AbstractC3056.m6668(-3540566724072197811L) + e2.getMessage();
                    String str5 = AbstractC6154.f16778;
                    AbstractC6154.m11574(str4, e2.toString(), e2, true);
                    Thread.currentThread().interrupt();
                    c8864 = new C8864(-3, AbstractC3056.m6668(-3540566629582917299L), new ArrayList());
                }
                int i2 = c8864.f24979;
                if (i2 != 0) {
                    String strM66682 = AbstractC3056.m6668(-3540552224262606515L);
                    StringBuilder sb = new StringBuilder();
                    AbstractC6133.m11544(-3540552181312933555L, sb, strM6668);
                    AbstractC6133.m11544(-3540552035284045491L, sb, string4);
                    sb.append(AbstractC3056.m6668(-3540551983744437939L));
                    sb.append(i2);
                    sb.append(AbstractC3056.m6668(-3540552494845546163L));
                    sb.append(c8864.f24978);
                    AbstractC6154.m11573(sb.toString(), strM66682);
                    AbstractC3056.m6668(-3540547847690931891L);
                    C8763 c8763 = new C8763();
                    AbstractC3056.m6668(-3540533734428397235L);
                    c7153M14430 = new C7153(c8763.f24691);
                } else {
                    c7153M14430 = AbstractC8754.m14430(new C0756(c8864, strM6668, string4, 9));
                }
                AbstractC3056.m6668(-3540547847690931891L);
                C8755 c8755 = new C8755();
                AbstractC3056.m6668(-3540602977891143347L);
                c8755.m14432(Integer.valueOf(c7153M14430.f19128.size()), AbstractC3056.m6668(-3540552623694565043L));
                c8755.m14432(c7153M14430, AbstractC3056.m6668(-3540552546385153715L));
                c71482 = new C7148(c8755.f24676);
            }
        }
        return AbstractC3056.m6699(AbstractC8754.m14428(c71482), abstractC7172, false);
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C7148 mo14416() {
        return f24685;
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo14417() {
        return f24686;
    }
}
