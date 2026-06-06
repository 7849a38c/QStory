package org.apache.commons.compress;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class MemoryLimitException extends CompressException {
    private static final long serialVersionUID = 1;
    private final int memoryLimitKiB;
    private final long memoryNeededKiB;

    public MemoryLimitException(long j, int i) {
        super(buildMessage(j, i));
        this.memoryNeededKiB = j;
        this.memoryLimitKiB = i;
    }

    private static String buildMessage(long j, int i) {
        return String.format("%,d KiB of memory would be needed; limit was %,d KiB. If the file is not corrupt, consider increasing the memory limit.", Long.valueOf(j), Integer.valueOf(i));
    }

    public int getMemoryLimitInKb() {
        return this.memoryLimitKiB;
    }

    public long getMemoryNeededInKb() {
        return this.memoryNeededKiB;
    }

    @Deprecated
    public MemoryLimitException(long j, int i, Exception exc) {
        super(buildMessage(j, i), exc);
        this.memoryNeededKiB = j;
        this.memoryLimitKiB = i;
    }

    public MemoryLimitException(long j, int i, Throwable th) {
        super(buildMessage(j, i), th);
        this.memoryNeededKiB = j;
        this.memoryLimitKiB = i;
    }
}
