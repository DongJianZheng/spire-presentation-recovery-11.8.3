package com.spire.presentation.packages;

@sprtea
public class sprsrp {
   public static String spr_u2120__u252A_/* $VF was: spr℠┪ */(char i) {
      return i != 8235 && i != 8238 ? "ltr" : "rtl";
   }

   public static char spr_u2547__u252A_/* $VF was: spr╇┪ */(String s, String s1) {
      if ("dir".equals(s)) {
         return (char)("ltr".equals(s1) ? '\u202a' : '\u202b');
      } else {
         return (char)("ltr".equals(s1) ? '\u202d' : '\u202e');
      }
   }

   public static String spr_u322F__u20E0__u252A_/* $VF was: spr㈯⃠┪ */(char i) {
      return i != 8235 && i != 8234 ? sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_vR") : "dir";
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 4;
      int l1 = (2 ^ 5) << 4 ^ 5;
      int i2 = 5 << 4 ^ 3 << 1;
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

   public static boolean spr_u215F__u2522_/* $VF was: spr⅟┢ */(char i) {
      return spr_u2505__u252A_/* $VF was: spr┅┪ */((char)i) ? i != 8236 : false;
   }

   private static boolean spr_u2505__u252A_(char arg0) {
      if (arg0 == 8234) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 8235) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 == 8237) {
               return ((1 & 1) != 0);
            } else {
               if (arg0 == 8238) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 != 8236) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }
}
