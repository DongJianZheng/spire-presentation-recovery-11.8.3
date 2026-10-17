package com.spire.presentation.packages;

@sprtea
public class sprvro {
   private sprzhp spr_u201D_;
   private sprlyo[] spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = 2 << 3;
      int i2 = 4 << 4 ^ 1 << 1;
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

   public static sprvro spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      sprvro sprvro = new sprvro();
      int j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      int k;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, (k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) & 65535);
      sprlyo[] asprlyo1 = new sprlyo[k];
      boolean flag = true;
      sprlyo[] asprlyo = asprlyo1;

      int l;
      for (int i1 = l = 0; i1 < (k & 65535); i1 = l) {
         int j1 = l;
         sprlyo entry = sprlyo.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (aint[l] & 65535));
         l++;
         asprlyo[j1] = entry;
      }

      sprvro.spr_u2031_ = asprlyo;
      sprvro.spr_u201D_ = sprzhp.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (j & 65535));
      return sprvro;
   }
}
