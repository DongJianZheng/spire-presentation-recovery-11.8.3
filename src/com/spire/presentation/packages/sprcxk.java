/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprnkea;
import com.spire.presentation.packages.sprpgaa;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprvv;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprcxk
implements sprvv {
    private byte[] spr_u00B6_;
    private boolean spr_u201C_;
    private int spr_u2018_;
    private int spr_u2020_;
    private byte[] spr_u2026_;
    private int[] spr_u203C_;
    private int[] spr_u201D_;
    private byte[] spr_u2031_;

    private static /* synthetic */ int spr_u201D__u21A1_(int arg0) {
        return arg0 & 0x1FF;
    }

    private static /* synthetic */ int spr_u2507__u21A1_(int arg0) {
        return sprcxk.spr_u2550__u201D_(arg0, 7) ^ sprcxk.spr_u2550__u201D_(arg0, 18) ^ arg0 >>> 3;
    }

    public void spr_u2504_() {
        this.spr_u2523__u2013_();
    }

    public String spr_u2589_() {
        return sprpgaa.spr_u2156__u201C_((String)"-BH0W9");
    }

    private static /* synthetic */ int spr_u2550__u201D_(int arg0, int arg1) {
        return arg0 >>> arg1 | arg0 << -arg1;
    }

    private /* synthetic */ int spr_u2589__u06E9_() {
        int n;
        sprcxk sprcxk2;
        sprcxk sprcxk3 = this;
        int n2 = sprcxk.spr_u201D__u21A1_(sprcxk3.spr_u2020_);
        if (sprcxk3.spr_u2020_ < 512) {
            sprcxk sprcxk4 = this;
            sprcxk2 = sprcxk4;
            int n3 = n2;
            sprcxk sprcxk5 = this;
            sprcxk4.spr_u203C_[n3] = sprcxk4.spr_u203C_[n3] + sprcxk5.spr_u2326__u06E9_(this.spr_u203C_[sprcxk.spr_u201D__u21A1_(n2 - 3)], this.spr_u203C_[sprcxk.spr_u201D__u21A1_(n2 - 10)], sprcxk5.spr_u203C_[sprcxk.spr_u201D__u21A1_(n2 - 511)]);
            n = sprcxk4.spr_u250C__u21A1_(sprcxk4.spr_u203C_[sprcxk.spr_u201D__u21A1_(n2 - 12)]) ^ this.spr_u203C_[n2];
        } else {
            sprcxk sprcxk6 = this;
            sprcxk2 = sprcxk6;
            int n4 = n2;
            sprcxk sprcxk7 = this;
            sprcxk6.spr_u201D_[n4] = sprcxk6.spr_u201D_[n4] + sprcxk7.spr_u2328__u21A1_(this.spr_u201D_[sprcxk.spr_u201D__u21A1_(n2 - 3)], this.spr_u201D_[sprcxk.spr_u201D__u21A1_(n2 - 10)], sprcxk7.spr_u201D_[sprcxk.spr_u201D__u21A1_(n2 - 511)]);
            n = sprcxk6.spr_u25A8__u06E9_(sprcxk6.spr_u201D_[sprcxk.spr_u201D__u21A1_(n2 - 12)]) ^ this.spr_u201D_[n2];
        }
        sprcxk2.spr_u2020_ = sprcxk.spr_u2501__u21A1_(this.spr_u2020_ + 1);
        return n;
    }

    private /* synthetic */ byte spr_u2020__u21A1_() {
        int n;
        if (this.spr_u2018_ == 0) {
            sprcxk sprcxk2 = this;
            n = sprcxk2.spr_u2589__u06E9_();
            sprcxk2.spr_u00B6_[0] = (byte)(n & 0xFF);
            sprcxk2.spr_u00B6_[1] = (byte)((n >>= 8) & 0xFF);
            sprcxk2.spr_u00B6_[2] = (byte)((n >>= 8) & 0xFF);
            sprcxk2.spr_u00B6_[3] = (byte)((n >>= 8) & 0xFF);
        }
        sprcxk sprcxk3 = this;
        n = this.spr_u00B6_[sprcxk3.spr_u2018_];
        this.spr_u2018_ = sprcxk3.spr_u2018_ + 1 & 3;
        return (byte)n;
    }

    private /* synthetic */ void spr_u2523__u2013_() {
        int n;
        if (this.spr_u2026_.length != 16) {
            throw new IllegalArgumentException(sprnkea.spr_u2156__u201C_((String)"&l\u0017$\u0019a\u000b$\u001fq\u0001pRf\u0017$C6J$\u0010m\u0006wRh\u001dj\u0015"));
        }
        if (this.spr_u2031_.length != 16) {
            throw new IllegalArgumentException(sprpgaa.spr_u2156__u201C_((String)"1i\u0000!,WEl\u0010r\u0011!\u0007dE0W9Ec\fu\u0016!\tn\u000bf"));
        }
        this.spr_u2018_ = 0;
        this.spr_u2020_ = 0;
        int[] nArray = new int[1280];
        int n2 = n = 0;
        while (n2 < 16) {
            int n3 = n >> 2;
            int n4 = nArray[n3] | (this.spr_u2026_[n] & 0xFF) << 8 * (n & 3);
            nArray[n3] = n4;
            n2 = ++n;
        }
        System.arraycopy(nArray, 0, nArray, 4, 4);
        int n5 = n = 0;
        while (n5 < this.spr_u2031_.length && n < 16) {
            int n6 = (n >> 2) + 8;
            int n7 = nArray[n6] | (this.spr_u2031_[n] & 0xFF) << 8 * (n & 3);
            nArray[n6] = n7;
            n5 = ++n;
        }
        System.arraycopy(nArray, 8, nArray, 12, 4);
        int n8 = n = 16;
        while (n8 < 1280) {
            int n9 = n;
            int n10 = sprcxk.spr_u201D__u06E9_(nArray[n9 - 2]) + nArray[n - 7] + sprcxk.spr_u2507__u21A1_(nArray[n - 15]) + nArray[n - 16] + n;
            nArray[n9] = n10;
            n8 = ++n;
        }
        System.arraycopy(nArray, 256, this.spr_u203C_, 0, 512);
        System.arraycopy(nArray, 768, this.spr_u201D_, 0, 512);
        int n11 = n = 0;
        while (n11 < 512) {
            this.spr_u203C_[n++] = this.spr_u2589__u06E9_();
            n11 = n;
        }
        int n12 = n = 0;
        while (n12 < 512) {
            this.spr_u201D_[n++] = this.spr_u2589__u06E9_();
            n12 = n;
        }
        this.spr_u2020_ = 0;
    }

    private /* synthetic */ int spr_u250C__u21A1_(int arg0) {
        return this.spr_u201D_[arg0 & 0xFF] + this.spr_u201D_[(arg0 >> 16 & 0xFF) + 256];
    }

    private /* synthetic */ int spr_u2326__u06E9_(int arg0, int arg1, int arg2) {
        return (sprcxk.spr_u2550__u201D_(arg0, 10) ^ sprcxk.spr_u2550__u201D_(arg2, 23)) + sprcxk.spr_u2550__u201D_(arg1, 8);
    }

    private /* synthetic */ int spr_u25A8__u06E9_(int arg0) {
        return this.spr_u203C_[arg0 & 0xFF] + this.spr_u203C_[(arg0 >> 16 & 0xFF) + 256];
    }

    private static /* synthetic */ int spr_u201D__u06E9_(int arg0) {
        return sprcxk.spr_u2550__u201D_(arg0, 17) ^ sprcxk.spr_u2550__u201D_(arg0, 19) ^ arg0 >>> 10;
    }

    private /* synthetic */ int spr_u2328__u21A1_(int arg0, int arg1, int arg2) {
        return (sprcxk.spr_u00AE__u2021_(arg0, 10) ^ sprcxk.spr_u00AE__u2021_(arg2, 23)) + sprcxk.spr_u00AE__u2021_(arg1, 8);
    }

    public void spr_u25A8__uFEFF__u2014_(boolean arg0, sprbj arg1) throws IllegalArgumentException {
        if (!(arg1 instanceof sprkpk)) {
            throw new IllegalArgumentException(sprnkea.spr_u2156__u201C_((String)"j\u001d$;RRt\u0013w\u0001a\u0016"));
        }
        this.spr_u2031_ = ((sprkpk)arg1).spr_u252A_();
        sprbj sprbj2 = ((sprkpk)arg1).spr_u25D1_();
        if (!(sprbj2 instanceof sprtpk)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprpgaa.spr_u2156__u201C_((String)"H\u000bw\u0004m\feEq\u0004s\u0004l\u0000u\u0000sEq\u0004r\u0016d\u0001!\u0011nEI&0W9Eh\u000bh\u0011!H!")).append(arg1.getClass().getName()).toString());
        }
        this.spr_u2026_ = ((sprtpk)sprbj2).spr_u2447_();
        this.spr_u2523__u2013_();
        sprybl.spr_u322C__u20DD__u246B_((sprxq)new sprfdl(this.spr_u2589_(), 128, (Object)arg1, sprlrk.spr_u251C__u2446_((boolean)arg0)));
        this.spr_u201C_ = true;
    }

    private static /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
        return arg0 << arg1 | arg0 >>> -arg1;
    }

    private static /* synthetic */ int spr_u2501__u21A1_(int arg0) {
        return arg0 & 0x3FF;
    }

    public int spr_u257E__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) throws sprddl {
        int n;
        if (!this.spr_u201C_) {
            throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprnkea.spr_u2156__u201C_((String)"$\u001ck\u0006$\u001bj\u001bp\u001be\u001em\u0001a\u0016")).toString());
        }
        if (arg1 + arg2 > arg0.length) {
            throw new sprddl(sprpgaa.spr_u2156__u201C_((String)"\fo\u0015t\u0011!\u0007t\u0003g\u0000sEu\nnEr\rn\u0017u"));
        }
        if (arg4 + arg2 > arg3.length) {
            throw new sprwjl(sprnkea.spr_u2156__u201C_((String)"\u001dq\u0006t\u0007pRf\u0007b\u0014a\u0000$\u0006k\u001d$\u0001l\u001dv\u0006"));
        }
        int n2 = n = 0;
        while (n2 < arg2) {
            int n3 = arg4 + n;
            byte by = (byte)(arg0[arg1 + n] ^ this.spr_u2020__u21A1_());
            arg3[n3] = by;
            n2 = ++n;
        }
        return arg2;
    }

    public byte spr_u2536_(byte arg0) {
        return (byte)(arg0 ^ this.spr_u2020__u21A1_());
    }

    public sprcxk() {
        sprcxk sprcxk2 = this;
        sprcxk sprcxk3 = this;
        this.spr_u203C_ = new int[512];
        sprcxk3.spr_u201D_ = new int[512];
        sprcxk3.spr_u2020_ = 0;
        sprcxk2.spr_u00B6_ = new byte[4];
        sprcxk2.spr_u2018_ = 0;
    }
}

