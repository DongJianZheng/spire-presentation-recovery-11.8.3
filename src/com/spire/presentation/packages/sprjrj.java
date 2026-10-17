package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class sprjrj {
   public static spryye spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
         return new sprquk(
            dhprivatekey.getX(), new sprwsk(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG(), null, dhprivatekey.getParams().getL())
         );
      } else {
         throw new InvalidKeyException(
            spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b[\u0006\u001d\u001c\u001a\u0001^\rT\u001cS\u000eCH~ \u001a\u0018H\u0001L\tN\r\u001a\u0003_\u0011\u0014")
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = 2 << 3 ^ 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprczj) {
         return ((sprczj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      } else if (publickey instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)publickey;
         return new sprryk(dhpublickey.getY(), new sprwsk(dhpublickey.getParams().getP(), dhpublickey.getParams().getG(), null, dhpublickey.getParams().getL()));
      } else {
         throw new InvalidKeyException(sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bs\u00065\u001c2\u0001v\r|\u001c{\u000ekHV 2\u0018g\n~\u0001qHy\rkF"));
      }
   }
}
