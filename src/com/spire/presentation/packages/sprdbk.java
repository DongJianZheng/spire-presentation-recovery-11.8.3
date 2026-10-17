package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;

public class sprdbk {
   public static sprhfm spr_u215D__u2440_/* $VF was: spr⅝⑀ */(ECGenParameterSpec ecgenparameterspec, sprqw sprqw) {
      return spr_u3004__u2440_/* $VF was: spr〄⑀ */(ecgenparameterspec.getName(), sprqw);
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      return publickey instanceof sproyj ? ((sproyj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */() : sprqpj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
   }

   public static sprhfm spr_u3004__u2440_/* $VF was: spr〄⑀ */(String s, sprqw sprqw) {
      if (null != s && s.length() >= 1) {
         int i;
         if ((i = s.indexOf(32)) > 0) {
            s = s.substring(i + 1);
         }

         sprlem sprlem = spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
         if (null == sprlem) {
            return sprqpj.spr_u25A1__u233E_/* $VF was: spr□⌾ */(s);
         }

         sprhfm sprhfm = sprqpj.spr_u2542__u233E_/* $VF was: spr╂⌾ */(sprlem);
         if (null == sprhfm && null != sprqw) {
            sprhfm = (sprhfm)sprqw.spr_u257C__u2013_/* $VF was: spr╼– */().get(sprlem);
         }

         return sprhfm;
      } else {
         return null;
      }
   }

   public static sprcgm spr_u2157__u2440_/* $VF was: spr⅗⑀ */(ECParameterSpec ecparameterspec, boolean i) {
      if (ecparameterspec instanceof sprxvh) {
         sprlem sprlem;
         if ((sprlem = sprqpj.spr_u2522__u2022_/* $VF was: spr┢• */(((sprxvh)ecparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) == null) {
            sprlem = new sprlem(((sprxvh)ecparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         }

         return new sprcgm(sprlem);
      } else {
         if (ecparameterspec == null) {
            return new sprcgm(sprpen.spr_u2031_);
         }

         sprgxh sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve());
         sprhfm sprhfm = new sprhfm(
            sprgxh,
            new sprfim(sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(sprgxh, ecparameterspec.getGenerator()), (boolean)i),
            ecparameterspec.getOrder(),
            BigInteger.valueOf(ecparameterspec.getCofactor()),
            ecparameterspec.getCurve().getSeed()
         );
         return new sprcgm(sprhfm);
      }
   }

   public static spryye spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      return privatekey instanceof sprtuj ? ((sprtuj)privatekey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */() : sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
   }


    private static  sprlem spr_u215B__u2031_(String arg0) {
        char c = arg0.charAt(0);
        if (c >= '0' && c <= '2') {
            try {
                return new sprlem(arg0);
            }
            catch (Exception exception) {
            }
        }
        return null;
    }
}
