package com.spire.presentation.packages;

import java.io.IOException;

public final class sprvuca {
   public static sprbbe spr_u222B__u215A_/* $VF was: spr∫⅚ */(sprfte sprfte, char[] achar, byte[] abyte, int i, sprhgb sprhgb) {
      try {
         return spr_u3020__u215A_/* $VF was: spr〠⅚ */(
            sprfte.spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            achar,
            abyte,
            i,
            sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdcd.spr_u2328__u2023_/* $VF was: spr⌨‣ */(sprhgb).spr_u2018_/* $VF was: spr‘ */())
         );
      } catch (IOException ioexception) {
         throw new sprlcia(ioexception.getMessage());
      }
   }

   public static sprbbe spr_u2547__u215A_/* $VF was: spr╇⅚ */(String s, char[] achar, byte[] abyte, int i, sprhgb sprhgb) {
      try {
         return spr_u3020__u215A_/* $VF was: spr〠⅚ */(
            s, achar, abyte, i, sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdcd.spr_u2328__u2023_/* $VF was: spr⌨‣ */(sprhgb).spr_u2018_/* $VF was: spr‘ */())
         );
      } catch (IOException ioexception) {
         throw new sprlcia(ioexception.getMessage());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = (3 ^ 5) << 3 ^ 5;
      int i2 = 1 << 3 ^ 2 ^ 5;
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

   public static sprbbe spr_u3020__u215A_/* $VF was: spr〠⅚ */(String s, char[] achar, byte[] abyte, int i, sprmke sprmke) {
      if (!sprkuca.spr_u232B__u215A_/* $VF was: spr⌫⅚ */(s)) {
         throw new sprquha(
            sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("lJy[`Ny\u001eyQ-K~[-PbP nO{-_aYbLdJeS-IdJe\u001e]|H\u001eHPnLtNy[in\u007fW{_y[F[twcXb\u001ej[c[\u007f_yWbP")
         );
      }

      sprjdda sprjdda;
      if ((sprjdda = new sprjdda(sprkuca.spr_u2578__u215A_/* $VF was: spr╸⅚ */(s))) == null) {
      }

      spra spra = sprkuca.spr_u250F__u215A_/* $VF was: spr┏⅚ */(s, abyte, i);
      sprt sprt = sprkuca.spr_u25A5__u215A_/* $VF was: spr▥⅚ */(s, achar, spra);
      sprjdda.spr_u2510_/* $VF was: spr┐ */(true, sprt);
      byte[] abyte3 = new byte[0];
      boolean flag = true;

      byte[] abyte1;
      try {
         byte[] abyte2 = sprmke.spr_u2018_/* $VF was: spr‘ */();
         abyte1 = sprjdda.spr_u2543__u2013_/* $VF was: spr╃– */(abyte2, 0, abyte2.length);
      } catch (Exception exception) {
         throw new sprlcia(exception.getMessage());
      }

      sprtzd sprtzd = sprkuca.spr_u250E__u2159_/* $VF was: spr┎⅙ */(s);
      sprije sprije = new sprije(sprtzd, spra);
      return new sprbbe(sprije, abyte1);
   }
}
