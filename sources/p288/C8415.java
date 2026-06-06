package p288;

import android.os.StrictMode;
import androidx.compose.foundation.lazy.layout.C0734;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p043.CallableC6448;
import p230.C8044;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子兰苏哲世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8415 implements Closeable {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public int f23299;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final File f23302;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public BufferedWriter f23304;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final long f23305;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final File f23307;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final File f23308;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final File f23309;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public long f23303 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final LinkedHashMap f23300 = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public long f23298 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final ThreadPoolExecutor f23297 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC8417());

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final CallableC6448 f23296 = new CallableC6448(this, 1);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final int f23301 = 1;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final int f23306 = 1;

    public C8415(long j, File file) {
        this.f23309 = file;
        this.f23307 = new File(file, "journal");
        this.f23308 = new File(file, "journal.tmp");
        this.f23302 = new File(file, "journal.bkp");
        this.f23305 = j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static void m13956(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m13957(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m13958(C8415 c8415, C0734 c0734, boolean z) {
        synchronized (c8415) {
            C8416 c8416 = (C8416) c0734.f2070;
            if (c8416.f23310 != c0734) {
                throw new IllegalStateException();
            }
            if (z && !c8416.f23311) {
                for (int i = 0; i < c8415.f23306; i++) {
                    if (!((boolean[]) c0734.f2069)[i]) {
                        c0734.m1531();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!c8416.f23312[i].exists()) {
                        c0734.m1531();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < c8415.f23306; i2++) {
                File file = c8416.f23312[i2];
                if (!z) {
                    m13956(file);
                } else if (file.exists()) {
                    File file2 = c8416.f23313[i2];
                    file.renameTo(file2);
                    long j = c8416.f23314[i2];
                    long length = file2.length();
                    c8416.f23314[i2] = length;
                    c8415.f23303 = (c8415.f23303 - j) + length;
                }
            }
            c8415.f23299++;
            c8416.f23310 = null;
            if (c8416.f23311 || z) {
                c8416.f23311 = true;
                c8415.f23304.append((CharSequence) "CLEAN");
                c8415.f23304.append(' ');
                c8415.f23304.append((CharSequence) c8416.f23315);
                c8415.f23304.append((CharSequence) c8416.m13970());
                c8415.f23304.append('\n');
                if (z) {
                    c8415.f23298++;
                }
            } else {
                c8415.f23300.remove(c8416.f23315);
                c8415.f23304.append((CharSequence) "REMOVE");
                c8415.f23304.append(' ');
                c8415.f23304.append((CharSequence) c8416.f23315);
                c8415.f23304.append('\n');
            }
            m13960(c8415.f23304);
            if (c8415.f23303 > c8415.f23305 || c8415.m13968()) {
                c8415.f23297.submit(c8415.f23296);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static void m13959(File file, File file2, boolean z) throws IOException {
        if (z) {
            m13956(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static void m13960(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static C8415 m13961(long j, File file) throws IOException {
        if (j <= 0) {
            C5880.m11230("maxSize <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m13959(file2, file3, false);
            }
        }
        C8415 c8415 = new C8415(j, file);
        if (c8415.f23307.exists()) {
            try {
                c8415.m13966();
                c8415.m13965();
                return c8415;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                c8415.close();
                AbstractC8412.m13954(c8415.f23309);
            }
        }
        file.mkdirs();
        C8415 c84152 = new C8415(j, file);
        c84152.m13964();
        return c84152;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f23304 == null) {
                return;
            }
            Iterator it = new ArrayList(this.f23300.values()).iterator();
            while (it.hasNext()) {
                C0734 c0734 = ((C8416) it.next()).f23310;
                if (c0734 != null) {
                    c0734.m1531();
                }
            }
            m13963();
            m13957(this.f23304);
            this.f23304 = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m13962(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            C5880.m11229("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.f23300;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        C8416 c8416 = (C8416) linkedHashMap.get(strSubstring);
        if (c8416 == null) {
            c8416 = new C8416(this, strSubstring);
            linkedHashMap.put(strSubstring, c8416);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                c8416.f23310 = new C0734(this, c8416);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                C5880.m11229("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        c8416.f23311 = true;
        c8416.f23310 = null;
        if (strArrSplit.length != c8416.f23316.f23306) {
            C5880.m11223(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                c8416.f23314[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                C5880.m11223(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final void m13963() {
        while (this.f23303 > this.f23305) {
            String str = (String) ((Map.Entry) this.f23300.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f23304 == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    C8416 c8416 = (C8416) this.f23300.get(str);
                    if (c8416 != null && c8416.f23310 == null) {
                        for (int i = 0; i < this.f23306; i++) {
                            File file = c8416.f23313[i];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.f23303;
                            long[] jArr = c8416.f23314;
                            this.f23303 = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.f23299++;
                        this.f23304.append((CharSequence) "REMOVE");
                        this.f23304.append(' ');
                        this.f23304.append((CharSequence) str);
                        this.f23304.append('\n');
                        this.f23300.remove(str);
                        if (m13968()) {
                            this.f23297.submit(this.f23296);
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final synchronized void m13964() {
        try {
            BufferedWriter bufferedWriter = this.f23304;
            if (bufferedWriter != null) {
                m13957(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f23308), AbstractC8412.f23289));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f23301));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f23306));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (C8416 c8416 : this.f23300.values()) {
                    if (c8416.f23310 != null) {
                        bufferedWriter2.write("DIRTY " + c8416.f23315 + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + c8416.f23315 + c8416.m13970() + '\n');
                    }
                }
                m13957(bufferedWriter2);
                if (this.f23307.exists()) {
                    m13959(this.f23307, this.f23302, true);
                }
                m13959(this.f23308, this.f23307, false);
                this.f23302.delete();
                this.f23304 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f23307, true), AbstractC8412.f23289));
            } catch (Throwable th) {
                m13957(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void m13965() throws IOException {
        m13956(this.f23308);
        Iterator it = this.f23300.values().iterator();
        while (it.hasNext()) {
            C8416 c8416 = (C8416) it.next();
            C0734 c0734 = c8416.f23310;
            int i = this.f23306;
            int i2 = 0;
            if (c0734 == null) {
                while (i2 < i) {
                    this.f23303 += c8416.f23314[i2];
                    i2++;
                }
            } else {
                c8416.f23310 = null;
                while (i2 < i) {
                    m13956(c8416.f23313[i2]);
                    m13956(c8416.f23312[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final void m13966() {
        File file = this.f23307;
        C8413 c8413 = new C8413(new FileInputStream(file), AbstractC8412.f23289);
        try {
            String strM13955 = c8413.m13955();
            String strM139552 = c8413.m13955();
            String strM139553 = c8413.m13955();
            String strM139554 = c8413.m13955();
            String strM139555 = c8413.m13955();
            if (!"libcore.io.DiskLruCache".equals(strM13955) || !"1".equals(strM139552) || !Integer.toString(this.f23301).equals(strM139553) || !Integer.toString(this.f23306).equals(strM139554) || !"".equals(strM139555)) {
                throw new IOException("unexpected journal header: [" + strM13955 + ", " + strM139552 + ", " + strM139554 + ", " + strM139555 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m13962(c8413.m13955());
                    i++;
                } catch (EOFException unused) {
                    this.f23299 = i - this.f23300.size();
                    if (c8413.f23290 == -1) {
                        m13964();
                    } else {
                        this.f23304 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), AbstractC8412.f23289));
                    }
                    try {
                        c8413.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                c8413.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C0734 m13967(String str) {
        synchronized (this) {
            try {
                if (this.f23304 == null) {
                    throw new IllegalStateException("cache is closed");
                }
                C8416 c8416 = (C8416) this.f23300.get(str);
                if (c8416 == null) {
                    c8416 = new C8416(this, str);
                    this.f23300.put(str, c8416);
                } else if (c8416.f23310 != null) {
                    return null;
                }
                C0734 c0734 = new C0734(this, c8416);
                c8416.f23310 = c0734;
                this.f23304.append((CharSequence) "DIRTY");
                this.f23304.append(' ');
                this.f23304.append((CharSequence) str);
                this.f23304.append('\n');
                m13960(this.f23304);
                return c0734;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final boolean m13968() {
        int i = this.f23299;
        return i >= 2000 && i >= this.f23300.size();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final synchronized C8044 m13969(String str) {
        if (this.f23304 == null) {
            throw new IllegalStateException("cache is closed");
        }
        C8416 c8416 = (C8416) this.f23300.get(str);
        if (c8416 == null) {
            return null;
        }
        if (!c8416.f23311) {
            return null;
        }
        for (File file : c8416.f23313) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f23299++;
        this.f23304.append((CharSequence) "READ");
        this.f23304.append(' ');
        this.f23304.append((CharSequence) str);
        int i = 10;
        this.f23304.append('\n');
        if (m13968()) {
            this.f23297.submit(this.f23296);
        }
        return new C8044(c8416.f23313, i);
    }
}
