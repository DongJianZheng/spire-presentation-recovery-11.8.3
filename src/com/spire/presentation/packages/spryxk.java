package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfx;
import com.spire.presentation.packages.sprhna;
import com.spire.presentation.packages.sprpsd;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprut;
import com.spire.presentation.packages.spryuk;
import java.math.BigInteger;

public class spryxk implements sprfx {
   private final spraq spr_u00AE_;
   private final int spr_u00A9_;
   private static final BigInteger spr_u2019_ = BigInteger.valueOf(2L);
   private int spr_u00B6_;
   private boolean spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(2147483647L);
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      int k;
      if ((k = this.spr_u00B6_ + j) >= 0 && k < this.spr_u2020_) {
         if (this.spr_u00B6_ % this.spr_u00A9_ == 0) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
         }

         int l = j;
         int i1 = this.spr_u00B6_ % this.spr_u00A9_;
         int j1 = Math.min(this.spr_u00A9_ - this.spr_u00B6_ % this.spr_u00A9_, l);
         System.arraycopy(this.spr_u2026_, i1, abyte, i, j1);
         this.spr_u00B6_ += j1;
         l -= j1;
         i += j1;

         for (int k1 = l; k1 > 0; k1 = l) {
            this.spr_u258C__uFE3C_/* $VF was: spr▌︼ */();
            j1 = Math.min(this.spr_u00A9_, l);
            System.arraycopy(this.spr_u2026_, 0, abyte, i, j1);
            this.spr_u00B6_ += j1;
            l -= j1;
            i += j1;
         }

         return j;
      } else {
         throw new sprddl(
            new StringBuilder()
               .insert(0, sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bG*@=\\,\u0012\u0013v\u001eq\f`x_9Kx]6^!\u0012:WxG+W<\u0012>]*\u0012"))
               .append(this.spr_u2020_)
               .append(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u001aj\fv\u000b"))
               .toString()
         );
      }
   }

   @Override
   public spraq spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u00AE_;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (!(sprut instanceof spryuk)) {
         throw new IllegalArgumentException(sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("e*]6UxF!B=\u00127TxS*U-_=\\,AxU1D=\\"));
      }

      spryuk spryuk = (spryuk)sprut;
      this.spr_u00AE_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(spryuk.spr_u2535__uFE3B_/* $VF was: spr┵︻ */()));
      this.spr_u2018_ = spryuk.spr_u253D__uFE34_/* $VF was: spr┽︴ */();
      int i;
      byte[] abyte = new byte[(i = spryuk.spr_u2557__uFE3C_/* $VF was: spr╗︼ */()) / 8];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      spryxk spryxk;
      if (spryuk.spr_u250B__uFE34_/* $VF was: spr┋︴ */()) {
         BigInteger biginteger = spr_u2019_.pow(i).multiply(BigInteger.valueOf(this.spr_u00A9_));
         this.spr_u2020_ = biginteger.compareTo(spr_u203C_) == 1 ? Integer.MAX_VALUE : biginteger.intValue();
         spryxk = this;
      } else {
         spryxk = this;
         this.spr_u2020_ = Integer.MAX_VALUE;
      }

      spryxk.spr_u201C_ = spryuk.spr_u250B__uFE34_/* $VF was: spr┋︴ */();
      this.spr_u00B6_ = 0;
   }

   public spryxk(spraq spraq) {
      this.spr_u00AE_ = spraq;
      this.spr_u00A9_ = spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
      byte[] abyte1 = new byte[this.spr_u00A9_];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[this.spr_u00A9_];
      boolean flag = true;
      this.spr_u2026_ = abyte;
   }

   private /* synthetic */ void spr_u258C__uFE3C_() {
        spryxk spryxk2;
        if (this.spr_u00B6_ == 0) {
            spryxk spryxk3 = this;
            spryxk3.spr_u00AE_.spr_u2449_(spryxk3.spr_u2018_, 0, this.spr_u2018_.length);
            spryxk spryxk4 = this;
            spryxk2 = spryxk4;
            this.spr_u00AE_.spr_u257E_(spryxk4.spr_u201D_, 0);
        } else {
            spryxk spryxk5 = this;
            spryxk5.spr_u00AE_.spr_u2449_(spryxk5.spr_u201D_, 0, this.spr_u201D_.length);
            spryxk spryxk6 = this;
            spryxk2 = spryxk6;
            this.spr_u00AE_.spr_u257E_(spryxk6.spr_u201D_, 0);
        }
        spryxk2.spr_u00AE_.spr_u2449_(this.spr_u201D_, 0, this.spr_u201D_.length);
        if (this.spr_u201C_) {
            spryxk spryxk7 = this;
            int n = this.spr_u00B6_ / spryxk7.spr_u00A9_ + 1;
            switch (spryxk7.spr_u2031_.length) {
                case 4: {
                    this.spr_u2031_[0] = (byte)(n >>> 24);
                }
                case 3: {
                    spryxk spryxk8 = this;
                    spryxk8.spr_u2031_[spryxk8.spr_u2031_.length - 3] = (byte)(n >>> 16);
                }
                case 2: {
                    spryxk spryxk9 = this;
                    spryxk9.spr_u2031_[spryxk9.spr_u2031_.length - 2] = (byte)(n >>> 8);
                }
                case 1: {
                    spryxk spryxk10 = this;
                    spryxk10.spr_u2031_[spryxk10.spr_u2031_.length - 1] = (byte)n;
                    break;
                }
                default: {
                    throw new IllegalStateException(sprhna.spr_u2156__u201C_((String)"-}\u000bf\bc\u0017a\fv\u001c3\u000bz\u0002vX|\u001e3\u001b|\r}\fv\n3\u0011"));
                }
            }
            this.spr_u00AE_.spr_u2449_(this.spr_u2031_, 0, this.spr_u2031_.length);
        }
        spryxk spryxk11 = this;
        spryxk11.spr_u00AE_.spr_u2449_(spryxk11.spr_u2018_, 0, this.spr_u2018_.length);
        spryxk spryxk12 = this;
        spryxk12.spr_u00AE_.spr_u257E_(spryxk12.spr_u2026_, 0);
    }
}
