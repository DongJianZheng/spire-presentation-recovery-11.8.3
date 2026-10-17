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

public class sprdql implements sprzz {
   public final sprddm spr_u203C_;
   public final sprdul spr_u201D_;
   public final java.security.Key spr_u2031_;

   public sprdql(sprdul sprdul, sprddm sprddm, Key key) {
      this.spr_u201D_ = sprdul;
      this.spr_u203C_ = sprddm;
      this.spr_u2031_ = key;
   }

   @Override
   public Object spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */() throws sprlyl, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
      Cipher cipher = this.spr_u201D_.spr_u253C__u2327_/* $VF was: spr┼⌧ */(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */());
      sprco sprco = this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */();
      String s = this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
      if (sprco != null && !(sprco instanceof sprfan)) {
         try {
            AlgorithmParameters algorithmparameters = this.spr_u201D_.spr_u2545__u246B_/* $VF was: spr╅⑫ */(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */());
            sproul.spr_u3027__u233C_/* $VF was: spr〧⌼ */(algorithmparameters, sprco);
            cipher.init(2, this.spr_u2031_, algorithmparameters);
            return cipher;
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            if (!s.equals(sprpsl.spr_u2440_.spr_u2539__u2018_/* $VF was: spr┹‘ */())
               && !s.equals(sprmwl.spr_u2046_)
               && !s.equals("1.3.6.1.4.1.188.7.1.1.2")
               && !s.equals(sprmwl.spr_u00A7_)
               && !s.equals(sprmwl.spr_uFEFF__u2014_)
               && !s.equals(sprmwl.spr_u2020_)) {
               throw nosuchalgorithmexception;
            }

            cipher.init(2, this.spr_u2031_, new IvParameterSpec(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
         }
      } else {
         if (s.equals(sprpsl.spr_u2440_.spr_u2539__u2018_/* $VF was: spr┹‘ */())
            || s.equals(sprmwl.spr_u2046_)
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
