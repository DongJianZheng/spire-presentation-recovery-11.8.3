package com.spire.presentation.packages;

public abstract class sprzuda extends spryhda {
   public byte[] spr_u2031_;

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return (byte[])this.spr_u2031_.clone();
   }

   public static sprzuda spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.KeyedHashAlgorithm");
   }

   public static sprzuda spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (sprzuda)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }

   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (this.spr_u203C_ != 0) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mw\u007f2esh5r2dw&qnshucv&sr2rzoa&arsrw(")));
      }

      this.spr_u253E__u215E_/* $VF was: spr┾⅞ */();
      this.spr_u2031_ = (byte[])abyte.clone();
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      this.spr_u253E__u215E_/* $VF was: spr┾⅞ */();
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   private void spr_u253E__u215E_() {
      if (this.spr_u2031_ != null) {
         sprjgga.spr_u252E__u2242_(this.spr_u2031_, 0, this.spr_u2031_.length);
      }

   }
}
