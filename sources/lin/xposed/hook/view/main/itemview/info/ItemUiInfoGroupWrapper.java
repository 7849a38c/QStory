package lin.xposed.hook.view.main.itemview.info;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class ItemUiInfoGroupWrapper {
    private final List<BaseItemUiInfo> directoryUIInfoList = new ArrayList();
    private String groupName;

    public void addDirectoryUIInfo(BaseItemUiInfo baseItemUiInfo) {
        Iterator<BaseItemUiInfo> it = this.directoryUIInfoList.iterator();
        while (it.hasNext()) {
            if (it.next().getItemName().equals(baseItemUiInfo.getItemName())) {
                return;
            }
        }
        this.directoryUIInfoList.add(baseItemUiInfo);
    }

    public List<BaseItemUiInfo> getDirectoryUIInfoList() {
        return this.directoryUIInfoList;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public String toString() {
        return AbstractC3056.m6668(-3540398266864914099L) + this.groupName + '\'' + AbstractC3056.m6668(-3540398099361189555L) + this.directoryUIInfoList + '}';
    }
}
