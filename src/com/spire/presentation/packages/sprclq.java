package com.spire.presentation.packages;

public class sprclq extends sprcsq {
   private String spr_u201D_;
   private StringBuilder spr_u2031_;

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u201D_ = null;
      this.spr_u2031_ = new StringBuilder();
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      this.spr_u201D_ = this.spr_u2031_.toString();
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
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

   @Override
   public void spr_u258A__u00A9_/* $VF was: spr▊© */(Object object) {
      super.spr_u258A__u00A9_/* $VF was: spr▊© */(object);
   }

   public sprclq(sprwoq sprwoq, sprcsq sprcsq) {
      super(sprwoq, sprcsq);
      byte[][] abyte = new byte[2][];
      boolean flag = true;
      abyte[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("M"));
      abyte[1] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(sprusc.spr_u2156__u201C_/* $VF was: spr⅖“ */("N'"));
      super.spr_u2018_ = abyte;
      abyte = new byte[3][];
      flag = true;
      abyte[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("\r\n");
      abyte[1] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("\r");
      abyte[2] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("\n");
      super.spr_u2026_ = abyte;
      sprmuq[] asprmuq = new sprmuq[0];
      flag = true;
      super.spr_u2584__u252F_/* $VF was: spr▄┯ */(asprmuq);
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u201D_;
   }
}
