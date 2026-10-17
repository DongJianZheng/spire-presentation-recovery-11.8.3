package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartRotationThreeD;

public class sprmaha extends sprnxga {
   private sprywq spr_u2018_;
   private boolean spr_u2020_;
   private sprxxga spr_u2026_;
   private sprxxga spr_u203C_;
   private sprwvn spr_u201D_;
   private boolean spr_u2031_;

      public int spr_u2593__u00AC_() {
      com.spire.presentation.packages.sprxxga recoveredValue0 = ((com.spire.presentation.packages.sprmaha)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxxga)(recoveredValue0)).spr_u2593__u00AC_();
      return (int)(recoveredValue1);
   }


   @Override
   public sprtca iterator() {
      return this.spr_u2031_ ? this.spr_u201D_.iterator() : new sprxvga(this.spr_u2026_);
   }

      public com.spire.presentation.packages.sprkgr spr_uFE3B__uFE3C__uFEFF__u2014_(int arg0) {
      if (!(arg0 >= 0)) {
         return (com.spire.presentation.packages.sprkgr)(null);
      }
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.packages.sprmaha)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).size();
      if (!(arg0 >= recoveredValue1)) {
         com.spire.presentation.packages.sprwvn recoveredValue2 = ((com.spire.presentation.packages.sprmaha)(this)).spr_u201D_;
         java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u232C__u00A9_((int)(arg0));
         com.spire.presentation.packages.sprkgr recoveredValue4 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue3));
         return (com.spire.presentation.packages.sprkgr)(recoveredValue4);
      }
      int recoveredValue5 = arg0 + (1);
      com.spire.presentation.packages.sprmaha recoveredValue6 = (com.spire.presentation.packages.sprmaha)(this);
      looprecoveredValue7: while (true) {
         com.spire.presentation.packages.sprxxga recoveredValue8 = ((com.spire.presentation.packages.sprmaha)(recoveredValue6)).spr_u203C_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprxxga)(recoveredValue8)).spr_u257A__u2518_();
         if (recoveredValue9 >= recoveredValue5) {
            com.spire.presentation.packages.sprwvn recoveredValue10 = ((com.spire.presentation.packages.sprmaha)(this)).spr_u201D_;
            int recoveredValue11 = (recoveredValue5 - 1);
            java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sprwvn)(recoveredValue10)).spr_u232C__u00A9_((int)(recoveredValue11));
            com.spire.presentation.packages.sprkgr recoveredValue13 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue12));
            return (com.spire.presentation.packages.sprkgr)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprxxga recoveredValue14 = ((com.spire.presentation.packages.sprmaha)(this)).spr_u203C_;
            boolean recoveredValue15 = ((com.spire.presentation.packages.sprxxga)(recoveredValue14)).spr_u258A__u00AC_();
            if (!((recoveredValue15 ? 1 : 0) != 0)) {
               ((com.spire.presentation.packages.sprmaha)(this)).spr_u2031_ = ((1 & 1) != 0);
               return (com.spire.presentation.packages.sprkgr)(null);
            }
            com.spire.presentation.packages.sprwvn recoveredValue16 = ((com.spire.presentation.packages.sprmaha)(this)).spr_u201D_;
            com.spire.presentation.packages.sprxxga recoveredValue17 = ((com.spire.presentation.packages.sprmaha)(this)).spr_u203C_;
            com.spire.presentation.packages.sprzzga recoveredValue18 = ((com.spire.presentation.packages.sprxxga)(recoveredValue17)).spr_u2102__u2511_();
            com.spire.presentation.packages.sprfoa recoveredValue19 = (com.spire.presentation.packages.sprfoa)((java.lang.Object)(recoveredValue18));
            com.spire.presentation.packages.sprkgr recoveredValue20 = ((com.spire.presentation.packages.sprfoa)(recoveredValue19)).spr_u2535__u2018_();
            int recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue20));
            com.spire.presentation.packages.sprmaha recoveredValue22 = (com.spire.presentation.packages.sprmaha)(this);
            recoveredValue6 = recoveredValue22;
            continue looprecoveredValue7;
         }
      }
   }


   public sprmaha(sprywq sprywq, sprxxga sprxxga) {
      if (sprywq == null) {
         throw new sprcqq(ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("WRW\u0018"));
      }

      this.spr_u2018_ = sprywq;
      this.spr_u2026_ = sprxxga;
      this.spr_u203C_ = sprxxga.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      this.spr_u201D_ = new sprwvn();
   }
}
