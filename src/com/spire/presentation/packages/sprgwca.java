package com.spire.presentation.packages;

public final class sprgwca {
   public sprzqca spr_u2022_;
   private static final int spr_u00AE_ = 8;
   public int spr_u00A9_;
   public long spr_u2019_;
   public long spr_u00B6_;
   public int spr_u201C_;
   private static byte[] spr_u2018_;
   private boolean spr_u2020_ = true;
   private int spr_u2026_;
   public sprjeda spr_u203C_;
   private static final int spr_u201D_ = 32;
   public int spr_u2031_;

   public void spr_u254B__u2505_/* $VF was: spr╋┅ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public sprgwca(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public int spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2022_.spr_u2022_ = this.spr_u2022_.spr_u00AE_ = 0L;
      this.spr_u2022_.spr_u2019_ = null;
      this.spr_u2026_ = this.spr_u251A__u2505_/* $VF was: spr┚┅ */() ? 0 : 7;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      return 0;
   }

   public int spr_u00AC__u2505_/* $VF was: spr¬┅ */() {
      if (this.spr_u2026_ != 13) {
         this.spr_u2026_ = 13;
         this.spr_u201C_ = 0;
      }

      int i = this.spr_u2022_.spr_u2020_;
      if (this.spr_u2022_.spr_u2020_ == 0) {
         return -5;
      }

      int j = this.spr_u2022_.spr_u2122_;
      int k = this.spr_u201C_;

      for (int j1 = i; j1 != 0 && k < 4; j1 = --i) {
         if (this.spr_u2022_.spr_u203C_[j] == spr_u2018_[k]) {
            k++;
         } else if (this.spr_u2022_.spr_u203C_[j] != 0) {
            k = 0;
         } else {
            k = 4 - k;
         }

         j++;
      }

      this.spr_u2022_.spr_u2022_ = this.spr_u2022_.spr_u2022_ + (j - this.spr_u2022_.spr_u2122_);
      this.spr_u2022_.spr_u2122_ = j;
      this.spr_u2022_.spr_u2020_ = i;
      this.spr_u201C_ = k;
      if (k != 4) {
         return -3;
      }

      long l = this.spr_u2022_.spr_u2022_;
      long i1 = this.spr_u2022_.spr_u00AE_;
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2022_.spr_u2022_ = l;
      this.spr_u2022_.spr_u00AE_ = i1;
      this.spr_u2026_ = 7;
      return 0;
   }

   public int spr_u244A__u2503_/* $VF was: spr⑊┃ */(byte[] abyte) {
      int i = 0;
      int j = abyte.length;
      if (this.spr_u2026_ != 6) {
         throw new sprurca(sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("L@mQ~Y?QmFpF1"));
      }

      if (sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(1L, abyte, 0, abyte.length) != this.spr_u2022_.spr_u2031_) {
         return -3;
      }

      this.spr_u2022_.spr_u2031_ = sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(0L, null, 0, 0);
      if (j >= 1 << this.spr_u00A9_) {
         j = (1 << this.spr_u00A9_) - 1;
         i = abyte.length - j;
      }

      this.spr_u203C_.spr_u2588__u2504_/* $VF was: spr█┄ */(abyte, i, j);
      this.spr_u2026_ = 7;
      return 0;
   }

   public int spr_u3004__u2158_/* $VF was: spr〄⅘ */(sprzqca sprzqca) {
      return this.spr_u203C_.spr_u222D__u2505_/* $VF was: spr∭┅ */();
   }

   public int spr_u322C__u20DD__u2503_/* $VF was: spr㈬⃝┃ */(int i) {
      if (this.spr_u2022_.spr_u203C_ == null) {
         throw new sprurca(sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PYiBmulQ\u007fRk\u0017pD9Yl[u\u00199"));
      }

      byte b0 = 0;
      int k = -5;
      sprgwca sprgwca = this;

      while (true) {
         switch (sprgwca.spr_u2026_) {
            case 0:

               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               if (((this.spr_u2031_ = this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255) & 15) != 8) {
                  this.spr_u2026_ = 13;
                  sprzqca sprzqcax = this.spr_u2022_;
                  String s1 = sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("jZtZpCq\u0014|[rDmQlGv[q\u0014rQk\\pP?\u001c/Ld\u0004%l-I6");
                  Object[] aobject = new Object[1];
                  boolean flag1 = true;
                  aobject[0] = this.spr_u2031_;
                  sprzqcax.spr_u2019_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
                  sprgwca = this;
                  this.spr_u201C_ = 5;
               } else if ((this.spr_u2031_ >> 4) + 8 > this.spr_u00A9_) {
                  this.spr_u2026_ = 13;
                  sprzqca sprzqca = this.spr_u2022_;
                  String s = sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("pYoVu^}\u0017n^wSv@9DpM|\u00171L)J0");
                  Object[] aobject1 = new Object[1];
                  boolean flag = true;
                  aobject1[0] = (this.spr_u2031_ >> 4) + 8;
                  sprzqca.spr_u2019_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject1);
                  sprgwca = this;
                  this.spr_u201C_ = 5;
               } else {
                  sprgwca = this;
                  this.spr_u2026_ = 1;
               }
               break;
            case 1:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               int j = this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255 & 0xFF;
               if (((this.spr_u2031_ << 8) + j) % 31 != 0) {
                  sprgwca = this;
                  this.spr_u2026_ = 13;
                  this.spr_u2022_.spr_u2019_ = "incorrect header check";
                  this.spr_u201C_ = 5;
               } else {
                  this.spr_u2026_ = (j & 32) == 0 ? 7 : 2;
                  sprgwca = this;
               }
               break;
            case 2:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255) << 24 & 4278190080L;
               sprgwca = this;
               this.spr_u2026_ = 3;
               break;
            case 3:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u00B6_ & 4294967295L) + ((this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255) << 16 & 0xFF0000 & 4294967295L);
               sprgwca = this;
               this.spr_u2026_ = 4;
               break;
            case 4:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u00B6_ & 4294967295L) + ((this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255) << 8 & 0xFF00 & 4294967295L);
               sprgwca = this;
               this.spr_u2026_ = 5;
               break;
            case 5:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u00B6_ & 4294967295L) + (this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 0xFF & 0xFF & 4294967295L);
               this.spr_u2022_.spr_u2031_ = this.spr_u00B6_;
               this.spr_u2026_ = 6;
               return 2;
            case 6:
               this.spr_u2026_ = 13;
               this.spr_u2022_.spr_u2019_ = "need dictionary";
               this.spr_u201C_ = 0;
               return -2;
            case 7:
               if ((k = this.spr_u203C_.spr_u258F__u2505_/* $VF was: spr▏┅ */(k)) == -3) {
                  sprgwca = this;
                  this.spr_u2026_ = 13;
                  this.spr_u201C_ = 0;
               } else {
                  if (k == 0) {
                     k = b0;
                  }

                  if (k != 1) {
                     return k;
                  }

                  k = b0;
                  this.spr_u2019_ = this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
                  if (!this.spr_u251A__u2505_/* $VF was: spr┚┅ */()) {
                     this.spr_u2026_ = 12;
                     return 1;
                  }

                  sprgwca = this;
                  this.spr_u2026_ = 8;
               }
               break;
            case 8:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255) << 24 & 4278190080L;
               sprgwca = this;
               this.spr_u2026_ = 9;
               break;
            case 9:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u00B6_ & 4294967295L) + ((this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255) << 16 & 0xFF0000 & 4294967295L);
               sprgwca = this;
               this.spr_u2026_ = 10;
               break;
            case 10:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u00B6_ & 4294967295L) + ((this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 255) << 8 & 0xFF00 & 4294967295L);
               sprgwca = this;
               this.spr_u2026_ = 11;
               break;
            case 11:
               if (this.spr_u2022_.spr_u2020_ == 0) {
                  return k;
               }

               k = b0;
               this.spr_u2022_.spr_u2020_--;
               this.spr_u2022_.spr_u2022_++;
               this.spr_u00B6_ = (this.spr_u00B6_ & 4294967295L) + (this.spr_u2022_.spr_u203C_[this.spr_u2022_.spr_u2122_++] & 0xFF & 0xFF & 4294967295L);
               if (this.spr_u2019_ == this.spr_u00B6_) {
                  this.spr_u2026_ = 12;
                  return 1;
               }

               sprgwca = this;
               this.spr_u2026_ = 13;
               this.spr_u2022_.spr_u2019_ = "incorrect data check";
               this.spr_u201C_ = 5;
               break;
            case 12:
               return 1;
            case 13:
               String s2 = sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("]U{\u0014l@~@z\u00147O/I6");
               Object[] aobject2 = new Object[1];
               boolean flag2 = true;
               aobject2[0] = this.spr_u2022_.spr_u2019_;
               throw new sprurca(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject2));
            default:
               throw new sprurca(sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("JCkRxZ9RkEvE7"));
         }
      }
   }

   public int spr_u2502__u00AE_/* $VF was: spr│® */() {
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25CF__u2505_/* $VF was: spr●┅ */();
      }

      this.spr_u203C_ = null;
      return 0;
   }

   public int spr_uFE34__u2159_/* $VF was: spr︴⅙ */(sprzqca sprzqca, int i) {
      this.spr_u2022_ = sprzqca;
      this.spr_u2022_.spr_u2019_ = null;
      this.spr_u203C_ = null;
      if (i >= 8 && i <= 15) {
         this.spr_u00A9_ = i;
         this.spr_u203C_ = new sprjeda(sprzqca, this.spr_u251A__u2505_/* $VF was: spr┚┅ */() ? this : null, 1 << i);
         this.spr_u2504_/* $VF was: spr┄ */();
         return 0;
      } else {
         this.spr_u2502__u00AE_/* $VF was: spr│® */();
         throw new sprurca(sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v~P?CvZ{[h\u0014l]eQ1"));
      }
   }

   public boolean spr_u251A__u2505_/* $VF was: spr┚┅ */() {
      return this.spr_u2020_;
   }

   public sprgwca() {
   }

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 0;
      abyte[2] = -1;
      abyte[3] = -1;
      spr_u2018_ = abyte;
   }
}
