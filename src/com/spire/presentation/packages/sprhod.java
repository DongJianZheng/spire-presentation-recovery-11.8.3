package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;

public class sprhod implements spram {
   public final sprzxd spr_u203C_;
   public final sprije spr_u201D_;
   public final java.security.Key spr_u2031_;

   public sprhod(sprzxd sprzxd, sprije sprije, Key key) {
      this.spr_u203C_ = sprzxd;
      this.spr_u201D_ = sprije;
      this.spr_u2031_ = key;
   }

   @Override
   public Object spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */() throws sprlqd, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
      Cipher cipher = this.spr_u203C_.spr_u25CF__u21A1_/* $VF was: spr●↡ */(this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */());
      spra spra = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */();
      String s = this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
      if (spra != null && !(spra instanceof sprcre)) {
         try {
            AlgorithmParameters algorithmparameters = this.spr_u203C_.spr_u253C__u21A0_/* $VF was: spr┼↠ */(this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */());
            sprwrd.spr_u203C__u2022_/* $VF was: spr‼• */(algorithmparameters, spra);
            cipher.init(2, this.spr_u2031_, algorithmparameters);
            return cipher;
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            if (!s.equals(spripd.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */())
               && !s.equals(sprpqd.spr_u00A9_)
               && !s.equals("1.3.6.1.4.1.188.7.1.1.2")
               && !s.equals(sprpqd.spr_u2022_)
               && !s.equals(sprpqd.spr_u2026_)
               && !s.equals(sprpqd.spr_u203C_)) {
               throw nosuchalgorithmexception;
            }

            cipher.init(2, this.spr_u2031_, new IvParameterSpec(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(spra).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
         }
      } else {
         if (s.equals(spripd.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */())
            || s.equals(sprpqd.spr_u00A9_)
            || s.equals("1.3.6.1.4.1.188.7.1.1.2")
            || s.equals("1.2.840.113533.7.66.10")) {
            byte[] abyte = new byte[8];
            boolean flag = true;
            cipher.init(2, this.spr_u2031_, new IvParameterSpec(abyte));
            return cipher;
         }

         cipher.init(2, this.spr_u2031_);
      }

      return cipher;
   }
}
