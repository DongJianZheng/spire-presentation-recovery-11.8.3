package com.spire.presentation.packages;

import java.io.IOException;

public class sprfsc implements sprmc {
   public byte[] spr_u201C_;
   public sprpj spr_u2018_;
   public int spr_u2020_;
   public byte[] spr_u2026_;
   public sprsc spr_u203C_;
   public sprpj spr_u201D_;
   public int spr_u2031_;

   @Override
   public int spr_u2535__uFEFF__u2014_/* $VF was: spr┵﻿— */(int i) {
      return i - this.spr_u2020_ - this.spr_u2031_;
   }

   public byte[] spr_u2550__uFE34_/* $VF was: spr═︴ */(long i, short j, int k) throws IOException {
      byte[] abyte1 = new byte[13];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprzsc.spr_u3027__u2022_/* $VF was: spr〧• */(i, abyte, 0);
      sprzsc.spr_u2102__u2023_/* $VF was: sprℂ‣ */((short)j, abyte, 8);
      sprzsc.spr_uFEFF__u2014__u2023_/* $VF was: spr﻿—‣ */(this.spr_u203C_.spr_u252D_/* $VF was: spr┭ */(), abyte, 9);
      sprzsc.spr_u2545__u2023_/* $VF was: spr╅‣ */(k, abyte, 11);
      return abyte;
   }

