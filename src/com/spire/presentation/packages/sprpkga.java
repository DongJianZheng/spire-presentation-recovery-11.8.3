package com.spire.presentation.packages;

public class sprpkga extends sprxfga {
   private sprfcga spr_u2031_;

   public sprpkga(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null) {
         if (sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null) {
            throw new sprmxga(sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b6\u00016\u001d2\u001b6B:\u000bs\u001b2\u00046\u001cs^s\u0000!O=\u0000s\u000e!\b "));
         }

         this.spr_u2031_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
      }
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      sprzzga sprzzga;
      if (this.spr_u2031_ != null) {
         sprnaha sprnahax;
         if (!(sprnahax = this.spr_u2031_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(sprnaha)).spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
            return sprraia.spr_u201D_;
         }

         sprzzga = sprnahax.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      } else {
         sprzzga = sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      sprghha sprghha;
      (sprghha = new sprghha(sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001aV\u001a")))
         .spr_u253F__u2523_/* $VF was: spr┿┣ */(spruwga.spr_u2521__u06E9__uFEFF__u2014_/* $VF was: spr┡۩﻿— */(sprzzga.spr_u222E__u253B_/* $VF was: spr∮┻ */()));
      sprghha.spr_u2444__u21C7__uFEFF__u2014_/* $VF was: spr⑄⇇﻿— */('_', 'm');
      sprghha.spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(sprzzga.spr_u2586__u2122_/* $VF was: spr▆™ */());
      sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('m');

      do {
         sprghha.spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(this.spr_u257E__u203B__uFEFF__u2014_/* $VF was: spr╾※﻿— */(sprzzga));
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('m');
      } while (sprzzga.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */());

      return sprghha.toString();
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 1;
   }

   private int spr_u257E__u203B__uFEFF__u2014_(com.spire.presentation.packages.sprzzga arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      com.spire.presentation.packages.sprzzga recoveredValue2 = (com.spire.presentation.packages.sprzzga)(arg0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprzzga)(recoveredValue2)).spr_u25A2__u06E9__uFEFF__u2014_();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (int)(recoveredValue1);
         } else {
            int recoveredValue5 = recoveredValue1 + (1);
            int recoveredValue6 = (int)(recoveredValue5);
            com.spire.presentation.packages.sprzzga recoveredValue7 = (com.spire.presentation.packages.sprzzga)(arg0);
            recoveredValue1 = recoveredValue6;
            recoveredValue2 = recoveredValue7;
            continue looprecoveredValue3;
         }
      }
   }
}
