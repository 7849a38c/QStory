package p171;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.InterfaceC2380;
import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlin.sequences.AbstractC5121;
import kotlin.sequences.C5119;
import p007.AbstractC6133;
import p088.C7163;
import p170.AbstractC7717;

/* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7724 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final LinkedHashMap f20988 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final LinkedHashMap f20987 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final LinkedHashMap f20986 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final ArrayList f20985 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final transient LinkedHashMap f20984 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final LinkedHashMap f20983 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Bundle f20989 = new Bundle();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13001(String str) {
        Integer num;
        if (!this.f20985.contains(str) && (num = (Integer) this.f20987.remove(str)) != null) {
            this.f20988.remove(num);
        }
        this.f20984.remove(str);
        LinkedHashMap linkedHashMap = this.f20983;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbM11550 = AbstractC6133.m11550("Dropping pending result for request ", str, ": ");
            sbM11550.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbM11550.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f20989;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((ActivityResult) AbstractC4921.m9880(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f20986;
        C7719 c7719 = (C7719) linkedHashMap2.get(str);
        if (c7719 != null) {
            ArrayList arrayList = c7719.f20975;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c7719.f20976.mo4492((InterfaceC2380) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13002(String str) {
        LinkedHashMap linkedHashMap = this.f20987;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (C5119) AbstractC5121.m10113(new C7163(10))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f20988;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        C4210.m8627("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7725 m13003(String str, AbstractC7717 abstractC7717, InterfaceC7723 interfaceC7723) {
        m13002(str);
        this.f20984.put(str, new C7720(abstractC7717, interfaceC7723));
        LinkedHashMap linkedHashMap = this.f20983;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC7723.mo4414(obj);
        }
        Bundle bundle = this.f20989;
        ActivityResult activityResult = (ActivityResult) AbstractC4921.m9880(str, bundle);
        if (activityResult != null) {
            bundle.remove(str);
            interfaceC7723.mo4414(abstractC7717.mo4408(activityResult.f23, activityResult.f24));
        }
        return new C7725(this, str, abstractC7717);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public abstract void mo135(int i, AbstractC7717 abstractC7717, Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m13004(int i, int i2, Intent intent) {
        String str = (String) this.f20988.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C7720 c7720 = (C7720) this.f20984.get(str);
        if ((c7720 != null ? c7720.f20978 : null) != null) {
            ArrayList arrayList = this.f20985;
            if (arrayList.contains(str)) {
                c7720.f20978.mo4414(c7720.f20977.mo4408(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f20983.remove(str);
        this.f20989.putParcelable(str, new ActivityResult(intent, i2));
        return true;
    }
}
