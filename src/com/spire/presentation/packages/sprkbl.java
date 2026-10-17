package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfx;
import com.spire.presentation.packages.sprhno;
import com.spire.presentation.packages.spritk;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprut;
import com.spire.presentation.packages.sprzyo;
import java.math.BigInteger;

public class sprkbl implements sprfx {
   private byte[] spr_u00AE_;
   private int spr_u00A9_;
   private byte[] spr_u2019_;
   private boolean spr_u00B6_;
   private byte[] spr_u201C_;
   private final int spr_u2018_;
   private byte[] spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(2147483647L);
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(2L);
   private int spr_u201D_;
   private final spraq spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      int k;
      if ((k = this.spr_u00A9_ + j) >= 0 && k < this.spr_u201D_) {
         if (this.spr_u00A9_ % this.spr_u2018_ == 0) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
         }

         int l = j;
         int i1 = this.spr_u00A9_ % this.spr_u2018_;
         int j1 = Math.min(this.spr_u2018_ - this.spr_u00A9_ % this.spr_u2018_, l);
         System.arraycopy(this.spr_u2020_, i1, abyte, i, j1);
         this.spr_u00A9_ += j1;
         l -= j1;
         i += j1;

         for (int k1 = l; k1 > 0; k1 = l) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
            j1 = Math.min(this.spr_u2018_, l);
            System.arraycopy(this.spr_u2020_, 0, abyte, i, j1);
            this.spr_u00A9_ += j1;
            l -= j1;
            i += j1;
         }

         return j;
      } else {
         throw new sprddl(
            new StringBuilder()
               .insert(
                  0,
                  sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0006\u00017\u0006 \u001a1T\u000e0\u00037\u0011&e\u0019$\re\u001b+\u0018<T'\u0011e\u00016\u0011!T#\u001b7T"
                  )
               )
               .append(this.spr_u201D_)
               .append(sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e-W;K<"))
               .toString()
         );
      }
   }

   @Override
   public spraq spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_;
   }

   public sprkbl(spraq spraq) {
      this.spr_u2031_ = spraq;
      this.spr_u2018_ = spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      byte[] abyte = new byte[this.spr_u2018_];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (!(sprut instanceof spritk)) {
         throw new IllegalArgumentException(
            sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("#7\u001b+\u0013e\u0000<\u0004 T*\u0012e\u00157\u00130\u0019 \u001a1\u0007e\u0013,\u0002 \u001a")
         );
      }

      spritk spritk = (spritk)sprut;
      this.spr_u2031_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(spritk.spr_u2535__uFE3B_/* $VF was: spr┵︻ */()));
      this.spr_u2019_ = spritk.spr_u253D__uFE34_/* $VF was: spr┽︴ */();
      int i;
      byte[] abyte = new byte[(i = spritk.spr_u2557__uFE3C_/* $VF was: spr╗︼ */()) / 8];
      boolean flag = true;
      this.spr_u00AE_ = abyte;
      sprkbl sprkbl;
      if (spritk.spr_u250B__uFE34_/* $VF was: spr┋︴ */()) {
         BigInteger biginteger = spr_u203C_.pow(i).multiply(BigInteger.valueOf(this.spr_u2018_));
         this.spr_u201D_ = biginteger.compareTo(spr_u2026_) == 1 ? Integer.MAX_VALUE : biginteger.intValue();
         sprkbl = this;
      } else {
         sprkbl = this;
         this.spr_u201D_ = Integer.MAX_VALUE;
      }

      sprkbl.spr_u201C_ = spritk.spr_u252A_/* $VF was: spr┪ */();
      this.spr_u00B6_ = spritk.spr_u250B__uFE34_/* $VF was: spr┋︴ */();
      this.spr_u00A9_ = 0;
   }

   private /* synthetic */ void spr_u258C__uFE3C_() {
        sprkbl sprkbl2;
        if (this.spr_u00A9_ == 0) {
            sprkbl sprkbl3 = this;
            sprkbl3.spr_u2031_.spr_u2449_(sprkbl3.spr_u201C_, 0, this.spr_u201C_.length);
            sprkbl2 = this;
        } else {
            sprkbl sprkbl4 = this;
            sprkbl4.spr_u2031_.spr_u2449_(sprkbl4.spr_u2020_, 0, this.spr_u2020_.length);
            sprkbl2 = this;
        }
        if (sprkbl2.spr_u00B6_) {
            sprkbl sprkbl5 = this;
            int n = this.spr_u00A9_ / sprkbl5.spr_u2018_ + 1;
            switch (sprkbl5.spr_u00AE_.length) {
                case 4: {
                    this.spr_u00AE_[0] = (byte)(n >>> 24);
                }
                case 3: {
                    sprkbl sprkbl6 = this;
                    sprkbl6.spr_u00AE_[sprkbl6.spr_u00AE_.length - 3] = (byte)(n >>> 16);
                }
                case 2: {
                    sprkbl sprkbl7 = this;
                    sprkbl7.spr_u00AE_[sprkbl7.spr_u00AE_.length - 2] = (byte)(n >>> 8);
                }
                case 1: {
                    sprkbl sprkbl8 = this;
                    sprkbl8.spr_u00AE_[sprkbl8.spr_u00AE_.length - 1] = (byte)n;
                    break;
                }
                default: {
                    throw new IllegalStateException(sprzyo.spr_u2156__u201C_((String)"\u001a@<[?^ \\;K+\u000e<G5KoA)\u000e,A:@;K=\u000e&"));
                }
            }
            this.spr_u2031_.spr_u2449_(this.spr_u00AE_, 0, this.spr_u00AE_.length);
        }
        sprkbl sprkbl9 = this;
        sprkbl9.spr_u2031_.spr_u2449_(sprkbl9.spr_u2019_, 0, this.spr_u2019_.length);
        sprkbl sprkbl10 = this;
        sprkbl10.spr_u2031_.spr_u257E_(sprkbl10.spr_u2020_, 0);
    }
}
