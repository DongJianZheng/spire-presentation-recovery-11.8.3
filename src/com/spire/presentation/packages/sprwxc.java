package com.spire.presentation.packages;

import java.io.IOException;

public class sprwxc implements sprmc {
   public sprqcd spr_u203C_;
   public sprsc spr_u201D_;
   public sprqcd spr_u2031_;

   @Override
   public byte[] spr_u2122__uFEFF__u2014_/* $VF was: spr™﻿— */(long i, short j, byte[] abyte, int k, int l) throws IOException {
      if (this.spr_u2535__uFEFF__u2014_/* $VF was: spr┵﻿— */(l) < 0) {
         throw new spryad((short)50);
      }

      int i1 = l - 16;
      byte[] abyte1 = sprzra.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, k + i1, k + l);
      sprnld sprnld = this.spr_u246B__uFE34_/* $VF was: spr⑫︴ */(this.spr_u2031_, false, i);
      byte[] abyte2 = this.spr_u2550__uFE34_/* $VF was: spr═︴ */(i, (short)j, i1);
      if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2155__uFE34_/* $VF was: spr⅕︴ */(sprnld, abyte2, abyte, k, i1), abyte1)) {
         throw new spryad((short)20);
      }

      byte[] abyte4 = new byte[i1];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, k, i1, abyte3, 0);
      return abyte4;
   }

   

   public void spr_u2510__uFE34_/* $VF was: spr┐︴ */(spruc spruc, byte[] abyte, int i, int j) {
      spruc.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      byte[] abyte1 = sprtsa.spr_u2155__u201D_/* $VF was: spr⅕” */(j & 4294967295L);
      spruc.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
   }

   @Override
   public int spr_u2535__uFEFF__u2014_/* $VF was: spr┵﻿— */(int i) {
      return i - 16;
   }

   public byte[] spr_u2155__uFE34_/* $VF was: spr⅕︴ */(sprnld sprnld, byte[] abyte, byte[] abyte1, int i, int j) {
      sprbjd sprbjd = new sprbjd();
      sprbjd.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprnld);
      this.spr_u2510__uFE34_/* $VF was: spr┐︴ */(sprbjd, abyte, 0, abyte.length);
      this.spr_u2510__uFE34_/* $VF was: spr┐︴ */(sprbjd, abyte1, i, j);
      byte[] abyte3 = new byte[sprbjd.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      sprbjd.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      return abyte2;
   }

   public byte[] spr_u2550__uFE34_/* $VF was: spr═︴ */(long i, short j, int k) throws IOException {
      byte[] abyte1 = new byte[13];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprzsc.spr_u3027__u2022_/* $VF was: spr〧• */(i, abyte, 0);
      sprzsc.spr_u2102__u2023_/* $VF was: sprℂ‣ */((short)j, abyte, 8);
      sprzsc.spr_uFEFF__u2014__u2023_/* $VF was: spr﻿—‣ */(this.spr_u201D_.spr_u252D_/* $VF was: spr┭ */(), abyte, 9);
      sprzsc.spr_u2545__u2023_/* $VF was: spr╅‣ */(k, abyte, 11);
      return abyte;
   }

   @Override
   public byte[] spr_u215F_/* $VF was: spr⅟ */(long i, short j, byte[] abyte, int k, int l) throws IOException {
      int i1 = l + 16;
      sprnld sprnld = this.spr_u246B__uFE34_/* $VF was: spr⑫︴ */(this.spr_u203C_, true, i);
      byte[] abyte4 = new byte[i1];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      this.spr_u203C_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, k, l, abyte1, 0);
      byte[] abyte2 = this.spr_u2550__uFE34_/* $VF was: spr═︴ */(i, (short)j, l);
      byte[] abyte3 = this.spr_u2155__uFE34_/* $VF was: spr⅕︴ */(sprnld, abyte2, abyte1, 0, l);
      System.arraycopy(abyte3, 0, abyte1, l, abyte3.length);
      return abyte1;
   }

   public sprnld spr_u246B__uFE34_/* $VF was: spr⑫︴ */(sprqcd sprqcd, boolean i, long j) {
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte2;
      sprzsc.spr_u3027__u2022_/* $VF was: spr〧• */(j, abyte, 0);
      sprqcd.spr_u2510_/* $VF was: spr┐ */((boolean)i, new sprnjd(null, abyte));
      byte[] abyte3 = new byte[64];
      boolean flag1 = true;
      byte[] abyte1 = abyte3;
      sprqcd.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, abyte1.length, abyte1, 0);
      System.arraycopy(abyte1, 0, abyte1, 32, 16);
      sprnld sprnld;
      sprvld.spr_u2328__uFE3C_/* $VF was: spr⌨︼ */((sprnld = new sprnld(abyte1, 16, 32)).spr_u2447_/* $VF was: spr⑇ */());
      return sprnld;
   }


   public sprwxc(com.spire.presentation.packages.sprsc arg0) throws java.io.IOException {
      super();
      boolean recoveredValue0 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(arg0));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.spryad recoveredValue2 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue2;
      }
      this.spr_u201D_ = arg0;
      byte[] recoveredValue3 = com.spire.presentation.packages.sprzsc.spr_u257A__u2023_((com.spire.presentation.packages.sprsc)(arg0), (int)(64));
      byte[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprnld recoveredValue6 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue4), (int)(0), (int)(32));
      com.spire.presentation.packages.sprnld recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprnld recoveredValue9 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue4), (int)(32), (int)(32));
      com.spire.presentation.packages.sprnld recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprqcd recoveredValue12 = new com.spire.presentation.packages.sprqcd((int)(20));
      this.spr_u203C_ = recoveredValue12;
      com.spire.presentation.packages.sprqcd recoveredValue14 = new com.spire.presentation.packages.sprqcd((int)(20));
      this.spr_u2031_ = recoveredValue14;
      boolean recoveredValue15 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u250F__uFEFF__u2014_();
      if ((recoveredValue15 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprnld recoveredValue16 = recoveredValue7;
         com.spire.presentation.packages.sprnld recoveredValue17 = recoveredValue10;
         byte[] recoveredValue18 = new byte[8];
         byte[] recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprqcd recoveredValue20 = ((com.spire.presentation.packages.sprwxc)(this)).spr_u203C_;
         com.spire.presentation.packages.sprnjd recoveredValue22 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue16), (byte[])(recoveredValue19));
         ((com.spire.presentation.packages.sprqcd)(recoveredValue20)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue22));
         com.spire.presentation.packages.sprqcd recoveredValue23 = ((com.spire.presentation.packages.sprwxc)(this)).spr_u2031_;
         com.spire.presentation.packages.sprnjd recoveredValue25 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue17), (byte[])(recoveredValue19));
         ((com.spire.presentation.packages.sprqcd)(recoveredValue23)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue25));
         return;
      } else {
         com.spire.presentation.packages.sprnld recoveredValue26 = recoveredValue10;
         com.spire.presentation.packages.sprnld recoveredValue27 = recoveredValue7;
         byte[] recoveredValue28 = new byte[8];
         byte[] recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprqcd recoveredValue30 = ((com.spire.presentation.packages.sprwxc)(this)).spr_u203C_;
         com.spire.presentation.packages.sprnjd recoveredValue32 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue26), (byte[])(recoveredValue29));
         ((com.spire.presentation.packages.sprqcd)(recoveredValue30)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue32));
         com.spire.presentation.packages.sprqcd recoveredValue33 = ((com.spire.presentation.packages.sprwxc)(this)).spr_u2031_;
         com.spire.presentation.packages.sprnjd recoveredValue35 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)(recoveredValue27), (byte[])(recoveredValue29));
         ((com.spire.presentation.packages.sprqcd)(recoveredValue33)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue35));
         return;
      }
   }
}
