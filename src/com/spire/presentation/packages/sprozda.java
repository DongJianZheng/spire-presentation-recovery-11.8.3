package com.spire.presentation.packages;

public abstract class sprozda extends sprpzda {
   private static sprfuha[] spr_u201D_;
   private static sprfuha[] spr_u2031_;

   static {
      sprfuha[] asprfuha = new sprfuha[1];
      boolean flag = true;
      boolean flag1 = false;
      asprfuha[0] = new sprfuha(64, 64, 0);
      spr_u201D_ = asprfuha;
      asprfuha = new sprfuha[1];
      flag = true;
      asprfuha[0] = new sprfuha(40, 2048, 8);
      spr_u2031_ = asprfuha;
   }

   

   @Override
   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      byte[] abyte = new byte[0];
      boolean flag = true;
      return abyte;
   }

   public static sprozda spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */(sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("8D^"));
   }

   @Override
   public void spr_u21A1__u215F_/* $VF was: spr↡⅟ */(byte[] abyte) {
   }

   public static sprozda spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      Object object;
      if ((object = sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s)) == null) {
         object = new sprzvda();
      }

      return (sprozda)object;
   }


   public sprozda() {
      super();
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u201D_ = 128;
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u2026_ = 64;
      int recoveredValue0 = ((com.spire.presentation.packages.sprpzda)(this)).spr_u2026_;
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprfuha[] recoveredValue1 = com.spire.presentation.packages.sprozda.spr_u201D_;
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u00B6_ = recoveredValue1;
      com.spire.presentation.packages.sprfuha[] recoveredValue2 = com.spire.presentation.packages.sprozda.spr_u2031_;
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u2019_ = recoveredValue2;
      return;
   }
}
