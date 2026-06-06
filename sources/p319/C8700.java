package p319;

import android.app.Activity;
import androidx.compose.animation.C0426;
import androidx.compose.ui.semantics.C1934;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import io.ktor.util.C4210;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.collections.C4337;
import kotlin.collections.C4340;
import kotlin.collections.C4341;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import p175.AbstractC7734;
import p217.AbstractC7964;
import p257.C8236;
import p323.C8731;
import p323.C8733;
import p324.AbstractC8738;
import p324.C8735;
import p324.C8741;
import p324.C8743;
import top.suzhelan.qstory.ui.views.CustomRecycleView;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8700 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public CustomRecycleView f24539;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public DialogXRecycleView f24540;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8731 f24541;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8733 f24542 = new C8733();

    static {
        AbstractC3056.m6668(-3540562819946925747L);
        AbstractC3056.m6668(-3540562742637514419L);
        AbstractC3056.m6668(-3540563206493982387L);
        AbstractC3056.m6668(-3540563112004701875L);
    }

    public C8700() {
        C8731 c8731 = new C8731();
        C8735.f24637.getClass();
        c8731.f24626 = C8735.m14405();
        this.f24541 = c8731;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m14382() {
        C8735 c8735 = C8735.f24637;
        String strM6668 = AbstractC3056.m6668(-3540562819946925747L);
        String strM66682 = AbstractC3056.m6668(-3540563043285225139L);
        c8735.getClass();
        C8735.m14408(strM6668, strM66682);
        C8735.m14408(AbstractC3056.m6668(-3540562742637514419L), AbstractC3056.m6668(-3540499731172314803L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14383(String str) {
        Collection collectionM8817;
        C8735.f24637.getClass();
        AbstractC3056.m6668(-3540559006015966899L);
        File[] fileArrListFiles = new File(C8735.m14403(), str).listFiles();
        if (fileArrListFiles == null) {
            collectionM8817 = EmptyList.INSTANCE;
        } else {
            ArrayList<File> arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    AbstractC3056.m6668(-3540617894312562355L);
                    name.getClass();
                    if (!name.endsWith(AbstractC3056.m6668(-3540471212589469363L)) && !AbstractC4394.m8917(file.getName(), AbstractC3056.m6668(-3540558941591457459L))) {
                        arrayList.add(file);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(arrayList, 10));
            for (File file2 : arrayList) {
                String absolutePath = file2.getAbsolutePath();
                AbstractC3056.m6668(-3540580090010422963L);
                absolutePath.getClass();
                String name2 = file2.getName();
                AbstractC3056.m6668(-3540617894312562355L);
                name2.getClass();
                long jLastModified = file2.lastModified();
                String strM6668 = AbstractC3056.m6668(-3540498958078201523L);
                String strM66682 = AbstractC3056.m6668(-3540498958078201523L);
                AbstractC3056.m6668(-3540540224123981491L);
                AbstractC3056.m6668(-3540478612818120371L);
                AbstractC3056.m6668(-3540451945366179507L);
                AbstractC3056.m6668(-3540486133305855667L);
                C8741 c8741 = new C8741();
                c8741.f24647 = absolutePath;
                c8741.f24646 = name2;
                c8741.f24645 = strM6668;
                c8741.f24644 = strM66682;
                c8741.f24643 = jLastModified;
                arrayList2.add(c8741);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            C8743.f24648.getClass();
            int i = AbstractC8738.f24640[C8743.m14412().ordinal()];
            int i2 = 5;
            int i3 = 4;
            if (i == 1) {
                C4341 c4341M8796 = AbstractC4343.m8796(C8735.m14404());
                int iM8779 = AbstractC4338.m8779(AbstractC4344.m8832(c4341M8796, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM8779 >= 16 ? iM8779 : 16);
                Iterator it = c4341M8796.iterator();
                while (true) {
                    C4337 c4337 = (C4337) it;
                    if (!c4337.f12915.hasNext()) {
                        break;
                    }
                    C4340 c4340 = (C4340) c4337.next();
                    Pair pair = new Pair(c4340.f12919, Integer.valueOf(c4340.f12920));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                collectionM8817 = AbstractC4343.m8817(arrayList3, new C1934(new C1934(new C1934(linkedHashMap, i3), 6), i2));
            } else if (i == 2) {
                collectionM8817 = AbstractC4343.m8817(arrayList3, new C0426(14));
            } else if (i == 3) {
                collectionM8817 = AbstractC4343.m8817(arrayList3, new C0426(i));
            } else if (i == 4) {
                collectionM8817 = AbstractC4343.m8817(arrayList3, new C0426(15));
            } else {
                if (i != 5) {
                    C4210.m8621();
                    return;
                }
                collectionM8817 = AbstractC4343.m8817(arrayList3, new C0426(17));
            }
        }
        AbstractC7964.m13418(this.f24542, AbstractC4343.m8799(collectionM8817));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14384() {
        m14385();
        Activity activityM13018 = AbstractC7734.m13018();
        if (activityM13018 == null) {
            return;
        }
        AbstractC3065.m6858(activityM13018);
        int i = (int) (((double) activityM13018.getResources().getDisplayMetrics().heightPixels) * 0.8d);
        C8236 c8236M13741 = C8236.m13741();
        C8682 c8682 = new C8682(this, 0);
        c8236M13741.f22766 = c8682;
        if (c8236M13741.f11579) {
            c8682.mo8079(c8236M13741.f22765);
        }
        c8236M13741.f11585 = i;
        c8236M13741.m13744();
        c8236M13741.f11584 = i;
        c8236M13741.m13744();
        c8236M13741.f22771 = false;
        c8236M13741.f22763 = new C8681(this);
        c8236M13741.m13744();
        c8236M13741.m13742();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14385() {
        C8735 c8735 = C8735.f24637;
        c8735.getClass();
        String strM14405 = C8735.m14405();
        if (strM14405.length() == 0) {
            c8735.getClass();
            List listM14409 = C8735.m14409();
            if (listM14409.isEmpty()) {
                return;
            }
            String str = (String) listM14409.get(0);
            AbstractC3056.m6668(-3540559100505247411L);
            str.getClass();
            C8735.m14407().m14638(str, AbstractC3056.m6668(-3540558623763877555L));
            m14382();
            m14383(str);
            return;
        }
        if (new File(C8735.m14403(), strM14405).exists()) {
            m14383(strM14405);
            return;
        }
        c8735.getClass();
        List listM144092 = C8735.m14409();
        if (listM144092.isEmpty()) {
            return;
        }
        String str2 = (String) listM144092.get(0);
        AbstractC3056.m6668(-3540559100505247411L);
        str2.getClass();
        C8735.m14407().m14638(str2, AbstractC3056.m6668(-3540558623763877555L));
        m14382();
        m14383(str2);
    }
}
