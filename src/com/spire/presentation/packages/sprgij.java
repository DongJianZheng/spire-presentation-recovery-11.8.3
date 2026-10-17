package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

public class sprgij {
   public static final sprlem[] spr_u2031_;

   public static String spr_u254B__u233E_/* $VF was: spr╋⌾ */(BigInteger biginteger) {
      return new sprscf(biginteger.toByteArray()).toString();
   }

   public static sprkik spr_u233A__u2022_/* $VF was: spr⌺• */(RSAPublicKey rsapublickey) {
      return rsapublickey instanceof sprbjj
         ? ((sprbjj)rsapublickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */()
         : new sprkik(false, rsapublickey.getModulus(), rsapublickey.getPublicExponent());
   }

   static {
      sprlem[] asprlem = new sprlem[4];
      boolean flag = true;
      asprlem[0] = sprdl.spr_u252A_;
      asprlem[1] = sprhl.spr_u232E__uFEFF__u2014_;
      asprlem[2] = sprdl.spr_u2504__uFEFF__u2014_;
      asprlem[3] = sprdl.spr_u2545_;
      spr_u2031_ = asprlem;
   }

   public static String spr_u2546__u233E_/* $VF was: spr╆⌾ */(BigInteger biginteger) {
      return new sprscf(biginteger.toByteArray(), 32).toString();
   }

   public static boolean spr_u2511__u233E_/* $VF was: spr┑⌾ */(sprlem sprlem) {
      int i;
      for (int j = i = 0; j != spr_u2031_.length; j = ++i) {
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spr_u2031_[i])) {
            return true;
         }
      }

      return false;
   }

   public static sprkik spr_u25D1__u2031_/* $VF was: spr◑‱ */(RSAPrivateKey rsaprivatekey) {
      if (rsaprivatekey instanceof sprcoj) {
         return ((sprcoj)rsaprivatekey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      } else if (rsaprivatekey instanceof RSAPrivateCrtKey) {
         RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)rsaprivatekey;
         return new sprkhk(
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
         return new sprkik(true, rsaprivatekey1.getModulus(), rsaprivatekey1.getPrivateExponent());
      }
   }
}
