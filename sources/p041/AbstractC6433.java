package p041;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.RunnableC0099;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p032.AbstractC6313;

/* JADX INFO: renamed from: 飘花落叶言世哲苏子兰楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6433 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ArrayList f17636 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final String f17635 = AbstractC3056.m6668(-3540498958078201523L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m11936(String str, String str2, String str3, String str4, String str5) {
        String myuin = Hook_cookie.getMyuin();
        String skey = Hook_cookie.getSkey();
        String strReplace = str4.replace(AbstractC3056.m6668(-3540482418159144627L), AbstractC3056.m6668(-3540498958078201523L));
        f17636.add(new C6434(str, str5, str2, str3, skey, strReplace, myuin));
        String str6 = f17635;
        if (str6.isEmpty()) {
            QQNTSendMsgUtils.sendText(QQSessionUtils.QQNT.getContact(2, str5), strReplace);
        } else {
            QQNTSendMsgUtils.sendText(QQSessionUtils.QQNT.getContact(2, str5), str6);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m11937(Object obj) {
        ArrayList<C6434> arrayList = f17636;
        try {
            long jLongValue = ((Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540482937850187443L), obj)).longValue();
            Object obj2 = ((ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj)).get(0);
            if (((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540515197349547699L), obj2)).intValue() == 1 && String.valueOf(jLongValue).equals(Hook_cookie.getMyuin())) {
                for (C6434 c6434 : arrayList) {
                    new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0099(c6434, 17, obj), 0L);
                    arrayList.remove(c6434);
                }
            }
        } catch (Exception unused) {
        }
    }
}
