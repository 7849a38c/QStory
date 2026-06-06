package p324;

import androidx.compose.animation.C0426;
import com.bumptech.glide.AbstractC3056;
import com.google.gson.C3252;
import io.ktor.client.plugins.AbstractC3932;
import io.ktor.util.C4210;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4346;
import kotlin.collections.EmptyList;
import kotlin.text.AbstractC5143;
import p010.AbstractC6151;
import p391.C9111;
import top.suzhelan.qstory.hook.item.stickerpanel.StickerPanelSettingsConfig$SortMode;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8735 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C3252 f24636;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8735 f24637;

    static {
        AbstractC3056.m6668(-3540559250829102771L);
        AbstractC3056.m6668(-3540558623763877555L);
        AbstractC3056.m6668(-3540558838512242355L);
        f24637 = new C8735();
        f24636 = new C3252();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static void m14402(String str) {
        AbstractC3056.m6668(-3540558890051849907L);
        if (AbstractC5143.m10164(str)) {
            return;
        }
        ArrayList arrayListM8799 = AbstractC4343.m8799(m14404());
        arrayListM8799.remove(str);
        arrayListM8799.add(0, str);
        if (arrayListM8799.size() > 200) {
            arrayListM8799.subList(200, arrayListM8799.size()).clear();
        }
        String strM6668 = AbstractC3056.m6668(-3540558838512242355L);
        String strM7351 = f24636.m7351(arrayListM8799);
        AbstractC3056.m6668(-3540548354497072819L);
        strM7351.getClass();
        m14408(strM6668, strM7351);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m14403() {
        return AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540558628058844851L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static List m14404() {
        String strM14406 = m14406(AbstractC3056.m6668(-3540558838512242355L), AbstractC3056.m6668(-3540498958078201523L));
        if (AbstractC5143.m10164(strM14406)) {
            return EmptyList.INSTANCE;
        }
        try {
            List list = (List) f24636.m7354(strM14406, new C8737().f22813);
            return list == null ? EmptyList.INSTANCE : list;
        } catch (Exception unused) {
            return EmptyList.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static String m14405() {
        return m14407().m14639(AbstractC3056.m6668(-3540558623763877555L), AbstractC3056.m6668(-3540498958078201523L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static String m14406(String str, String str2) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540559323843546803L);
        str2.getClass();
        return m14407().m14639(str, str2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C9111 m14407() {
        return new C9111(AbstractC3056.m6668(-3540559250829102771L), 0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static void m14408(String str, String str2) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540425582856916659L);
        str2.getClass();
        m14407().m14638(str2, str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static List m14409() {
        File file = new File(m14403());
        if (!file.exists() && file.mkdirs()) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540559066145509043L));
        }
        String[] list = file.list(new C8739());
        ArrayList arrayList = list != null ? new ArrayList(AbstractC4346.m8850(list)) : new ArrayList();
        C8743.f24648.getClass();
        String strM6668 = AbstractC3056.m6668(-3540561308118437555L);
        String key = StickerPanelSettingsConfig$SortMode.NAME_ASC.getKey();
        f24637.getClass();
        String strM14406 = m14406(strM6668, key);
        StickerPanelSettingsConfig$SortMode.Companion.getClass();
        StickerPanelSettingsConfig$SortMode stickerPanelSettingsConfig$SortModeM14410 = C8742.m14410(strM14406);
        File file2 = new File(m14403());
        int i = AbstractC8738.f24640[stickerPanelSettingsConfig$SortModeM14410.ordinal()];
        int i2 = 1;
        if (i == 1) {
            return AbstractC4343.m8817(arrayList, new C0426(11));
        }
        if (i == 2) {
            return AbstractC4343.m8817(arrayList, new C0426(12));
        }
        if (i == 3) {
            return AbstractC4343.m8817(arrayList, new C0426(13));
        }
        if (i == 4) {
            return AbstractC4343.m8817(arrayList, new C8736(file2, 0));
        }
        if (i == 5) {
            return AbstractC4343.m8817(arrayList, new C8736(file2, i2));
        }
        C4210.m8621();
        return null;
    }
}
