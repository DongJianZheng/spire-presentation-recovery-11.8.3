package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprivda;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmija;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrfi;
import com.spire.presentation.packages.sprrpha;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprttg;
import com.spire.presentation.packages.sprvfja;
@sprrsa
public class sprwvda {
   private int[] spr_u2020_;
   private long spr_u2026_ = 0L;
   private int spr_u203C_;
   public static sprwvda spr_u201D_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("3j8"));
   public static sprwvda spr_u2031_ = spr_u251E__u2512_/* $VF was: spr┞┒ */(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("/("));

   public boolean spr_u2530__u2122_/* $VF was: spr┰™ */() {
      int i;
      for (int j = i = 0; j < 6; j = ++i) {
         if ((this.spr_u2020_[i] & 65535) != 0) {
            return false;
         }
      }

      return this.spr_u253E__u2122_/* $VF was: spr┾™ */() > 1;
   }

   public void spr_u25A9__u2122_/* $VF was: spr▩™ */(long i) {
      this.spr_u2026_ = i;
   }

   public int[] spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      return this.spr_u2020_;
   }

   public int spr_u25A0__u2122_/* $VF was: spr■™ */() {
      return 23;
   }

   public sprwvda(int[] aint, int i, int j) {
      this(aint, i);
      this.spr_u2026_ = j;
   }

   public static boolean spr_u258E__u215A_/* $VF was: spr▎⅚ */(String s, int[] aint) {
      try {
         aint[0] = sprmija.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         return true;
      } catch (sprcqq sprcqq) {
         aint[0] = -1;
         return false;
      }
   }

   public sprwvda(int[] aint, int i) {
      this(aint);
      if (i >= 0 && i <= 128) {
         this.spr_u203C_ = i;
      } else {
         throw new sprquha(sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */(" {5o9q\u001cl>n$a"));
      }
   }

   public static int spr_u2447__u2122_/* $VF was: spr⑇™ */(int[] aint, String s) {
      int i = 0;
      int j = 0;
      if (s.length() == 0) {
         return 0;
      }

      if (sprraia.spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(s, sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("/("), (short)4) != -1) {
         return -1;
      }

      int k;
      for (int i1 = k = 0; i1 < s.length(); i1 = ++k) {
         char c0;
         if ((c0 = s.charAt(k)) == ':') {
            if (k == s.length() - 1) {
               return -1;
            }

            if (j == 8) {
               return -1;
            }

            aint[j++] = i;
            i = 0;
         } else {
            int l;
            if ('0' <= c0 && c0 <= '9') {
               l = c0 - '0';
               i1 = i;
            } else if ('a' <= c0 && c0 <= 'f') {
               l = c0 - 'a' + 10;
               i1 = i;
            } else {
               if ('A' > c0 || c0 > 'F') {
                  return -1;
               }

               l = c0 - 'A' + 10;
               i1 = i;
            }

            if ((i = (i1 << 4) + l) > 65535) {
               return -1;
            }
         }
      }

      if (j == 8) {
         return -1;
      }

      aint[j++] = i;
      return j;
   }

   public String spr_u2159__u215F_/* $VF was: spr⅙⅟ */(boolean i) {
      if (!i) {
         return this.toString();
      }

      sprghha sprghha = new sprghha();

      int j;
      for (int k = j = 0; k < this.spr_u2020_.length - 1; k = j) {
         String s1 = sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("r`3\b=-3");
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         Integer integer = this.spr_u2020_[j];
         j++;
         aobject1[0] = integer;
         sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s1, aobject1);
      }

      String s = sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\"/J!o");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u2020_[this.spr_u2020_.length - 1];
      sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
      return sprghha.toString();
   }

   public int spr_u2551__u2122_/* $VF was: spr║™ */() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return spr_u2538__u215F_/* $VF was: spr┸⅟ */(
         ((this.spr_u2020_[0] & 65535) << 16) + (this.spr_u2020_[1] & 65535),
         ((this.spr_u2020_[2] & 65535) << 16) + (this.spr_u2020_[3] & 65535),
         ((this.spr_u2020_[4] & 65535) << 16) + (this.spr_u2020_[5] & 65535),
         ((this.spr_u2020_[6] & 65535) << 16) + (this.spr_u2020_[7] & 65535)
      );
   }

   public boolean spr_u2586__u2122_/* $VF was: spr▆™ */() {
      int i;
      for (int j = i = 0; j < 5; j = ++i) {
         if ((this.spr_u2020_[i] & 65535) != 0) {
            return false;
         }
      }

      return (this.spr_u2020_[5] & 65535) == 65535;
   }

   @Override
   public boolean equals(Object object) {
      sprwvda sprwvda = object instanceof sprwvda ? (sprwvda)object : null;
      if (sprwvda != null) {
         int j;
         for (int l = j = 0; l < 8; l = ++j) {
            if (this.spr_u2020_[j] != sprwvda.spr_u2020_[j]) {
               return false;
            }
         }

         return true;
      } else {
         sprivda sprivda = object instanceof sprivda ? (sprivda)object : null;
         if (sprivda != null) {
            int i;
            for (int i1 = i = 0; i1 < 5; i1 = ++i) {
               if ((this.spr_u2020_[i] & 65535) != 0) {
                  return false;
               }
            }

            if ((this.spr_u2020_[5] & 65535) != 0 && (this.spr_u2020_[5] & 65535) != 65535) {
               return false;
            }

            long k = sprivda.spr_u00AC__u2122_/* $VF was: spr¬™ */();
            return this.spr_u2020_[6] == ((int)(k & 255L) << 8) + (int)(k >> 8 & 255L) && this.spr_u2020_[7] == ((int)(k >> 16 & 255L) << 8) + (int)(k >> 24 & 255L);
         } else {
            return false;
         }
      }
   }

   public static boolean spr_u2578__u2122_/* $VF was: spr╸™ */(String s, sprwvda[] asprwvda) {
      asprwvda[0] = null;
      if (s == null) {
         return false;
      }

      if (s.length() > 2 && s.charAt(0) == '[' && s.charAt(s.length() - 1) == ']') {
         s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 1, s.length() - 2);
      }

      if (s.length() < 2) {
         return false;
      }

      int i = 0;
      int j = 0;
      int k;
      if ((k = sprraia.spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(s, '/')) != -1) {
         String s1 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, k + 1);
         int[] aint5 = new int[1];
         boolean flag7 = true;
         aint5[0] = i;
         int[] aint = aint5;
         boolean flag = !spr_u258E__u215A_/* $VF was: spr▎⅚ */(s1, aint);
         i = aint[0];
         if (flag) {
            i = -1;
         }

         if (i < 0 || i > 128) {
            return false;
         }

         s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, k);
      } else if ((k = sprraia.spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(s, '%')) != -1) {
         String s3 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, k + 1);
         int[] aint3 = new int[1];
         boolean flag5 = true;
         aint3[0] = j;
         int[] aint2 = aint3;
         boolean flag3 = !spr_u258E__u215A_/* $VF was: spr▎⅚ */(s3, aint2);
         j = aint2[0];
         if (flag3) {
            j = 0;
         }

         s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, k);
      }

      int[] aint4 = new int[8];
      boolean flag6 = true;
      int[] aint1 = aint4;
      boolean flag2 = false;
      int i1;
      if ((i1 = sprraia.spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(s, ':')) == -1) {
         return false;
      }

      byte b0 = 0;
      String s2;
      if (i1 < s.length() - 1 && sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s2 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, i1 + 1), '.') != -1) {
         sprivda sprivda = null;
         sprivda[] asprivda1 = new sprivda[1];
         flag6 = true;
         asprivda1[0] = sprivda;
         sprivda[] asprivda = asprivda1;
         boolean flag1 = !sprivda.spr_u2154__u215F_/* $VF was: spr⅔⅟ */(s2, asprivda);
         sprivda = asprivda[0];
         if (flag1) {
            return false;
         }

         long l = sprivda.spr_u00AC__u2122_/* $VF was: spr¬™ */();
         aint1[6] = ((int)(l & 255L) << 8) + (int)(l >> 8 & 255L);
         aint1[7] = ((int)(l >> 16 & 255L) << 8) + (int)(l >> 24 & 255L);
         if (i1 > 0 && s.charAt(i1 - 1) == ':') {
            s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i1 + 1);
         } else {
            s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i1);
         }

         flag2 = true;
         b0 = 2;
      }

      int j1;
      if ((j1 = sprraia.spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(s, sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("j3"), (short)4)) != -1) {
         int k1;
         if ((k1 = spr_u2447__u2122_/* $VF was: spr⑇™ */(aint1, sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, j1 + 2))) == -1) {
            return false;
         }

         if (k1 + b0 > 8) {
            return false;
         }

         int l1 = 8 - b0 - k1;

         int j2;
         for (int k2 = j2 = k1; k2 > 0; k2 = j2) {
            aint1[j2 + l1 - 1] = aint1[j2 - 1];
            int j3 = j2 - 1;
            j2--;
            aint1[j3] = 0;
         }

         if ((j2 = spr_u2447__u2122_/* $VF was: spr⑇™ */(aint1, sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, j1))) == -1) {
            return false;
         }

         if (j2 + k1 + b0 > 7) {
            return false;
         }
      } else if (spr_u2447__u2122_/* $VF was: spr⑇™ */(aint1, s) != 8 - b0) {
         return false;
      }

      boolean flag4 = false;

      int i2;
      for (int l2 = i2 = 0; l2 < b0; l2 = ++i2) {
         if ((aint1[i2] & 65535) != 0 || i2 == 5 && (aint1[i2] & 65535) != 65535) {
            flag4 = true;
         }
      }

      if (flag2 && !flag4) {
         for (int i3 = i2 = 0; i3 < 5; i3 = ++i2) {
            if ((aint1[i2] & 65535) != 0) {
               return false;
            }
         }

         if ((aint1[5] & 65535) != 0 && (aint1[5] & 65535) != 65535) {
            return false;
         }
      }

      boolean flag8 = false;
      asprwvda[0] = new sprwvda(aint1, i, j);
      return true;
   }

   public int spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2020_[i];
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();
      if (!this.spr_u2530__u2122_/* $VF was: spr┰™ */() && !this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         int i = -1;
         int j = 0;
         int k = 0;

         int l;
         for (int j1 = l = 0; j1 < 8; j1 = ++l) {
            if ((this.spr_u2020_[l] & 65535) != 0) {
               if (k > j && k > 1) {
                  j = k;
                  i = l - k;
               }

               k = 0;
            } else {
               k++;
            }
         }

         if (k > j && k > 1) {
            j = k;
            i = 8 - k;
         }

         if (i == 0) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(":");
         }

         for (int i1 = l = 0; i1 < 8; i1 = ++l) {
            if (l == i) {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(":");
               l += j - 1;
            } else {
               String s = sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("i%(mo");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = this.spr_u2020_[l];
               sprghha.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
               if (l < 7) {
                  sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(':');
               }
            }
         }

         if (this.spr_u2026_ != 0L) {
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('%').spr_u2440__u21C6__uFEFF__u2014_/* $VF was: spr⑀⇆﻿— */(this.spr_u2026_);
         }

         return sprghha.toString();
      } else {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("/("));
         if (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("o6o63"));
         }

         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(new sprivda(this.spr_u253E__u2122_/* $VF was: spr┾™ */()).toString());
         return sprghha.toString();
      }
   }

   public long spr_u253B__u215F_/* $VF was: spr┻⅟ */() {
      return this.spr_u2026_;
   }

   public static sprwvda spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (s == null) {
         throw new sprkyja(sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("9y\u0003}\"`>n"));
      } else {
         sprwvda sprwvda = null;
         sprwvda[] asprwvda1 = new sprwvda[1];
         boolean flag1 = true;
         asprwvda1[0] = sprwvda;
         sprwvda[] asprwvda = asprwvda1;
         boolean flag = spr_u2578__u2122_/* $VF was: spr╸™ */(s, asprwvda);
         sprwvda = asprwvda[0];
         if (flag) {
            return sprwvda;
         } else {
            throw new sprrpha(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}a2t2csy{q2\\Bc$5sqvgwfa"));
         }
      }
   }

   public static boolean spr_u2538__u2122_/* $VF was: spr┸™ */(sprwvda sprwvda) {
      if ((sprwvda.spr_u2020_[7] & 65535) != 1) {
         return false;
      }

      int i;
      if ((i = (sprwvda.spr_u2020_[6] & 65535) >> 8) != 127 && i != 0) {
         return false;
      }

      int j;
      for (int k = j = 0; k < 4; k = ++j) {
         if ((sprwvda.spr_u2020_[j] & 65535) != 0) {
            return false;
         }
      }

      return (sprwvda.spr_u2020_[5] & 65535) == 0 || (sprwvda.spr_u2020_[5] & 65535) == 65535;
   }

   public sprwvda(int[] aint) {
      if (aint == null) {
         throw new sprkyja(sprttg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1m4{"));
      }

      if (aint.length != 8) {
         throw new sprquha(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("tvq`"));
      }

      this.spr_u2020_ = aint;
   }

   private /* synthetic */ int spr_u253E__u2122_() {
        return ((sprwvda.spr_u2504__u2122_(this.spr_u2020_[7]) & 0xFFFF) << 16) + (sprwvda.spr_u2504__u2122_(this.spr_u2020_[6]) & 0xFFFF);
    }

   private static /* synthetic */ int spr_u2504__u2122_(int arg0) {
        return ((arg0 & 0xFFFF) >> 8 & 0xFF) + ((arg0 & 0xFFFF) << 8 & 0xFF00);
    }

   private static int spr_u2538__u215F_(int arg0, int arg1, int arg2, int arg3) {
      int recoveredValue0 = (arg1 << 13);
      int recoveredValue1 = (arg1 >> 19);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg0 ^ recoveredValue2);
      int recoveredValue4 = (arg2 << 26);
      int recoveredValue5 = (arg2 >> 6);
      int recoveredValue6 = (recoveredValue4 | recoveredValue5);
      int recoveredValue7 = (recoveredValue3 ^ recoveredValue6);
      int recoveredValue8 = (arg3 << 7);
      int recoveredValue9 = (arg3 >> 25);
      int recoveredValue10 = (recoveredValue8 | recoveredValue9);
      int recoveredValue11 = (recoveredValue7 ^ recoveredValue10);
      return (int)(recoveredValue11);
   }
}
