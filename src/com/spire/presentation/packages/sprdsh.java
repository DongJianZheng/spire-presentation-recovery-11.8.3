package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class sprdsh {
   public static spryye spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
         return new sprquk(
            dhprivatekey.getX(), new sprwsk(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG(), null, dhprivatekey.getParams().getL())
         );
      } else {
         throw new InvalidKeyException(
            sprhhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u0000\nF\u0010A\r\u0005\u0001\u000f\u0010\b\u0002\u0018D%,A\u0014\u0013\r\u0017\u0005\u0015\u0001A\u000f\u0004\u001dO"
            )
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 2;
      int k1 = 4 << 3 ^ 3;
      int l1 = 4 << 4 ^ 1;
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

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)publickey;
         return new sprryk(dhpublickey.getY(), new sprwsk(dhpublickey.getParams().getP(), dhpublickey.getParams().getG(), null, dhpublickey.getParams().getL()));
      } else {
         throw new InvalidKeyException(
            sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015L\u0018\n\u0002\r\u001fI\u0013C\u0002D\u0010TVi>\r\u0006X\u0014A\u001fNVF\u0013TX")
         );
      }
   }
}
