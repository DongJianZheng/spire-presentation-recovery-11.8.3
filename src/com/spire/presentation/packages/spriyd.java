package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class spriyd extends sprbrd {
   private sprzxd spr_u2031_ = new sprzxd(new sprypd());

   public spriyd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprzxd(new sprqrd(provider));
      return this;
   }

   @Override
   public byte[] spr_u2528__uFEFF__u2014_/* $VF was: spr┨﻿— */(byte[] abyte, sprije sprije, int i) throws sprlqd {
      sprkee sprkee = com.spire.presentation.packages.sprkee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
      sprryca sprryca = new sprryca();
      sprryca.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, sprkee.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprkee.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
      return ((sprnld)sprryca.spr_u2122__u2031_/* $VF was: spr™‱ */(i)).spr_u2447_/* $VF was: spr⑇ */();
   }

   public spriyd(sprtzd sprtzd, char[] achar) {
      super(sprtzd, achar);
   }

   @Override
   public byte[] spr_u251C__u21A0_/* $VF was: spr├↠ */(sprije sprije, byte[] abyte, spreya spreya) throws sprlqd {
      Key key = this.spr_u2031_.spr_u2503__u2042_/* $VF was: spr┃⁂ */(spreya);
      Cipher cipher = this.spr_u2031_.spr_u257B__u21A0_/* $VF was: spr╻↠ */(sprije.spr_u250F_/* $VF was: spr┏ */());

      try {
         IvParameterSpec ivparameterspec = new IvParameterSpec(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         byte b0 = 3;
         cipher.init(3, new SecretKeySpec(abyte, cipher.getAlgorithm()), ivparameterspec);
         return cipher.wrap(key);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_~RqSk\u001coNp_zOl\u001c|SqHzRk\u001czR|NfLkUpR?WzE%\u001c"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public spriyd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprzxd(new sprbqd(s));
      return this;
   }
}
