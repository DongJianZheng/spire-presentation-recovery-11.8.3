package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;

public class sprknl implements sprzz {
   public final sprdul spr_u203C_;
   public final java.security.Key spr_u201D_;
   public final sprddm spr_u2031_;

   public sprknl(sprdul sprdul, sprddm sprddm, Key key) {
      this.spr_u203C_ = sprdul;
      this.spr_u2031_ = sprddm;
      this.spr_u201D_ = key;
   }

   @Override
   public Object spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */() throws sprlyl, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
      Mac mac = this.spr_u203C_.spr_u2582__u246B_/* $VF was: spr▂⑫ */(this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */());
      sprco sprco = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
      String s = this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
      if (sprco != null && !(sprco instanceof sprfan)) {
         try {
            AlgorithmParameters algorithmparameters = this.spr_u203C_.spr_u2545__u246B_/* $VF was: spr╅⑫ */(this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */());
            sproul.spr_u3027__u233C_/* $VF was: spr〧⌼ */(algorithmparameters, sprco);
            mac.init(this.spr_u201D_, algorithmparameters.getParameterSpec(AlgorithmParameterSpec.class));
            return mac;
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw nosuchalgorithmexception;
         }
      } else {
         mac.init(this.spr_u201D_);
         return mac;
      }
   }
}
