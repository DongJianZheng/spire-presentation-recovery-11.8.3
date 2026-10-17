package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;

public class sprbwd implements spram {
   public final java.security.Key spr_u203C_;
   public final sprije spr_u201D_;
   public final sprzxd spr_u2031_;

   public sprbwd(sprzxd sprzxd, sprije sprije, Key key) {
      this.spr_u2031_ = sprzxd;
      this.spr_u201D_ = sprije;
      this.spr_u203C_ = key;
   }

   @Override
   public Object spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */() throws sprlqd, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
      Mac mac = this.spr_u2031_.spr_u258A__u21A1_/* $VF was: spr▊↡ */(this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */());
      spra spra = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */();
      String s = this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
      if (spra != null && !(spra instanceof sprcre)) {
         try {
            AlgorithmParameters algorithmparameters = this.spr_u2031_.spr_u253C__u21A0_/* $VF was: spr┼↠ */(this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */());
            sprwrd.spr_u203C__u2022_/* $VF was: spr‼• */(algorithmparameters, spra);
            mac.init(this.spr_u203C_, algorithmparameters.getParameterSpec(IvParameterSpec.class));
            return mac;
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw nosuchalgorithmexception;
         }
      } else {
         mac.init(this.spr_u203C_);
         return mac;
      }
   }
}
