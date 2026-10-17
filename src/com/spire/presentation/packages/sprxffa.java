package com.spire.presentation.packages;

public class sprxffa extends spropea implements sprcca, sprhba, sprfja, sprwfa {
   private int spr_u2019_;
   private int spr_u00B6_;
   private byte[] spr_u201C_ = null;
   private final sprvna spr_u2018_;
   private final int spr_u2020_;
   private final sprvsea spr_u2026_;
   private final sprfgfa spr_u203C_;
   private final sprtqea spr_u201D_;
   private final sproqfa spr_u2031_;

   @Override
   public void spr_u2518__u2018_/* $VF was: spr┘‘ */(int i) {
   }

   @Override
   public void spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */() {
      this.spr_u2026_.dispose();
      super.spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */();
   }

   public sprxffa(sprtqea sprtqea, sprvsea sprvsea, sprvna sprvna, int i, int j, int k) {
      this.spr_u201D_ = sprtqea;
      this.spr_u2018_ = sprvna;
      this.spr_u2031_ = new sproqfa(sprvna);
      this.spr_u2026_ = new sprvsea(sprvsea.spr_u25D1__u250D_/* $VF was: spr◑┍ */());
      this.spr_u2026_.spr_u2155__u00AE__uFEFF__u2014_/* $VF was: spr⅕®﻿— */();
      this.spr_u203C_ = new sprfgfa(this, i);
      this.spr_u203C_.spr_u2021__u2122__uFEFF__u2014_/* $VF was: spr‡™﻿— */();
      this.spr_u2020_ = k;
      this.spr_u2019_ = j * k;
      if (!this.spr_u2023__u2026__uFEFF__u2014_/* $VF was: spr‣…﻿— */()) {
         this.spr_u201C_ = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(this.spr_u2019_);
      }
   }

   @Override
   public void spr_u2527__u2018_/* $VF was: spr┧‘ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      this.spr_u203C_.spr_u2587__u2444_/* $VF was: spr▇⑄ */(abyte, abyte.length);
      this.spr_u2019_ -= abyte.length;
      if (this.spr_u2019_ == 0) {
         this.spr_u203C_.spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(this.spr_u2020_);
      }
   }

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }

   @Override
   public void spr_u2591__u2018_(com.spire.presentation.packages.sprcrfa arg0) {
      boolean recoveredValue0 = this.spr_u2023__u2026__uFEFF__u2014_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprtqea recoveredValue1 = this.spr_u201D_;
         com.spire.presentation.packages.sprcrfa recoveredValue2 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
         ((com.spire.presentation.packages.sprtqea)(recoveredValue1)).spr_u2550__u2019_((com.spire.presentation.packages.sprcrfa)(recoveredValue2), (com.spire.presentation.packages.sprhba)(this));
         return;
      } else {
         com.spire.presentation.packages.sprtqea recoveredValue3 = this.spr_u201D_;
         com.spire.presentation.packages.sprmefa recoveredValue4 = (com.spire.presentation.packages.sprmefa)(recoveredValue3);
         com.spire.presentation.packages.sprgha recoveredValue5 = ((com.spire.presentation.packages.sprmefa)(recoveredValue4)).spr_u257C__u2122__uFEFF__u2014_();
         com.spire.presentation.packages.sprqgfa recoveredValue6 = (com.spire.presentation.packages.sprqgfa)(recoveredValue5);
         com.spire.presentation.packages.sprcrfa recoveredValue7 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
         ((com.spire.presentation.packages.sprqgfa)(recoveredValue6)).spr_u322B__u20E1__u00B6__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue7), (com.spire.presentation.packages.sprwfa)(this));
         return;
      }
   }

   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u201C_.length - this.spr_u00B6_, aint.length);
      int j = 0;

      do {
         int k;
         for (int i1 = k = 0; i1 < i; i1 = k) {
            int l = aint[j];
            byte[] abyte = this.spr_u201C_;
            j++;
            int j1 = this.spr_u00B6_++;
            byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_.spr_u00A9__u2019_/* $VF was: spr©’ */(l), 9);
            k++;
            abyte[j1] = b0;
         }

         if (this.spr_u201C_.length - this.spr_u00B6_ == 0) {
            this.spr_u203C_.spr_u2587__u2444_/* $VF was: spr▇⑄ */(this.spr_u201C_, this.spr_u00B6_);
            this.spr_u00B6_ = 0;
         }
      } while ((i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u201C_.length - this.spr_u00B6_, aint.length - j)) > 0);

      this.spr_u2019_ -= aint.length;
      if (this.spr_u2019_ == 0) {
         this.spr_u203C_.spr_u2587__u2444_/* $VF was: spr▇⑄ */(this.spr_u201C_, this.spr_u00B6_);
         this.spr_u203C_.spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(this.spr_u2020_);
      }
   }

   @Override
   public void spr_u251B__u2019_/* $VF was: spr┛’ */(byte[] abyte, int i) {
      this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, i);
   }

   @Override
   public void spr_u215E__u2018_/* $VF was: spr⅞‘ */() {
   }

   private boolean spr_u2023__u2026__uFEFF__u2014_() {
      com.spire.presentation.packages.sprtqea recoveredValue0 = ((com.spire.presentation.packages.sprxffa)(this)).spr_u201D_;
      java.lang.Class recoveredValue1 = com.spire.presentation.packages.sprmefa.class;
      boolean recoveredValue2 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue0), (java.lang.Class)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         int recoveredValue3 = 0;
         return ((recoveredValue3 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprtqea recoveredValue4 = ((com.spire.presentation.packages.sprxffa)(this)).spr_u201D_;
         java.lang.Class recoveredValue5 = com.spire.presentation.packages.sprmefa.class;
         java.lang.Object recoveredValue6 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue4), (java.lang.Class)(recoveredValue5));
         com.spire.presentation.packages.sprmefa recoveredValue7 = (com.spire.presentation.packages.sprmefa)((java.lang.Object)(recoveredValue6));
         com.spire.presentation.packages.sprgha recoveredValue8 = ((com.spire.presentation.packages.sprmefa)(recoveredValue7)).spr_u257C__u2122__uFEFF__u2014_();
         java.lang.Class recoveredValue9 = com.spire.presentation.packages.sprqgfa.class;
         boolean recoveredValue10 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue8), (java.lang.Class)(recoveredValue9));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            int recoveredValue11 = 0;
            return ((recoveredValue11 & 1) != 0);
         } else {
            int recoveredValue12 = 1;
            return ((recoveredValue12 & 1) != 0);
         }
      }
   }
}
