package com.spire.presentation.packages;

public class sprlvga extends sprxfga {
   private sprfcga spr_u203C_;
   private sprfcga spr_u201D_;
   private sprfcga spr_u2031_;

   @Override
   public String toString() {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = sprrzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u001f\u0010\u0019\u0006\u0018\u001b\u0004\u0015B");
      astring[1] = this.spr_u2031_.toString();
      astring[2] = ",";
      astring[3] = this.spr_u203C_.toString();
      astring[4] = ",";
      astring[5] = this.spr_u201D_.toString();
      astring[6] = ")";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 1;
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      String s = this.spr_u2031_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      double d0;
      if (Double.isNaN(d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u203C_.spr_u253D__u203C__uFEFF__u2014_/* $VF was: spr┽‼﻿— */(sprnaha)) - 1.0)
         || sprssja.spr_u2512__u233C__uFEFF__u2014_/* $VF was: spr┒⌼﻿— */(d0)
         || d0 >= s.length()) {
         return "";
      }

      if (this.spr_u201D_ == null) {
         if (d0 < 0.0) {
            d0 = 0.0;
         }

         return sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, (int)d0);
      } else {
         double d1;
         if (Double.isNaN(d1 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u201D_.spr_u253D__u203C__uFEFF__u2014_/* $VF was: spr┽‼﻿— */(sprnaha)))) {
            return "";
         }

         if (d0 < 0.0 || d1 < 0.0) {
            if ((d1 += d0) <= 0.0) {
               return "";
            }

            d0 = 0.0;
         }

         double d2 = s.length() - d0;
         if (d1 > d2) {
            d1 = d2;
         }

         return sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, (int)d0, (int)d1);
      }
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u203C_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && (this.spr_u201D_ == null || this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */());
   }

   public sprlvga(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null
         && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null
         && (
            sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null
               || sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null
         )) {
         this.spr_u2031_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         this.spr_u203C_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         if (sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null) {
            this.spr_u201D_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         }
      } else {
         throw new sprmxga(spruxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("heycobr~|0oqpuh0)0tb;#;qiwh"));
      }
   }
}
