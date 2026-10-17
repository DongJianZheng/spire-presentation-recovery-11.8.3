package com.spire.presentation.packages;


import com.spire.presentation.packages.sprel;
import com.spire.presentation.packages.sprim;
import com.spire.presentation.packages.sprjhd;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprltq;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.spryez;
import java.math.BigInteger;

public class spruhd implements sprim {
   private int spr_u00A9_;
   private byte[] spr_u2019_;
   private int spr_u00B6_;
   private byte[] spr_u201C_;
   private static final BigInteger spr_u2018_ = BigInteger.valueOf(2L);
   private byte[] spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(2147483647L);
   private final int spr_u203C_;
   private byte[] spr_u201D_;
   private final spruc spr_u2031_;

   public spruhd(spruc spruc) {
      this.spr_u2031_ = spruc;
      this.spr_u203C_ = spruc.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      byte[] abyte = new byte[this.spr_u203C_];
      boolean flag = true;
      this.spr_u201C_ = abyte;
   }

   @Override
   public spruc spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      if (!(sprel instanceof sprjhd)) {
         throw new IllegalArgumentException(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("CO{Ss\u001d`DdX4Rr\u001duOsHyXzIg\u001dsTbXz"));
      }

      sprjhd sprjhdx;
      sprjhd sprjhdx__local37_14 = sprjhdx = (sprjhd)sprel;
      this.spr_u2031_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(sprjhdx__local37_14.spr_u2535__uFE3B_/* $VF was: spr┵︻ */()));
      this.spr_u201D_ = sprjhdx__local37_14.spr_u215D__uFE3C_/* $VF was: spr⅝︼ */();
      this.spr_u2020_ = sprjhdx__local37_14.spr_u2580__uFE3C_/* $VF was: spr▀︼ */();
      int i;
      byte[] abyte = new byte[(i = sprjhdx__local37_14.spr_u2557__uFE3C_/* $VF was: spr╗︼ */()) / 8];
      boolean flag = true;
      this.spr_u2019_ = abyte;
      BigInteger biginteger;
      this.spr_u00B6_ = (biginteger = spr_u2018_.pow(i).multiply(BigInteger.valueOf(this.spr_u203C_))).compareTo(spr_u2026_) == 1 ? Integer.MAX_VALUE : biginteger.intValue();
      this.spr_u00A9_ = 0;
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      int k;
      if ((k = this.spr_u00A9_ + j) >= 0 && k < this.spr_u00B6_) {
         if (this.spr_u00A9_ % this.spr_u203C_ == 0) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
         }

         int l = j;
         int i1 = this.spr_u00A9_ % this.spr_u203C_;
         int j1 = Math.min(this.spr_u203C_ - this.spr_u00A9_ % this.spr_u203C_, l);
         System.arraycopy(this.spr_u201C_, i1, abyte, i, j1);
         this.spr_u00A9_ += j1;
         l -= j1;
         i += j1;

         for (int k1 = l; k1 > 0; k1 = l) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
            j1 = Math.min(this.spr_u203C_, l);
            System.arraycopy(this.spr_u201C_, 0, abyte, i, j1);
            this.spr_u00A9_ += j1;
            l -= j1;
            i += j1;
         }

         return j;
      } else {
         throw new sprjkd(
            new StringBuilder()
               .insert(0, spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("~aOfXzI4vP{WiF\u001dy\\m\u001d{SxD4_q\u001daNqY4[{O4"))
               .append(this.spr_u00B6_)
               .append(sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0001\u0018\u0017\u0004\u0010"))
               .toString()
         );
      }
   }

   private /* synthetic */ void spr_u258C__uFE3C_() {
        spruhd spruhd2 = this;
        int n = this.spr_u00A9_ / spruhd2.spr_u203C_ + 1;
        switch (spruhd2.spr_u2019_.length) {
            case 4: {
                this.spr_u2019_[0] = (byte)(n >>> 24);
            }
            case 3: {
                spruhd spruhd3 = this;
                spruhd3.spr_u2019_[spruhd3.spr_u2019_.length - 3] = (byte)(n >>> 16);
            }
            case 2: {
                spruhd spruhd4 = this;
                spruhd4.spr_u2019_[spruhd4.spr_u2019_.length - 2] = (byte)(n >>> 8);
            }
            case 1: {
                spruhd spruhd5 = this;
                spruhd5.spr_u2019_[spruhd5.spr_u2019_.length - 1] = (byte)n;
                break;
            }
            default: {
                throw new IllegalStateException(sprltq.spr_u2156__u201C_((String)"6\u000f\u0010\u0014\u0013\u0011\f\u0013\u0017\u0004\u0007A\u0010\b\u0019\u0004C\u000e\u0005A\u0000\u000e\u0016\u000f\u0017\u0004\u0011A\n"));
            }
        }
        this.spr_u2031_.spr_u2449_(this.spr_u201D_, 0, this.spr_u201D_.length);
        spruhd spruhd6 = this;
        spruhd6.spr_u2031_.spr_u2449_(spruhd6.spr_u2019_, 0, this.spr_u2019_.length);
        spruhd spruhd7 = this;
        spruhd7.spr_u2031_.spr_u2449_(spruhd7.spr_u2020_, 0, this.spr_u2020_.length);
        spruhd spruhd8 = this;
        spruhd8.spr_u2031_.spr_u257E_(spruhd8.spr_u201C_, 0);
    }
}
