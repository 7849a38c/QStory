package p144;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlinx.coroutines.flow.C5266;
import p316.C8672;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7549 implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C7553 f20449;

    public C7549(C7553 c7553) {
        this.f20449 = c7553;
    }

    public final void onBackCancelled() {
        C7553 c7553 = this.f20449;
        C7546 c7546 = c7553.f20465;
        if (c7546 == null) {
            C5880.m11233("This input is not added to any dispatcher.");
            return;
        }
        if (!c7553.f20464) {
            c7546.m12742(c7553, null);
        }
        if (c7546.f20442) {
            C7550 c7550 = c7546.f20441;
            c7550.getClass();
            if (c7553.equals(c7550.f20458) && -1 == c7550.f20459) {
                AbstractC7544 abstractC7544M12745 = c7550.f20450;
                if (abstractC7544M12745 == null) {
                    abstractC7544M12745 = c7550.m12745(-1);
                }
                c7550.f20450 = null;
                c7550.f20459 = 0;
                c7550.f20458 = null;
                if (abstractC7544M12745 != null) {
                    abstractC7544M12745.mo69();
                }
                C5266 c5266 = c7550.f20455;
                c5266.getClass();
                c5266.m10307(null, C7554.f20470);
            }
        }
        c7553.f20464 = false;
    }

    public final void onBackInvoked() {
        this.f20449.m12748();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        C7547 c7547M14352 = C8672.m14352(backEvent);
        C7553 c7553 = this.f20449;
        C7546 c7546 = c7553.f20465;
        if (c7546 == null) {
            C5880.m11233("This input is not added to any dispatcher.");
            return;
        }
        if (c7553.f20464 && c7546.f20442) {
            C7550 c7550 = c7546.f20441;
            c7550.getClass();
            if (c7553.equals(c7550.f20458) && -1 == c7550.f20459) {
                AbstractC7544 abstractC7544M12745 = c7550.f20450;
                if (abstractC7544M12745 == null) {
                    abstractC7544M12745 = c7550.m12745(-1);
                }
                if (abstractC7544M12745 != null) {
                    new C7555(c7547M14352, -1);
                    abstractC7544M12745.mo67(c7547M14352);
                }
                C5266 c5266 = c7550.f20455;
                C7555 c7555 = new C7555(c7547M14352, -1);
                c5266.getClass();
                c5266.m10307(null, c7555);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        C7547 c7547M14352 = C8672.m14352(backEvent);
        C7553 c7553 = this.f20449;
        C7546 c7546 = c7553.f20465;
        if (c7546 == null) {
            C5880.m11233("This input is not added to any dispatcher.");
        } else {
            if (c7553.f20464) {
                return;
            }
            c7546.m12742(c7553, c7547M14352);
            c7553.f20464 = true;
        }
    }
}
