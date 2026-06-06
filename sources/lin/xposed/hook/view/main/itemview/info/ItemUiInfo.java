package lin.xposed.hook.view.main.itemview.info;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import p026.AbstractC6292;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class ItemUiInfo extends BaseItemUiInfo {
    public AbstractC6292 item;
    public String tips;

    public ItemUiInfo(String[] strArr) {
        super(strArr);
    }

    public String getGroupPath() {
        String[] strArr = this.paths;
        if (strArr.length != 4) {
            return null;
        }
        String[] strArr2 = new String[3];
        System.arraycopy(strArr, 0, strArr2, 0, 3);
        StringBuffer stringBuffer = new StringBuffer();
        String strM6668 = AbstractC3056.m6668(-3540498958078201523L);
        for (int i = 0; i < 3; i++) {
            String str = strArr2[i];
            stringBuffer.append(strM6668);
            strM6668 = AbstractC3056.m6668(-3540499374690029235L);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540397811598380723L));
        sb.append(this.item);
        sb.append(AbstractC3056.m6668(-3540398288339750579L));
        return AbstractC0053.m146(sb, this.tips, "'}");
    }
}
