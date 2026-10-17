package com.spire.presentation.packages;

public class sprgbd {
   public byte[] spr_u00AE_;
   public byte[] spr_u00A9_;
   public byte[] spr_u2019_;
   public short spr_u00B6_;
   public short spr_u201C_;
   public int spr_u2018_;
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public int spr_u203C_ = -1;
   public int spr_u201D_;
   public int spr_u2031_ = -1;

   public int spr_u251D__uFE3B_/* $VF was: spr┝︻ */() {
      return this.spr_u203C_;
   }

   public int spr_uFEFF__u2014__uFE3B_/* $VF was: spr﻿—︻ */() {
      return this.spr_u2018_;
   }

   public sprgbd() {
      this.spr_u201C_ = -1;
      this.spr_u2018_ = -1;
      this.spr_u201D_ = -1;
      this.spr_u2019_ = null;
      this.spr_u00A9_ = null;
      this.spr_u00AE_ = null;
      this.spr_u00B6_ = -1;
      this.spr_u2020_ = false;
      this.spr_u2026_ = false;
   }

   public int spr_u2581__uFE34_/* $VF was: spr▁︴ */() {
      return this.spr_u201D_;
   }

   public int spr_u2579__uFE34_/* $VF was: spr╹︴ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u215E__uFE34_/* $VF was: spr⅞︴ */() {
      return this.spr_u2019_;
   }

   public byte[] spr_u2544__uFE34_/* $VF was: spr╄︴ */() {
      return this.spr_u00AE_;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2019_ != null) {
         sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2019_, (byte)0);
         this.spr_u2019_ = null;
      }
   }

   public short spr_u25A6__uFE34_/* $VF was: spr▦︴ */() {
      return this.spr_u201C_;
   }

   public byte[] spr_u257A__uFE34_/* $VF was: spr╺︴ */() {
      return this.spr_u00A9_;
   }

   public void spr_u2517__uFE34_/* $VF was: spr┗︴ */(sprgbd sprgbd) {
      this.spr_u203C_ = sprgbd.spr_u203C_;
      this.spr_u2031_ = sprgbd.spr_u2031_;
      this.spr_u201C_ = sprgbd.spr_u201C_;
      this.spr_u2018_ = sprgbd.spr_u2018_;
      this.spr_u201D_ = sprgbd.spr_u201D_;
      this.spr_u2019_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(sprgbd.spr_u2019_);
   }
}
