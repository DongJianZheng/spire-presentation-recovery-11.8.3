package com.spire.presentation.packages;

import java.security.AccessController;
import java.util.List;

public class sprpch {
   public static sprszm spr_u253F__u2339_/* $VF was: spr┿⌹ */(sprco... asprco) {
      return new sprcen(asprco);
   }

   public static byte[] spr_u3028__u232E_/* $VF was: spr〨⌮ */(byte[] abyte, int i) {
      if (abyte.length != i) {
         throw new IllegalArgumentException(spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0010}\u0016}Sz\u0007{\u001ag\u0014)\u001c|\u0007)\u001coS{\u0012g\u0014l"));
      } else {
         return abyte;
      }
   }

   @Deprecated
   public static <T> List<T> spr_u2449__u2339_/* $VF was: spr⑉⌹ */(Class<T> oclass, sprszm sprszm) {
      return (List<T>)AccessController.doPrivileged(new sprcmh(sprszm, oclass));
   }

   public static sprszm spr_u2533__u232E_/* $VF was: spr┳⌮ */(List<? extends sprco> list) {
      sprco[] asprco = new sprco[0];
      boolean flag = true;
      return new sprcen(list.toArray(asprco));
   }

   public static byte[] spr_u258A__u232E_/* $VF was: spr▊⌮ */(byte[] abyte) {
      if (abyte.length >= 1 && abyte.length <= 32) {
         return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      } else {
         throw new IllegalArgumentException(spravr.spr_u2156__u201C_/* $VF was: spr⅖“ */(")Z2\\2\u00195M4P(^fV3MfV \u00194X(^#"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3 ^ 5;
      int k1 = 4 << 4 ^ (3 ^ 5) << 1;
      int l1 = 1 << 3 ^ 2;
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
}
