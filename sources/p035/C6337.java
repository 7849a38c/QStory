package p035;

import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import p087.C7099;
import p087.C7131;
import p088.C7158;
import p390.AbstractC9110;
import p390.C9104;
import p391.C9111;
import p392.AbstractC9118;
import p392.C9122;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6337 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C9111 f17464;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f17465;

    public C6337(int i) {
        this.f17465 = i;
        switch (i) {
            case 1:
                break;
            default:
                this.f17464 = new C9111(AbstractC3056.m6668(-3540417413829119667L), 0);
                break;
        }
    }

    public String toString() {
        switch (this.f17465) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (String str : ((HashMap) this.f17464.f25480.getAll()).keySet()) {
                    sb.append(str);
                    sb.append(":");
                    sb.append(m11897(str));
                    sb.append("\n");
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public ArrayList m11897(String str) {
        ArrayList<String> arrayList;
        C9111 c9111 = this.f17464;
        c9111.getClass();
        str.getClass();
        if (!c9111.f25480.contains(str)) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        str.getClass();
        String string = c9111.f25480.getString(str, "");
        if (string == null || string.length() == 0) {
            arrayList = new ArrayList();
        } else {
            C7158 c7158 = c9111.f25481;
            c7158.getClass();
            arrayList = AbstractC4343.m8799((Collection) c7158.m12400(string, new C7099(C7131.f19093, 0)));
        }
        for (String str2 : arrayList) {
            C7158 c71582 = AbstractC9110.f25478;
            str2.getClass();
            C7158 c71583 = AbstractC9110.f25478;
            c71583.getClass();
            C9104 c9104 = (C9104) c71583.m12400(str2, C9104.Companion.serializer());
            List list = c9104.f25472;
            ArrayList arrayList3 = new ArrayList(AbstractC4344.m8832(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(AbstractC9118.m14655((String) it.next()));
            }
            Class[] clsArr = (Class[]) arrayList3.toArray(new Class[0]);
            C9122 c9122M14678 = C9122.m14678(c9104.f25474);
            c9122M14678.f25499 = c9104.f25473;
            c9122M14678.f25501 = AbstractC9118.m14655(c9104.f25471);
            c9122M14678.m14682((Class[]) Arrays.copyOf(clsArr, clsArr.length));
            Member memberM14683 = c9122M14678.m14683();
            memberM14683.getClass();
            arrayList2.add((Method) memberM14683);
        }
        return arrayList2;
    }
}
