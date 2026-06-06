package kotlinx.serialization.json.internal;

import androidx.activity.AbstractC0053;
import kotlin.Result;
import kotlin.text.AbstractC5138;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5489 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final int f15172;

    static {
        Object objM162;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objM162 = Result.m8755constructorimpl(property != null ? AbstractC5138.m10136(property) : null);
        } catch (Throwable th) {
            objM162 = AbstractC0053.m162(th);
        }
        Integer num = (Integer) (Result.m8761isFailureimpl(objM162) ? null : objM162);
        f15172 = num != null ? num.intValue() : 2097152;
    }
}
