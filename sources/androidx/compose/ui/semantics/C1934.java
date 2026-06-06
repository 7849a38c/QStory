package androidx.compose.ui.semantics;

import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import p052.InterfaceC6554;
import p175.AbstractC7734;
import p248.C8153;
import p263.C8251;
import p324.C8741;
import top.suzhelan.qstory.hook.item.chat.C5825;

/* JADX INFO: renamed from: androidx.compose.ui.semantics.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1934 implements Comparator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f5691;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f5692;

    public /* synthetic */ C1934(Object obj, int i) {
        this.f5692 = i;
        this.f5691 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f5692;
        Object obj3 = this.f5691;
        switch (i) {
            case 0:
                int iCompare = ((C1935) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : AbstractC7734.m13027(Integer.valueOf(((C1953) obj).f5766), Integer.valueOf(((C1953) obj2).f5766));
            case 1:
                AbstractC4881 abstractC4881 = (AbstractC4881) obj;
                InterfaceC6554 interfaceC6554 = (InterfaceC6554) obj3;
                abstractC4881.getClass();
                String string = interfaceC6554.invoke(abstractC4881).toString();
                AbstractC4881 abstractC48812 = (AbstractC4881) obj2;
                abstractC48812.getClass();
                return AbstractC7734.m13027(string, interfaceC6554.invoke(abstractC48812).toString());
            case 2:
                C5825 c5825 = (C5825) obj3;
                return AbstractC7734.m13027(Integer.valueOf(C5825.m11180(c5825, obj)), Integer.valueOf(C5825.m11180(c5825, obj2)));
            case 3:
                C8153 c8153 = (C8153) obj3;
                return AbstractC7734.m13027((Comparable) ((HashMap) c8153.m13570()).get((C8251) obj), (Comparable) ((HashMap) c8153.m13570()).get((C8251) obj2));
            case 4:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj3;
                Integer num = (Integer) linkedHashMap.get(((C8741) obj).f24647);
                if (num == null) {
                    num = num;
                }
                Integer num2 = (Integer) linkedHashMap.get(((C8741) obj2).f24647);
                return AbstractC7734.m13027(num, num2 != null ? num2 : Integer.MAX_VALUE);
            case 5:
                int iCompare2 = ((C1934) obj3).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                String str = ((C8741) obj).f24646;
                Locale locale = Locale.ROOT;
                String strM4563 = AbstractC2442.m4563(str, locale, -3540423362358824627L);
                String lowerCase = ((C8741) obj2).f24646.toLowerCase(locale);
                AbstractC3056.m6668(-3540423362358824627L);
                lowerCase.getClass();
                return AbstractC7734.m13027(strM4563, lowerCase);
            default:
                int iCompare3 = ((C1934) obj3).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : AbstractC7734.m13027(Long.valueOf(((C8741) obj2).f24643), Long.valueOf(((C8741) obj).f24643));
        }
    }
}
