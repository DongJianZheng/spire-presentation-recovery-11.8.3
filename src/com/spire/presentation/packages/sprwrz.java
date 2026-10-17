package com.spire.presentation.packages;

@sprtea
public final class sprwrz {
   public static void spr_u232B__u25CD_/* $VF was: spr⌫◍ */(Object object) {
      spr_u201D__u25CD_/* $VF was: spr”◍ */(object, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fjZmS|"));
   }

   public static void spr_u201D__u25CD_/* $VF was: spr”◍ */(Object object, String s) {
      if (object == null) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, s).append(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b.706c,,6c &b-7/.")).toString());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 2 ^ 1;
      int k1 = 2 << 3 ^ 2;
      int l1 = (2 ^ 5) << 4 ^ 5 << 1;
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
