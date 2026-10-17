package com.spire.presentation.packages;

import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

public class spremc {
   public static final sprtzd[] spr_u2031_;

   public static boolean spr_u222E__u2022_/* $VF was: spr∮• */(sprtzd sprtzd) {
      int i;
      for (int j = i = 0; j != spr_u2031_.length; j = ++i) {
         if (sprtzd.equals(spr_u2031_[i])) {
            return true;
         }
      }

      return false;
   }

   public static sprmtc spr_u233A__u2022_/* $VF was: spr⌺• */(RSAPublicKey rsapublickey) {
      return new sprmtc(false, rsapublickey.getModulus(), rsapublickey.getPublicExponent());
   }

   public static sprmtc spr_u25D1__u2031_/* $VF was: spr◑‱ */(RSAPrivateKey rsaprivatekey) {
      if (rsaprivatekey instanceof RSAPrivateCrtKey) {
         RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)rsaprivatekey;
         return new sprisc(
            rsaprivatecrtkey.getModulus(),
            rsaprivatecrtkey.getPublicExponent(),
            rsaprivatecrtkey.getPrivateExponent(),
            rsaprivatecrtkey.getPrimeP(),
            rsaprivatecrtkey.getPrimeQ(),
            rsaprivatecrtkey.getPrimeExponentP(),
            rsaprivatecrtkey.getPrimeExponentQ(),
            rsaprivatecrtkey.getCrtCoefficient()
         );
      } else {
         RSAPrivateKey rsaprivatekey1 = rsaprivatekey;
         return new sprmtc(true, rsaprivatekey1.getModulus(), rsaprivatekey1.getPrivateExponent());
      }
   }

   static {
      sprtzd[] asprtzd = new sprtzd[4];
      boolean flag = true;
      asprtzd[0] = sprm.spr_u2523_;
      asprtzd[1] = sprs.spr_u257A_;
      asprtzd[2] = sprm.spr_u2440_;
      asprtzd[3] = sprm.spr_u2247_;
      spr_u2031_ = asprtzd;
   }
}
