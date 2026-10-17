package com.spire.presentation.packages;

public class sprbxda {
   public static boolean spr_u2590__u2122_/* $VF was: spr▐™ */(String s) {
      if (s == null) {
         return false;
      }

      int i;
      if ((i = s.length()) > 255) {
         return false;
      }

      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         if (s.charAt(k) == '.') {
            if (k == 0 && i > 1) {
               return false;
            }

            if (k > 0 && j == 0) {
               return false;
            }

            j = 0;
         } else if (++j > 63) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u215D__u215F_/* $VF was: spr⅝⅟ */(String s) {
      if (!spr_u2590__u2122_/* $VF was: spr▐™ */(s)) {
         return -1;
      }

      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprraia.spr_u201D_)) {
         return 1;
      }

      int i;
      return s.charAt((i = s.length()) - 1) == 46 ? i + 1 : i + 2;
   }

   public static int spr_u2517__u2122_/* $VF was: spr┗™ */(Byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u000f9\u001c:\b"));
      }

      if (i >= 0 && i < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */()) {
         int j = 0;
         int k;
         int i1 = k = 0;

         while (i1 < 256) {
            i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6);
            i++;
            j = i1;
            if (i1 == 0) {
               if (k > 0) {
                  return k - 1;
               }

               return 0;
            }

            int l;
            if ((l = j & 192) == 192) {
               i1 = (l & 63) << 8;
               int j1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6);
               i++;
               i = i1 + j1;
               i1 = k;
            } else {
               if (l >= 64) {
                  return -2;
               }

               k += j + 1;
               i += j;
               i1 = k;
            }
         }

         return -1;
      } else {
         throw new sprawja("offset");
      }
   }

   public static String spr_u2580__u2122_/* $VF was: spr▀™ */(Byte[] abyte, int[] aint) {
      if (abyte == null) {
         throw new sprkyja(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f4\b'\u000b3"));
      }

      if (aint[0] >= 0 && aint[0] < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */()) {
         sprghha sprghhax = new sprghha(32);
         int i = 0;
         boolean flag = true;
         int j = aint[0];

         label58:
         while (true) {
            for (sprghha sprghhax__local108_26 = sprghhax; sprghhax__local108_26.spr_u2031__u2013_/* $VF was: spr‱– */() < 256; sprghhax__local108_26 = sprghhax__local108_26) {
               int i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[j], 6);
               j++;
               i = i1;
               if (flag) {
                  aint[0]++;
               }

               if (i == 0) {
                  if (sprghhax__local108_26.spr_u2031__u2013_/* $VF was: spr‱– */() > 0) {
                     sprghhax__local108_26.spr_u215B__u2505_/* $VF was: spr⅛┅ */(sprghhax__local108_26.spr_u2031__u2013_/* $VF was: spr‱– */() - 1);
                  }

                  return sprghhax__local108_26.toString();
               }

               int k;
               if ((k = i & 192) != 192) {
                  if (i >= 64) {
                     return null;
                  }

                  int l;
                  for (int j1 = l = 0; j1 < i; j1 = l) {
                     Byte obyte = abyte[j + l];
                     l++;
                     sprghhax__local108_26.spr_u257D__u2523_/* $VF was: spr╽┣ */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(obyte, 6));
                  }

                  sprghhax__local108_26.spr_u257D__u2523_/* $VF was: spr╽┣ */('.');
                  j += i;
                  if (flag) {
                     aint[0] += i;
                  }
                  continue label58;
               }

               i = ((k & 63) << 8) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[j], 6);
               if (flag) {
                  aint[0]++;
               }

               flag = false;
               j = i;
            }

            return null;
         }
      } else {
         throw new sprawja("offset");
      }
   }

   public static int spr_u2578__u215F_/* $VF was: spr╸⅟ */(Byte[] abyte) {
      return spr_u2517__u2122_/* $VF was: spr┗™ */(abyte, 0);
   }
}
