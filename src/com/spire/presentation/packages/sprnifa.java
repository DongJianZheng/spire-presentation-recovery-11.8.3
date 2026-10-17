package com.spire.presentation.packages;

public class sprnifa implements sprwfa {
   private final sprkmfa spr_u2018_;
   private sprdbfa spr_u2020_;
   private spromea spr_u2026_;
   private int spr_u203C_;
   private final sprvffa spr_u201D_;
   private sprcrfa spr_u2031_ = new sprcrfa();

   @Override
   public void spr_u2527__u2018_/* $VF was: spr┧‘ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int i = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int j = sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */();
      int k = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int l = sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      int i1 = this.spr_u2018_.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */();
      int j1 = this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      int k1 = this.spr_u2020_.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u25A0__u2026__uFEFF__u2014_/* $VF was: spr■…﻿— */() * sprnafa.spr_u201C_;

      int l1;
      int i2;
      for (int i5 = l1 = i; i5 < j; i5 = ++l1) {
         for (int l2 = i2 = k; l2 < l; l2 = i2) {
            int j2;
            for (int i3 = j2 = 0; i3 < i1; i3 = j2) {
               short[] ashort = this.spr_u2020_.spr_u2023__u2547_/* $VF was: spr‣╇ */()[j2];
               int j5 = l1 * k1 + i2;
               short short2 = (short)(abyte[i1 * (sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (l1 - i) + i2) + j2] & 0xFF);
               j2++;
               ashort[j5] = short2;
            }

            i2++;
            this.spr_u203C_++;
         }
      }

      if (this.spr_u203C_ == this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
         for (int j3 = l1 = 0; j3 < this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(); j3 = ++l1) {
            int k2;
            for (int k3 = i2 = j1; k3 < k1; k3 = ++i2) {
               for (int l3 = k2 = 0; l3 < i1; l3 = k2) {
                  short[] ashort1 = this.spr_u2020_.spr_u2023__u2547_/* $VF was: spr‣╇ */()[k2];
                  int k4 = l1 * k1 + i2;
                  short short1 = this.spr_u2020_.spr_u2023__u2547_/* $VF was: spr‣╇ */()[k2][l1 * this.spr_u2020_.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u25A0__u2026__uFEFF__u2014_/* $VF was: spr■…﻿— */() + j1 - 1];
                  k2++;
                  ashort1[k4] = short1;
               }
            }
         }

         for (int i4 = l1 = this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */();
            i4 < this.spr_u2020_.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u3181__u00B6__uFEFF__u2014_/* $VF was: sprㆁ¶﻿— */() * sprnafa.spr_u201C_;
            i4 = ++l1
         ) {
            for (int j4 = i2 = 0; j4 < i1; j4 = i2) {
               short[] ashort2 = this.spr_u2020_.spr_u2023__u2547_/* $VF was: spr‣╇ */()[i2];
               int l4 = (this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */() - 1) * k1;
               short[] ashort3 = this.spr_u2020_.spr_u2023__u2547_/* $VF was: spr‣╇ */()[i2];
               i2++;
               System.arraycopy(ashort2, l4, ashort3, l1 * k1, k1);
            }
         }

         this.spr_u251F__u00A7__uFEFF__u2014_/* $VF was: spr┟§﻿— */();
      }
   }

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }

   public sprnifa(sprvffa sprvffa, spromea spromea, sprtqea sprtqea, sprkmfa sprkmfa, sprdbfa sprdbfa) {
      this.spr_u201D_ = sprvffa;
      this.spr_u2026_ = spromea;
      this.spr_u2018_ = sprkmfa;
      this.spr_u203C_ = 0;
      sprtqea.spr_u2122__u2013_/* $VF was: spr™– */().spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2031_);
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new spromea();
      }

      this.spr_u2020_ = sprdbfa;
   }

   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      throw new sprrdia();
   }

   private void spr_u251F__u00A7__uFEFF__u2014_() {
      com.spire.presentation.packages.sprdbfa recoveredValue0 = ((com.spire.presentation.packages.sprnifa)(this)).spr_u2020_;
      com.spire.presentation.packages.sprpjfa recoveredValue1 = ((com.spire.presentation.packages.sprdbfa)(recoveredValue0)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue2 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue1)).spr_u2555__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprpzja recoveredValue3 = ((com.spire.presentation.packages.sprtyo)(recoveredValue2)).spr_u2551__u00AC_();
      java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvffa recoveredValue9 = ((com.spire.presentation.packages.sprnifa)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdbfa recoveredValue10 = ((com.spire.presentation.packages.sprnifa)(this)).spr_u2020_;
            com.spire.presentation.packages.sprpjfa recoveredValue11 = ((com.spire.presentation.packages.sprdbfa)(recoveredValue10)).spr_u244A__u21A0_();
            com.spire.presentation.packages.sprsafa recoveredValue12 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue11)).spr_u2546__u2026__uFEFF__u2014_();
            com.spire.presentation.packages.sprsafa.spr_u252E__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvffa)(recoveredValue9), (com.spire.presentation.packages.sprsafa)(recoveredValue12));
            com.spire.presentation.packages.sprdbfa recoveredValue13 = ((com.spire.presentation.packages.sprnifa)(this)).spr_u2020_;
            com.spire.presentation.packages.sprvffa recoveredValue14 = ((com.spire.presentation.packages.sprnifa)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprdbfa)(recoveredValue13)).spr_u222C__u00B6__uFEFF__u2014_((com.spire.presentation.packages.sprvffa)(recoveredValue14));
            return;
         } else {
            java.lang.Object recoveredValue15 = ((java.util.Iterator)(recoveredValue5)).next();
            com.spire.presentation.packages.sprkzea recoveredValue16 = (com.spire.presentation.packages.sprkzea)(recoveredValue15);
            com.spire.presentation.packages.sprkzea recoveredValue17 = recoveredValue16;
            com.spire.presentation.packages.sprvffa recoveredValue18 = ((com.spire.presentation.packages.sprnifa)(this)).spr_u201D_;
            com.spire.presentation.packages.sprkzea[] recoveredValue19 = new com.spire.presentation.packages.sprkzea[1];
            ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue17;
            com.spire.presentation.packages.sprkzea.spr_u244A__u00B6__uFEFF__u2014_((com.spire.presentation.packages.sprvffa)(recoveredValue18), (com.spire.presentation.packages.sprkzea[])(recoveredValue19));
            java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue5);
            recoveredValue6 = recoveredValue20;
            continue looprecoveredValue7;
         }
      }
   }
}
