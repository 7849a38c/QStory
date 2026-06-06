package p354;

import androidx.lifecycle.AbstractC2425;
import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.AbstractC5143;
import kotlinx.coroutines.flow.AbstractC5321;
import kotlinx.coroutines.flow.C5266;
import kotlinx.coroutines.flow.C5295;
import p007.AbstractC6133;
import p007.C6129;
import p035.AbstractC6336;
import p334.C8799;
import top.suzhelan.qstory.ui.viewmodel.SettingPageTransitionDirection;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪兰子世.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8887 extends AbstractC2425 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C5295 f25051;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C5266 f25052;

    public C8887() {
        C8799 c8799 = C8799.f24773;
        String str = AbstractC6336.f17460;
        AbstractC3056.m6668(-3540716700035206835L);
        str.getClass();
        String strM6668 = AbstractC3056.m6668(-3540499142761795251L);
        c8799.getClass();
        AbstractC3056.m6668(-3540650553243881139L);
        AbstractC3056.m6668(-3540650493114338995L);
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11544(-3540396222460481203L, sb, str);
        String strM11557 = AbstractC6133.m11557(-3540650463049567923L, sb, strM6668);
        SettingPageTransitionDirection settingPageTransitionDirection = SettingPageTransitionDirection.Forward;
        String strM66682 = AbstractC3056.m6668(-3540498958078201523L);
        C6129.f16714.getClass();
        C5266 c5266M10328 = AbstractC5321.m10328(new C8881(strM11557, null, -1, 0, false, settingPageTransitionDirection, strM66682, C6129.m11528(), EmptyList.INSTANCE));
        this.f25052 = c5266M10328;
        this.f25051 = new C5295(c5266M10328, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14521(String str) {
        List listM11528;
        List listM11525;
        AbstractC3056.m6668(-3540423431078301363L);
        String string = AbstractC5143.m10150(str).toString();
        while (true) {
            C5266 c5266 = this.f25052;
            Object value = c5266.getValue();
            C8881 c8881 = (C8881) value;
            if (string.length() == 0) {
                C6129.f16714.getClass();
                listM11528 = C6129.m11528();
            } else {
                listM11528 = c8881.f25040;
            }
            List list = listM11528;
            if (string.length() == 0) {
                listM11525 = EmptyList.INSTANCE;
            } else {
                C6129.f16714.getClass();
                listM11525 = C6129.m11525(string);
            }
            String str2 = str;
            if (c5266.m10308(value, C8881.m14520(c8881, null, 0, 0, false, null, str2, list, listM11525, 63))) {
                return;
            } else {
                str = str2;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m14522() {
        Object value;
        C5266 c5266 = this.f25052;
        if (((C8881) c5266.getValue()).f25038 == null) {
            return false;
        }
        do {
            value = c5266.getValue();
        } while (!c5266.m10308(value, C8881.m14520((C8881) value, null, -1, 0, false, SettingPageTransitionDirection.Backward, null, null, null, 473)));
        return true;
    }
}
