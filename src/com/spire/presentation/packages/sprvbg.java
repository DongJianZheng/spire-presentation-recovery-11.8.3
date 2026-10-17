package com.spire.presentation.packages;

public class sprvbg implements sprgm {
   private sprybg spr_u201D_;
   private sprtvf spr_u2031_;

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprqag sprqag;
      byte[] abyte3 = new byte[(sprqag = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2541__u201C_/* $VF was: spr╁“ */()).spr_u2531__u222D_/* $VF was: spr┱∭ */(abyte.length)];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      sprqag.spr_u203C__u2243_/* $VF was: spr‼≃ */(abyte1, abyte, this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      abyte3 = new byte[sprqag.spr_u2512__u2242_/* $VF was: spr┒≂ */()];
      flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte1, abyte.length + 4, abyte2, 0, sprqag.spr_u2512__u2242_/* $VF was: spr┒≂ */());
      return abyte2;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         this.spr_u201D_ = (sprybg)sprbj;
      } else {
         this.spr_u2031_ = (sprtvf)sprbj;
      }
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      sprqag sprqag = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2541__u201C_/* $VF was: spr╁“ */();
      byte[] abyte4 = new byte[abyte.length];
      boolean flag1 = true;
      byte[] abyte2 = abyte4;
      byte[] abyte3 = sproze.spr_u2584__u201D_/* $VF was: spr▄” */(sprpxe.spr_u2512__u2021_/* $VF was: spr┒‡ */(abyte1.length), abyte, abyte1);
      boolean flag = sprqag.spr_u25CF__u2243_/* $VF was: spr●≃ */(abyte2, abyte3, this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      return !sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, abyte2) ? false : flag;
   }
}
