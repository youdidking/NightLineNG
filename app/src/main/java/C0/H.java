package C0;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f۶۸۷a = new F();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۶۸۸b;

    static {
        long j3 = 0;
        f۶۸۸b = (j3 & 4294967295L) | (j3 << 32);
    }

    public static final TextDirectionHeuristic a(int i3) {
        if (i3 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i3 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            }
            if (i3 == 4) {
                return TextDirectionHeuristics.ANYRTL_LTR;
            }
            if (i3 == 5) {
                return TextDirectionHeuristics.LOCALE;
            }
        }
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }
}
