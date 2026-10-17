package com.spire.presentation.packages;

public class spraeha extends sprxfga {
   private sprfcga spr_u201D_;
   private sprfcga spr_u2031_;

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 1;
   }

   public spraeha(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null
         )
       {
         this.spr_u201D_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         this.spr_u2031_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
      } else {
         throw new sprmxga(sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("8*),?-\"1,r):-09:k+*4.,kmk>988"));
      }
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      String s = this.spr_u201D_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      String s1 = this.spr_u2031_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
      int i;
      return (i = sprraia.spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(s, s1)) <= 0 ? "" : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i);
   }

   @Override
   public String toString() {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u001dX\u001bN\u001aS\u0006]EX\r\\\u0007H\r\u0012");
      astring[1] = this.spr_u201D_.toString();
      astring[2] = ",";
      astring[3] = this.spr_u2031_.toString();
      astring[4] = ")";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }
}
