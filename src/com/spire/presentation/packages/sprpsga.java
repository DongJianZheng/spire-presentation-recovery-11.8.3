package com.spire.presentation.packages;

public class sprpsga extends sprxfga {
   private sprowa spr_u203C_;
   private sprfcga spr_u201D_;
   private sprfcga spr_u2031_;

   public sprpsga(sprteha sprteha, sprowa sprowa) {
      super(sprteha);
      this.spr_u203C_ = sprowa;
      if (sprteha != null && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null) {
         this.spr_u2031_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         this.spr_u201D_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
      } else {
         throw new sprmxga(sprrmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("54'q*054-qlq?#9\""));
      }
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 3;
   }

   public sprfcga spr_u258C__u203B__uFEFF__u2014_/* $VF was: spr▌※﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }

   public boolean spr_u2525__u203C__uFEFF__u2014_/* $VF was: spr┥‼﻿— */(sprzzga sprzzga, sprwrga sprwrga) {
      sprvqga sprvqga = sprwrga instanceof sprvqga ? (sprvqga)sprwrga : null;
      return sprvqga.spr_u251E__u203C__uFEFF__u2014_/* $VF was: spr┞‼﻿— */(sprzzga, this.spr_u203C_, this.spr_u2031_.spr_u2109__u203B__uFEFF__u2014_/* $VF was: spr℉※﻿— */(), this.spr_u201D_.spr_u2109__u203B__uFEFF__u2014_/* $VF was: spr℉※﻿— */());
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      sprdsa sprdsa;
      sprvqga sprvqga = (sprdsa = sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */()) instanceof sprvqga ? (sprvqga)sprdsa : null;
      return sprvqga.spr_u2547__u203B__uFEFF__u2014_/* $VF was: spr╇※﻿— */(this.spr_u203C_, sprnaha, this.spr_u2031_, this.spr_u201D_);
   }

   public sprfcga spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u201D_;
   }
}
