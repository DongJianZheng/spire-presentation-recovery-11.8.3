package com.spire.presentation.packages;

@sprtea
public class sprytp {
   public static boolean spr_u233E__u2523_(char arg0, boolean arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprytp.spr_u2515__u252A_((char)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         boolean recoveredValue1 = com.spire.presentation.packages.sprytp.spr_u2157__u2522_((char)(arg0));
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return ((1 & 1) != 0);
         } else {
            if ((arg1 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               boolean recoveredValue2 = com.spire.presentation.packages.sprytp.spr_u00AC__u252A_((char)(arg0));
               if ((recoveredValue2 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   public static boolean spr_u00AC__u252A_/* $VF was: spr¬┪ */(char i) {
      switch (i) {
         case 37:
         case 43:
         case 45:
         case 47:

            return true;
         default:
            return false;
      }
   }

   public static boolean spr_u2339__u252A_/* $VF was: spr⌹┪ */(char i) {
      return i >= 1424 && i <= 1535 || i >= 64285 && i <= 64335;
   }

   public static boolean spr_u252C__u251F_/* $VF was: spr┬┟ */(int i) {
      return i >= 1536 && i <= 1791 || i >= 1872 && i <= 1919 || i >= 64336 && i <= 65023 || i >= 65136 && i <= 65279;
   }

   public static boolean spr_u25A6__u252A_(char arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprmnp.spr_u2046__u252A_((char)(arg0));
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == 0) {
         return ((1 & 1) != 0);
      } else {
         if (recoveredValue1 != 1) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public static boolean spr_u201C__u252A_/* $VF was: spr“┪ */(char i) {
      return spr_u252C__u251F_/* $VF was: spr┬┟ */(i);
   }

   public static boolean spr_u2018__u252A_/* $VF was: spr‘┪ */(int i) {
      if (i >= 131072 && i <= 173791) {
         return true;
      } else if (i >= 173824 && i <= 177983) {
         return true;
      } else if (i >= 177984 && i <= 178207) {
         return true;
      } else {
         return i >= 178208 && i <= 183983 ? true : i >= 194560 && i <= 195103;
      }
   }

   public static boolean spr_u2153__u252A_/* $VF was: spr⅓┪ */(char i) {
      return i >= 8704 && i <= 8959;
   }

   public static boolean spr_u222B__u2523_/* $VF was: spr∫┣ */(char i) {
      if (i >= 11904 && i <= 42191) {
         return true;
      } else if (i >= 43360 && i <= 43391) {
         return true;
      } else if (i >= 44032 && i <= 55295) {
         return true;
      } else if (i >= 63744 && i <= 64255) {
         return true;
      } else {
         return i >= 65072 && i <= 65103 ? true : i >= 65280 && i <= 65519;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = 2 << 3;
      int i2 = (3 ^ 5) << 3;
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

   public static boolean spr_uFE34__u252A_/* $VF was: spr︴┪ */(char i) {
      return i == 8206 || i == 8207 || i >= 8234 && i <= 8238;
   }

   public static boolean spr_u2544__u252A_/* $VF was: spr╄┪ */(char i) {
      switch (sprmnp.spr_u2046__u252A_/* $VF was: spr⁆┪ */((char)i)) {
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:

            return true;
         default:
            return false;
      }
   }

   public static boolean spr_u2555__u252A_/* $VF was: spr╕┪ */(char i) {
      return sprmnp.spr_u2545__u252A_/* $VF was: spr╅┪ */((char)i) == 0;
   }

   public static boolean spr_u2446__u2523_/* $VF was: spr⑆┣ */(char i) {
      return spr_u2339__u252A_/* $VF was: spr⌹┪ */((char)i) || spr_u201C__u252A_/* $VF was: spr“┪ */((char)i);
   }

   public static boolean spr_u2157__u2522_/* $VF was: spr⅗┢ */(char i) {
      switch (i) {
         case 1548:
         case 1643:
         case 1644:

            return true;
         default:
            return false;
      }
   }

   public static boolean spr_u2122__u2523_/* $VF was: spr™┣ */(char i) {
      return Character.isDigit((char)i);
   }

   public static boolean spr_uFEFF__u2014__u2523_/* $VF was: spr﻿—┣ */(char i) {
      return i >= 48 && i <= 57;
   }

   private static boolean spr_u2515__u252A_(char arg0) {
      switch (arg0) {
         case 44: case 46: case 58: {
         int recoveredValue0 = (int)(1);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return ((recoveredValue0 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }
}
