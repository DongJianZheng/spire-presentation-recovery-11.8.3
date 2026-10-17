package com.spire.presentation.packages;

public class sprvzq extends sprmuq {
   private String spr_u201D_;
   private StringBuilder spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A6__u252F_/* $VF was: spr▦┯ */(int i) {
      if ((this.spr_u00B6_[i] & 255) != 32) {
         StringBuilder stringbuilder = this.spr_u2031_;
         sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */();
         byte[] abyte = new byte[1];
         boolean flag = true;
         abyte[0] = this.spr_u00B6_[i];
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprszca.spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte));
      }

      super.spr_u25A6__u252F_/* $VF was: spr▦┯ */(i);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u201D_ = null;
      this.spr_u2031_ = new StringBuilder();
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   @Override
   public byte[] spr_u2533__u252F_/* $VF was: spr┳┯ */(int i, int[] aint) {
      byte[] a;
      if ((a = super.spr_u2533__u252F_/* $VF was: spr┳┯ */(i, aint)) != null
         && this.spr_u00B6_[aint[0]] != sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(" ")[0]
         && this.spr_u00B6_[aint[0]] != sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("\r")[0]
         && this.spr_u00B6_[aint[0]] != sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("\n")[0]) {
         aint[0] = i - 1;
      }

      return a;
   }

   public sprvzq(sprmuq sprmuq, byte[] abyte) {
      super(sprmuq, abyte);
      byte[][] abyte1 = new byte[0][];
      boolean flag = true;
      super.spr_u2018_ = abyte1;
      abyte1 = new byte[5][];
      flag = true;
      abyte1[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(" ");
      abyte1[1] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("{");
      abyte1[2] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("[");
      abyte1[3] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("\r");
      abyte1[4] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */("\n");
      super.spr_u2026_ = abyte1;
      this.spr_u2031_ = new StringBuilder();
   }

   @Override
   public boolean spr_u2243__u252F_/* $VF was: spr≃┯ */(int i, byte[][] abyte, int[] aint) {
      aint[0] = i;
      byte[] abyte1 = new byte[0];
      boolean flag = true;
      abyte[0] = abyte1;
      return true;
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      this.spr_u201D_ = this.spr_u2031_.toString();
      this.spr_u2511__u252F_/* $VF was: spr┑┯ */(false);
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
   }
}
