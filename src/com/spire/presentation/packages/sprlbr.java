package com.spire.presentation.packages;

public class sprlbr extends sprmuq {
   private double spr_u201D_;
   private StringBuilder spr_u2031_;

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

   public void spr_u2505__u252C_/* $VF was: spr┅┬ */(double d0) {
      this.spr_u201D_ = d0;
   }

   public double spr_u2511__u252C_/* $VF was: spr┑┬ */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] spr_u2533__u252F_/* $VF was: spr┳┯ */(int i, int[] aint) {
      aint[0] = -1;
      if (!sprzmq.spr_u2022__u252F_/* $VF was: spr•┯ */(this.spr_u00B6_, i)) {
         aint[0] = i - 1;
         byte[] abyte = new byte[0];
         boolean flag = true;
         return abyte;
      } else {
         return null;
      }
   }

   @Override
   public boolean spr_u2243__u252F_/* $VF was: spr≃┯ */(int i, byte[][] abyte, int[] aint) {
      aint[0] = -1;
      abyte[0] = null;
      if (sprzmq.spr_u2022__u252F_/* $VF was: spr•┯ */(this.spr_u00B6_, i)) {
         aint[0] = i;
         byte[] abyte1 = new byte[0];
         boolean flag = true;
         abyte[0] = abyte1;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      this.spr_u201D_ = sprzmq.spr_u2120__u2530_/* $VF was: spr℠┰ */(this.spr_u2031_.toString());
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
   }

   public sprlbr(sprmuq sprmuq, byte[] abyte) {
      super(sprmuq, abyte);
      byte[][] abyte1 = new byte[0][];
      boolean flag = true;
      super.spr_u2018_ = abyte1;
      abyte1 = new byte[0][];
      flag = true;
      super.spr_u2026_ = abyte1;
      this.spr_u2031_ = new StringBuilder();
   }

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u201D_ = -Double.MAX_VALUE;
      this.spr_u2031_ = new StringBuilder();
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }
}
