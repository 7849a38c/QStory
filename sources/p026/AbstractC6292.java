package p026;

import com.bumptech.glide.AbstractC3056;
import p032.AbstractC6314;
import p035.C6333;

/* JADX INFO: renamed from: 飘花落叶言世哲兰苏楪子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6292 {
    private C6293 exceptionCollectionTool;
    private String itemPath;
    private boolean isLoad = false;
    private boolean hasUiPath = true;

    public final C6293 getExceptionCollectionToolInstance() {
        C6293 c6293 = this.exceptionCollectionTool;
        if (c6293 != null) {
            return c6293;
        }
        C6293 c62932 = new C6293(this);
        this.exceptionCollectionTool = c62932;
        return c62932;
    }

    public final String getItemPath() {
        return this.itemPath;
    }

    public boolean hasPath() {
        return this.hasUiPath;
    }

    public int hashCode() {
        return getItemPath().hashCode();
    }

    public final void initPath(String str) {
        this.itemPath = str;
    }

    public boolean isLoadedByDefault() {
        return this instanceof C6333;
    }

    public abstract void loadHook(ClassLoader classLoader);

    public void setHasUiPath(boolean z) {
        this.hasUiPath = z;
    }

    public void startLoadHook() {
        if (this.isLoad) {
            return;
        }
        try {
            this.isLoad = true;
            loadHook(AbstractC6314.f17409);
        } catch (Throwable th) {
            getExceptionCollectionToolInstance().m11799(th);
        }
    }

    public String toString() {
        return AbstractC3056.m6668(-3540438566543052467L) + this.itemPath + '\'' + AbstractC3056.m6668(-3540438463463837363L) + this.hasUiPath + AbstractC3056.m6668(-3540438940205207219L) + this.isLoad + AbstractC3056.m6668(-3540438914435403443L) + this.exceptionCollectionTool + '}';
    }
}
