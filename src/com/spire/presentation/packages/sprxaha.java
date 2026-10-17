package com.spire.presentation.packages;

public class sprxaha extends sprxfga {
   private sprfcga spr_u2031_;

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 1;
   }

   public sprxaha(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null) {
         this.spr_u2031_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         if (sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null) {
            throw new sprmxga(
               sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b7\u00145\u00074\u000f\"\u0003u\u0015(\u0007;\u0003x\u00129\r=\u0015xWx\t*F\"\u0003*\tx\u0007*\u0001+")
            );
         }
      }
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      String s;
      if (this.spr_u2031_ != null) {
         s = this.spr_u2031_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      } else {
         s = sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2540_/* $VF was: spr╀ */();
      }

      sprghha sprghha = new sprghha();
      boolean flag = false;

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         char c0;
         if ((c0 = s.charAt(i)) != ' ' && c0 != '\t' && c0 != '\r' && c0 != '\n') {
            if (flag) {
               flag = false;
               if (sprghha.spr_u2031__u2013_/* $VF was: spr‱– */() > 0) {
                  sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(' ');
               }
            }

            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
         } else {
            flag = true;
         }
      }

      return sprghha.toString();
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() : true;
   }

   @Override
   public String toString() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\n;\b(\t \u001f,H:\u0015(\u0006,M");
      astring[1] = this.spr_u2031_ != null ? this.spr_u2031_.toString() : sprraia.spr_u201D_;
      astring[2] = ")";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }
}
