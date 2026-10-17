package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprveb implements sprc {
   private SecureRandom spr_u2019_;
   private sprlc spr_u00B6_;
   private int spr_u201C_;
   private static final String spr_u2018_ = "SHA1PRNG";
   public static final String spr_u2020_ = "1.3.6.1.4.1.8301.3.1.3.4.2.3";
   private int spr_u2026_;
   public sprcza spr_u203C_;
   public static final byte[] spr_u201D_ = sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\"6p#f#v#p+k(g\"\"6w$n/afa)l5v'l2").getBytes();
   private int spr_u2031_;

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws Exception {
      int i = this.spr_u201C_ >> 3;
      if (abyte.length < i) {
         throw new Exception(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@'ffR'f\"k(e|\"\u0005k6j#p2g>vfv)mfq.m4vh"));
      }

      int j = this.spr_u00B6_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      int k = this.spr_u2031_ >> 3;
      int l;
      byte[] abyte1;
      byte[] abyte2;
      sprveb sprveb;
      if ((l = abyte.length - i) > 0) {
         byte[][] abyte14 = sprnta.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte, l);
         abyte1 = abyte14[0];
         abyte2 = abyte14[1];
         sprveb = this;
      } else {
         byte[] abyte11 = new byte[0];
         boolean flag = true;
         abyte1 = abyte11;
         abyte2 = abyte;
         sprveb = this;
      }

      sprsma sprsmax = sprsma.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(sprveb.spr_u201C_, abyte2);
      sprsma[] asprsma = sprdab.spr_u2102__u2046_/* $VF was: sprℂ⁆ */((sprlhb)this.spr_u203C_, sprsmax);
      byte[] abyte3 = asprsma[0].spr_u2018_/* $VF was: spr‘ */();
      sprsma sprsmax__local45_14 = asprsma[1];
      if (abyte3.length > k) {
         abyte3 = sprnta.spr_u2528__u2046_/* $VF was: spr┨⁆ */(abyte3, 0, k);
      }

      byte[] abyte4 = sprtgb.spr_u203C__u203B_/* $VF was: spr‼※ */(this.spr_u201C_, this.spr_u2026_, sprsmax__local45_14);
      byte[] abyte5;
      int i1 = (abyte5 = sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1, abyte4), abyte3)).length - j;
      byte[][] abyte12 = sprnta.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte5, j);
      byte[] abyte6 = abyte12[0];
      byte[] abyte7 = abyte12[1];
      byte[] abyte15 = new byte[this.spr_u00B6_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte8 = abyte15;
      this.spr_u00B6_.spr_u2449_/* $VF was: spr⑉ */(abyte7, 0, abyte7.length);
      this.spr_u00B6_.spr_u257E_/* $VF was: spr╾ */(abyte8, 0);
      int j1 = j - 1;

      for (int l1 = j1; l1 >= 0; l1 = j1) {
         int j2 = j1;
         byte b0 = (byte)(abyte8[j1] ^ abyte6[j1]);
         j1--;
         abyte8[j2] = b0;
      }

      sprbwc sprbwc = new sprbwc(new sprlid());
      sprbwc.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte8);
      abyte15 = new byte[i1];
      flag1 = true;
      byte[] abyte9 = abyte15;
      sprbwc.spr_u2120_/* $VF was: spr℠ */(abyte15);

      int k1;
      for (int i2 = k1 = i1 - 1; i2 >= 0; i2 = k1) {
         int k2 = k1;
         byte b1 = (byte)(abyte9[k1] ^ abyte7[k1]);
         k1--;
         abyte9[k2] = b1;
      }

      if (abyte9.length < i1) {
         throw new Exception(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003-%l\u0011-%((\"&va%/:  ((a/(<))38$45"));
      } else {
         byte[][] abyte13 = sprnta.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte9, i1 - spr_u201D_.length);
         byte[] abyte10 = abyte13[0];
         if (!sprnta.spr_u2154__u2020_/* $VF was: spr⅔† */(abyte13[1], spr_u201D_)) {
            throw new Exception(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004c\"\"\u0016c\"f/l!8fk(t'n/ffa/r.g4v#z2"));
         } else {
            return abyte10;
         }
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local103_20 = spraedx = (spraed)sprt;
            this.spr_u2019_ = spraedx__local103_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u203C_ = (sprzcb)spraedx__local103_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u251F__u203B_/* $VF was: spr┟※ */((sprzcb)this.spr_u203C_);
         } else {
            this.spr_u2019_ = new SecureRandom();
            this.spr_u203C_ = (sprzcb)sprt;
            this.spr_u251F__u203B_/* $VF was: spr┟※ */((sprzcb)this.spr_u203C_);
         }
      } else {
         this.spr_u203C_ = (sprlhb)sprt;
         this.spr_u253D__u2042_/* $VF was: spr┽⁂ */((sprlhb)this.spr_u203C_);
      }
   }

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws Exception {
      int i = this.spr_u00B6_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      int j = this.spr_u2031_ >> 3;
      int k = sprzma.spr_u2327__u2020_/* $VF was: spr⌧† */(this.spr_u201C_, this.spr_u2026_).bitLength() - 1 >> 3;
      int l = j + k - i - spr_u201D_.length;
      if (abyte.length > l) {
         l = abyte.length;
      }

      int i1;
      int j1 = (i1 = l + spr_u201D_.length) + i - j - k;
      byte[] abyte10 = new byte[i1];
      byte b0 = 1;
      byte[] abyte1 = abyte10;
      System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      System.arraycopy(spr_u201D_, 0, abyte1, l, spr_u201D_.length);
      abyte10 = new byte[i];
      byte[] abyte2 = abyte10;
      this.spr_u2019_.nextBytes(abyte2);
      sprbwc sprbwc = new sprbwc(new sprlid());
      sprbwc.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte2);
      byte[] abyte11 = new byte[i1];
      boolean flag1 = true;
      byte[] abyte3 = abyte11;
      sprbwc.spr_u2120_/* $VF was: spr℠ */(abyte11);

      int k1;
      for (int i2 = k1 = i1 - 1; i2 >= 0; i2 = k1) {
         int k2 = k1;
         b0 = (byte)(abyte3[k1] ^ abyte1[k1]);
         k1--;
         abyte3[k2] = b0;
      }

      abyte11 = new byte[this.spr_u00B6_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag1 = true;
      byte[] abyte8 = abyte11;
      this.spr_u00B6_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      this.spr_u00B6_.spr_u257E_/* $VF was: spr╾ */(abyte8, 0);
      int l1 = i - 1;

      for (int j2 = l1; j2 >= 0; j2 = l1) {
         int l2 = l1;
         b0 = (byte)(abyte8[l1] ^ abyte2[l1]);
         l1--;
         abyte8[l2] = b0;
      }

      byte[] abyte9 = sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte8, abyte3);
      abyte10 = new byte[0];
      boolean flag = true;
      byte[] abyte4 = abyte10;
      if (j1 > 0) {
         abyte10 = new byte[j1];
         flag = true;
         abyte4 = abyte10;
         System.arraycopy(abyte9, 0, abyte4, 0, j1);
      }

      abyte10 = new byte[k];
      flag = true;
      byte[] abyte5 = abyte10;
      System.arraycopy(abyte9, j1, abyte5, 0, k);
      abyte11 = new byte[j];
      flag1 = true;
      byte[] abyte6 = abyte11;
      System.arraycopy(abyte9, j1 + k, abyte6, 0, j);
      sprsma sprsma = com.spire.presentation.packages.sprsma.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(this.spr_u2031_, abyte6);
      sprsma sprsmax = sprtgb.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u201C_, this.spr_u2026_, abyte5);
      byte[] abyte7 = sprdab.spr_u2156__u2020_/* $VF was: spr⅖† */((sprzcb)this.spr_u203C_, sprsma, sprsmax).spr_u2018_/* $VF was: spr‘ */();
      return j1 > 0 ? sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte4, abyte7) : abyte7;
   }

   public int spr_u2556__u203B_/* $VF was: spr╖※ */(sprcza sprcza) {
      if (sprcza instanceof sprzcb) {
         return ((sprzcb)sprcza).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else if (sprcza instanceof sprlhb) {
         return ((sprlhb)sprcza).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else {
         throw new IllegalArgumentException(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("9/?4<1#38$(a88<$"));
      }
   }

   public void spr_u253D__u2042_/* $VF was: spr┽⁂ */(sprlhb sprlhb) {
      this.spr_u00B6_ = sprlhb.spr_u25D1_/* $VF was: spr◑ */().spr_u2525_/* $VF was: spr┥ */();
      this.spr_u201C_ = sprlhb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2031_ = sprlhb.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u2026_ = sprlhb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
   }

   private void spr_u251F__u203B_(sprzcb arg0) {
      this.spr_u00B6_ = arg0.spr_u25D1_().spr_u2525_();
      this.spr_u201C_ = arg0.spr_u2444__u00AC_();
      this.spr_u2031_ = arg0.spr_u2522__u2046_();
      this.spr_u2026_ = arg0.spr_u2449__u2046_();
   }
}
