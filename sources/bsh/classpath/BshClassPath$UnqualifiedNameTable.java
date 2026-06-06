package bsh.classpath;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
class BshClassPath$UnqualifiedNameTable extends HashMap<String, C2608> {
    private static final long serialVersionUID = 1;

    public void add(String str) {
        String strM5103 = C2609.m5103(str);
        String str2 = (strM5103.indexOf(46) == -1 ? new String[]{"<unpackaged>", strM5103} : C2609.f7806.split(strM5103))[1];
        if (super.containsKey(str2)) {
            ((C2608) super.get(str2)).f7801.add(str);
            return;
        }
        C2608 c2608 = new C2608();
        ArrayList arrayList = new ArrayList();
        c2608.f7801 = arrayList;
        arrayList.add(str);
        super.put(str2, c2608);
    }
}
