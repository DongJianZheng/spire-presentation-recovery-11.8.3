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

public class sprbyd implements sprfh {
   public final sprije spr_u203C_;
   public final sprsud spr_u201D_;
   public final java.security.Key spr_u2031_;

   @Override
   public Object spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */() throws sprzod, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
      Cipher cipher = this.spr_u201D_.spr_u25CF__u21A1_/* $VF was: spr●↡ */(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */());
      sprvva sprvva = (sprvva)this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */();
      sprtzd sprtzd = this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */();
      if (sprvva != null && !(sprvva instanceof sprcre)) {
         try {
            AlgorithmParameters algorithmparameters = this.spr_u201D_.spr_u253C__u21A0_/* $VF was: spr┼↠ */(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */());

            try {
               sproib.spr_u203C__u2022_/* $VF was: spr‼• */(algorithmparameters, sprvva);
            } catch (IOException ioexception) {
               throw new sprzod(sprqsia.spr_u2156__u201C_/* $VF was: spr⅖“ */("0M'P'\u001f1Z6P1V;Xu^9X:M<K=RuO4M4R0K0M&\u0011"), ioexception);
            }

            cipher.init(2, this.spr_u2031_, algorithmparameters);
            return cipher;
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            if (!sprtzd.equals(spripd.spr_uFEFF__u2014_)
               && !sprtzd.equals(spripd.spr_u233B_)
               && !sprtzd.equals(spripd.spr_uFE34_)
               && !sprtzd.equals(spripd.spr_uFE3C_)
               && !sprtzd.equals(spripd.spr_u203B_)) {
               throw nosuchalgorithmexception;
            }

            cipher.init(2, this.spr_u2031_, new IvParameterSpec(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
         }
      } else {
         if (sprtzd.equals(spripd.spr_uFEFF__u2014_) || sprtzd.equals(spripd.spr_u233B_) || sprtzd.equals(spripd.spr_uFE3B_)) {
            byte[] abyte = new byte[8];
            boolean flag = true;
            cipher.init(2, this.spr_u2031_, new IvParameterSpec(abyte));
            return cipher;
         }

         cipher.init(2, this.spr_u2031_);
      }

      return cipher;
   }

   public sprbyd(sprsud sprsud, sprije sprije, Key key) {
      this.spr_u201D_ = sprsud;
      this.spr_u203C_ = sprije;
      this.spr_u2031_ = key;
   }
}
