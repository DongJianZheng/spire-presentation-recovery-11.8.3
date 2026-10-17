package com.spire.presentation.packages;

@sprtea
public class sprrto extends spraro {
   private int spr_u203B_;
   private long spr_u00A7_;
   private int spr_u2046_;
   private long spr_u2122_;
   private int spr_u2021_;
   private int spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private long spr_u2031_;

   public void spr_u257A__u251B_/* $VF was: spr╺┛ */(int i) {
      this.spr_u203B_ = i;
   }

   public void spr_u2504__u00A7_/* $VF was: spr┄§ */(int i) {
      this.spr_u2046_ = i;
   }

   public void spr_u2502__u251C_/* $VF was: spr│├ */(long i) {
      this.spr_u00A7_ = i;
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u252F__u2013_/* $VF was: spr┯– */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2046_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u00A9_);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)(this.spr_u00AE_ & 65535));
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)(this.spr_u2022_ & 65535));
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2019_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u00A7_ & 4294967295L));
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203B_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2021_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u2122_ & 4294967295L));
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u2031_ & 4294967295L));
   }

   public void spr_u215E__u2517_/* $VF was: spr⅞┗ */(int i) {
      this.spr_u2019_ = i;
   }

   public int spr_u00AE__u251B_/* $VF was: spr®┛ */() {
      return this.spr_u203B_;
   }

   public int spr_u2594__u251B_/* $VF was: spr▔┛ */() {
      return this.spr_u2022_;
   }

   public int spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */() {
      return this.spr_u2019_;
   }

   public void spr_u2595__u251B_/* $VF was: spr▕┛ */(long i) {
      this.spr_u2122_ = i;
   }

   public int spr_u2122__u2517_/* $VF was: spr™┗ */() {
      return this.spr_u2021_;
   }

   public void spr_u2519__u00A7_/* $VF was: spr┙§ */(int i) {
      this.spr_u00A9_ = i;
   }

   public int spr_u2042__u251B_/* $VF was: spr⁂┛ */() {
      return this.spr_u00AE_;
   }

   public void spr_u2553__u251B_/* $VF was: spr╓┛ */(int i) {
      this.spr_u2022_ = i;
   }

   public void spr_u215C__u2517_/* $VF was: spr⅜┗ */(int i) {
      this.spr_u00AE_ = i;
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 40;
   }

   @Override
   public int spr_u232C__u251B_/* $VF was: spr⌬┛ */() {
      if (((this.spr_u2022_ & 65535) == 32 || (this.spr_u2022_ & 65535) == 16) && this.spr_u2019_ == 3) {
         return 12;
      }

      if ((this.spr_u2022_ & 65535) > 8) {
         return 0;
      }

      int i = (this.spr_u2122_ & 4294967295L) != 0L ? (int)(this.spr_u2122_ & 4294967295L) : 1 << (this.spr_u2022_ & 65535);
      byte b0 = 4;
      return i * b0;
   }

   public long spr_u3020__u2517_/* $VF was: spr〠┗ */() {
      return this.spr_u2122_;
   }

   public void spr_u2242__u251C_/* $VF was: spr≂├ */(int i) {
      this.spr_u2021_ = i;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2046_;
   }

   public long spr_u2120__u2517_/* $VF was: spr℠┗ */() {
      return this.spr_u2031_;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u00A9_;
   }

   public void spr_u2500__u251C_/* $VF was: spr─├ */(long i) {
      this.spr_u2031_ = i;
   }

   public long spr_u224B__u251B_/* $VF was: spr≋┛ */() {
      return this.spr_u00A7_;
   }
}
