package H1;

import I1.C۰۲۹۰m1;
import com.youdidking.nightlineng.data.local.NightLineDatabase;
import com.youdidking.nightlineng.data.local.ProfileDao;
import com.youdidking.nightlineng.data.local.ProfileEntity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NightLineDatabase f۳۳۰۱a;

    public x(NightLineDatabase nightLineDatabase) {
        p۰۴۵m2.j.f(nightLineDatabase, "database");
        this.f۳۳۰۱a = nightLineDatabase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable a(c2.d dVar) throws Throwable {
        u uVar;
        if (dVar instanceof u) {
            uVar = (u) dVar;
            int i3 = uVar.f۳۲۸۸j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uVar.f۳۲۸۸j = i3 - Integer.MIN_VALUE;
            } else {
                uVar = new u(this, dVar);
            }
        } else {
            uVar = new u(this, dVar);
        }
        Object allOnce = uVar.f۳۲۸۶h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = uVar.f۳۲۸۸j;
        if (i4 == 0) {
            Y0.d.T(allOnce);
            ProfileDao profileDao = this.f۳۳۰۱a.profileDao();
            uVar.f۳۲۸۸j = 1;
            allOnce = profileDao.getAllOnce(uVar);
            if (allOnce == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(allOnce);
        }
        Iterable<ProfileEntity> iterable = (Iterable) allOnce;
        ArrayList arrayList = new ArrayList(Z1.p.W(iterable));
        for (ProfileEntity profileEntity : iterable) {
            p۰۴۵m2.j.f(profileEntity, "<this>");
            arrayList.add(new C۰۲۹۰m1(profileEntity.getId(), profileEntity.getName(), profileEntity.getProtocol(), profileEntity.getServerAddress(), profileEntity.getServerPort(), profileEntity.getSecret(), profileEntity.getTransport(), profileEntity.getPath(), profileEntity.getHost(), profileEntity.getSni(), profileEntity.getSecurity(), profileEntity.getRealityPublicKey(), profileEntity.getRealityShortId(), profileEntity.getSpiderX(), profileEntity.getFlow(), profileEntity.getFingerprint(), profileEntity.getAlpn(), profileEntity.getCipherSuites(), profileEntity.getCurvePreferences(), profileEntity.getEnableSessionResumption(), profileEntity.getTcpUserTimeout(), profileEntity.getEchConfigList(), profileEntity.getTargetStrategy(), profileEntity.getSsMethod(), profileEntity.getTuicPassword(), profileEntity.getUsername(), profileEntity.getRawConfigJson(), profileEntity.getWgPrivateKey(), profileEntity.getWgPeerPublicKey(), profileEntity.getWgLocalAddress(), profileEntity.getWgReserved(), profileEntity.getAwgEnabled(), profileEntity.getAwgJc(), profileEntity.getAwgJmin(), profileEntity.getAwgJmax(), profileEntity.getAwgS1(), profileEntity.getAwgS2(), profileEntity.getAwgH1(), profileEntity.getAwgH2(), profileEntity.getAwgH3(), profileEntity.getAwgH4(), profileEntity.getAlanMethod(), profileEntity.getAlanStride(), profileEntity.getAetherProtocol(), profileEntity.getAetherTransport(), profileEntity.getAetherEndpointOuter(), profileEntity.getAetherEndpointInner(), profileEntity.getAetherScanMode(), profileEntity.getAetherObfuscation(), profileEntity.getAetherFingerprint(), profileEntity.getAetherMasqueSni(), profileEntity.getAetherFragment(), profileEntity.getAetherFragmentSize(), profileEntity.getAetherFragmentDelay(), profileEntity.getAetherEch(), profileEntity.getAetherEchDns(), profileEntity.getAetherEchDomain(), profileEntity.getAetherIpVersion(), profileEntity.getAetherDns(), profileEntity.getAetherExitLoc(), profileEntity.getAetherExitNodeName(), profileEntity.getAetherListenPort(), profileEntity.getAetherCommand(), profileEntity.getAetherPsiphon(), profileEntity.getAetherPsiphonMode(), profileEntity.getAetherPsiphonCdnSets(), profileEntity.getAetherPsiphonCdnIps(), profileEntity.getAetherPsiphonCdnSni(), profileEntity.getAetherPsiphonRegion(), profileEntity.getAetherPsiphonBundledList(), profileEntity.getAetherTor(), profileEntity.getAetherTorBridges(), profileEntity.getAetherTorBridgeLines(), profileEntity.getAetherTorRelays(), profileEntity.getMtu(), profileEntity.getSubscriptionId()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, c2.d dVar) throws Throwable {
        v vVar;
        x xVar;
        Object objS;
        if (dVar instanceof v) {
            vVar = (v) dVar;
            int i3 = vVar.f۳۲۹۳l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vVar.f۳۲۹۳l = i3 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, dVar);
            }
        } else {
            vVar = new v(this, dVar);
        }
        Object allOnce = vVar.f۳۲۹۱j;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = vVar.f۳۲۹۳l;
        if (i4 != 0) {
            if (i4 == 1) {
                list = vVar.f۳۲۹۰i;
                xVar = vVar.f۳۲۸۹h;
                Y0.d.T(allOnce);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(allOnce);
            }
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(allOnce);
        ProfileDao profileDao = this.f۳۳۰۱a.profileDao();
        vVar.f۳۲۸۹h = this;
        vVar.f۳۲۹۰i = list;
        vVar.f۳۲۹۳l = 1;
        allOnce = profileDao.getAllOnce(vVar);
        if (allOnce == aVar) {
            return aVar;
        }
        xVar = this;
        Iterable iterable = (Iterable) allOnce;
        int iR = Z1.D.R(Z1.p.W(iterable));
        if (iR < 16) {
            iR = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iR);
        for (Object obj : iterable) {
            linkedHashMap.put(((ProfileEntity) obj).getId(), obj);
        }
        NightLineDatabase nightLineDatabase = xVar.f۳۳۰۱a;
        w wVar = new w(xVar, list, linkedHashMap, null);
        vVar.f۳۲۸۹h = null;
        vVar.f۳۲۹۰i = null;
        vVar.f۳۲۹۳l = 2;
        androidx.room.x xVar2 = new androidx.room.x(nightLineDatabase, wVar, null);
        androidx.room.D d3 = (androidx.room.D) vVar.getContext().O(androidx.room.D.f۷۵۳۵j);
        c2.f fVar = d3 != null ? d3.f۷۵۳۶h : null;
        if (fVar != null) {
            objS = AbstractC۰۸۸۳z.z(fVar, xVar2, vVar);
        } else {
            c2.i context = vVar.getContext();
            C۰۸۶۵g r3 = new C۰۸۶۵g(1, X.k.C(vVar));
            r3.t();
            try {
                nightLineDatabase.getTransactionExecutor().execute(new androidx.room.w(context, r3, nightLineDatabase, xVar2));
            } catch (RejectedExecutionException e3) {
                r3.q(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e3));
            }
            objS = r3.s();
            p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
        }
        if (objS == aVar) {
            return aVar;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
