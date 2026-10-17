package com.spire.presentation.packages;

import java.util.Iterator;

public class sprpoz extends sprzmz {
   public static String spr_u201D_ = "list";
   public sprkmz spr_u2031_;

   public String spr_u257A__u2591_/* $VF was: spr╺░ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "");
   }

   public sprpoz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      if (!"".equals(this.spr_u257A__u2591_/* $VF was: spr╺░ */())) {
         Iterator iterator = this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2030__u253B_/* $VF was: spr‰┻ */("list-style", this.spr_u25A0__u250E_/* $VF was: spr■┎ */()).iterator();

         while (iterator.hasNext()) {
            sprkmz a;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprkmz)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u257A__u2591_/* $VF was: spr╺░ */())) {
               this.spr_u2031_ = a;
               return;
            }
         }
      }
   }

   public sprkmz spr_u251C__u2591_/* $VF was: spr├░ */() {
      return this.spr_u2031_;
   }

   public void spr_u2021__u2592_/* $VF was: spr‡▒ */(sprkmz sprkmz) {
      this.spr_u2031_ = sprkmz;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("style-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprkmz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }
}
