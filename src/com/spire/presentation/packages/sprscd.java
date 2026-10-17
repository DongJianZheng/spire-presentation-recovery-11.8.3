package com.spire.presentation.packages;


import com.spire.presentation.packages.spreds;
import com.spire.presentation.packages.sprel;
import com.spire.presentation.packages.sprim;
import com.spire.presentation.packages.sprjgba;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprrdd;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import java.math.BigInteger;

public class sprscd implements sprim {
   private int spr_u00AE_;
   private static final BigInteger spr_u00A9_ = BigInteger.valueOf(2147483647L);
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private final int spr_u2018_;
   private final spruc spr_u2020_;
   private boolean spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(2L);
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      if (!(sprel instanceof sprrdd)) {
         throw new IllegalArgumentException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Do|st=gdcx3ru=roth~x}i`=ttex}"));
      }

      sprrdd sprrdd = (sprrdd)sprel;
      this.spr_u2020_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(sprrdd.spr_u2535__uFE3B_/* $VF was: spr┵︻ */()));
      this.spr_u2031_ = sprrdd.spr_u253D__uFE34_/* $VF was: spr┽︴ */();
      int i;
      byte[] abyte = new byte[(i = sprrdd.spr_u2557__uFE3C_/* $VF was: spr╗︼ */()) / 8];
      boolean flag = true;
      this.spr_u201C_ = abyte;
      sprscd sprscd;
      if (sprrdd.spr_u250B__uFE34_/* $VF was: spr┋︴ */()) {
         BigInteger biginteger = spr_u203C_.pow(i).multiply(BigInteger.valueOf(this.spr_u2018_));
         this.spr_u201D_ = biginteger.compareTo(spr_u00A9_) == 1 ? Integer.MAX_VALUE : biginteger.intValue();
         sprscd = this;
      } else {
         sprscd = this;
         this.spr_u201D_ = Integer.MAX_VALUE;
      }

      sprscd.spr_u2019_ = sprrdd.spr_u252A_/* $VF was: spr┪ */();
      this.spr_u2026_ = sprrdd.spr_u250B__uFE34_/* $VF was: spr┋︴ */();
      this.spr_u00AE_ = 0;
   }

   public sprscd(spruc spruc) {
      this.spr_u2020_ = spruc;
      this.spr_u2018_ = spruc.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      byte[] abyte = new byte[this.spr_u2018_];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      int k;
      if ((k = this.spr_u00AE_ + j) >= 0 && k < this.spr_u201D_) {
         if (this.spr_u00AE_ % this.spr_u2018_ == 0) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
         }

         int l = j;
         int i1 = this.spr_u00AE_ % this.spr_u2018_;
         int j1 = Math.min(this.spr_u2018_ - this.spr_u00AE_ % this.spr_u2018_, l);
         System.arraycopy(this.spr_u00B6_, i1, abyte, i, j1);
         this.spr_u00AE_ += j1;
         l -= j1;
         i += j1;

         for (int k1 = l; k1 > 0; k1 = l) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
            j1 = Math.min(this.spr_u2018_, l);
            System.arraycopy(this.spr_u00B6_, 0, abyte, i, j1);
            this.spr_u00AE_ += j1;
            l -= j1;
            i += j1;
         }

         return j;
      } else {
         throw new sprjkd(
            new StringBuilder()
               .insert(0, spreds.spr_u2156__u201C_/* $VF was: spr⅖“ */("3_\u0002X\u0015D\u0004\n;n6i$xPG\u0011SPE\u001eF\t\n\u0012OP_\u0003O\u0014\n\u0016E\u0002\n"))
               .append(this.spr_u201D_)
               .append(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("=qdgx`"))
               .toString()
         );
      }
   }

   @Override
   public spruc spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2020_;
   }

   private /* synthetic */ void spr_u258C__uFE3C_() {
        sprscd sprscd2;
        if (this.spr_u00AE_ == 0) {
            sprscd sprscd3 = this;
            sprscd3.spr_u2020_.spr_u2449_(sprscd3.spr_u2019_, 0, this.spr_u2019_.length);
            sprscd2 = this;
        } else {
            sprscd sprscd4 = this;
            sprscd4.spr_u2020_.spr_u2449_(sprscd4.spr_u00B6_, 0, this.spr_u00B6_.length);
            sprscd2 = this;
        }
        if (sprscd2.spr_u2026_) {
            sprscd sprscd5 = this;
            int n = this.spr_u00AE_ / sprscd5.spr_u2018_ + 1;
            switch (sprscd5.spr_u201C_.length) {
                case 4: {
                    this.spr_u201C_[0] = (byte)(n >>> 24);
                }
                case 3: {
                    sprscd sprscd6 = this;
                    sprscd6.spr_u201C_[sprscd6.spr_u201C_.length - 3] = (byte)(n >>> 16);
                }
                case 2: {
                    sprscd sprscd7 = this;
                    sprscd7.spr_u201C_[sprscd7.spr_u201C_.length - 2] = (byte)(n >>> 8);
                }
                case 1: {
                    sprscd sprscd8 = this;
                    sprscd8.spr_u201C_[sprscd8.spr_u201C_.length - 1] = (byte)n;
                    break;
                }
                default: {
                    throw new IllegalStateException(spreds.spr_u2156__u201C_((String)"\u007f\u001eY\u0005Z\u0000E\u0002^\u0015NPY\u0019P\u0015\n\u001fLPI\u001f_\u001e^\u0015XPC"));
                }
            }
            this.spr_u2020_.spr_u2449_(this.spr_u201C_, 0, this.spr_u201C_.length);
        }
        sprscd sprscd9 = this;
        sprscd9.spr_u2020_.spr_u2449_(sprscd9.spr_u2031_, 0, this.spr_u2031_.length);
        sprscd sprscd10 = this;
        sprscd10.spr_u2020_.spr_u257E_(sprscd10.spr_u00B6_, 0);
    }
}
