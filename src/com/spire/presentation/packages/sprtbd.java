package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;

public class sprtbd {
   public static final sprtzd[] spr_u2031_;

   public static sprhgb spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof DSAPrivateKey) {
         DSAPrivateKey dsaprivatekey = (DSAPrivateKey)privatekey;
         return new sprlnd(
            dsaprivatekey.getX(), new sprcld(dsaprivatekey.getParams().getP(), dsaprivatekey.getParams().getQ(), dsaprivatekey.getParams().getG())
         );
      } else {
         throw new InvalidKeyException(
            sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00065\u000bs\u0011t\f0\u0000:\u0011=\u0003-E\u00106\u0015E$\u0017=\u00135\u00111E?\u0000-K")
         );
      }
   }

   public static boolean spr_u00AC__u2022_/* $VF was: spr¬• */(sprtzd sprtzd) {
      int i;
      for (int j = i = 0; j != spr_u2031_.length; j = ++i) {
         if (sprtzd.equals(spr_u2031_[i])) {
            return true;
         }
      }

      return false;
   }

   static {
      sprtzd[] asprtzd = new sprtzd[2];
      boolean flag = true;
      asprtzd[0] = sprtk.spr_u2327_;
      asprtzd[1] = sprdh.spr_u2026_;
      spr_u2031_ = asprtzd;
   }

   public static sprhgb spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof DSAPublicKey) {
         DSAPublicKey dsapublickey = (DSAPublicKey)publickey;
         return new spruld(dsapublickey.getY(), new sprcld(dsapublickey.getParams().getP(), dsapublickey.getParams().getQ(), dsapublickey.getParams().getG()));
      } else {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0006I@SGN\u0003B\tS\u000eA\u001e\u0007#t&\u0007\u0017R\u0005K\u000eDGL\u0002^]\u0007"))
               .append(publickey.getClass().getName())
               .toString()
         );
      }
   }
}
