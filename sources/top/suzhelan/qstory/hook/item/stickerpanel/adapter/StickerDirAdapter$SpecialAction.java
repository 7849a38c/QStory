package top.suzhelan.qstory.hook.item.stickerpanel.adapter;

import com.bumptech.glide.AbstractC3056;
import kotlin.Metadata;
import kotlin.enums.AbstractC4363;
import kotlin.enums.InterfaceC4364;
import net.bytebuddy.description.method.MethodDescription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"top/suzhelan/qstory/hook/item/stickerpanel/adapter/StickerDirAdapter$SpecialAction", "", "Ltop/suzhelan/qstory/hook/item/stickerpanel/adapter/StickerDirAdapter$SpecialAction;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;I)V", "SORT_CONFIG", "ONLINE_STICKER", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class StickerDirAdapter$SpecialAction {
    private static final /* synthetic */ InterfaceC4364 $ENTRIES;
    private static final /* synthetic */ StickerDirAdapter$SpecialAction[] $VALUES;
    public static final StickerDirAdapter$SpecialAction SORT_CONFIG = new StickerDirAdapter$SpecialAction(AbstractC3056.m6668(-3540559972383608499L), 0);
    public static final StickerDirAdapter$SpecialAction ONLINE_STICKER = new StickerDirAdapter$SpecialAction(AbstractC3056.m6668(-3540560470599814835L), 1);

    private static final /* synthetic */ StickerDirAdapter$SpecialAction[] $values() {
        return new StickerDirAdapter$SpecialAction[]{SORT_CONFIG, ONLINE_STICKER};
    }

    static {
        StickerDirAdapter$SpecialAction[] stickerDirAdapter$SpecialActionArr$values = $values();
        $VALUES = stickerDirAdapter$SpecialActionArr$values;
        $ENTRIES = AbstractC4363.m8876(stickerDirAdapter$SpecialActionArr$values);
    }

    private StickerDirAdapter$SpecialAction(String str, int i) {
    }

    public static InterfaceC4364 getEntries() {
        return $ENTRIES;
    }

    public static StickerDirAdapter$SpecialAction valueOf(String str) {
        return (StickerDirAdapter$SpecialAction) Enum.valueOf(StickerDirAdapter$SpecialAction.class, str);
    }

    public static StickerDirAdapter$SpecialAction[] values() {
        return (StickerDirAdapter$SpecialAction[]) $VALUES.clone();
    }
}
