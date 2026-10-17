package com.spire.presentation.packages;

public class sprwar extends sprmuq {
   private int spr_u203C_;
   private StringBuilder spr_u201D_;
   private String spr_u2031_;

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      this.spr_u2031_ = s;
   }

   public sprwar(sprmuq sprmuq, byte[] abyte) {
      super(sprmuq, abyte);
      this.spr_u2158__u252F_/* $VF was: spr⅘┯ */(true);
      byte[][] abyte1 = new byte[1][];
      boolean flag = true;
      abyte1[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("[");
      super.spr_u2018_ = abyte1;
      abyte1 = new byte[1][];
      flag = true;
      abyte1[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("]");
      super.spr_u2026_ = abyte1;
      this.spr_u201D_ = new StringBuilder();
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      this.spr_u2031_ = this.spr_u201D_.toString();
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
   }

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u2031_ = null;
      this.spr_u201D_ = new StringBuilder();
      this.spr_u203C_ = 0;
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   @Override
   public void spr_u25A6__u252F_/* $VF was: spr▦┯ */(int i) {
      sprwar sprwar;
      if ((this.spr_u00B6_[i] & 255) == 91) {
         sprwar = this;
         this.spr_u203C_++;
      } else {
         if ((this.spr_u00B6_[i] & 255) == 93) {
            this.spr_u203C_--;
         }

         sprwar = this;
      }

      StringBuilder stringbuilder = sprwar.spr_u201D_;
      sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */();
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = this.spr_u00B6_[i];
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprszca.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte));
      super.spr_u25A6__u252F_/* $VF was: spr▦┯ */(i);
   }

   @Override
   public byte[] spr_u2533__u252F_/* $VF was: spr┳┯ */(int i, int[] aint) {
      aint[0] = -1;
      byte[] abyte = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("]");
      if (sprzwq.spr_u2030__u252C_/* $VF was: spr‰┬ */(this.spr_u00B6_, i, abyte) && this.spr_u203C_ == 0) {
         aint[0] = i;
         return abyte;
      } else {
         return null;
      }
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u2031_;
   }
}
