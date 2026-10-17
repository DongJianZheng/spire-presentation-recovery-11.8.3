package com.spire.presentation.packages;

public class sprnkea {
   public final sprndea spr_u00A9_;
   public final int spr_u2019_;
   public final byte[] spr_u00B6_;
   public final int spr_u201C_;
   public final int[] spr_u2018_;
   public final sprddea spr_u2020_;
   private int spr_u2026_ = 0;
   public sprtgea spr_u203C_;
   public final boolean spr_u201D_;
   public final int spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("WTR\u0006"))
         .append(this.spr_u2026_)
         .append(sprrrd.spr_u2156__u201C_/* $VF was: spr⅖“ */("c),&0w"))
         .append(this.spr_u00A9_.spr_u2021_)
         .append(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bGKF\u0006"))
         .append(this.spr_u00A9_.spr_u00AE_)
         .append(sprrrd.spr_u2156__u201C_/* $VF was: spr⅖“ */("c9*0&w"))
         .append(this.spr_u2018_ != null ? this.spr_u2018_.length : 0)
         .toString();
   }

   public int spr_u250E__u00AC__uFEFF__u2014_/* $VF was: spr┎¬﻿— */() {
      return this.spr_u2026_;
   }

   public int[] spr_u2515__u00AC__uFEFF__u2014_/* $VF was: spr┕¬﻿— */() {
      return this.spr_u2018_;
   }

   public sprnkea spr_u222B__u00A9__uFEFF__u2014_/* $VF was: spr∫©﻿— */() {
      sprnkea sprnkea = new sprnkea(this.spr_u00A9_, this.spr_u2020_, false);
      if (this.spr_u2020_ == sprddea.spr_u201D_) {
         spr_u201C__u00A9__uFEFF__u2014_/* $VF was: spr“©﻿— */(this.spr_u00A9_, this.spr_u2018_, sprnkea.spr_u2018_, false);
         return sprnkea;
      } else {
         spr_u25A9__u00AC__uFEFF__u2014_/* $VF was: spr▩¬﻿— */(this.spr_u00A9_, this.spr_u00B6_, sprnkea.spr_u00B6_, false);
         return sprnkea;
      }
   }

   public sprnkea(sprndea sprndea, sprddea sprddea, boolean i) {
      this(sprndea, sprddea, (boolean)i, null, null);
   }

   public static void spr_u21A0__u00AC__uFEFF__u2014_/* $VF was: spr↠¬﻿— */(sprnkea sprnkea) {
   }

   public sprnkea(sprndea sprndea, sprddea sprddea, boolean i, int[] aint, byte[] abyte) {
      this.spr_u00A9_ = sprndea;
      this.spr_u201C_ = sprndea.spr_u2019_;
      this.spr_u2019_ = sprndea.spr_u00AE_;
      this.spr_u203C_ = sprtgea.spr_u2022_;
      this.spr_u2020_ = sprddea;
      this.spr_u201D_ = i || !sprndea.spr_u2022_;
      this.spr_u2031_ = this.spr_u201D_ ? sprndea.spr_u2018_ : sprndea.spr_u2031_;
      sprnkea sprnkea;
      if (sprddea == sprddea.spr_u201D_) {
         int[] aint1;
         if (aint != null) {
            aint1 = aint;
         } else {
            aint1 = new int[this.spr_u2031_];
            boolean flag1 = true;
         }

         this.spr_u2018_ = aint1;
         sprnkea = this;
         this.spr_u00B6_ = null;
      } else {
         if (sprddea != sprddea.spr_u2031_) {
            throw new sprmnea(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("GZA\u001blVD\\@wLU@\u001bLULOLZIR_ZQRJU"));
         }

         byte[] abyte1;
         if (abyte != null) {
            abyte1 = abyte;
         } else {
            abyte1 = new byte[this.spr_u2031_];
            boolean flag = true;
         }

         this.spr_u00B6_ = abyte1;
         sprnkea = this;
         this.spr_u2018_ = null;
      }

      sprnkea.spr_u2026_ = -1;
   }

   public static void spr_u201D__u00A9__uFEFF__u2014_/* $VF was: spr”©﻿— */(sprndea sprndea, byte[] abyte, byte[] abyte1, boolean i) {
      int j = sprndea.spr_u00AE_;
      if (sprndea.spr_u00AE_ < 8) {
         int k = sprrmea.spr_u2046__u00A9__uFEFF__u2014_/* $VF was: spr⁆©﻿— */(j);
         int l = 8 - j;
         int i1;
         int j1;
         int k1;
         sprndea sprndeax;
         if ((i1 = 8 * sprndea.spr_u2031_ - j * sprndea.spr_u2018_) != 8) {
            j1 = k << i1;
            k1 = i1;
            sprndeax = sprndea;
         } else {
            j1 = k;
            k1 = 0;
            sprndeax = sprndea;
         }

         int i2 = sprndeax.spr_u2018_ - 1;
         int j2 = sprndea.spr_u2031_ - 1;

         for (int k2 = i2; k2 >= 0; k2 = --i2) {
            int l1 = (abyte[j2] & j1) >> k1;
            if (i) {
               l1 <<= l;
            }

            abyte1[i2] = (byte)l1;
            j1 <<= j;
            if ((k1 += j) == 8) {
               j2--;
               j1 = k;
               k1 = 0;
            }
         }
      }
   }

   public void spr_u215F__u00AC__uFEFF__u2014_/* $VF was: spr⅟¬﻿— */(int i) {
      this.spr_u2026_ = i;
   }

   public byte[] spr_u232D__u00A9__uFEFF__u2014_/* $VF was: spr⌭©﻿— */() {
      return this.spr_u00B6_;
   }

   public void spr_u3020__u00AC__uFEFF__u2014_/* $VF was: spr〠¬﻿— */(sprtgea sprtgea) {
      this.spr_u203C_ = sprtgea;
   }

   public static void spr_u25A9__u00AC__uFEFF__u2014_/* $VF was: spr▩¬﻿— */(sprndea sprndea, byte[] abyte, byte[] abyte1, boolean i) {
      int j = sprndea.spr_u00AE_;
      if (sprndea.spr_u00AE_ < 8) {
         int k = sprrmea.spr_u2046__u00A9__uFEFF__u2014_/* $VF was: spr⁆©﻿— */(j);
         int l = 8 - j;
         int i1 = 8 - j;
         int l1 = 8 - j;
         int k1 = abyte[0];
         abyte1[0] = 0;
         if (i) {
            k1 >>= l;
         }

         k1 = (k1 & k) << l1;
         int i2 = 0;

         int j2;
         for (int k2 = j2 = 0; k2 < sprndea.spr_u2018_; k2 = ++j2) {
            int j1 = abyte[j2];
            if (i) {
               j1 >>= l;
            }

            abyte1[i2] = (byte)(abyte1[i2] | (j1 & k) << l1);
            if ((l1 -= j) < 0) {
               i2++;
               l1 = i1;
               if (i2 < abyte1.length) {
                  abyte1[i2] = 0;
               }
            }
         }

         abyte1[0] = (byte)(abyte1[0] | k1);
      }
   }

   public static void spr_u201C__u00A9__uFEFF__u2014_/* $VF was: spr“©﻿— */(sprndea sprndea, int[] aint, int[] aint1, boolean i) {
      int j = sprndea.spr_u00AE_;
      if (sprndea.spr_u00AE_ < 8) {
         int k = sprrmea.spr_u2046__u00A9__uFEFF__u2014_/* $VF was: spr⁆©﻿— */(j);
         int l = 8 - j;
         int i1 = 8 - j;
         int l1 = 8 - j;
         int k1 = aint[0];
         aint1[0] = 0;
         if (i) {
            k1 >>= l;
         }

         k1 = (k1 & k) << l1;
         int i2 = 0;

         int j2;
         for (int k2 = j2 = 0; k2 < sprndea.spr_u2018_; k2 = ++j2) {
            int j1 = aint[j2];
            if (i) {
               j1 >>= l;
            }

            aint1[i2] |= (j1 & k) << l1;
            if ((l1 -= j) < 0) {
               i2++;
               l1 = i1;
               if (i2 < aint1.length) {
                  aint1[i2] = 0;
               }
            }
         }

         aint1[0] |= k1;
      }
   }

   public sprnkea spr_u2328__u00A9__uFEFF__u2014_/* $VF was: spr⌨©﻿— */() {
      sprnkea sprnkea = new sprnkea(this.spr_u00A9_, this.spr_u2020_, true);
      if (this.spr_u2020_ == sprddea.spr_u201D_) {
         spr_u21AE__u00A9__uFEFF__u2014_/* $VF was: spr↮©﻿— */(this.spr_u00A9_, this.spr_u2018_, sprnkea.spr_u2018_, false);
         return sprnkea;
      } else {
         spr_u201D__u00A9__uFEFF__u2014_/* $VF was: spr”©﻿— */(this.spr_u00A9_, this.spr_u00B6_, sprnkea.spr_u00B6_, false);
         return sprnkea;
      }
   }

   public sprnkea(sprndea sprndea) {
      this(sprndea, sprddea.spr_u201D_, false);
   }

   public sprtgea spr_u2578__u00AC__uFEFF__u2014_/* $VF was: spr╸¬﻿— */() {
      return this.spr_u203C_;
   }

   public static void spr_u21AE__u00A9__uFEFF__u2014_/* $VF was: spr↮©﻿— */(sprndea sprndea, int[] aint, int[] aint1, boolean i) {
      int j = sprndea.spr_u00AE_;
      if (sprndea.spr_u00AE_ < 8) {
         int k = sprrmea.spr_u2046__u00A9__uFEFF__u2014_/* $VF was: spr⁆©﻿— */(j);
         int l = 8 - j;
         int i1;
         int j1;
         int k1;
         sprndea sprndeax;
         if ((i1 = 8 * sprndea.spr_u2031_ - j * sprndea.spr_u2018_) != 8) {
            j1 = k << i1;
            k1 = i1;
            sprndeax = sprndea;
         } else {
            j1 = k;
            k1 = 0;
            sprndeax = sprndea;
         }

         int i2 = sprndeax.spr_u2018_ - 1;
         int j2 = sprndea.spr_u2031_ - 1;

         for (int k2 = i2; k2 >= 0; k2 = --i2) {
            int l1 = (aint[j2] & j1) >> k1;
            if (i) {
               l1 <<= l;
            }

            aint1[i2] = l1;
            j1 <<= j;
            if ((k1 += j) == 8) {
               j2--;
               j1 = k;
               k1 = 0;
            }
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4 ^ 1 << 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 4;
      byte b1 = 5;
      int l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }
}
