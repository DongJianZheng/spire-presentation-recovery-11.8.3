package com.spire.presentation.packages;

public abstract class sprowca implements sprt {
   public int spr_u203C_;
   public char[] spr_u201D_;
   public byte[] spr_u2031_;

   @Deprecated
   public String spr_u2522_/* $VF was: spr┢ */() {
      return sprraia.spr_u2159__u21C6__uFEFF__u2014_/* $VF was: spr⅙⇆﻿— */(this.spr_u201D_);
   }

   @Deprecated
   public byte[] spr_u00A9__u215B_/* $VF was: spr©⅛ */() {
      return this.spr_u2501__u2031_/* $VF was: spr━‱ */();
   }

   public int spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u203C_;
   }

   public String spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0012\u0005");
   }

   public String spr_u250F_/* $VF was: spr┏ */() {
      return sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\fv\u0014\u0000\u0014\u0007");
   }

   @Deprecated
   public sprowca(String s, sprije sprije) {
      this(sprraia.spr_u2553__u21C6__uFEFF__u2014_/* $VF was: spr╓⇆﻿— */(s), sprije);
   }

   public sprowca(char[] achar, sprije sprije) {
      if (!sprije.spr_u2517__u21C6_/* $VF was: spr┗⇆ */().equals(sprm.spr_u2510_)) {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006< '#\"< '77r87*r77!;%3';<<s3?5< :&;?ir"))
               .append(sprije.spr_u2517__u21C6_/* $VF was: spr┗⇆ */())
               .toString()
         );
      }

      sprkee sprkee = com.spire.presentation.packages.sprkee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */());
      this.spr_u201D_ = (char[])achar.clone();
      this.spr_u2031_ = sprkee.spr_u2501__u2031_/* $VF was: spr━‱ */();
      this.spr_u203C_ = sprkee.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue();
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return null;
   }

   @Deprecated
   public sprowca(String s, byte[] abyte, int i) {
      this(sprraia.spr_u2553__u21C6__uFEFF__u2014_/* $VF was: spr╓⇆﻿— */(s), abyte, i);
   }

   public sprowca(char[] achar, byte[] abyte, int i) {
      this.spr_u201D_ = (char[])achar.clone();
      this.spr_u2031_ = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(abyte);
      this.spr_u203C_ = i;
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u2031_);
   }

   public abstract sprnld spr_u2339__u201C_/* $VF was: spr⌹“ */(String s);
}
