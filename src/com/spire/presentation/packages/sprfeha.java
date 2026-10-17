package com.spire.presentation.packages;

public class sprfeha extends sprxfga {
   private sprfcga spr_u203C_;
   private sprfcga spr_u201D_;
   private sprfcga spr_u2031_;

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      String s = this.spr_u201D_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      String s1 = this.spr_u203C_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      String s2 = this.spr_u2031_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      sprghha sprghha = new sprghha(s.length());
      int i = 0;
      int j = s.length();
      int k = s2.length();

      for (int i1 = i; i1 < j; i1 = ++i) {
         int l;
         if ((l = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s1, s.charAt(i))) != -1) {
            if (l < k) {
               sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(s2.charAt(l));
            }
         } else {
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(s.charAt(i));
         }
      }

      return sprghha.toString();
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 1;
   }

   @Override
   public String toString() {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = sprito.spr_u2156__u201C_/* $VF was: spr⅖“ */("(v)k5evn>l<v3*");
      astring[1] = this.spr_u201D_.toString();
      astring[2] = ",";
      astring[3] = this.spr_u203C_.toString();
      astring[4] = ",";
      astring[5] = this.spr_u2031_.toString();
      astring[6] = ")";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public sprfeha(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null
         && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null
         && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null
         && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null) {
         this.spr_u201D_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         this.spr_u203C_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         this.spr_u2031_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
      } else {
         throw new sprmxga(sprmqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("BGW[EYWAS\u0015BT]PE\u0015\u0005\u0015WGQF"));
      }
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u203C_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }
}