   @Override
   public byte[] spr_u215F_/* $VF was: spr⅟ */(long i, short j, byte[] abyte, int k, int l) throws IOException {
      byte[] abyte4 = new byte[this.spr_u2026_.length + this.spr_u2031_];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(this.spr_u2026_, 0, abyte1, 0, this.spr_u2026_.length);
      sprzsc.spr_u3027__u2022_/* $VF was: spr〧• */(i, abyte1, this.spr_u2026_.length);
      int i1 = k;
      int j1 = l;
      int k1 = this.spr_u201D_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1);
      abyte4 = new byte[this.spr_u2031_ + k1];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte1, this.spr_u2026_.length, abyte2, 0, this.spr_u2031_);
      int l1 = this.spr_u2031_;
      byte[] abyte3 = this.spr_u2550__uFE34_/* $VF was: spr═︴ */(i, (short)j, j1);
      sprxfd sprxfd = new sprxfd(null, 8 * this.spr_u2020_, abyte1, abyte3);

      try {
         this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(true, sprxfd);
         l1 += this.spr_u201D_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i1, j1, abyte2, l1);
         l1 += this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, l1);
      } catch (Exception exception) {
         throw new spryad((short)80);
      }

      if (l1 != abyte2.length) {
         throw new spryad((short)80);
      } else {
         return abyte2;
      }
   }

   @Override
   public byte[] spr_u2122__uFEFF__u2014_/* $VF was: spr™﻿— */(long i, short j, byte[] abyte, int k, int l) throws IOException {
      if (this.spr_u2535__uFEFF__u2014_/* $VF was: spr┵﻿— */(l) < 0) {
         throw new spryad((short)50);
      }

      byte[] abyte4 = new byte[this.spr_u201C_.length + this.spr_u2031_];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(this.spr_u201C_, 0, abyte1, 0, this.spr_u201C_.length);
      System.arraycopy(abyte, k, abyte1, this.spr_u201C_.length, this.spr_u2031_);
      int i1 = k + this.spr_u2031_;
      int j1 = l - this.spr_u2031_;
      int k1;
      byte[] abyte5 = new byte[k1 = this.spr_u2018_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j1)];
      boolean flag1 = true;
      byte[] abyte2 = abyte5;
      int l1 = 0;
      byte[] abyte3 = this.spr_u2550__uFE34_/* $VF was: spr═︴ */(i, (short)j, k1);
      sprxfd sprxfd = new sprxfd(null, 8 * this.spr_u2020_, abyte1, abyte3);

      try {
         this.spr_u2018_.spr_u2510_/* $VF was: spr┐ */(false, sprxfd);
         l1 += this.spr_u2018_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i1, j1, abyte2, l1);
         l1 += this.spr_u2018_.spr_u257E_/* $VF was: spr╾ */(abyte2, l1);
      } catch (Exception exception) {
         throw new spryad((short)20);
      }

      if (l1 != abyte2.length) {
         throw new spryad((short)80);
      } else {
         return abyte2;
      }
   }

   


   public sprfsc(com.spire.presentation.packages.sprsc arg0, com.spire.presentation.packages.sprpj arg1, com.spire.presentation.packages.sprpj arg2, int arg3, int arg4) throws java.io.IOException {
      super();
      boolean recoveredValue0 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(arg0));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.spryad recoveredValue2 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue2;
      }
      this.spr_u203C_ = arg0;
      this.spr_u2020_ = arg4;
      this.spr_u2031_ = 8;
      int recoveredValue3 = 4;
      int recoveredValue4 = (2 * arg3);
      int recoveredValue5 = (2 * recoveredValue3);
      int recoveredValue6 = (recoveredValue4 + recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = com.spire.presentation.packages.sprzsc.spr_u257A__u2023_((com.spire.presentation.packages.sprsc)(arg0), (int)(recoveredValue7));
      byte[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      com.spire.presentation.packages.sprnld recoveredValue12 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue9), (int)(recoveredValue10), (int)(arg3));
      com.spire.presentation.packages.sprnld recoveredValue13 = recoveredValue12;
      int recoveredValue14 = (recoveredValue10 + arg3);
      int recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprnld recoveredValue17 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue9), (int)(recoveredValue15), (int)(arg3));
      com.spire.presentation.packages.sprnld recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (recoveredValue15 + arg3);
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = (recoveredValue20 + recoveredValue3);
      byte[] recoveredValue22 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue9), (int)(recoveredValue20), (int)(recoveredValue21));
      byte[] recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (recoveredValue20 + recoveredValue3);
      int recoveredValue25 = recoveredValue24;
      int recoveredValue26 = (recoveredValue24 + recoveredValue3);
      byte[] recoveredValue27 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue9), (int)(recoveredValue24), (int)(recoveredValue26));
      byte[] recoveredValue28 = recoveredValue27;
      int recoveredValue29 = (recoveredValue25 + recoveredValue3);
      int recoveredValue30 = recoveredValue29;
      if (!(recoveredValue29 == recoveredValue7)) {
         com.spire.presentation.packages.spryad recoveredValue32 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue32;
      }
      boolean recoveredValue33 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u250F__uFEFF__u2014_();
      if ((recoveredValue33 ? 1 : 0) == 0) {
         this.spr_u201D_ = arg1;
         this.spr_u2018_ = arg2;
         this.spr_u2026_ = recoveredValue23;
         this.spr_u201C_ = recoveredValue28;
         com.spire.presentation.packages.sprnld recoveredValue34 = recoveredValue13;
         com.spire.presentation.packages.sprnld recoveredValue35 = recoveredValue18;
         int recoveredValue36 = ((com.spire.presentation.packages.sprfsc)(this)).spr_u2031_;
         int recoveredValue37 = (recoveredValue3 + recoveredValue36);
         byte[] recoveredValue38 = new byte[recoveredValue37];
         byte[] recoveredValue39 = recoveredValue38;
         com.spire.presentation.packages.sprpj recoveredValue40 = ((com.spire.presentation.packages.sprfsc)(this)).spr_u201D_;
         com.spire.presentation.packages.sprxfd recoveredValue43 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)(recoveredValue34), (int)(((8 * arg4))), (byte[])(recoveredValue39));
         ((com.spire.presentation.packages.sprpj)(recoveredValue40)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue43));
         com.spire.presentation.packages.sprpj recoveredValue44 = ((com.spire.presentation.packages.sprfsc)(this)).spr_u2018_;
         com.spire.presentation.packages.sprxfd recoveredValue47 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)(recoveredValue35), (int)(((8 * arg4))), (byte[])(recoveredValue39));
         ((com.spire.presentation.packages.sprpj)(recoveredValue44)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue47));
         return;
      } else {
         this.spr_u201D_ = arg2;
         this.spr_u2018_ = arg1;
         this.spr_u2026_ = recoveredValue28;
         this.spr_u201C_ = recoveredValue23;
         com.spire.presentation.packages.sprnld recoveredValue48 = recoveredValue18;
         com.spire.presentation.packages.sprnld recoveredValue49 = recoveredValue13;
         int recoveredValue50 = ((com.spire.presentation.packages.sprfsc)(this)).spr_u2031_;
         int recoveredValue51 = (recoveredValue3 + recoveredValue50);
         byte[] recoveredValue52 = new byte[recoveredValue51];
         byte[] recoveredValue53 = recoveredValue52;
         com.spire.presentation.packages.sprpj recoveredValue54 = ((com.spire.presentation.packages.sprfsc)(this)).spr_u201D_;
         com.spire.presentation.packages.sprxfd recoveredValue57 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)(recoveredValue48), (int)(((8 * arg4))), (byte[])(recoveredValue53));
         ((com.spire.presentation.packages.sprpj)(recoveredValue54)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue57));
         com.spire.presentation.packages.sprpj recoveredValue58 = ((com.spire.presentation.packages.sprfsc)(this)).spr_u2018_;
         com.spire.presentation.packages.sprxfd recoveredValue61 = new com.spire.presentation.packages.sprxfd((com.spire.presentation.packages.sprnld)(recoveredValue49), (int)(((8 * arg4))), (byte[])(recoveredValue53));
         ((com.spire.presentation.packages.sprpj)(recoveredValue58)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue61));
         return;
      }
   }
}
