package p345;

import androidx.compose.ui.graphics.C1599;
import top.yukonga.miuix.kmp.theme.ThemeColorSpec;
import top.yukonga.miuix.kmp.theme.ThemePaletteStyle;

/* JADX INFO: renamed from: 飘花落叶言苏哲兰楪子世.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8842 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ThemeColorSpec f24932;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ThemePaletteStyle f24933;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f24934;

    public C8842(long j, ThemePaletteStyle themePaletteStyle, ThemeColorSpec themeColorSpec) {
        themePaletteStyle.getClass();
        themeColorSpec.getClass();
        this.f24934 = j;
        this.f24933 = themePaletteStyle;
        this.f24932 = themeColorSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8842)) {
            return false;
        }
        C8842 c8842 = (C8842) obj;
        return C1599.m2939(this.f24934, c8842.f24934) && this.f24933 == c8842.f24933 && this.f24932 == c8842.f24932;
    }

    public final int hashCode() {
        int i = C1599.f4698;
        return this.f24932.hashCode() + ((this.f24933.hashCode() + (Long.hashCode(this.f24934) * 31)) * 31);
    }

    public final String toString() {
        return "SystemPaletteInfo(seedColor=" + C1599.m2944(this.f24934) + ", paletteStyle=" + this.f24933 + ", colorSpec=" + this.f24932 + ")";
    }
}
