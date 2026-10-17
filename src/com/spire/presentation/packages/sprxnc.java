package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class sprxnc {
   public static sprhgb spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)publickey;
         return new sprmgd(dhpublickey.getY(), new sprzmd(dhpublickey.getParams().getP(), dhpublickey.getParams().getG(), null, dhpublickey.getParams().getL()));
      } else {
         throw new InvalidKeyException(
            sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010N\u001d\b\u0007\u000f\u001aK\u0016A\u0007F\u0015VSk;\u000f\u0003Z\u0011C\u001aLSD\u0016V]")
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1;
      int l1 = 4 << 3 ^ 5;
      int i2 = 4 << 3 ^ 3;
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

   public static sprhgb spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
         return new sprrkd(
            dhprivatekey.getX(), new sprzmd(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG(), null, dhprivatekey.getParams().getL())
         );
      } else {
         throw new InvalidKeyException(sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\t|OfH{\fw\u0006f\u0001t\u00112,ZHb\u001a{\u001es\u001cwHy\rkF"));
      }
   }
}
