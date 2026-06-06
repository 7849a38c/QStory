package p367;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import org.luckypray.dexkit.C5742;

/* JADX INFO: renamed from: 飘花落叶言苏子兰楪世哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8950 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ConcurrentHashMap f25175 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final ConcurrentHashMap f25174 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final ReferenceQueue f25173 = new ReferenceQueue();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m14543(String str, C5742 c5742) {
        str.getClass();
        c5742.getClass();
        while (true) {
            ReferenceQueue referenceQueue = f25173;
            Reference referencePoll = referenceQueue.poll();
            ConcurrentHashMap concurrentHashMap = f25174;
            if (referencePoll == null) {
                concurrentHashMap.put(str, new C8951(str, c5742, referenceQueue));
                return;
            } else {
                C8951 c8951 = referencePoll instanceof C8951 ? (C8951) referencePoll : null;
                if (c8951 != null) {
                    concurrentHashMap.remove(c8951.f25176, c8951);
                }
            }
        }
    }
}
