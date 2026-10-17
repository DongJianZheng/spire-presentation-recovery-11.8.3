package com.spire.presentation.packages;

public class sprvhd extends sprekd {
   private static final int spr_u2031_ = 64;

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprvhd(this);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "SHA-512";
   }

   public sprvhd(byte[] abyte) {
      this.spr_u258C__u06E9_/* $VF was: spr▌۩ */(abyte);
   }

   public sprvhd(sprvhd sprvhd) {
      super(sprvhd);
   }

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      byte[] abyte1 = new byte[this.spr_u2502__u06E9_/* $VF was: spr│۩ */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      super.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte1);
      return abyte;
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprvhd sprvhd = (sprvhd)sprrj;
      this.spr_u2512__u06E9_/* $VF was: spr┒۩ */(sprvhd);
   }

   public sprvhd() {
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2122_, abyte, i);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u00AE_, abyte, i + 8);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u203C_, abyte, i + 16);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2021_, abyte, i + 24);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u00B6_, abyte, i + 32);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u201C_, abyte, i + 40);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u00A7_, abyte, i + 48);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2046_, abyte, i + 56);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 64;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2122_ = 7640891576956012808L;
      this.spr_u00AE_ = -4942790177534073029L;
      this.spr_u203C_ = 4354685564936845355L;
      this.spr_u2021_ = -6534734903238641935L;
      this.spr_u00B6_ = 5840696475078001361L;
      this.spr_u201C_ = -7276294671716946913L;
      this.spr_u00A7_ = 2270897969802886507L;
      this.spr_u2046_ = 6620516959819538809L;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 64;
   }
}
