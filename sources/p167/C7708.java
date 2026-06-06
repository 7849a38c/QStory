package p167;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import androidx.appcompat.app.C0108;
import androidx.collection.C0275;
import androidx.emoji2.text.flatbuffer.C2301;
import androidx.viewpager2.widget.RunnableC2548;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p053.AbstractC6557;
import p075.C6957;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7708 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static volatile C7708 f20920;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final Object f20921 = new Object();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final InterfaceC7704 f20922;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C7686 f20923;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Handler f20924;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public volatile int f20925;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C0275 f20926;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ReentrantReadWriteLock f20927;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final int f20928;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C6957 f20929;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C7688 f20930;

    public C7708(C7693 c7693) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f20927 = reentrantReadWriteLock;
        this.f20925 = 3;
        InterfaceC7704 interfaceC7704 = (InterfaceC7704) c7693.f7308;
        this.f20922 = interfaceC7704;
        int i = c7693.f7309;
        this.f20928 = i;
        this.f20930 = (C7688) c7693.f7307;
        this.f20924 = new Handler(Looper.getMainLooper());
        this.f20926 = new C0275(0);
        this.f20929 = new C6957(6);
        C7686 c7686 = new C7686(this);
        this.f20923 = c7686;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.f20925 = 0;
            } catch (Throwable th) {
                this.f20927.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m12970() == 0) {
            try {
                interfaceC7704.mo12964(new C7687(c7686));
            } catch (Throwable th2) {
                m12968(th2);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static boolean m12966() {
        return f20920 != null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C7708 m12967() {
        C7708 c7708;
        synchronized (f20921) {
            try {
                c7708 = f20920;
                if (!(c7708 != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c7708;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m12968(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f20927.writeLock().lock();
        try {
            this.f20925 = 2;
            arrayList.addAll(this.f20926);
            this.f20926.clear();
            this.f20927.writeLock().unlock();
            this.f20924.post(new RunnableC2548(arrayList, this.f20925, th));
        } catch (Throwable th2) {
            this.f20927.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m12969() {
        if (!(this.f20928 == 1)) {
            C5880.m11233("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (m12970() == 1) {
            return;
        }
        this.f20927.writeLock().lock();
        try {
            if (this.f20925 == 0) {
                return;
            }
            this.f20925 = 0;
            this.f20927.writeLock().unlock();
            C7686 c7686 = this.f20923;
            C7708 c7708 = c7686.f20878;
            try {
                c7708.f20922.mo12964(new C7687(c7686));
            } catch (Throwable th) {
                c7708.m12968(th);
            }
        } finally {
            this.f20927.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m12970() {
        this.f20927.readLock().lock();
        try {
            return this.f20925;
        } finally {
            this.f20927.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m12971(int i, CharSequence charSequence) {
        if (!(m12970() == 1)) {
            C5880.m11233("Not initialized yet");
            return 0;
        }
        AbstractC6557.m12037(charSequence, "charSequence cannot be null");
        C0108 c0108 = this.f20923.f20877;
        c0108.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            C7695[] c7695Arr = (C7695[]) spanned.getSpans(i, i + 1, C7695.class);
            if (c7695Arr.length > 0) {
                return spanned.getSpanStart(c7695Arr[0]);
            }
        }
        return ((C7703) c0108.m372(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new C7703(i))).f20913;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m12972(AbstractC7705 abstractC7705) {
        AbstractC6557.m12037(abstractC7705, "initCallback cannot be null");
        this.f20927.writeLock().lock();
        try {
            if (this.f20925 == 1 || this.f20925 == 2) {
                this.f20924.post(new RunnableC2548(Arrays.asList(abstractC7705), this.f20925, (Throwable) null));
            } else {
                this.f20926.add(abstractC7705);
            }
            this.f20927.writeLock().unlock();
        } catch (Throwable th) {
            this.f20927.writeLock().unlock();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095 A[Catch: all -> 0x0088, TRY_ENTER, TryCatch #1 {all -> 0x0088, blocks: (B:36:0x0060, B:39:0x0065, B:41:0x0069, B:43:0x0076, B:50:0x0095, B:52:0x009f, B:54:0x00a2, B:56:0x00a5, B:58:0x00b5, B:59:0x00b8), top: B:95:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:36:0x0060, B:39:0x0065, B:41:0x0069, B:43:0x0076, B:50:0x0095, B:52:0x009f, B:54:0x00a2, B:56:0x00a5, B:58:0x00b5, B:59:0x00b8), top: B:95:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7 A[Catch: all -> 0x00fd, TRY_ENTER, TryCatch #2 {all -> 0x00fd, blocks: (B:63:0x00c7, B:66:0x00cf, B:48:0x008b), top: B:97:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0105  */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence m12973(int r12, int r13, int r14, java.lang.CharSequence r15) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p167.C7708.m12973(int, int, int, java.lang.CharSequence):java.lang.CharSequence");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m12974(EditorInfo editorInfo) {
        if (m12970() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        C7686 c7686 = this.f20923;
        c7686.getClass();
        Bundle bundle = editorInfo.extras;
        C2301 c2301 = (C2301) c7686.f20876.f1095;
        int iM3991 = c2301.m3991(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iM3991 != 0 ? ((ByteBuffer) c2301.f6463).getInt(iM3991 + c2301.f6466) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
