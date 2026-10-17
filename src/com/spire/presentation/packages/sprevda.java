package com.spire.presentation.packages;

public class sprevda {
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   public static final String spr_u2026_ = "1.3.6.1.4.1.311.2.1.4";
   private byte[] spr_u203C_;
   private sprgfja spr_u201D_;
   private int spr_u2031_;

   public int spr_u2122__u215C_/* $VF was: spr™⅜ */() {
      if (this.spr_u2018_ < 1) {
         this.spr_u3181__u215D_/* $VF was: sprㆁ⅝ */();
      }

      return this.spr_u2031_;
   }

   public boolean spr_u3181__u215D_/* $VF was: sprㆁ⅝ */() {
      if (this.spr_u201D_ == null) {
         return false;
      }

      this.spr_u201D_.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      this.spr_u2019_ = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u203C_, 0, this.spr_u203C_.length);
      this.spr_u2018_ = 1;
      if (this.spr_u2019_ < 64) {
         return false;
      }

      if (sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(this.spr_u203C_, 0) != 23117) {
         return false;
      }

      this.spr_u2031_ = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(this.spr_u203C_, 60);
      if (this.spr_u2031_ > this.spr_u203C_.length) {
         String s1 = sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nL#M'[bZ+S'\t6F-\t @%\tj\u0017bRrTbK;]'Zk\u0007");
         Object[] aobject = new Object[0];
         boolean flag = true;
         s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         aobject = new Object[1];
         flag = true;
         aobject[0] = this.spr_u203C_.length;
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         throw new sprmmia(s);
      }

      if (this.spr_u2031_ > this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         return false;
      }

      if (sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(this.spr_u203C_, this.spr_u2031_) != 17744L) {
         return false;
      }

      this.spr_u00B6_ = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(this.spr_u203C_, this.spr_u2031_ + 152);
      this.spr_u2020_ = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(this.spr_u203C_, this.spr_u2031_ + 156);
      this.spr_u201C_ = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(this.spr_u203C_, this.spr_u2031_ + 12);
      return true;
   }

   public byte[] spr_u250B__u215D_/* $VF was: spr┋⅝ */() {
      if (this.spr_u2018_ < 1) {
         this.spr_u3181__u215D_/* $VF was: sprㆁ⅝ */();
      }

      if (this.spr_u2020_ > 8) {
         byte[] abyte1 = new byte[this.spr_u2020_ - 8];
         boolean flag = true;
         byte[] abyte = abyte1;
         this.spr_u201D_.spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u00B6_ + 8);
         this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
         return abyte;
      } else {
         return null;
      }
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u201D_ = null;
         this.spr_u2018_ = 0;
      }
   }

   public int spr_u233E__u215D_/* $VF was: spr⌾⅝ */() {
      if (this.spr_u2018_ < 1) {
         this.spr_u3181__u215D_/* $VF was: sprㆁ⅝ */();
      }

      return this.spr_u201C_;
   }

   public byte[] spr_u253E__u215D_/* $VF was: spr┾⅝ */(spryhda spryhda) {
      if (this.spr_u2018_ < 1) {
         this.spr_u3181__u215D_/* $VF was: sprㆁ⅝ */();
      }

      this.spr_u201D_.spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u2019_);
      int j = 0;
      long i;
      sprevda sprevda;
      if (this.spr_u00B6_ > 0) {
         if (this.spr_u00B6_ < this.spr_u2019_) {
            sprevda = this;
            this.spr_u2019_ = this.spr_u00B6_;
            i = 0L;
         } else {
            sprevda = this;
            i = this.spr_u00B6_ - this.spr_u2019_;
         }
      } else if (this.spr_u201C_ > 0) {
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 12] = 0;
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 13] = 0;
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 14] = 0;
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 15] = 0;
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 16] = 0;
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 17] = 0;
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 18] = 0;
         this.spr_u203C_[this.spr_u2122__u215C_/* $VF was: spr™⅜ */() + 19] = 0;
         if (this.spr_u201C_ < this.spr_u2019_) {
            sprevda = this;
            this.spr_u2019_ = this.spr_u201C_;
            i = 0L;
         } else {
            sprevda = this;
            i = this.spr_u201C_ - this.spr_u2019_;
         }
      } else {
         if ((j = (int)(this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() & 7L)) > 0) {
            j = 8 - j;
         }

         sprevda = this;
         i = this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() - this.spr_u2019_;
      }

      int k = sprevda.spr_u2031_ + 88;
      int j1 = k + 4;
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, 0, k, this.spr_u203C_, 0);
      spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, j1, 60, this.spr_u203C_, j1);
      k = j1 + 68;
      spryhda spryhdax;
      if (i == 0L) {
         spryhda.spr_u222D__u2019_/* $VF was: spr∭’ */(this.spr_u203C_, k, this.spr_u2019_ - k);
         spryhdax = spryhda;
      } else {
         spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, k, this.spr_u2019_ - k, this.spr_u203C_, k);
         long l = i >> 12;
         int i1 = (int)(i - (l << 12));
         if (i1 == 0) {
            l--;
            i1 = 4096;
         }

         long k1 = l;

         while (true) {
            l = k1 - 1L;
            if (k1 <= 0L) {
               if (this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u203C_, 0, i1) != i1) {
                  return null;
               }

               if (j > 0) {
                  spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, 0, i1, this.spr_u203C_, 0);
                  byte[] abyte = new byte[j];
                  boolean flag = true;
                  spryhda.spr_u222D__u2019_/* $VF was: spr∭’ */(abyte, 0, j);
                  spryhdax = spryhda;
               } else {
                  spryhda.spr_u222D__u2019_/* $VF was: spr∭’ */(this.spr_u203C_, 0, i1);
                  spryhdax = spryhda;
               }
               break;
            }

            this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u203C_, 0, this.spr_u203C_.length);
            spryhda.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, 0, this.spr_u203C_.length, this.spr_u203C_, 0);
            k1 = l;
         }
      }

      return spryhdax.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
   }

   public sprevda() {
      byte[] abyte = new byte[4096];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   public void spr_u2444__u2504_/* $VF was: spr⑄┄ */(String s) {
      if (this.spr_u201D_ != null) {
         this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      this.spr_u201D_ = new sprgfja(s, 3, 1, 1);
   }

   public byte[] spr_u00A9__u215D_/* $VF was: spr©⅝ */(String s, String s1) {
      try {
         this.spr_u2444__u2504_/* $VF was: spr⑄┄ */(s);
         byte[] abyte = this.spr_u253E__u215D_/* $VF was: spr┾⅝ */(spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s1));
         this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return abyte;
      } catch (Exception exception) {
         return null;
      }
   }

   public int spr_u2018__u215E_/* $VF was: spr‘⅞ */() {
      if (this.spr_u2018_ < 1) {
         this.spr_u3181__u215D_/* $VF was: sprㆁ⅝ */();
      }

      return this.spr_u00B6_;
   }
}
