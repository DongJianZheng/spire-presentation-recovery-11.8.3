package com.spire.presentation.packages;

public class sproxda {
   private sprvvda spr_u203C_;
   private sprgtja spr_u201D_ = new sprgtja();
   private byte[] spr_u2031_;

   public sprgtja spr_u2504__u2030_/* $VF was: spr┄‰ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      sprosda sprosda = new sprosda((byte)48);
      sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)2, this.spr_u2031_));
      sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprvuda.spr_u253B__u215E_/* $VF was: spr┻⅞ */(this.spr_u201D_.spr_u215C__u2530_/* $VF was: spr⅜┰ */()));
      if (this.spr_u203C_.size() > 0) {
         sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda(this.spr_u203C_.spr_u00A7__u00AC_/* $VF was: spr§¬ */()));
      }

      return sprosda.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public sproxda(byte[] abyte, sprgtja sprgtja, sprvvda sprvvda) {
      this.spr_u2031_ = abyte;
      sprgtja.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u201D_);
      if (sprvvda == null) {
         this.spr_u203C_ = new sprvvda();
      } else {
         this.spr_u203C_ = sprvvda;
      }
   }

   public sproxda(sprosda sprosda) {
      this.spr_u2031_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2540_/* $VF was: spr╀ */();
      sprjgga.spr_u222D__u201D_/* $VF was: spr∭” */(this.spr_u2031_);
      this.spr_u201D_ = sprvuda.spr_u2511__u215E_/* $VF was: spr┑⅞ */(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(1));
      this.spr_u203C_ = new sprvvda(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(2));
   }

   public sprvvda spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u00AC_/* $VF was: spr¬ */() {
      return (byte[])this.spr_u2031_.clone();
   }
}
