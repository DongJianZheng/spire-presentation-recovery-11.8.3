package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhql;
import com.spire.presentation.packages.sprhva;
import com.spire.presentation.packages.sprkqa;
import com.spire.presentation.packages.sprmpa;
import com.spire.presentation.packages.sprnra;
import com.spire.presentation.packages.sprtlo;
import com.spire.presentation.packages.sprula;
public class sprira extends sprnra {
   public sprmpa spr_u201D_;
   public int[][] spr_u2031_;

   @Override
   public sprnra spr_u257F__u2046_/* $VF was: spr╿⁆ */(sprnra sprnra) {
      throw new RuntimeException(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("KHq\u0007lJuK`J`IqBa\t"));
   }

   @Override
   public String toString() {
      String s = this.spr_u201D_
         + sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q>Q")
         + this.spr_u2020_
         + sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007HFqUl_%HsBw\u0007")
         + this.spr_u201D_.toString()
         + sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kf{");

      int i;
      for (int l = i = 0; l < super.spr_u201D_; l = i) {
         int j;
         for (int k = j = 0; k < this.spr_u2020_; k = j) {
            StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(this.spr_u201D_.spr_u215B__u2020_/* $VF was: spr⅛† */(this.spr_u2031_[i][j]));
            String s1 = sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007?\u0007");
            j++;
            s = stringbuilder.append(s1).toString();
         }

         StringBuilder stringbuilder1 = new StringBuilder().insert(0, s);
         i++;
         s = stringbuilder1.append("\n").toString();
      }

      return s;
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      int i;
      int j;
      for (int l = i = 0; l < super.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u2020_; k = ++j) {
            if (this.spr_u2031_[i][j] != 0) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public sprnra spr_u2590__u2020_/* $VF was: spr▐† */(sprkqa sprkqa) {
      throw new RuntimeException(sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001e2Q/\u001c6\u001d#\u001c#\u001f2\u0014\"_"));
   }

   public sprira(sprira sprira) {
      super.spr_u201D_ = ((sprnra)sprira).spr_u201D_;
      this.spr_u2020_ = sprira.spr_u2020_;
      this.spr_u201D_ = sprira.spr_u201D_;
      int[][] aint1 = new int[super.spr_u201D_][];
      boolean flag = true;
      this.spr_u2031_ = aint1;

      int i;
      for (int k = i = 0; k < super.spr_u201D_; k = i) {
         int[][] aint = this.spr_u2031_;
         int j = i;
         int[] aint2 = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(sprira.spr_u2031_[i]);
         i++;
         aint[j] = aint2;
      }
   }

   @Override
   public int hashCode() {
      int i = (this.spr_u201D_.hashCode() * 31 + super.spr_u201D_) * 31 + this.spr_u2020_;

      int j;
      int k;
      for (int i1 = j = 0; i1 < super.spr_u201D_; i1 = ++j) {
         for (int l = k = 0; l < this.spr_u2020_; l = k) {
            i = i * 31 + this.spr_u2031_[j][k++];
         }
      }

      return i;
   }

   public sprira(sprmpa sprmpa, int[][] aint) {
      this.spr_u201D_ = sprmpa;
      this.spr_u2031_ = aint;
      super.spr_u201D_ = aint.length;
      this.spr_u2020_ = aint[0].length;
   }

   @Override
   public sprula spr_u203C__u2046_/* $VF was: spr‼⁆ */(sprula sprula) {
      throw new RuntimeException(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("KHq\u0007lJuK`J`IqBa\t"));
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte b0 = 8;
      int i = 1;

      for (sprira sprira = this; sprira.spr_u201D_.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprira = this;
      }

      byte[] abyte1 = new byte[super.spr_u201D_ * this.spr_u2020_ * i + 4];
      byte b3 = 1;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(super.spr_u201D_ & 0xFF);
      abyte[1] = (byte)(super.spr_u201D_ >>> 8 & 0xFF);
      abyte[2] = (byte)(super.spr_u201D_ >>> 16 & 0xFF);
      abyte[3] = (byte)(super.spr_u201D_ >>> 24 & 0xFF);
      i = 4;

      int j;
      int k;
      for (int l = j = 0; l < super.spr_u201D_; l = ++j) {
         byte b1;
         for (int i1 = k = 0; i1 < this.spr_u2020_; i1 = ++k) {
            for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
               int j1 = i++;
               b3 = (byte)(this.spr_u2031_[j][k] >>> b1);
               b1 += 8;
               abyte[j1] = b3;
            }
         }
      }

      return abyte;
   }

   public sprira(sprmpa sprmpa, byte[] abyte) {
      super();
      sprmpa sprmpax = sprmpa;
      this.spr_u201D_ = sprmpa;
      byte b0 = 8;

      int i;
      for (i = 1; sprmpax.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprmpax = sprmpa;
      }

      if (abyte.length < 5) {
         throw new IllegalArgumentException(
            sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "f44\u0003)\u0003|Q!\u00180\u0014(Q'\u00034\u0010?Q/\u0002f\u001f)\u0005f\u0014(\u0012)\u0015#\u0015f\u001c'\u00054\u0018>Q)\u0007#\u0003f6\u0000Yt/+X"
            )
         );
      }

      super.spr_u201D_ = (abyte[3] & 255) << 24 ^ (abyte[2] & 255) << 16 ^ (abyte[1] & 255) << 8 ^ abyte[0] & 255;
      int j = i * super.spr_u201D_;
      if (super.spr_u201D_ > 0 && (abyte.length - 4) % j == 0) {
         this.spr_u2020_ = (abyte.length - 4) / j;
         this.spr_u2031_ = new int[super.spr_u201D_][this.spr_u2020_];
         i = 4;

         int k;
         int l;
         for (int i1 = k = 0; i1 < super.spr_u201D_; i1 = ++k) {
            for (int j1 = l = 0; j1 < this.spr_u2020_; j1 = ++l) {
               byte b1;
               for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
                  int[] aint = this.spr_u2031_[k];
                  int k1 = this.spr_u2031_[k][l];
                  int l1 = abyte[i] & 255;
                  i++;
                  k1 ^= l1 << b1;
                  b1 += 8;
                  aint[l] = k1;
               }

               if (!this.spr_u201D_.spr_u250B__u2046_/* $VF was: spr┋⁆ */(this.spr_u2031_[k][l])) {
                  throw new IllegalArgumentException(
                     sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "f44\u0003)\u0003|Q!\u00180\u0014(Q'\u00034\u0010?Q/\u0002f\u001f)\u0005f\u0014(\u0012)\u0015#\u0015f\u001c'\u00054\u0018>Q)\u0007#\u0003f6\u0000Yt/+X"
                     )
                  );
               }
            }
         }
      } else {
         throw new IllegalArgumentException(
            sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("%bwUjU?\u0007bNsBk\u0007dUwF|\u0007lT%IjS%BkDjC`C%JdSwN}\u0007jQ`U%`C\u000f7yh\u000e")
         );
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprira) {
         sprira sprira = (sprira)object;
         if (this.spr_u201D_.equals(sprira.spr_u201D_) && ((sprnra)sprira).spr_u201D_ == this.spr_u2020_ && sprira.spr_u2020_ == this.spr_u2020_) {
            int i;
            int j;
            for (int l = i = 0; l < super.spr_u201D_; l = ++i) {
               for (int k = j = 0; k < this.spr_u2020_; k = ++j) {
                  if (this.spr_u2031_[i][j] != sprira.spr_u2031_[i][j]) {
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
   public sprula spr_u2553__u2046_/* $VF was: spr╓⁆ */(sprula sprula) {
      throw new RuntimeException(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("KHq\u0007lJuK`J`IqBa\t"));
   }

   @Override
   public sprnra spr_u2586__u2021_/* $VF was: spr▆‡ */() {
      if (super.spr_u201D_ != this.spr_u2020_) {
         throw new ArithmeticException(sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<'\u00054\u0018>Q/\u0002f\u001f)\u0005f\u0018(\u0007#\u00032\u0018$\u001d#_"));
      }

      int[][] aint = new int[super.spr_u201D_][super.spr_u201D_];

      int i;
      for (int k2 = i = super.spr_u201D_ - 1; k2 >= 0; k2 = i) {
         int l2 = i;
         int[] aint4 = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_[i]);
         i--;
         aint[l2] = aint4;
      }

      int[][] aint3 = new int[super.spr_u201D_][super.spr_u201D_];

      int j;
      for (int k1 = j = super.spr_u201D_ - 1; k1 >= 0; k1 = j) {
         aint3[j][j--] = 1;
      }

      for (int l1 = j = 0; l1 < super.spr_u201D_; l1 = ++j) {
         if (aint[j][j] == 0) {
            boolean flag = false;

            int k;
            for (int i2 = k = j + 1; i2 < super.spr_u201D_; i2 = ++k) {
               if (aint[k][j] != 0) {
                  flag = true;
                  spr_u2121__u2046_/* $VF was: spr℡⁆ */(aint, j, k);
                  spr_u2121__u2046_/* $VF was: spr℡⁆ */(aint3, j, k);
                  k = super.spr_u201D_;
               }
            }

            if (!flag) {
               throw new ArithmeticException(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("jdSwN}\u0007lT%IjS%NkQ`UqNgK`\t"));
            }
         }

         int i1 = aint[j][j];
         int j1 = this.spr_u201D_.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(i1);
         this.spr_u2021__u2042_/* $VF was: spr‡⁂ */(aint[j], j1);
         this.spr_u2021__u2042_/* $VF was: spr‡⁂ */(aint3[j], j1);

         int l;
         for (int j2 = l = 0; j2 < super.spr_u201D_; j2 = ++l) {
            if (l != j && (i1 = aint[l][j]) != 0) {
               int[] aint1 = this.spr_u2030__u2046_/* $VF was: spr‰⁆ */(aint[j], i1);
               int[] aint2 = this.spr_u2030__u2046_/* $VF was: spr‰⁆ */(aint3[j], i1);
               this.spr_u21C6__u2042_/* $VF was: spr⇆⁂ */(aint1, aint[l]);
               this.spr_u21C6__u2042_/* $VF was: spr⇆⁂ */(aint2, aint3[l]);
            }
         }
      }

      return new sprira(this.spr_u201D_, aint3);
   }

   private /* synthetic */ void spr_u2021__u2042_(int[] arg0, int arg1) {
        int n;
        int n2 = n = arg0.length - 1;
        while (n2 >= 0) {
            arg0[--n] = this.spr_u201D_.spr_u253E__u2046_(arg0[n], arg1);
            n2 = n;
        }
    }

   private /* synthetic */ int[] spr_u2030__u2046_(int[] arg0, int arg1) {
        int n;
        int[] nArray = new int[arg0.length];
        int n2 = n = arg0.length - 1;
        while (n2 >= 0) {
            int n3 = n--;
            nArray[n3] = this.spr_u201D_.spr_u253E__u2046_(arg0[n3], arg1);
            n2 = n;
        }
        return nArray;
    }

   private /* synthetic */ void spr_u21C6__u2042_(int[] arg0, int[] arg1) {
        int n;
        int n2 = n = arg1.length - 1;
        while (n2 >= 0) {
            int n3 = n;
            int n4 = this.spr_u201D_.spr_u257D__u2020_(arg0[n3], arg1[n]);
            arg1[n3] = n4;
            n2 = --n;
        }
    }

   private static void spr_u2121__u2046_/* $VF was: spr℡⁆ */(int[][] arg0, int arg1, int arg2) {
      int[] var3 = arg0[arg1];
      arg0[arg1] = arg0[arg2];
      arg0[arg2] = var3;
   }
}
