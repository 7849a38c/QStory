package lin.xposed.hook.view.main.itemview.info;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DirectoryUiInfo extends BaseItemUiInfo {
    public List<ItemUiInfoGroupWrapper> groupWrapperList;
    public CharSequence rightText;
    public List<BaseItemUiInfo> uiInfoList;

    public DirectoryUiInfo(String[] strArr) {
        super(strArr);
        this.uiInfoList = new ArrayList();
        this.groupWrapperList = new ArrayList();
        if (strArr.length >= 3) {
            this.paths = new String[]{strArr[0], strArr[1]};
        }
    }

    public void addGroupWrapper(ItemUiInfoGroupWrapper itemUiInfoGroupWrapper) {
        Iterator<ItemUiInfoGroupWrapper> it = this.groupWrapperList.iterator();
        while (it.hasNext()) {
            if (it.next().getGroupName().equals(itemUiInfoGroupWrapper.getGroupName())) {
                return;
            }
        }
        this.groupWrapperList.add(itemUiInfoGroupWrapper);
    }

    public void addItemUiInfo(BaseItemUiInfo baseItemUiInfo) {
        this.uiInfoList.add(baseItemUiInfo);
    }

    public String toString() {
        return AbstractC3056.m6668(-3540395341992185523L) + ((Object) this.rightText) + AbstractC3056.m6668(-3540397974807137971L) + this.uiInfoList + AbstractC3056.m6668(-3540397897497726643L) + this.groupWrapperList + '}';
    }
}
