package com.spire.presentation.packages;

public abstract class sprjpd implements sprqn {
   private int spr_u203C_ = 1;
   private char[] spr_u2031_;

   @Override
   public int spr_u2031__uFEFF__u2014_/* $VF was: spr‱﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public byte[] spr_u2528__uFEFF__u2014_/* $VF was: spr┨﻿— */(byte[] abyte, sprije sprije, int i) throws sprlqd {
      sprkee sprkee = com.spire.presentation.packages.sprkee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
      sprryca sprryca = new sprryca();
      sprryca.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, sprkee.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprkee.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
      return ((sprnld)sprryca.spr_u2122__u2031_/* $VF was: spr™‱ */(i)).spr_u2447_/* $VF was: spr⑇ */();
   }

   public sprnld spr_u2541__u21A1_/* $VF was: spr╁↡ */(sprije sprije, sprije sprije2, byte[] abyte, byte[] abyte1) throws sprlqd {
      spryn sprynx;
      spryn sprynx__local22_13 = sprynx = sprcvd.spr_u257B__u21A0_/* $VF was: spr╻↠ */(sprije.spr_u250F_/* $VF was: spr┏ */());
      boolean flag = false;
      sprynx__local22_13.spr_u2510_/* $VF was: spr┐ */(
         false, new sprnjd(new sprnld(abyte), sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
      );

      try {
         return new sprnld(sprynx__local22_13.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte1, 0, abyte1.length));
      } catch (sprpjd sprpjd) {
         throw new sprlqd(
            new StringBuilder().insert(0, sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */(" P4\\9[uJ:\u001e P\"L4NuU0Go\u001e")).append(sprpjd.getMessage()).toString(),
            sprpjd
         );
      }
   }

   @Override
   public char[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u2031_;
   }

   public sprjpd(char[] achar) {
      this.spr_u2031_ = achar;
   }

   public sprjpd spr_u2533__u21A1_/* $VF was: spr┳↡ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }
}
