package p257;

import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.RunnableC3741;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8207 extends C8194 {
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public static void m13717(String str, WaitDialog$TYPE waitDialog$TYPE) {
        C8194 c8194M13691 = C8194.m13691();
        if (c8194M13691 == null) {
            new C8194();
            return;
        }
        c8194M13691.f22574 = str;
        if (c8194M13691.f22580 != waitDialog$TYPE) {
            c8194M13691.f22578 = waitDialog$TYPE.ordinal();
            c8194M13691.f22580 = waitDialog$TYPE;
            if (c8194M13691.m13695() != null) {
                C8196 c8196M13695 = c8194M13691.m13695();
                c8196M13695.getClass();
                AbstractC3737.m8043(new RunnableC3741(c8196M13695, 17, waitDialog$TYPE));
            }
        }
        c8194M13691.m13693();
        if (c8194M13691.m13695() == null) {
            c8194M13691.m13694();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public static void m13718(String str, WaitDialog$TYPE waitDialog$TYPE, long j) {
        C8194 c8194M13691 = C8194.m13691();
        if (c8194M13691 == null) {
            new C8194();
            return;
        }
        c8194M13691.f22574 = str;
        if (c8194M13691.f22580 != waitDialog$TYPE) {
            c8194M13691.f22578 = waitDialog$TYPE.ordinal();
            c8194M13691.f22580 = waitDialog$TYPE;
            if (c8194M13691.m13695() != null) {
                C8196 c8196M13695 = c8194M13691.m13695();
                c8196M13695.getClass();
                AbstractC3737.m8043(new RunnableC3741(c8196M13695, 17, waitDialog$TYPE));
            }
        }
        c8194M13691.m13693();
        c8194M13691.f22570 = j;
        if (c8194M13691.m13695() == null) {
            c8194M13691.m13694();
        }
    }
}
