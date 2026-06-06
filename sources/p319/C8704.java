package p319;

import android.view.View;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.BaseDialog$BOOLEAN;
import com.kongzue.dialogx.interfaces.InterfaceC3749;
import java.io.File;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.AbstractC4343;
import kotlin.reflect.jvm.internal.impl.types.C4874;
import p251.AbstractC8170;
import p257.C8204;
import p257.C8208;
import p257.C8236;
import p257.RunnableC8211;
import p324.C8735;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8704 implements InterfaceC3749 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ Object f24559;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Object f24560;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Serializable f24561;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f24562;

    public /* synthetic */ C8704(int i, Serializable serializable, Object obj, Object obj2) {
        this.f24562 = i;
        this.f24561 = serializable;
        this.f24560 = obj;
        this.f24559 = obj2;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3749
    public final boolean onClick(AbstractC3737 abstractC3737, View view) {
        int i = this.f24562;
        Object obj = this.f24559;
        Object obj2 = this.f24560;
        Serializable serializable = this.f24561;
        switch (i) {
            case 0:
                C8735.f24637.getClass();
                AbstractC0455.m1161(new File(C8735.m14403(), (String) serializable));
                ((C8236) obj2).m13745();
                C8208.m13719(AbstractC3056.m6668(-3540561853579284147L)).m13722();
                ((C8684) obj).invoke();
                return false;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) serializable;
                C4874 c4874 = (C4874) obj2;
                Map map = (Map) obj;
                C8204 c8204 = (C8204) abstractC3737;
                if (linkedHashSet.isEmpty()) {
                    C8208.m13719(AbstractC3056.m6668(-3540562351795490483L)).m13723();
                } else {
                    if (c4874.f14175.get() <= 0) {
                        AtomicInteger atomicInteger = new AtomicInteger(0);
                        for (String str : map.keySet()) {
                            AbstractC3056.m6668(-3540451945366179507L);
                            str.getClass();
                            String str2 = (String) c4874.f14174.get(str);
                            if (str2 == null || str2.length() == 0) {
                                atomicInteger.incrementAndGet();
                            } else {
                                List<String> listM8804 = AbstractC4343.m8804(linkedHashSet);
                                File file = new File(str2);
                                String strM13602 = AbstractC8170.m13602(str2);
                                String name = file.getName();
                                AbstractC3056.m6668(-3540617894312562355L);
                                name.getClass();
                                Locale locale = Locale.getDefault();
                                AbstractC3056.m6668(-3540422168357916339L);
                                locale.getClass();
                                String upperCase = name.toUpperCase(locale);
                                AbstractC3056.m6668(-3540422099638439603L);
                                upperCase.getClass();
                                String strConcat = upperCase.concat(strM13602);
                                for (String str3 : listM8804) {
                                    StringBuilder sb = new StringBuilder();
                                    C8735.f24637.getClass();
                                    sb.append(C8735.m14403());
                                    sb.append('/');
                                    sb.append(str3);
                                    sb.append('/');
                                    sb.append(strConcat);
                                    AbstractC0455.m1170(str2, sb.toString());
                                }
                            }
                        }
                        if (atomicInteger.get() > 0) {
                            C8208.m13719(atomicInteger.get() + AbstractC3056.m6668(-3540562240126340787L)).m13723();
                        } else {
                            C8208.m13719(AbstractC3056.m6668(-3540562201471635123L) + linkedHashSet.size() + AbstractC3056.m6668(-3540562192881700531L)).m13722();
                        }
                        c8204.m13712();
                        return false;
                    }
                    C8208 c8208M13719 = C8208.m13719(AbstractC3056.m6668(-3540562300255882931L));
                    c8208M13719.f22650 = BaseDialog$BOOLEAN.FALSE;
                    if (c8208M13719.f22653 != null) {
                        AbstractC3737.m8043(new RunnableC8211(c8208M13719, 0));
                    }
                    c8208M13719.f11578.mo11874();
                    c8208M13719.f22657 = R.mipmap.ico_dialogx_warning;
                    if (c8208M13719.f22653 != null) {
                        AbstractC3737.m8043(new RunnableC8211(c8208M13719, 0));
                    }
                }
                return true;
        }
    }
}
