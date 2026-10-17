package com.spire.presentation.packages;

public class sprscr extends sprmuq {
   private String spr_u201D_;
   private StringBuilder spr_u2031_;

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u201D_ = null;
      this.spr_u2031_ = new StringBuilder();
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      this.spr_u201D_ = this.spr_u2031_.toString();
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u201D_;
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

   public sprscr(sprmuq sprmuq, byte[] abyte) {
      super(sprmuq, abyte);
      this.spr_u2158__u252F_/* $VF was: spr⅘┯ */(true);
      byte[][] abyte1 = new byte[1][];
      boolean flag = true;
      abyte1[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("{");
      super.spr_u2018_ = abyte1;
      abyte1 = new byte[1][];
      flag = true;
      abyte1[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("}");
      super.spr_u2026_ = abyte1;
      this.spr_u2031_ = new StringBuilder();
   }
}
