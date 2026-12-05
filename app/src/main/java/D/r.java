package D;

import android.content.Context;
import android.view.ViewGroup;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۷۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f۷۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f۷۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p۰۸۷z.s f۷۹۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۷۹۹l;

    public r(Context context) {
        super(context);
        this.f۷۹۵h = 5;
        ArrayList arrayList = new ArrayList();
        this.f۷۹۶i = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f۷۹۷j = arrayList2;
        this.f۷۹۸k = new p۰۸۷z.s(1);
        setClipChildren(false);
        u uVar = new u(context);
        addView(uVar);
        arrayList.add(uVar);
        arrayList2.add(uVar);
        this.f۷۹۹l = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final u a(s sVar) {
        p۰۸۷z.s sVar2 = this.f۷۹۸k;
        u uVar = (u) ((LinkedHashMap) sVar2.f۱۲۳۰۵i).get(sVar);
        if (uVar != null) {
            return uVar;
        }
        ArrayList arrayList = this.f۷۹۷j;
        p۰۴۵m2.j.f(arrayList, "<this>");
        u uVar2 = (u) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) sVar2.f۱۲۳۰۵i;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) sVar2.f۱۲۳۰۶j;
        if (uVar2 == null) {
            int i3 = this.f۷۹۹l;
            ArrayList arrayList2 = this.f۷۹۶i;
            if (i3 > Z1.o.R(arrayList2)) {
                uVar2 = new u(getContext());
                addView(uVar2);
                arrayList2.add(uVar2);
            } else {
                uVar2 = (u) arrayList2.get(this.f۷۹۹l);
                s sVar3 = (s) linkedHashMap2.get(uVar2);
                if (sVar3 != null) {
                    sVar3.Y();
                    u uVar3 = (u) linkedHashMap.get(sVar3);
                    if (uVar3 != null) {
                    }
                    linkedHashMap.remove(sVar3);
                    uVar2.c();
                }
            }
            int i4 = this.f۷۹۹l;
            if (i4 < this.f۷۹۵h - 1) {
                this.f۷۹۹l = i4 + 1;
            } else {
                this.f۷۹۹l = 0;
            }
        }
        linkedHashMap.put(sVar, uVar2);
        linkedHashMap2.put(uVar2, sVar);
        return uVar2;
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
    }
}
