package com.spire.presentation.packages;

public class sprnbfa {
   private final spruafa[] spr_u2020_;
   private final int spr_u2026_;
   private final spryafa spr_u203C_;
   private final int spr_u201D_;
   private final sprhjfa[] spr_u2031_;

   public sprnbfa(sprhjfa[] asprhjfa, spruafa[] aspruafa, int i, int j, spryafa spryafa) {
      this.spr_u2031_ = asprhjfa;
      this.spr_u2020_ = aspruafa;
      this.spr_u201D_ = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i, 8);
      this.spr_u2026_ = j;
      this.spr_u203C_ = spryafa;
   }

   public int spr_u00A7_/* $VF was: spr§ */() {
      int i = this.spr_u201D_;
      int j = this.spr_u203C_.spr_u21AE__u2504_/* $VF was: spr↮┄ */(i);
      j = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprxjfa.spr_u2584__u2022_/* $VF was: spr▄• */()[j], 6) >> 8 - i;

      for (int l = i; l < 8; l = i) {
         if (this.spr_u2031_[j].spr_u2031__u2013_/* $VF was: spr‱– */() == i) {
            return this.spr_u2031_[j].spr_u2447__u201C__uFEFF__u2014_/* $VF was: spr⑇“﻿— */();
         }

         int k = this.spr_u203C_.spr_u21AE__u2504_/* $VF was: spr↮┄ */(1);
         l = j << 1;
         i++;
         j = l | k;
      }

      return this.spr_u2031_[j].spr_u2031__u2013_/* $VF was: spr‱– */() == i ? this.spr_u2031_[j].spr_u2447__u201C__uFEFF__u2014_/* $VF was: spr⑇“﻿— */() : this.spr_u2540__u201C__uFEFF__u2014_/* $VF was: spr╀“﻿— */(this.spr_u2020_[j]);
   }

   private int spr_u2540__u201C__uFEFF__u2014_(com.spire.presentation.packages.spruafa arg0) {
      com.spire.presentation.packages.spruafa recoveredValue0 = arg0;
      com.spire.presentation.packages.spruafa recoveredValue1 = (com.spire.presentation.packages.spruafa)(recoveredValue0);
      com.spire.presentation.packages.spruafa recoveredValue2 = (com.spire.presentation.packages.spruafa)(arg0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((com.spire.presentation.packages.spruafa)(recoveredValue2)).spr_u2109__u2019__uFEFF__u2014_();
         if ((recoveredValue4 ? 1 : 0) != 0) {
            int recoveredValue5 = ((com.spire.presentation.packages.spruafa)(recoveredValue1)).spr_u2540_();
            return (int)(recoveredValue5);
         } else {
            com.spire.presentation.packages.spryafa recoveredValue6 = ((com.spire.presentation.packages.sprnbfa)(this)).spr_u203C_;
            int recoveredValue7 = ((com.spire.presentation.packages.spryafa)(recoveredValue6)).spr_u21AE__u2504_((int)(1));
            com.spire.presentation.packages.spruafa recoveredValue8 = ((com.spire.presentation.packages.spruafa)(recoveredValue1)).spr_u2586__u2019__uFEFF__u2014_((int)(recoveredValue7));
            com.spire.presentation.packages.spruafa recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.spruafa recoveredValue10 = (com.spire.presentation.packages.spruafa)(recoveredValue9);
            com.spire.presentation.packages.spruafa recoveredValue11 = (com.spire.presentation.packages.spruafa)(recoveredValue8);
            recoveredValue1 = recoveredValue10;
            recoveredValue2 = recoveredValue11;
            continue looprecoveredValue3;
         }
      }
   }
}
