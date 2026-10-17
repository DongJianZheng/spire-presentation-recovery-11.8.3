package com.spire.presentation.packages;

import java.io.IOException;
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

public class sprarl implements spryu {
   public final sprddm spr_u203C_;
   public final sprpvl spr_u201D_;
   public final java.security.Key spr_u2031_;

   @Override
   public Object spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */() throws sprcsl, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
      Cipher cipher = this.spr_u201D_.spr_u253C__u2327_/* $VF was: spr┼⌧ */(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */());
      sprxgf sprxgf = (sprxgf)this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */();
      sprlem sprlem = this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */();
      if (sprxgf != null && !(sprxgf instanceof sprfan)) {
         try {
            AlgorithmParameters algorithmparameters = this.spr_u201D_.spr_u2545__u246B_/* $VF was: spr╅⑫ */(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */());

            try {
               sprnbi.spr_u3027__u233C_/* $VF was: spr〧⌼ */(algorithmparameters, sprxgf);
            } catch (IOException ioexception) {
               throw new sprcsl(
                  sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0002a\u0015|\u00153\u0003v\u0004|\u0003z\ttGr\u000bt\ba\u000eg\u000f~Gc\u0006a\u0006~\u0002g\u0002a\u0014="
                  ),
                  ioexception
               );
            }

            cipher.init(2, this.spr_u2031_, algorithmparameters);
            return cipher;
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            if (!sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u250D_)
               && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u232E_)
               && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u2013_)
               && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u21A0_)
               && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u2022_)) {
               throw nosuchalgorithmexception;
            }

            cipher.init(2, this.spr_u2031_, new IvParameterSpec(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
         }
      } else {
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u250D_) || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u232E_) || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u2511_)) {
            byte[] abyte = new byte[8];
            boolean flag = true;
            cipher.init(2, this.spr_u2031_, new IvParameterSpec(abyte));
            return cipher;
         }

         cipher.init(2, this.spr_u2031_);
      }

      return cipher;
   }

   public sprarl(sprpvl sprpvl, sprddm sprddm, Key key) {
      this.spr_u201D_ = sprpvl;
      this.spr_u203C_ = sprddm;
      this.spr_u2031_ = key;
   }
}
