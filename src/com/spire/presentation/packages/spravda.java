package com.spire.presentation.packages;

public abstract class spravda {
   public abstract byte[] spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(byte[] abyte);

   public abstract void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s);

   @Override
   public String toString() {
      String s = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this)
         .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         .substring(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().lastIndexOf(46) + 1);
      return new StringBuilder().insert(0, "System.Security.Cryptography.").append(s).toString();
   }

   public abstract void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda);

   public byte[] spr_u257F__u215E_/* $VF was: spr╿⅞ */(spryhda spryhda) {
      if (spryhda == null) {
         throw new sprkyja("hash");
      }

      this.spr_u2500__u215F_/* $VF was: spr─⅟ */(spryhda.toString());
      return this.spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(spryhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */());
   }
}
