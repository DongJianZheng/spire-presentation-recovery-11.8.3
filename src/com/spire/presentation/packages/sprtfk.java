/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfe;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprjp;
import com.spire.presentation.packages.sprlsh;
import com.spire.presentation.packages.sprmuk;
import com.spire.presentation.packages.sprmvh;
import com.spire.presentation.packages.sprnzk;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprsmk;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.sprzph;
import com.spire.presentation.packages.sprzuk;
import java.math.BigInteger;
import java.security.SecureRandom;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprtfk
implements sprjp {
    private SecureRandom spr_u203C_;
    private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
    private sprmuk spr_u2031_;

    public BigInteger spr_u252D__u2013_() {
        return this.spr_u2031_.spr_u25D1_().spr_u2444__u00AC_();
    }

    private static /* synthetic */ sprlsh spr_u2532__u2446_(sprgxh arg0, byte[] arg1) {
        byte[] byArray = sproze.spr_u222D__u201D_((byte[])arg1);
        sprgxh sprgxh2 = arg0;
        sprgxh sprgxh3 = arg0;
        return sprgxh3.spr_u2158__u2042_(sprtfk.spr_u2501__uFE34_(new BigInteger(1, byArray), sprgxh3.spr_u2588_()));
    }

    public BigInteger[] spr_u2476_(byte[] arg0) {
        BigInteger bigInteger;
        sprlsh sprlsh2;
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        sprlsh sprlsh3;
        sprqxk sprqxk2 = this.spr_u2031_.spr_u25D1_();
        sprgxh sprgxh2 = sprqxk2.spr_u00AC__u203C_();
        sprlsh sprlsh4 = sprtfk.spr_u2532__u2446_(sprgxh2, arg0);
        if (sprlsh4.spr_u21AE_()) {
            sprlsh4 = sprgxh2.spr_u2158__u2042_(spr_u201D_);
        }
        BigInteger bigInteger4 = sprqxk2.spr_u2444__u00AC_();
        BigInteger bigInteger5 = ((sprzuk)this.spr_u2031_).spr_u2026__uFEFF__u2014_();
        sprfe sprfe2 = this.spr_u257D__uFE34_();
        do {
            bigInteger3 = sprtfk.spr_u2555__uFE34_(bigInteger4, this.spr_u203C_);
        } while ((sprlsh3 = sprfe2.spr_u2545__u2013_(sprqxk2.spr_u2584__u2020_(), bigInteger3).spr_u253D__u203C_().spr_u25A8__u203B_()).spr_u21AE_() || (bigInteger2 = sprtfk.spr_u2501__uFE34_((sprlsh2 = sprlsh4.spr_u244A__u233C_(sprlsh3)).spr_u2158__u203C_(), bigInteger4.bitLength() - 1)).signum() == 0 || (bigInteger = bigInteger2.multiply(bigInteger5).add(bigInteger3).mod(bigInteger4)).signum() == 0);
        BigInteger[] bigIntegerArray = new BigInteger[2];
        bigIntegerArray[0] = bigInteger2;
        bigIntegerArray[1] = bigInteger;
        return bigIntegerArray;
    }

    private static /* synthetic */ BigInteger spr_u2555__uFE34_(BigInteger arg0, SecureRandom arg1) {
        return sprhdf.spr_u203B__u222D_((int)(arg0.bitLength() - 1), (SecureRandom)arg1);
    }

    private static /* synthetic */ BigInteger spr_u2501__uFE34_(BigInteger arg0, int arg1) {
        if (arg0.bitLength() > arg1) {
            arg0 = arg0.mod(spr_u201D_.shiftLeft(arg1));
        }
        return arg0;
    }

    public boolean spr_u252E_(byte[] arg0, BigInteger arg1, BigInteger arg2) {
        spreuh spreuh2;
        if (arg1.signum() <= 0 || arg2.signum() <= 0) {
            return false;
        }
        sprqxk sprqxk2 = this.spr_u2031_.spr_u25D1_();
        BigInteger bigInteger = sprqxk2.spr_u2444__u00AC_();
        if (arg1.compareTo(bigInteger) >= 0 || arg2.compareTo(bigInteger) >= 0) {
            return false;
        }
        sprgxh sprgxh2 = sprqxk2.spr_u00AC__u203C_();
        sprlsh sprlsh2 = sprtfk.spr_u2532__u2446_(sprgxh2, arg0);
        if (sprlsh2.spr_u21AE_()) {
            sprlsh2 = sprgxh2.spr_u2158__u2042_(spr_u201D_);
        }
        if ((spreuh2 = sprmvh.spr_u2159__u233B_((spreuh)sprqxk2.spr_u2584__u2020_(), (BigInteger)arg2, (spreuh)((sprnzk)this.spr_u2031_).spr_u322C__u20DD_(), (BigInteger)arg1).spr_u253D__u203C_()).spr_uFE3C__u203C_()) {
            return false;
        }
        sprlsh sprlsh3 = sprlsh2.spr_u244A__u233C_(spreuh2.spr_u25A8__u203B_());
        return sprtfk.spr_u2501__uFE34_(sprlsh3.spr_u2158__u203C_(), bigInteger.bitLength() - 1).compareTo(arg1) == 0;
    }

    public sprfe spr_u257D__uFE34_() {
        return new sprzph();
    }

    public void spr_u25A8__uFEFF__u2014_(boolean arg0, sprbj arg1) {
        if (arg0) {
            sprtfk sprtfk2;
            if (arg1 instanceof sprbgk) {
                sprbgk sprbgk2 = (sprbgk)arg1;
                sprtfk2 = this;
                this.spr_u203C_ = sprbgk2.spr_u257D__u2046_();
                arg1 = sprbgk2.spr_u25D1_();
            } else {
                sprtfk2 = this;
                this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_();
            }
            sprtfk2.spr_u2031_ = (sprzuk)arg1;
        } else {
            this.spr_u2031_ = (sprnzk)arg1;
        }
        sprybl.spr_u322C__u20DD__u246B_((sprxq)sprsmk.spr_u215A__u2444_((String)"DSTU4145", (sprmuk)this.spr_u2031_, (boolean)arg0));
    }
}

