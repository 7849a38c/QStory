package lin.xposed.hook.javaplugin.bean;

import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class GroupInfo {
    public ArrayList<String> AdminList;
    public String GroupName;
    public String GroupOwner;
    public String GroupUin;
    public boolean IsOwnerOrAdmin;
    public Object sourceInfo;

    public String toString() {
        return InterfaceC2915.m6314(this, JSONWriter$Feature.PrettyFormat);
    }
}
