package com.spire.presentation.packages;

public class sprxbha extends sprxfga {
   private sprfcga spr_u201D_;
   private sprfcga spr_u2031_;

   @Override
   public String toString() {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0016n\u0010{\u0011\"\u0015f\u0016gJ");
      astring[1] = this.spr_u2031_.toString();
      astring[2] = ",";
      astring[3] = this.spr_u201D_.toString();
      astring[4] = ")";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      return sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(this.spr_u2031_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha), this.spr_u201D_.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha));
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 2;
   }

   public sprxbha(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() != null && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null
         )
       {
         this.spr_u2031_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
         this.spr_u201D_ = sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */().spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
      } else {
         throw new sprmxga(sprrnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("!y3\u007f&~\u007fz;y:-&l9h!-`-3\u007f5~"));
      }
   }
}
