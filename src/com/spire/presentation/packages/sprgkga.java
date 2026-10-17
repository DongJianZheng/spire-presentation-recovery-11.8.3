package com.spire.presentation.packages;

public class sprgkga extends sprxfga {
   private sprfcga spr_u2026_;
   private sprfcga spr_u203C_;
   private sprfcga spr_u201D_;
   private sprowa spr_u2031_;

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      double d0 = this.spr_u201D_.spr_u253D__u203C__uFEFF__u2014_/* $VF was: spr┽‼﻿— */(sprnaha);
      String s = this.spr_u203C_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      sprdtga sprdtga = com.spire.presentation.packages.sprdtga.spr_u2031_;
      if (this.spr_u2026_ != null) {
         sprdtga = spramga.spr_u251C__u203C__uFEFF__u2014_/* $VF was: spr├‼﻿— */(this.spr_u2026_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha), this.spr_u2031_);
      }

      try {
         return ((sprvqga)sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */())
            .spr_u2509__u203C__uFEFF__u2014_/* $VF was: spr┉‼﻿— */()
            .spr_u25A4__u203B__uFEFF__u2014_/* $VF was: spr▤※﻿— */()
            .spr_u25A8__u21AE__uFEFF__u2014_/* $VF was: spr▨↮﻿— */(sprdtga)
            .spr_u322F__u20E0__u203B__uFEFF__u2014_/* $VF was: spr㈯⃠※﻿— */(d0, s);
      } catch (sprquha sprquha) {
         throw new sprgiga(sprquha.getMessage(), sprquha, sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */());
      }
   }

   public sprgkga(sprteha sprteha, sprowa sprowa) {
      super(sprteha);
      if (sprteha != null
         && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null
         && (
            sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null
               || sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null
         )) {
         this.spr_u201D_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         this.spr_u203C_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         if (sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null) {
            this.spr_u2026_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
            this.spr_u2031_ = sprowa;
         }
      } else {
         throw new sprmxga(sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0001c\u0003p\u001a<\u0000d\u0003s\u000bcNe\u000fz\u000bbN#N~\u001c1]1\u000fc\tb"));
      }
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u203C_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && (this.spr_u2026_ == null || this.spr_u2026_.spr_u21A1__u2023_/* $VF was: spr↡‣ */());
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 1;
   }
}
