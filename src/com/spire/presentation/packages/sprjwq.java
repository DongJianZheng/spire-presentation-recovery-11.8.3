package com.spire.presentation.packages;

public class sprjwq extends sprmuq {
   private String spr_u203C_;
   public static sprruha spr_u201D_ = new sprruha(sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(":ZLA \u0016;f"), 0);
   private StringBuilder spr_u2031_;

   public sprjwq(sprmuq sprmuq, byte[] abyte) {
      super(sprmuq, abyte);
      byte[][] abyte1 = new byte[0][];
      boolean flag = true;
      super.spr_u2018_ = abyte1;
      abyte1 = new byte[1][];
      flag = true;
      abyte1[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(" ");
      super.spr_u2026_ = abyte1;
      this.spr_u2031_ = new StringBuilder();
   }

   @Override
   public boolean spr_u2243__u252F_/* $VF was: spr≃┯ */(int i, byte[][] abyte, int[] aint) {
      sprruha sprruha = spr_u201D_;
      sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */();
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = this.spr_u00B6_[i];
      if (sprruha.spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(sprszca.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte1))) {
         aint[0] = i;
         byte[] abyte2 = new byte[0];
         boolean flag1 = true;
         abyte[0] = abyte2;
         return true;
      } else {
         return super.spr_u2243__u252F_/* $VF was: spr≃┯ */(i, abyte, aint);
      }
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      this.spr_u203C_ = this.spr_u2031_.toString();
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
   }

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u203C_ = null;
      this.spr_u2031_ = new StringBuilder();
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u203C_;
   }

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      this.spr_u203C_ = s;
   }

   @Override
   public void spr_u25A6__u252F_/* $VF was: spr▦┯ */(int i) {
      StringBuilder stringbuilder = this.spr_u2031_;
      sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */();
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = this.spr_u00B6_[i];
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprszca.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte));
      super.spr_u25A6__u252F_/* $VF was: spr▦┯ */(i);
   }
}
