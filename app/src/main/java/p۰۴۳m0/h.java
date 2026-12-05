package p۰۴۳m0;

import android.view.MotionEvent;
import java.util.List;
import p۰۳۳j1.i;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f۹۲۳۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۹۲۳۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۹۲۳۷c;

    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    public h(List list, s sVar) {
        this.f۹۲۳۵a = list;
        MotionEvent motionEvent = sVar != null ? (MotionEvent) ((s) sVar.f۱۲۳۰۶j).f۱۲۳۰۶j : null;
        int i3 = 0;
        this.f۹۲۳۶b = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = sVar != null ? (MotionEvent) ((s) sVar.f۱۲۳۰۶j).f۱۲۳۰۶j : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = sVar != null ? (MotionEvent) ((s) sVar.f۱۲۳۰۶j).f۱۲۳۰۶j : null;
        int i4 = 1;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i3 = 1;
            } else if (actionMasked == 1) {
                i3 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i3 = 1;
                        break;
                    case i.STRING_SET_FIELD_NUMBER /* 6 */:
                        i3 = 2;
                        break;
                    case i.DOUBLE_FIELD_NUMBER /* 7 */:
                        i3 = 3;
                        break;
                    case i.BYTES_FIELD_NUMBER /* 8 */:
                        i3 = 6;
                        break;
                    case 9:
                        i3 = 4;
                        break;
                    case 10:
                        i3 = 5;
                        break;
                }
            } else {
                i3 = 3;
            }
            i4 = i3;
        } else {
            int size = list.size();
            while (i3 < size) {
                r rVar = (r) list.get(i3);
                if (p.c(rVar)) {
                    i4 = 2;
                } else if (!p.a(rVar)) {
                    i3++;
                }
            }
            i4 = 3;
        }
        this.f۹۲۳۷c = i4;
    }
}
