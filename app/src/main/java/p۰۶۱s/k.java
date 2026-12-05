package p۰۶۱s;

import N0.a;
import T.c;
import T.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p۰۵۶q0.G;
import p۰۶۴t.s;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f۱۰۳۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f۱۰۳۵۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۱۰۳۵۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۳۵۹d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f۱۰۳۶۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۶۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۶۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f۱۰۳۶۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f۱۰۳۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۳۶۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۶۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۶۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۳۶۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v f۱۰۳۶۹n;

    public k(long j3, i iVar, s sVar, int i3, int i4, c cVar, h hVar, boolean z3, int i5, int i6, long j4, v vVar) {
        this.f۱۰۳۶۰e = sVar;
        this.f۱۰۳۶۱f = i3;
        this.f۱۰۳۶۲g = i4;
        this.f۱۰۳۶۳h = cVar;
        this.f۱۰۳۶۴i = hVar;
        this.f۱۰۳۶۵j = z3;
        this.f۱۰۳۶۶k = i5;
        this.f۱۰۳۶۷l = i6;
        this.f۱۰۳۶۸m = j4;
        this.f۱۰۳۶۹n = vVar;
        this.f۱۰۳۵۶a = iVar;
        this.f۱۰۳۵۷b = sVar;
        this.f۱۰۳۵۸c = p۰۳۶k0.c.d(a.h(j3), Integer.MAX_VALUE, 5);
    }

    public final o a(int i3, long j3) {
        List list;
        i iVar = this.f۱۰۳۵۶a;
        Object objD = iVar.d(i3);
        Object objB = iVar.b(i3);
        s sVar = this.f۱۰۳۵۷b;
        HashMap map = sVar.f۱۰۹۷۹k;
        List list2 = (List) map.get(Integer.valueOf(i3));
        if (list2 != null) {
            list = list2;
        } else {
            i iVar2 = sVar.f۱۰۹۷۸j;
            Object objD2 = iVar2.d(i3);
            List listJ0 = sVar.f۱۰۹۷۷i.j0(objD2, sVar.f۱۰۹۷۶h.a(objD2, i3, iVar2.b(i3)));
            int size = listJ0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add(((G) listJ0.get(i4)).a(j3));
            }
            map.put(Integer.valueOf(i3), arrayList);
            list = arrayList;
        }
        return new o(i3, list, this.f۱۰۳۵۹d, this.f۱۰۳۶۳h, this.f۱۰۳۶۴i, this.f۱۰۳۶۰e.f۱۰۹۷۷i.getLayoutDirection(), this.f۱۰۳۶۵j, this.f۱۰۳۶۶k, this.f۱۰۳۶۷l, i3 == this.f۱۰۳۶۱f + (-1) ? 0 : this.f۱۰۳۶۲g, this.f۱۰۳۶۸m, objD, objB, this.f۱۰۳۶۹n.f۱۰۴۴۹m, j3);
    }
}
