package com.spire.presentation.packages;

public class sproiia {
   private boolean[] spr_u2031_;

   public void spr_u2518__u2242__uFEFF__u2014_/* $VF was: spr┘≂﻿— */(int i, boolean j) {
      this.spr_u2031_[i] = (boolean)j;
   }

   public sproiia(int i) {
      if (i <= 0) {
         throw new sprquha(
            sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "w\u001dI\u001c\u001a\u001bJ\rY\u0001\\\u0011\u001a\u0007T\r\u001a\u0007HHW\u0007H\r\u001a\u0018[\u001a[\u0005_\u001c_\u001aIF"
            )
         );
      }

      boolean[] aboolean = new boolean[i];
      boolean flag = true;
      this.spr_u2031_ = aboolean;
   }

   public boolean spr_u2022__u2526_/* $VF was: spr•┦ */(int i) {
      return this.spr_u2031_[i];
   }

   public void spr_u203C__u2243__uFEFF__u2014_/* $VF was: spr‼≃﻿— */(sproiia sproiia) {
      sproiia.spr_u2031_ = (boolean[])this.spr_u2031_.clone();
   }
}
