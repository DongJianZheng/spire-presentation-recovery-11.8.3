package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcye;
import com.spire.presentation.packages.sprdqp;
import com.spire.presentation.packages.sprfvo;
import com.spire.presentation.packages.sprnhf;
import com.spire.presentation.packages.sprwff;
import com.spire.presentation.packages.sprydf;
import com.spire.presentation.packages.sprzye;
public class spryef extends sprzye {
   public int[][] spr_u201D_;
   public sprnhf spr_u2031_;

   @Override
   public sprcye spr_u25A8__u222D_/* $VF was: spr▨∭ */(sprcye sprcye) {
      throw new RuntimeException(sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2B\b\r\u0015@\fA\u0019@\u0019C\bH\u0018\u0003"));
   }

   @Override
   public sprzye spr_u215D__u222D_/* $VF was: spr⅝∭ */(sprzye sprzye) {
      throw new RuntimeException(sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015'/h2%+$>%>&/-?f"));
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte b0 = 8;
      int i = 1;

      for (spryef spryef = this; spryef.spr_u2031_.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         spryef = this;
      }

      byte[] abyte1 = new byte[this.spr_u203C_ * this.spr_u2026_ * i + 4];
      byte b3 = 1;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(this.spr_u203C_ & 0xFF);
      abyte[1] = (byte)(this.spr_u203C_ >>> 8 & 0xFF);
      abyte[2] = (byte)(this.spr_u203C_ >>> 16 & 0xFF);
      abyte[3] = (byte)(this.spr_u203C_ >>> 24 & 0xFF);
      i = 4;

      int j;
      int k;
      for (int l = j = 0; l < this.spr_u203C_; l = ++j) {
         byte b1;
         for (int i1 = k = 0; i1 < this.spr_u2026_; i1 = ++k) {
            for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
               int j1 = i++;
               b3 = (byte)(this.spr_u201D_[j][k] >>> b1);
               b1 += 8;
               abyte[j1] = b3;
            }
         }
      }

      return abyte;
   }

   @Override
   public sprzye spr_u2578__u222D_/* $VF was: spr╸∭ */(sprwff sprwff) {
      throw new RuntimeException(sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2B\b\r\u0015@\fA\u0019@\u0019C\bH\u0018\u0003"));
   }

   @Override
   public String toString() {
      String s = this.spr_u203C_
         + sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("h#h")
         + this.spr_u2026_
         + sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r1L\b_\u0015U\\B\nH\u000e\r")
         + this.spr_u2031_.toString()
         + sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("r{B");

      int i;
      for (int l = i = 0; l < this.spr_u203C_; l = i) {
         int j;
         for (int k = j = 0; k < this.spr_u2026_; k = j) {
            StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(this.spr_u2031_.spr_u215B__u2020_/* $VF was: spr⅛† */(this.spr_u201D_[i][j]));
            String s1 = sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rF\r");
            j++;
            s = stringbuilder.append(s1).toString();
         }

         StringBuilder stringbuilder1 = new StringBuilder().insert(0, s);
         i++;
         s = stringbuilder1.append("\n").toString();
      }

      return s;
   }

   public spryef(sprnhf sprnhf, byte[] abyte) {
      super();
      sprnhf sprnhfx = sprnhf;
      this.spr_u2031_ = sprnhf;
      byte b0 = 8;

      int i;
      for (i = 1; sprnhfx.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprnhfx = sprnhf;
      }

      if (abyte.length < 5) {
         throw new IllegalArgumentException(sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\r):4:ah<!--5h::))\"h2;{&4<{-5+4,>,{%:<)!#h4>>:{\u000f\u001d`i\u00166a"));
      }

      this.spr_u203C_ = (abyte[3] & 255) << 24 ^ (abyte[2] & 255) << 16 ^ (abyte[1] & 255) << 8 ^ abyte[0] & 255;
      int j = i * this.spr_u203C_;
      if (this.spr_u203C_ > 0 && (abyte.length - 4) % j == 0) {
         this.spr_u2026_ = (abyte.length - 4) / j;
         this.spr_u201D_ = new int[this.spr_u203C_][this.spr_u2026_];
         i = 4;

         int k;
         int l;
         for (int i1 = k = 0; i1 < this.spr_u203C_; i1 = ++k) {
            for (int j1 = l = 0; j1 < this.spr_u2026_; j1 = ++l) {
               byte b1;
               for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
                  int[] aint = this.spr_u201D_[k];
                  int k1 = this.spr_u201D_[k][l];
                  int l1 = abyte[i] & 255;
                  i++;
                  k1 ^= l1 << b1;
                  b1 += 8;
                  aint[l] = k1;
               }

               if (!this.spr_u2031_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(this.spr_u201D_[k][l])) {
                  throw new IllegalArgumentException(
                     sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\r):4:ah<!--5h::))\"h2;{&4<{-5+4,>,{%:<)!#h4>>:{\u000f\u001d`i\u00166a")
                  );
               }
            }
         }
      } else {
         throw new IllegalArgumentException(
            sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\\h\u000e_\u0013_F\r\u001bD\nH\u0012\r\u001d_\u000eL\u0005\r\u0015^\\C\u0013Y\\H\u0012N\u0013I\u0019I\\@\u001dY\u000eD\u0004\r\u0013[\u0019_\\j:\u0005Ns\u0011\u0004"
            )
         );
      }
   }

   public spryef(spryef spryef) {
      this.spr_u203C_ = spryef.spr_u203C_;
      this.spr_u2026_ = spryef.spr_u2026_;
      this.spr_u2031_ = spryef.spr_u2031_;
      int[][] aint1 = new int[this.spr_u203C_][];
      boolean flag = true;
      this.spr_u201D_ = aint1;

      int i;
      for (int k = i = 0; k < this.spr_u203C_; k = i) {
         int[][] aint = this.spr_u201D_;
         int j = i;
         int[] aint2 = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(spryef.spr_u201D_[i]);
         i++;
         aint[j] = aint2;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof spryef) {
         spryef spryef = (spryef)object;
         if (this.spr_u2031_.equals(spryef.spr_u2031_) && spryef.spr_u203C_ == this.spr_u2026_ && spryef.spr_u2026_ == this.spr_u2026_) {
            int i;
            int j;
            for (int l = i = 0; l < this.spr_u203C_; l = ++i) {
               for (int k = j = 0; k < this.spr_u2026_; k = ++j) {
                  if (this.spr_u201D_[i][j] != spryef.spr_u201D_[i][j]) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      int i;
      int j;
      for (int l = i = 0; l < this.spr_u203C_; l = ++i) {
         for (int k = j = 0; k < this.spr_u2026_; k = ++j) {
            if (this.spr_u201D_[i][j] != 0) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public sprcye spr_u2546__u222E_/* $VF was: spr╆∮ */(sprcye sprcye) {
      throw new RuntimeException(sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2B\b\r\u0015@\fA\u0019@\u0019C\bH\u0018\u0003"));
   }

   @Override
   public int hashCode() {
      int i = (this.spr_u2031_.hashCode() * 31 + this.spr_u203C_) * 31 + this.spr_u2026_;

      int j;
      int k;
      for (int i1 = j = 0; i1 < this.spr_u203C_; i1 = ++j) {
         for (int l = k = 0; l < this.spr_u2026_; l = k) {
            i = i * 31 + this.spr_u201D_[j][k++];
         }
      }

      return i;
   }

   @Override
   public sprzye spr_u2586__u2021_/* $VF was: spr▆‡ */() {
      if (this.spr_u203C_ != this.spr_u2026_) {
         throw new ArithmeticException(sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005:<)!#h2;{&4<{!5>>:/!9$>f"));
      }

      int[][] aint = new int[this.spr_u203C_][this.spr_u203C_];

      int i;
      for (int k2 = i = this.spr_u203C_ - 1; k2 >= 0; k2 = i) {
         int l2 = i;
         int[] aint4 = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u201D_[i]);
         i--;
         aint[l2] = aint4;
      }

      int[][] aint3 = new int[this.spr_u203C_][this.spr_u203C_];

      int j;
      for (int k1 = j = this.spr_u203C_ - 1; k1 >= 0; k1 = j) {
         aint3[j][j--] = 1;
      }

      for (int l1 = j = 0; l1 < this.spr_u203C_; l1 = ++j) {
         if (aint[j][j] == 0) {
            boolean flag = false;

            int k;
            for (int i2 = k = j + 1; i2 < this.spr_u203C_; i2 = ++k) {
               if (aint[k][j] != 0) {
                  flag = true;
                  spr_u2121__u2046_/* $VF was: spr℡⁆ */(aint, j, k);
                  spr_u2121__u2046_/* $VF was: spr℡⁆ */(aint3, j, k);
                  k = this.spr_u203C_;
               }
            }

            if (!flag) {
               throw new ArithmeticException(
                  sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001dY\u000eD\u0004\r\u0015^\\C\u0013Y\\D\u0012[\u0019_\bD\u001eA\u0019\u0003")
               );
            }
         }

         int i1 = aint[j][j];
         int j1 = this.spr_u2031_.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(i1);
         this.spr_u2021__u2042_/* $VF was: spr‡⁂ */(aint[j], j1);
         this.spr_u2021__u2042_/* $VF was: spr‡⁂ */(aint3[j], j1);

         int l;
         for (int j2 = l = 0; j2 < this.spr_u203C_; j2 = ++l) {
            if (l != j && (i1 = aint[l][j]) != 0) {
               int[] aint1 = this.spr_u2030__u2046_/* $VF was: spr‰⁆ */(aint[j], i1);
               int[] aint2 = this.spr_u2030__u2046_/* $VF was: spr‰⁆ */(aint3[j], i1);
               this.spr_u21C6__u2042_/* $VF was: spr⇆⁂ */(aint1, aint[l]);
               this.spr_u21C6__u2042_/* $VF was: spr⇆⁂ */(aint2, aint3[l]);
            }
         }
      }

      return new spryef(this.spr_u2031_, aint3);
   }

   public spryef(sprnhf sprnhf, int[][] aint) {
      this.spr_u2031_ = sprnhf;
      this.spr_u201D_ = aint;
      this.spr_u203C_ = aint.length;
      this.spr_u2026_ = aint[0].length;
   }

   private /* synthetic */ void spr_u2021__u2042_(int[] arg0, int arg1) {
        int n;
        int n2 = n = arg0.length - 1;
        while (n2 >= 0) {
            arg0[--n] = this.spr_u2031_.spr_u253E__u2046_(arg0[n], arg1);
            n2 = n;
        }
    }

   private /* synthetic */ int[] spr_u2030__u2046_(int[] arg0, int arg1) {
        int n;
        int[] nArray = new int[arg0.length];
        int n2 = n = arg0.length - 1;
        while (n2 >= 0) {
            int n3 = n--;
            nArray[n3] = this.spr_u2031_.spr_u253E__u2046_(arg0[n3], arg1);
            n2 = n;
        }
        return nArray;
    }

   private /* synthetic */ void spr_u21C6__u2042_(int[] arg0, int[] arg1) {
        int n;
        int n2 = n = arg1.length - 1;
        while (n2 >= 0) {
            int n3 = n;
            int n4 = this.spr_u2031_.spr_u257D__u2020_(arg0[n3], arg1[n]);
            arg1[n3] = n4;
            n2 = --n;
        }
    }


   private static void spr_u2121__u2046_(int[][] arg0, int arg1, int arg2) {
      int[] recoveredValue0 = arg0[arg1];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = arg0[arg2];
      ((java.lang.Object[])(arg0))[arg1] = recoveredValue2;
      ((java.lang.Object[])(arg0))[arg2] = recoveredValue1;
      return;
   }
}
