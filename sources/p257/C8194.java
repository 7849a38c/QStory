package p257;

import android.app.Activity;
import androidx.lifecycle.C2386;
import androidx.lifecycle.InterfaceC2388;
import androidx.lifecycle.Lifecycle$State;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.RunnableC3741;
import java.lang.ref.WeakReference;
import p033.AbstractC6321;
import p251.C8173;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8194 extends AbstractC3737 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public C8213 f22572;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public CharSequence f22574;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public C8173 f22575;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public WeakReference f22577;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public WeakReference f22579;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public WaitDialog$TYPE f22580;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final boolean f22576 = true;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final float f22573 = AbstractC8244.f22826;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public long f22570 = 1500;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public float f22571 = -1.0f;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public int f22578 = -1;

    public C8194() {
        this.f11595 = new WeakReference(AbstractC3737.m8045());
        this.f11580 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public static C8194 m13689(String str) {
        C8194 c8194M13691 = m13691();
        if (c8194M13691 == null) {
            return new C8194();
        }
        WaitDialog$TYPE waitDialog$TYPE = WaitDialog$TYPE.NONE;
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
        return c8194M13691;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public static C8194 m13690(String str, float f) {
        C8194 c8194M13691 = m13691();
        if (c8194M13691 == null) {
            return new C8194();
        }
        WaitDialog$TYPE waitDialog$TYPE = WaitDialog$TYPE.PROGRESSING;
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
        c8194M13691.f22571 = f;
        c8194M13691.m13693();
        if (c8194M13691.m13695() == null) {
            c8194M13691.m13694();
        }
        return c8194M13691;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public static C8194 m13691() {
        Activity activityM8045 = AbstractC3737.m8045();
        if (activityM8045 == 0 || activityM8045.isFinishing() || activityM8045.isDestroyed()) {
            return null;
        }
        if ((activityM8045 instanceof InterfaceC2388) && ((C2386) ((InterfaceC2388) activityM8045).getLifecycle()).f7018 == Lifecycle$State.DESTROYED) {
            return null;
        }
        for (AbstractC3737 abstractC3737 : AbstractC3737.m8046()) {
            if ((abstractC3737 instanceof C8194) && abstractC3737.f11579 && abstractC3737.m8071() == activityM8045) {
                return (C8194) abstractC3737;
            }
        }
        return new C8194();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public static void m13692() {
        C8194 c8194M13691 = m13691();
        if (c8194M13691 != null) {
            c8194M13691.f11579 = false;
            AbstractC3737.m8043(new RunnableC8198(c8194M13691, 2));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final void m13693() {
        if (m13695() == null) {
            return;
        }
        AbstractC3737.m8043(new RunnableC8198(this, 1));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final void m13694() {
        m8066();
        AbstractC3737.m8043(new RunnableC8198(this, 0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final C8196 m13695() {
        WeakReference weakReference = this.f22579;
        if (weakReference == null) {
            return null;
        }
        return (C8196) weakReference.get();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final void m13696() {
        this.f11579 = false;
        new C8217(5).mo8080(this);
        m8059(Lifecycle$State.DESTROYED);
        WeakReference weakReference = this.f22579;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f22579 = null;
        WeakReference weakReference2 = this.f22577;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f22577 = null;
        WeakReference weakReference3 = this.f11595;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final boolean mo8057() {
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        return super.mo8057();
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public final void mo8061() {
        m13693();
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3737
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo8063() {
        return C8194.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }
}
