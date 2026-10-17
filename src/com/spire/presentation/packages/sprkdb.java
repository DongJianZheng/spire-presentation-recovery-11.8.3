package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprkdb implements sprc {
   private SecureRandom spr_u201C_;
   public static final String spr_u2018_ = "1.3.6.1.4.1.8301.3.1.3.4.2.2";
   private int spr_u2020_;
   private int spr_u2026_;
   private sprlc spr_u203C_;
   public sprcza spr_u201D_;
   private int spr_u2031_;

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws Exception {
      int i = this.spr_u2026_ + 7 >> 3;
      int j = abyte.length - i;
      byte[][] abyte6 = sprnta.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte, i);
      byte[] abyte1 = abyte6[0];
      byte[] abyte2 = abyte6[1];
      sprsma sprsma = com.spire.presentation.packages.sprsma.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(this.spr_u2026_, abyte1);
      sprsma[] asprsma = sprdab.spr_u2102__u2046_/* $VF was: sprℂ⁆ */((sprlhb)this.spr_u201D_, sprsma);
      byte[] abyte3 = asprsma[0].spr_u2018_/* $VF was: spr‘ */();
      sprsma sprsmax = asprsma[1];
      sprbwc sprbwc = new sprbwc(new sprlid());
      sprbwc.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte3);
      byte[] abyte7 = new byte[j];
      boolean flag = true;
      byte[] abyte4 = abyte7;
      sprbwc.spr_u2120_/* $VF was: spr℠ */(abyte7);

      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int j1 = k;
         byte b0 = (byte)(abyte4[k] ^ abyte2[k]);
         k++;
         abyte4[j1] = b0;
      }

      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
      abyte7 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag = true;
      byte[] abyte5 = abyte7;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
      sprsma = sprtgb.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2026_, this.spr_u2020_, abyte5);
      if (!sprsma.equals(sprsmax)) {
         throw new Exception(sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("[y}8Iy}|pv~\"9Qwnxtp|9{phq}kl|`m6"));
      }

      int l = this.spr_u2031_ >> 3;
      return sprnta.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte4, j - l)[0];
   }

   public int spr_u2556__u203B_/* $VF was: spr╖※ */(sprcza sprcza) throws IllegalArgumentException {
      if (sprcza instanceof sprzcb) {
         return ((sprzcb)sprcza).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else if (sprcza instanceof sprlhb) {
         return ((sprlhb)sprcza).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else {
         throw new IllegalArgumentException(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("^YXB[GDE_RO\u0017_N[R"));
      }
   }

   public int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i) {
      return 0;
   }

   public int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i) {
      return 0;
   }

   public void spr_u251F__u203B_/* $VF was: spr┟※ */(sprzcb sprzcb) {
      this.spr_u201C_ = this.spr_u201C_ != null ? this.spr_u201C_ : new SecureRandom();
      this.spr_u203C_ = sprzcb.spr_u25D1_/* $VF was: spr◑ */().spr_u2525_/* $VF was: spr┥ */();
      this.spr_u2026_ = sprzcb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2031_ = sprzcb.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u2020_ = sprzcb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local85_20 = spraedx = (spraed)sprt;
            this.spr_u201C_ = spraedx__local85_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u201D_ = (sprzcb)spraedx__local85_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u251F__u203B_/* $VF was: spr┟※ */((sprzcb)this.spr_u201D_);
         } else {
            this.spr_u201C_ = new SecureRandom();
            this.spr_u201D_ = (sprzcb)sprt;
            this.spr_u251F__u203B_/* $VF was: spr┟※ */((sprzcb)this.spr_u201D_);
         }
      } else {
         this.spr_u201D_ = (sprlhb)sprt;
         this.spr_u253D__u2042_/* $VF was: spr┽⁂ */((sprlhb)this.spr_u201D_);
      }
   }

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws Exception {
      int i;
      byte[] abyte8 = new byte[i = this.spr_u2031_ >> 3];
      boolean flag = true;
      byte[] abyte1 = abyte8;
      this.spr_u201C_.nextBytes(abyte1);
      sprsma sprsmax;
      byte[] abyte2 = (sprsmax = new sprsma(this.spr_u2031_, this.spr_u201C_)).spr_u2018_/* $VF was: spr‘ */();
      byte[] abyte3 = sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      abyte8 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag = true;
      byte[] abyte4 = abyte8;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
      sprsma sprsmax__local115_14 = sprtgb.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2026_, this.spr_u2020_, abyte4);
      byte[] abyte5 = sprdab.spr_u2156__u2020_/* $VF was: spr⅖† */((sprzcb)this.spr_u201D_, sprsmax__local115_14, sprsmax__local115_14).spr_u2018_/* $VF was: spr‘ */();
      sprbwc sprbwc = new sprbwc(new sprlid());
      sprbwc.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte2);
      byte[] abyte7 = new byte[abyte.length + i];
      byte b0 = 1;
      byte[] abyte6 = abyte7;
      int l = 0;
      sprbwc.spr_u2120_/* $VF was: spr℠ */(abyte6);

      for (int j = 0; l < abyte.length; l = j) {
         int j1 = j;
         b0 = (byte)(abyte6[j] ^ abyte[j]);
         j++;
         abyte6[j1] = b0;
      }

      int k;
      for (int i1 = k = 0; i1 < i; i1 = k) {
         int k1 = abyte.length + k;
         b0 = (byte)(abyte6[abyte.length + k] ^ abyte1[k]);
         k++;
         abyte6[k1] = b0;
      }

      return sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte5, abyte6);
   }

   public void spr_u253D__u2042_/* $VF was: spr┽⁂ */(sprlhb sprlhb) {
      this.spr_u203C_ = sprlhb.spr_u25D1_/* $VF was: spr◑ */().spr_u2525_/* $VF was: spr┥ */();
      this.spr_u2026_ = sprlhb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2031_ = sprlhb.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u2020_ = sprlhb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
   }
}
