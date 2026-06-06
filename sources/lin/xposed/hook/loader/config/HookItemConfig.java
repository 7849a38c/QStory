package lin.xposed.hook.loader.config;

import com.bumptech.glide.AbstractC3056;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class HookItemConfig implements Serializable {
    private Boolean bypassDefaultLoad;
    private Boolean enabled;
    private String itemPath;

    public HookItemConfig(String str) {
        Boolean bool = Boolean.FALSE;
        this.enabled = bool;
        this.bypassDefaultLoad = bool;
        this.itemPath = str;
    }

    public Boolean getBypassDefaultLoad() {
        return this.bypassDefaultLoad;
    }

    public String getItemPath() {
        return this.itemPath;
    }

    public Boolean isEnabled() {
        return this.enabled;
    }

    public void setBypassDefaultLoad(Boolean bool) {
        this.bypassDefaultLoad = bool;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setItemPath(String str) {
        this.itemPath = str;
    }

    public String toString() {
        return AbstractC3056.m6668(-3540439038989455027L) + this.itemPath + '\'' + AbstractC3056.m6668(-3540439494255988403L) + this.enabled + AbstractC3056.m6668(-3540439447011348147L) + this.bypassDefaultLoad + '}';
    }

    public HookItemConfig() {
        Boolean bool = Boolean.FALSE;
        this.enabled = bool;
        this.bypassDefaultLoad = bool;
    }
}
