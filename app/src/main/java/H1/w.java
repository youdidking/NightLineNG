package H1;

import I1.C۰۲۹۰m1;
import com.youdidking.nightlineng.data.local.ProfileDao;
import com.youdidking.nightlineng.data.local.ProfileEntity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w extends p۰۱۵e2.i implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f۳۲۹۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x f۳۲۹۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Iterator f۳۲۹۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۲۹۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ x f۳۲۹۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f۳۲۹۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Map f۳۳۰۰n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, List list, LinkedHashMap linkedHashMap, c2.d dVar) {
        super(1, dVar);
        this.f۳۲۹۸l = xVar;
        this.f۳۲۹۹m = list;
        this.f۳۳۰۰n = linkedHashMap;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(c2.d dVar) {
        return new w(this.f۳۲۹۸l, this.f۳۲۹۹m, (LinkedHashMap) this.f۳۳۰۰n, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((w) create((c2.d) obj)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:20:0x0065 A[PHI: r10
  0x0065: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:17:0x005d, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:14:0x0040->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x0046, please report this as an issue */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator it;
        Map map;
        ProfileEntity profileEntity;
        ProfileDao profileDao;
        String subscriptionId;
        String str;
        Long lastTcpPingMs;
        ProfileEntity profileEntity2;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۲۹۷k;
        x xVar = this.f۳۲۹۸l;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.f۳۲۹۶j;
                xVar = this.f۳۲۹۵i;
                map = this.f۳۲۹۴h;
                Y0.d.T(obj);
            }
            while (it.hasNext()) {
                C۰۲۹۰m1 r6 = (C۰۲۹۰m1) it.next();
                profileEntity = (ProfileEntity) map.get(r6.f۳۷۸۹a);
                profileDao = xVar.f۳۳۰۱a.profileDao();
                subscriptionId = r6.f۳۸۳۵x0;
                if (subscriptionId != null) {
                    str = subscriptionId;
                } else if (profileEntity != null) {
                    subscriptionId = profileEntity.getSubscriptionId();
                    str = subscriptionId;
                } else {
                    str = null;
                }
                if (profileEntity != null) {
                    lastTcpPingMs = profileEntity.getLastTcpPingMs();
                } else {
                    lastTcpPingMs = null;
                }
                profileEntity2 = new ProfileEntity(r6.f۳۷۸۹a, r6.f۳۷۹۱b, r6.f۳۷۹۳c, r6.f۳۷۹۵d, r6.f۳۷۹۷e, r6.f۳۷۹۹f, r6.f۳۸۰۱g, r6.f۳۸۰۳h, r6.f۳۸۰۵i, r6.f۳۸۰۷j, r6.f۳۸۰۹k, r6.f۳۸۱۱l, r6.f۳۸۱۳m, r6.f۳۸۱۵n, r6.f۳۸۱۷o, r6.f۳۸۱۹p, r6.f۳۸۲۰q, r6.f۳۸۲۲r, r6.f۳۸۲۴s, r6.f۳۸۲۶t, r6.f۳۸۲۸u, r6.f۳۸۳۰v, r6.f۳۸۳۲w, r6.f۳۸۳۴x, r6.f۳۸۳۶y, r6.f۳۸۳۷z, r6.f۳۷۶۵B, r6.C, r6.f۳۷۶۶D, r6.f۳۷۶۷E, r6.f۳۷۶۸F, r6.f۳۷۶۹G, r6.f۳۷۷۰H, r6.f۳۷۷۱I, r6.f۳۷۷۲J, r6.f۳۷۷۳K, r6.f۳۷۷۴L, r6.f۳۷۷۵M, r6.f۳۷۷۶N, r6.f۳۷۷۷O, r6.f۳۷۷۸P, r6.f۳۷۷۹Q, r6.f۳۷۸۰R, r6.f۳۷۸۱S, r6.f۳۷۸۲T, r6.f۳۷۸۳U, r6.f۳۷۸۴V, r6.f۳۷۸۵W, r6.f۳۷۸۶X, r6.f۳۷۸۷Y, r6.f۳۷۸۸Z, r6.f۳۷۹۰a0, r6.f۳۷۹۲b0, r6.f۳۷۹۴c0, r6.f۳۷۹۶d0, r6.f۳۷۹۸e0, r6.f۳۸۰۰f0, r6.f۳۸۰۲g0, r6.f۳۸۰۴h0, r6.f۳۸۰۶i0, r6.f۳۸۰۸j0, r6.f۳۸۱۰k0, r6.f۳۸۱۲l0, r6.f۳۸۱۴m0, r6.f۳۸۱۶n0, r6.f۳۸۱۸o0, r6.p0, r6.f۳۸۲۱q0, r6.f۳۸۲۳r0, r6.f۳۸۲۵s0, r6.f۳۸۲۷t0, r6.f۳۸۲۹u0, r6.f۳۸۳۱v0, r6.f۳۸۳۳w0, str, r6.f۳۷۶۴A, lastTcpPingMs, profileEntity != null ? profileEntity.getLastDelayMs() : null);
                this.f۳۲۹۴h = map;
                this.f۳۲۹۵i = xVar;
                this.f۳۲۹۶j = it;
                this.f۳۲۹۷k = 2;
                if (profileDao.upsert(profileEntity2, this) == aVar) {
                    return aVar;
                }
            }
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        ProfileDao profileDao2 = xVar.f۳۳۰۱a.profileDao();
        this.f۳۲۹۷k = 1;
        if (profileDao2.clearAll(this) == aVar) {
            return aVar;
        }
        it = this.f۳۲۹۹m.iterator();
        map = this.f۳۳۰۰n;
        while (it.hasNext()) {
            C۰۲۹۰m1 r7 = (C۰۲۹۰m1) it.next();
            profileEntity = (ProfileEntity) map.get(r7.f۳۷۸۹a);
            profileDao = xVar.f۳۳۰۱a.profileDao();
            subscriptionId = r7.f۳۸۳۵x0;
            if (subscriptionId != null) {
                str = subscriptionId;
            } else if (profileEntity != null) {
                subscriptionId = profileEntity.getSubscriptionId();
                str = subscriptionId;
            } else {
                str = null;
            }
            if (profileEntity != null) {
                lastTcpPingMs = profileEntity.getLastTcpPingMs();
            } else {
                lastTcpPingMs = null;
            }
            profileEntity2 = new ProfileEntity(r7.f۳۷۸۹a, r7.f۳۷۹۱b, r7.f۳۷۹۳c, r7.f۳۷۹۵d, r7.f۳۷۹۷e, r7.f۳۷۹۹f, r7.f۳۸۰۱g, r7.f۳۸۰۳h, r7.f۳۸۰۵i, r7.f۳۸۰۷j, r7.f۳۸۰۹k, r7.f۳۸۱۱l, r7.f۳۸۱۳m, r7.f۳۸۱۵n, r7.f۳۸۱۷o, r7.f۳۸۱۹p, r7.f۳۸۲۰q, r7.f۳۸۲۲r, r7.f۳۸۲۴s, r7.f۳۸۲۶t, r7.f۳۸۲۸u, r7.f۳۸۳۰v, r7.f۳۸۳۲w, r7.f۳۸۳۴x, r7.f۳۸۳۶y, r7.f۳۸۳۷z, r7.f۳۷۶۵B, r7.C, r7.f۳۷۶۶D, r7.f۳۷۶۷E, r7.f۳۷۶۸F, r7.f۳۷۶۹G, r7.f۳۷۷۰H, r7.f۳۷۷۱I, r7.f۳۷۷۲J, r7.f۳۷۷۳K, r7.f۳۷۷۴L, r7.f۳۷۷۵M, r7.f۳۷۷۶N, r7.f۳۷۷۷O, r7.f۳۷۷۸P, r7.f۳۷۷۹Q, r7.f۳۷۸۰R, r7.f۳۷۸۱S, r7.f۳۷۸۲T, r7.f۳۷۸۳U, r7.f۳۷۸۴V, r7.f۳۷۸۵W, r7.f۳۷۸۶X, r7.f۳۷۸۷Y, r7.f۳۷۸۸Z, r7.f۳۷۹۰a0, r7.f۳۷۹۲b0, r7.f۳۷۹۴c0, r7.f۳۷۹۶d0, r7.f۳۷۹۸e0, r7.f۳۸۰۰f0, r7.f۳۸۰۲g0, r7.f۳۸۰۴h0, r7.f۳۸۰۶i0, r7.f۳۸۰۸j0, r7.f۳۸۱۰k0, r7.f۳۸۱۲l0, r7.f۳۸۱۴m0, r7.f۳۸۱۶n0, r7.f۳۸۱۸o0, r7.p0, r7.f۳۸۲۱q0, r7.f۳۸۲۳r0, r7.f۳۸۲۵s0, r7.f۳۸۲۷t0, r7.f۳۸۲۹u0, r7.f۳۸۳۱v0, r7.f۳۸۳۳w0, str, r7.f۳۷۶۴A, lastTcpPingMs, profileEntity != null ? profileEntity.getLastDelayMs() : null);
            this.f۳۲۹۴h = map;
            this.f۳۲۹۵i = xVar;
            this.f۳۲۹۶j = it;
            this.f۳۲۹۷k = 2;
            if (profileDao.upsert(profileEntity2, this) == aVar) {
                return aVar;
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
