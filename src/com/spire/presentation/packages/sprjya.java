package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprjya {
   private int spr_u201C_;
   private short[][][] spr_u2018_;
   private int spr_u2020_;
   private short[][][] spr_u2026_;
   private int spr_u203C_;
   private short[] spr_u201D_;
   private short[][] spr_u2031_;

   public int spr_u2158__u2046_/* $VF was: spr⅘⁆ */() {
      return this.spr_u203C_;
   }

   public int spr_u2544__u2046_/* $VF was: spr╄⁆ */() {
      return this.spr_u2020_;
   }

   public short[] spr_u2509__u2046_/* $VF was: spr┉⁆ */() {
      return this.spr_u201D_;
   }

   public sprjya(byte i, byte j, short[][][] ashort, short[][][] ashort1, short[][] ashort2, short[] ashort3) {
      this.spr_u201C_ = i & 0xFF;
      this.spr_u203C_ = j & 0xFF;
      this.spr_u2020_ = this.spr_u203C_ - this.spr_u201C_;
      this.spr_u2018_ = ashort;
      this.spr_u2026_ = ashort1;
      this.spr_u2031_ = ashort2;
      this.spr_u201D_ = ashort3;
   }

   public sprjya(int i, int j, SecureRandom securerandom) {
      this.spr_u201C_ = i;
      this.spr_u203C_ = j;
      this.spr_u2020_ = j - i;
      this.spr_u2018_ = new short[this.spr_u2020_][this.spr_u2020_][this.spr_u201C_];
      this.spr_u2026_ = new short[this.spr_u2020_][this.spr_u201C_][this.spr_u201C_];
      this.spr_u2031_ = new short[this.spr_u2020_][this.spr_u203C_];
      short[] ashort4 = new short[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201D_ = ashort4;
      int k = this.spr_u2020_;

      int l;
      int i1;
      for (int k4 = l = 0; k4 < k; k4 = ++l) {
         int j1;
         for (int l1 = i1 = 0; l1 < this.spr_u2020_; l1 = ++i1) {
            for (int i2 = j1 = 0; i2 < this.spr_u201C_; i2 = j1) {
               short[] ashort = this.spr_u2018_[l][i1];
               int l4 = j1;
               short short1 = (short)(securerandom.nextInt() & 0xFF);
               j1++;
               ashort[l4] = short1;
            }
         }
      }

      for (int j2 = l = 0; j2 < k; j2 = ++l) {
         int k1;
         for (int k2 = i1 = 0; k2 < this.spr_u201C_; k2 = ++i1) {
            for (int l2 = k1 = 0; l2 < this.spr_u201C_; l2 = k1) {
               short[] ashort1 = this.spr_u2026_[l][i1];
               int l3 = k1;
               short short2 = (short)(securerandom.nextInt() & 0xFF);
               k1++;
               ashort1[l3] = short2;
            }
         }
      }

      for (int i3 = l = 0; i3 < k; i3 = ++l) {
         for (int j3 = i1 = 0; j3 < this.spr_u203C_; j3 = i1) {
            short[] ashort2 = this.spr_u2031_[l];
            int i4 = i1;
            short short3 = (short)(securerandom.nextInt() & 0xFF);
            i1++;
            ashort2[i4] = short3;
         }
      }

      for (int k3 = l = 0; k3 < k; k3 = l) {
         short[] ashort3 = this.spr_u201D_;
         int j4 = l;
         short short4 = (short)(securerandom.nextInt() & 0xFF);
         l++;
         ashort3[j4] = short4;
      }
   }

   public short[][][] spr_uFE34__u2046_/* $VF was: spr︴⁆ */() {
      return this.spr_u2018_;
   }

   public short[][][] spr_u25A1__u2046_/* $VF was: spr□⁆ */() {
      return this.spr_u2026_;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201C_;
      return (
               (
                        (((this.spr_u201C_ * 37 + this.spr_u203C_) * 37 + this.spr_u2020_) * 37 + sprzra.spr_u2020__u201D_/* $VF was: spr†” */(this.spr_u2018_)) * 37
                           + sprzra.spr_u2020__u201D_/* $VF was: spr†” */(this.spr_u2026_)
                     )
                     * 37
                  + sprzra.spr_u2242__u201D_/* $VF was: spr≂” */(this.spr_u2031_)
            )
            * 37
         + sprzra.spr_u2157__u201D_/* $VF was: spr⅗” */(this.spr_u201D_);
   }

   public short[][] spr_u2505__u2046_/* $VF was: spr┅⁆ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprjya) {
         sprjya sprjya = (sprjya)object;
         return this.spr_u201C_ == sprjya.spr_u2019__u2042_/* $VF was: spr’⁂ */()
            && this.spr_u203C_ == sprjya.spr_u2158__u2046_/* $VF was: spr⅘⁆ */()
            && this.spr_u2020_ == sprjya.spr_u2544__u2046_/* $VF was: spr╄⁆ */()
            && spriya.spr_u2023__u2046_/* $VF was: spr‣⁆ */(this.spr_u2018_, sprjya.spr_uFE34__u2046_/* $VF was: spr︴⁆ */())
            && spriya.spr_u2023__u2046_/* $VF was: spr‣⁆ */(this.spr_u2026_, sprjya.spr_u25A1__u2046_/* $VF was: spr□⁆ */())
            && spriya.spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(this.spr_u2031_, sprjya.spr_u2505__u2046_/* $VF was: spr┅⁆ */())
            && spriya.spr_u2531__u2046_/* $VF was: spr┱⁆ */(this.spr_u201D_, sprjya.spr_u2509__u2046_/* $VF was: spr┉⁆ */());
      } else {
         return false;
      }
   }

   public int spr_u2019__u2042_/* $VF was: spr’⁂ */() {
      return this.spr_u201C_;
   }

   public short[][] spr_u2327__u2046_/* $VF was: spr⌧⁆ */(short[] ashort) {
      short short1 = 0;
      short[][] ashort1 = new short[this.spr_u2020_][this.spr_u2020_ + 1];
      short[] ashort3 = new short[this.spr_u2020_];
      short short2 = 1;
      short[] ashort2 = ashort3;

      int i;
      int j;
      for (int i1 = i = 0; i1 < this.spr_u2020_; i1 = ++i) {
         int k;
         for (int j1 = j = 0; j1 < this.spr_u201C_; j1 = ++j) {
            for (int k1 = k = 0; k1 < this.spr_u201C_; k1 = k) {
               short1 = sprddb.spr_u2545__u2046_/* $VF was: spr╅⁆ */(sprddb.spr_u2545__u2046_/* $VF was: spr╅⁆ */(this.spr_u2026_[i][j][k], ashort[j]), ashort[k]);
               short2 = sprddb.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort2[i], short1);
               k++;
               ashort2[i] = short2;
            }
         }
      }

      for (int l1 = i = 0; l1 < this.spr_u2020_; l1 = ++i) {
         int l;
         for (int i2 = j = 0; i2 < this.spr_u2020_; i2 = ++j) {
            for (int j2 = l = 0; j2 < this.spr_u201C_; j2 = l) {
               short1 = sprddb.spr_u2545__u2046_/* $VF was: spr╅⁆ */(this.spr_u2018_[i][j][l], ashort[l]);
               ashort3 = ashort1[i];
               short2 = sprddb.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort1[i][j], short1);
               l++;
               ashort3[j] = short2;
            }
         }
      }

      for (int k2 = i = 0; k2 < this.spr_u2020_; k2 = ++i) {
         for (int l2 = j = 0; l2 < this.spr_u201C_; l2 = j) {
            short1 = sprddb.spr_u2545__u2046_/* $VF was: spr╅⁆ */(this.spr_u2031_[i][j], ashort[j]);
            short2 = sprddb.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort2[i], short1);
            j++;
            ashort2[i] = short2;
         }
      }

      for (int i3 = i = 0; i3 < this.spr_u2020_; i3 = ++i) {
         for (int j3 = j = this.spr_u201C_; j3 < this.spr_u203C_; j3 = j) {
            ashort3 = ashort1[i];
            int j4 = j - this.spr_u201C_;
            short2 = sprddb.spr_u2585__u2046_/* $VF was: spr▅⁆ */(this.spr_u2031_[i][j], ashort1[i][j - this.spr_u201C_]);
            j++;
            ashort3[j4] = short2;
         }
      }

      for (int k3 = i = 0; k3 < this.spr_u2020_; k3 = i) {
         int i4 = i;
         short2 = sprddb.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort2[i], this.spr_u201D_[i]);
         i++;
         ashort2[i4] = short2;
      }

      for (int l3 = i = 0; l3 < this.spr_u2020_; l3 = i) {
         ashort3 = ashort1[i];
         short2 = ashort2[i];
         i++;
         ashort3[this.spr_u2020_] = short2;
      }

      return ashort1;
   }
}
