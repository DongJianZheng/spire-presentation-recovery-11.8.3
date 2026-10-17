package com.spire.presentation.packages;

public abstract class sprouha extends sprpzda {
   public int spr_u2018_;

   public void spr_u2120__u222D__uFEFF__u2014_/* $VF was: spr℠∭﻿— */(int i) {
      this.spr_u2018_ = i;
   }

   @Override
   public void spr_u2339__u215F_/* $VF was: spr⌹⅟ */(int i) {
      super.spr_u2339__u215F_/* $VF was: spr⌹⅟ */(i);
      this.spr_u2018_ = i;
   }

   public sprouha() {
      this.spr_u201D_ = 128;
      this.spr_u2026_ = 64;
      this.spr_u2031_ = 8;
      sprfuha[] asprfuha = new sprfuha[1];
      boolean flag = true;
      this.spr_u2019_ = asprfuha;
      boolean flag1 = false;
      this.spr_u2019_[0] = new sprfuha(40, 128, 8);
      asprfuha = new sprfuha[1];
      flag = true;
      this.spr_u00B6_ = asprfuha;
      this.spr_u00B6_[0] = new sprfuha(64, 64, 0);
   }

   @Override
   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      return super.spr_u251B__u2022_/* $VF was: spr┛• */();
   }

   public static sprouha spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (sprouha)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }

   public static sprouha spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.RC2");
   }

   public int spr_u21A1__u222E__uFEFF__u2014_/* $VF was: spr↡∮﻿— */() {
      return this.spr_u2018_ == 0 ? this.spr_u201D_ : this.spr_u2018_;
   }
}
