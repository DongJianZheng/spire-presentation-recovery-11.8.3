package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class sprwob {
   public static sprhgb spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
         return new sprrkd(
            dhprivatekey.getX(), new sprzmd(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG(), null, dhprivatekey.getParams().getL())
         );
      } else {
         throw new InvalidKeyException(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\rxKbL\u007f\bs\u0002b\u0005p\u00156(^Lf\u001e\u007f\u001aw\u0018sL}\toB"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 1;
      int k1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = 4 << 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sprhgb spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)publickey;
         return new sprmgd(dhpublickey.getY(), new sprzmd(dhpublickey.getParams().getP(), dhpublickey.getParams().getG(), null, dhpublickey.getParams().getL()));
      } else {
         throw new InvalidKeyException(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("z3wumrp6|<m;\u007f+9\u0016Qri'{>p199|+7"));
      }
   }
}
