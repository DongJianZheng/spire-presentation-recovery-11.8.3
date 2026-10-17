package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;

public class sprkck {
   public static final sprlem[] spr_u2031_;

   public static spryye spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof DSAPrivateKey) {
         DSAPrivateKey dsaprivatekey = (DSAPrivateKey)privatekey;
         return new sprusk(
            dsaprivatekey.getX(), new sprmqk(dsaprivatekey.getParams().getP(), dsaprivatekey.getParams().getQ(), dsaprivatekey.getParams().getG())
         );
      } else {
         throw new InvalidKeyException(
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\\\u000e\u001a\u0014\u001d\tY\u0005S\u0014T\u0006D@y3|@M\u0012T\u0016\\\u0014X@V\u0005DN")
         );
      }
   }

   public static String spr_u2326__u2444_/* $VF was: spr⌦⑄ */(BigInteger biginteger, DSAParams dsaparams) {
      return new sprscf(
            sproze.spr_u2510__u2021_/* $VF was: spr┐‡ */(
               biginteger.toByteArray(), dsaparams.getP().toByteArray(), dsaparams.getQ().toByteArray(), dsaparams.getG().toByteArray()
            )
         )
         .toString();
   }

   public static boolean spr_u2509__u2444_/* $VF was: spr┉⑄ */(sprlem sprlem) {
      int i;
      for (int j = i = 0; j != spr_u2031_.length; j = ++i) {
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spr_u2031_[i])) {
            return true;
         }
      }

      return false;
   }

   static {
      sprlem[] asprlem = new sprlem[3];
      boolean flag = true;
      asprlem[0] = sprbr.spr_u2339_;
      asprlem[1] = sprgt.spr_u00AE_;
      asprlem[2] = sprbr.spr_u250C_;
      spr_u2031_ = asprlem;
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprgbk) {
         return ((sprgbk)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      }

      if (publickey instanceof DSAPublicKey) {
         return new sprgbk((DSAPublicKey)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      }

      try {
         byte[] abyte = publickey.getEncoded();
         return new sprgbk(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte)).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      } catch (Exception exception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprusc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fl\u0001*\u001b-\u0006i\nc\u001bd\ttOI<LO}\u001ao\u0003d\f-\u0004h\u00167O"))
               .append(publickey.getClass().getName())
               .toString()
         );
      }
   }

   public static sprmqk spr_u322E__u20DE__u2440_/* $VF was: spr㈮⃞⑀ */(DSAParams dsaparams) {
      return dsaparams != null ? new sprmqk(dsaparams.getP(), dsaparams.getQ(), dsaparams.getG()) : null;
   }
}
