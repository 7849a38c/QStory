package com.android.dx.io;

import androidx.activity.AbstractC0053;
import com.google.protobuf.C3348;
import java.io.File;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import p292.C8545;
import p292.C8551;
import p292.C8552;
import p292.C8556;
import p292.C8557;
import p292.C8558;
import p292.C8563;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class DexIndexPrinter {
    private final C8563 dex;
    private final C8551 tableOfContents;

    public DexIndexPrinter(File file) {
        C8563 c8563 = new C8563(file);
        this.dex = c8563;
        this.tableOfContents = c8563.f23896;
    }

    public static void main(String[] strArr) {
        DexIndexPrinter dexIndexPrinter = new DexIndexPrinter(new File(strArr[0]));
        dexIndexPrinter.printMap();
        dexIndexPrinter.printStrings();
        dexIndexPrinter.printTypeIds();
        dexIndexPrinter.printProtoIds();
        dexIndexPrinter.printFieldIds();
        dexIndexPrinter.printMethodIds();
        dexIndexPrinter.printTypeLists();
        dexIndexPrinter.printClassDefs();
    }

    private void printClassDefs() {
        C8563 c8563 = this.dex;
        c8563.getClass();
        Iterator it = !c8563.f23896.f23846.m14090() ? Collections.EMPTY_SET.iterator() : new C3348(c8563);
        int i = 0;
        while (it.hasNext()) {
            C8545 c8545 = (C8545) it.next();
            System.out.println("class def " + i + ": " + c8545);
            i++;
        }
    }

    private void printFieldIds() {
        int i = 0;
        for (C8558 c8558 : this.dex.f23898) {
            System.out.println("field " + i + ": " + c8558);
            i++;
        }
    }

    private void printMap() {
        for (C8552 c8552 : this.tableOfContents.f23837) {
            if (c8552.f23853 != -1) {
                System.out.println("section " + Integer.toHexString(c8552.f23854) + " off=" + Integer.toHexString(c8552.f23853) + " size=" + Integer.toHexString(c8552.f23852) + " byteCount=" + Integer.toHexString(c8552.f23851));
            }
        }
    }

    private void printMethodIds() {
        int i = 0;
        for (C8556 c8556 : this.dex.f23900) {
            System.out.println("methodId " + i + ": " + c8556);
            i++;
        }
    }

    private void printProtoIds() {
        int i = 0;
        for (C8557 c8557 : this.dex.f23899) {
            System.out.println("proto " + i + ": " + c8557);
            i++;
        }
    }

    private void printStrings() {
        int i = 0;
        for (String str : this.dex.f23894) {
            System.out.println("string " + i + ": " + str);
            i++;
        }
    }

    private void printTypeIds() {
        int i = 0;
        for (Integer num : this.dex.f23893) {
            PrintStream printStream = System.out;
            StringBuilder sbM148 = AbstractC0053.m148(i, "type ", ": ");
            sbM148.append((String) this.dex.f23894.get(num.intValue()));
            printStream.println(sbM148.toString());
            i++;
        }
    }

    private void printTypeLists() {
        int i = this.tableOfContents.f23847.f23853;
        if (i == -1) {
            System.out.println("No type lists");
            return;
        }
        ByteBuffer byteBuffer = this.dex.m14112(i).f23889;
        for (int i2 = 0; i2 < this.tableOfContents.f23847.f23852; i2++) {
            int i3 = byteBuffer.getInt();
            System.out.print("Type list i=" + i2 + ", size=" + i3 + ", elements=");
            for (int i4 = 0; i4 < i3; i4++) {
                System.out.print(" ".concat((String) this.dex.f23892.get(byteBuffer.getShort())));
            }
            if (i3 % 2 == 1) {
                byteBuffer.getShort();
            }
            System.out.println();
        }
    }
}
