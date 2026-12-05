package p۰۴۳m0;

import Z.c;
import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f۹۲۱۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f۹۲۲۰b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f۹۲۲۱c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f۹۲۲۲d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۹۲۲۳e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۹۲۲۴f = -1;

    /* JADX WARN: Code duplicated, block: B:100:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:102:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ad A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0147  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0156  */
    /* JADX WARN: Code duplicated, block: B:82:0x0159  */
    /* JADX WARN: Code duplicated, block: B:83:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0161  */
    /* JADX WARN: Code duplicated, block: B:85:0x0166  */
    /* JADX WARN: Code duplicated, block: B:88:0x0179  */
    /* JADX WARN: Code duplicated, block: B:90:0x0187  */
    public final s a(MotionEvent motionEvent, v vVar) {
        int i3;
        int i4;
        long jValueAt;
        long j3;
        long jS;
        long jA;
        long jF;
        int toolType;
        int i5;
        int historySize;
        int i6;
        char c3;
        char c4;
        long jG;
        float historicalX;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f۹۲۲۰b;
        SparseBooleanArray sparseBooleanArray = this.f۹۲۲۱c;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.f۹۲۲۳e || source != this.f۹۲۲۴f) {
                this.f۹۲۲۳e = toolType2;
                this.f۹۲۲۴f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        long j4 = 1;
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j5 = this.f۹۲۱۹a;
                this.f۹۲۱۹a = j5 + 1;
                sparseLongArray.put(pointerId, j5);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j6 = this.f۹۲۱۹a;
                this.f۹۲۱۹a = j6 + 1;
                sparseLongArray.put(pointerId2, j6);
            }
        }
        boolean z3 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z4 = actionMasked == 8;
        if (z3) {
            i3 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i3 = 1;
        }
        int actionIndex2 = actionMasked != i3 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f۹۲۲۲d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i7 = 0;
        while (i7 < pointerCount) {
            boolean z5 = (z3 || i7 == actionIndex2 || (z4 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i7);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j7 = this.f۹۲۱۹a;
                this.f۹۲۱۹a = j7 + j4;
                sparseLongArray.put(pointerId3, j7);
                jValueAt = j7;
            }
            float pressure = motionEvent.getPressure(i7);
            long jG2 = X.d.g(motionEvent.getX(i7), motionEvent.getY(i7));
            long jA2 = c.a(jG2, 0.0f, 3);
            if (i7 == 0) {
                jA = X.d.g(motionEvent.getRawX(), motionEvent.getRawY());
                jF = ((C۰۸۴۵t) vVar).F(jA);
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jA = e.f۹۲۲۵a.a(motionEvent, i7);
                    jF = ((C۰۸۴۵t) vVar).F(jA);
                } else {
                    j3 = jG2;
                    jS = ((C۰۸۴۵t) vVar).s(jG2);
                }
                toolType = motionEvent.getToolType(i7);
                if (toolType == 0) {
                    if (toolType != 1) {
                        i5 = 1;
                    } else if (toolType != 2) {
                        i5 = 3;
                    } else if (toolType != 3) {
                        i5 = 2;
                    } else if (toolType != 4) {
                        i5 = 4;
                    }
                    ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                    historySize = motionEvent.getHistorySize();
                    for (i6 = 0; i6 < historySize; i6++) {
                        historicalX = motionEvent.getHistoricalX(i7, i6);
                        float historicalY = motionEvent.getHistoricalY(i7, i6);
                        if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                            long jG3 = X.d.g(historicalX, historicalY);
                            arrayList2.add(new C۰۶۳۹c(motionEvent.getHistoricalEventTime(i6), jG3, jG3));
                        }
                    }
                    if (motionEvent.getActionMasked() == 8) {
                        c3 = '\n';
                        c4 = '\t';
                        jG = X.d.g(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                    } else {
                        c3 = '\n';
                        c4 = '\t';
                        jG = 0;
                    }
                    arrayList.add(new t(jValueAt, motionEvent.getEventTime(), jS, j3, z5, pressure, i5, sparseBooleanArray.get(motionEvent.getPointerId(i7), false), arrayList2, jG, jA2));
                    i7++;
                    z3 = z3;
                    z4 = z4;
                    j4 = 1;
                }
                i5 = 0;
                ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i6 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i7, i6);
                    float historicalY2 = motionEvent.getHistoricalY(i7, i6);
                    if (Float.isInfinite(historicalX)) {
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c3 = '\n';
                    c4 = '\t';
                    jG = X.d.g(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c3 = '\n';
                    c4 = '\t';
                    jG = 0;
                }
                arrayList.add(new t(jValueAt, motionEvent.getEventTime(), jS, j3, z5, pressure, i5, sparseBooleanArray.get(motionEvent.getPointerId(i7), false), arrayList3, jG, jA2));
                i7++;
                z3 = z3;
                z4 = z4;
                j4 = 1;
            }
            jS = jA;
            j3 = jF;
            toolType = motionEvent.getToolType(i7);
            if (toolType == 0) {
                if (toolType != 1) {
                    i5 = 1;
                } else if (toolType != 2) {
                    i5 = 3;
                } else if (toolType != 3) {
                    i5 = 2;
                } else if (toolType != 4) {
                    i5 = 4;
                }
                ArrayList arrayList4 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i6 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i7, i6);
                    float historicalY3 = motionEvent.getHistoricalY(i7, i6);
                    if (Float.isInfinite(historicalX)) {
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c3 = '\n';
                    c4 = '\t';
                    jG = X.d.g(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c3 = '\n';
                    c4 = '\t';
                    jG = 0;
                }
                arrayList.add(new t(jValueAt, motionEvent.getEventTime(), jS, j3, z5, pressure, i5, sparseBooleanArray.get(motionEvent.getPointerId(i7), false), arrayList4, jG, jA2));
                i7++;
                z3 = z3;
                z4 = z4;
                j4 = 1;
            }
            i5 = 0;
            ArrayList arrayList5 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i6 < historySize) {
                historicalX = motionEvent.getHistoricalX(i7, i6);
                float historicalY4 = motionEvent.getHistoricalY(i7, i6);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c3 = '\n';
                c4 = '\t';
                jG = X.d.g(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                c3 = '\n';
                c4 = '\t';
                jG = 0;
            }
            arrayList.add(new t(jValueAt, motionEvent.getEventTime(), jS, j3, z5, pressure, i5, sparseBooleanArray.get(motionEvent.getPointerId(i7), false), arrayList5, jG, jA2));
            i7++;
            z3 = z3;
            z4 = z4;
            j4 = 1;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i4 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i4 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i8 = i4;
                while (true) {
                    if (i8 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i8) == iKeyAt) {
                        break;
                    }
                    i8++;
                }
            }
        }
        motionEvent.getEventTime();
        return new s(arrayList, 20, motionEvent);
    }
}
