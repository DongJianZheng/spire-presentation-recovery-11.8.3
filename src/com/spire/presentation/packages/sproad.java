package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class sproad extends sprgtc {
   public sprhgb spr_u2026_ = null;
   public sprmtc spr_u203C_ = null;
   public byte[] spr_u201D_;
   public sprxf spr_u2031_ = null;

   @Override
   public byte[] spr_u25A0_/* $VF was: spr■ */() throws IOException {
      if (this.spr_u201D_ == null) {
         throw new spryad((short)80);
      }

      byte[] abyte = this.spr_u201D_;
      this.spr_u201D_ = null;
      return abyte;
   }

   @Override
   public void spr_u251C__uFEFF__u2014_/* $VF was: spr├﻿— */(sprsj sprsj) throws IOException {
      if (!(sprsj instanceof sprzk)) {
         throw new spryad((short)80);
      }
   }

   @Override
   public void spr_u2594_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprsc recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
      boolean recoveredValue1 = com.spire.presentation.packages.sprzsc.spr_u25A9__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         byte[] recoveredValue2 = com.spire.presentation.packages.sprzsc.spr_u2122__u2023_((java.io.InputStream)(arg0));
         byte[] recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprxf recoveredValue4 = ((com.spire.presentation.packages.sproad)(this)).spr_u2031_;
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprxf)(recoveredValue4)).spr_u2440__uFEFF__u2014_((byte[])(recoveredValue3));
         ((com.spire.presentation.packages.sproad)(this)).spr_u201D_ = recoveredValue5;
         return;
      } else {
         byte[] recoveredValue6 = com.spire.presentation.packages.sprbsa.spr_u203C__u201D_((java.io.InputStream)(arg0));
         byte[] recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprxf recoveredValue8 = ((com.spire.presentation.packages.sproad)(this)).spr_u2031_;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprxf)(recoveredValue8)).spr_u2440__uFEFF__u2014_((byte[])(recoveredValue7));
         ((com.spire.presentation.packages.sproad)(this)).spr_u201D_ = recoveredValue9;
         return;
      }
   }

   @Override
   public void spr_u2521__uFEFF__u2014_/* $VF was: spr┡﻿— */() throws IOException {
      throw new spryad((short)10);
   }

   @Override
   public void spr_u2591_/* $VF was: spr░ */(sprbbd sprbbd) throws IOException {
      if (sprbbd.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         throw new spryad((short)42);
      }

      sprcge sprcge;
      sprdce sprdce = (sprcge = sprbbd.spr_u250A__uFE3B_/* $VF was: spr┊︻ */(0)).spr_u2503__u203B_/* $VF was: spr┃※ */();

      try {
         this.spr_u2026_ = sprhcd.spr_u322B__u20E1__u2023_/* $VF was: spr㈫⃡‣ */(sprdce);
      } catch (RuntimeException runtimeexception) {
         throw new spryad((short)43);
      }

      if (this.spr_u2026_.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new spryad((short)80);
      }

      this.spr_u203C_ = this.spr_u2247__uFE34_/* $VF was: spr≇︴ */((sprmtc)this.spr_u2026_);
      sprzsc.spr_u258C__u2023_/* $VF was: spr▌‣ */(sprcge, 32);
      super.spr_u2591_/* $VF was: spr░ */(sprbbd);
   }

   public sproad(Vector vector) {
      super(1, vector);
   }

   public sprmtc spr_u2247__uFE34_/* $VF was: spr≇︴ */(sprmtc sprmtc) throws IOException {
      if (!sprmtc.spr_u2555__uFE3B_/* $VF was: spr╕︻ */().isProbablePrime(2)) {
         throw new spryad((short)47);
      } else {
         return sprmtc;
      }
   }

   @Override
   public void spr_u246B__uFEFF__u2014_/* $VF was: spr⑫﻿— */(sprfrc sprfrc) throws IOException {
      short[] ashort = sprfrc.spr_u2512__uFE3B_/* $VF was: spr┒︻ */();

      int i;
      for (int j = i = 0; j < ashort.length; j = ++i) {
         switch (ashort[i]) {
            case 1:
            case 2:
            case 64:
            default:
               throw new spryad((short)47);
         }
      }
   }

   @Override
   public void spr_u3027_(sprsj sprsj) throws IOException {
      if (!(sprsj instanceof sprxf)) {
         throw new spryad((short)80);
      }

      this.spr_u2591_/* $VF was: spr░ */(sprsj.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
      this.spr_u2031_ = (sprxf)sprsj;
   }

   @Override
   public void spr_u2519__uFEFF__u2014_(java.io.OutputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprsc recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprmtc recoveredValue1 = ((com.spire.presentation.packages.sproad)(this)).spr_u203C_;
      byte[] recoveredValue2 = com.spire.presentation.packages.sprvxc.spr_u251D__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue0), (com.spire.presentation.packages.sprmtc)(recoveredValue1), (java.io.OutputStream)(arg0));
      ((com.spire.presentation.packages.sproad)(this)).spr_u201D_ = recoveredValue2;
      return;
   }
}
