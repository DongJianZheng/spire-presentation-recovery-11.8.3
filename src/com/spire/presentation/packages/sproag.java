package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhwia;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprppx;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqag;
import com.spire.presentation.packages.sprudg;
import java.util.logging.Logger;

public class sproag {
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   public byte[][] spr_u201C_;
   private sprqag spr_u2018_;
   private static final Logger spr_u2020_ = Logger.getLogger(sproag.class.getName());
   private boolean[] spr_u2026_;
   private int spr_u203C_;
   private boolean[] spr_u201D_;
   private static final int spr_u2031_ = 32;

   public int spr_u253D__u2243_/* $VF was: spr┽≃ */(int[] aint, int i) {
      int[] aint2 = new int[1];
      boolean flag = true;
      int[] aint1 = aint2;
      aint1[0] = 0;
      this.spr_u25A7__u2242_/* $VF was: spr▧≂ */(aint, i, aint1);
      return aint2[0] * this.spr_u2018_.spr_u2026_;
   }

   public int spr_u2019__u2243_/* $VF was: spr’≃ */() {
      return this.spr_u203C_ - this.spr_u2019_;
   }

   public sproag(sprqag sprqag, int i, int j) {
      this.spr_u2018_ = sprqag;
      this.spr_u00B6_ = sprudg.spr_u2545__u2242_/* $VF was: spr╅≂ */(i) + 1;
      this.spr_u203C_ = (1 << this.spr_u00B6_) - 1 - ((1 << this.spr_u00B6_ - 1) - i);
      this.spr_u2019_ = i;
      this.spr_u00A9_ = j;
      this.spr_u201C_ = new byte[this.spr_u203C_][j];

      int k;
      for (int i1 = k = 0; i1 < this.spr_u203C_; i1 = k) {
         int j1 = k;
         byte[] abyte = new byte[j];
         boolean flag1 = true;
         k++;
         this.spr_u201C_[j1] = abyte;
      }

      boolean[] aboolean1 = new boolean[this.spr_u203C_];
      boolean flag2 = true;
      this.spr_u201D_ = aboolean1;
      boolean[] aboolean = new boolean[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aboolean;
      sproze.spr_u25A8__u222C_/* $VF was: spr▨∬ */(this.spr_u2026_, this.spr_u203C_ - this.spr_u2019_, this.spr_u203C_, true);

      for (int l = k = this.spr_u203C_ - this.spr_u2019_; l > 0; l = --k) {
         if (this.spr_u2532__u2242_/* $VF was: spr┲≂ */(2 * k + 1) || this.spr_u2532__u2242_/* $VF was: spr┲≂ */(2 * k + 2)) {
            this.spr_u2026_[k] = true;
         }
      }

      this.spr_u2026_[0] = true;
   }

   public byte[] spr_u253B__u2242_/* $VF was: spr┻≂ */(int[] aint, int i, int[] aint1) {
      int[] aint4 = new int[1];
      boolean flag = true;
      int[] aint2 = aint4;
      int[] aint3 = this.spr_u2449__u2243_/* $VF was: spr⑉≃ */(aint, i, aint2);
      aint1[0] = aint2[0] * this.spr_u00A9_;
      byte[] abyte2 = new byte[aint1[0]];
      flag = true;
      byte[] abyte = abyte2;
      byte[] abyte1 = abyte2;

      int j;
      for (int k = j = 0; k < aint2[0]; k = j) {
         abyte2 = this.spr_u201C_[aint3[j]];
         int l = j * this.spr_u00A9_;
         j++;
         System.arraycopy(abyte2, 0, abyte, l, this.spr_u00A9_);
      }

      return abyte1;
   }

   public void spr_u2587__u2242_/* $VF was: spr▇≂ */(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u201C_[0] = abyte;
      this.spr_u201D_[0] = true;
      this.spr_u251E__u2243_/* $VF was: spr┞≃ */(abyte1, i);
   }

   public boolean spr_u322B__u20E1__u2242_/* $VF was: spr㈫⃡≂ */(sproag sproag, int i) {
      return 2 * i + 1 < this.spr_u203C_;
   }

   public int spr_u250F__u2242_/* $VF was: spr┏≂ */(byte[][] abyte, byte[] abyte1) {
      int i = this.spr_u203C_ - this.spr_u2019_;

      int j;
      for (int l = j = 0; l < this.spr_u2019_; l = ++j) {
         if (abyte[j] != null) {
            if (this.spr_u201D_[i + j]) {
               return -1;
            }

            if (abyte[j] != null) {
               System.arraycopy(abyte[j], 0, this.spr_u201C_[i + j], 0, this.spr_u00A9_);
               this.spr_u201D_[i + j] = true;
            }
         }
      }

      for (int k = j = this.spr_u203C_; k > 0; k = j) {
         this.spr_u232B__u2243_/* $VF was: spr⌫≃ */(j--, abyte1);
      }

      return !this.spr_u201D_[0] ? -1 : 0;
   }

   public int spr_u257D__u2242_/* $VF was: spr╽≂ */(int[] aint, int i, byte[] abyte, int j) {
      int k = j;
      int[] aint3 = new int[1];
      boolean flag = true;
      int[] aint1 = aint3;
      aint1[0] = 0;
      int[] aint2 = this.spr_u2449__u2243_/* $VF was: spr⑉≃ */(aint, i, aint1);

      int l;
      for (int i1 = l = 0; i1 < aint1[0]; i1 = l) {
         if ((k -= this.spr_u00A9_) < 0) {
            return -1;
         }

         System.arraycopy(abyte, l * this.spr_u00A9_, this.spr_u201C_[aint2[l]], 0, this.spr_u00A9_);
         int j1 = aint2[l];
         l++;
         this.spr_u201D_[j1] = true;
      }

      return k != 0 ? -1 : 0;
   }

   public int spr_u2158__u2242_/* $VF was: spr⅘≂ */(int[] aint, int i, byte[] abyte, int j) {
      int[] aint3 = new int[1];
      boolean flag = true;
      int[] aint1 = aint3;
      aint1[0] = 0;
      int k = j;
      int[] aint2 = this.spr_u25A7__u2242_/* $VF was: spr▧≂ */(aint, i, aint1);

      int l;
      for (int i1 = l = 0; i1 < aint1[0]; i1 = l) {
         if ((k -= this.spr_u2018_.spr_u2026_) < 0) {
            spr_u2020_.fine(
               sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ":H\u0000S\u0015@\u001aE\u001aC\u001dRSU\u001a\\\u0016BSD\u0006@\u0015C\u0001\u0006\u0003T\u001cP\u001aB\u0016BSR\u001c\u0006\u0001C\u0005C\u0012J C\u0016B\u0000"
               )
            );
            return 0;
         }

         byte[] abyte1 = this.spr_u201C_[aint2[l]];
         int j1 = l * this.spr_u2018_.spr_u2026_;
         l++;
         System.arraycopy(abyte1, 0, abyte, j1, this.spr_u2018_.spr_u2026_);
      }

      return abyte.length - k;
   }

   public void spr_u2529__u2243_/* $VF was: spr┩≃ */(byte[][] abyte, byte[] abyte1) {
      int i = this.spr_u203C_ - this.spr_u2019_;

      int j;
      for (int l = j = 0; l < this.spr_u2019_; l = ++j) {
         if (abyte[j] != null) {
            System.arraycopy(abyte[j], 0, this.spr_u201C_[i + j], 0, this.spr_u00A9_);
            this.spr_u201D_[i + j] = true;
         }
      }

      for (int k = j = this.spr_u203C_; k > 0; k = j) {
         this.spr_u232B__u2243_/* $VF was: spr⌫≃ */(j--, abyte1);
      }
   }

   public int spr_u250D__u2242_/* $VF was: spr┍≂ */(int[] aint, int i) {
      int[] aint2 = new int[1];
      boolean flag = true;
      int[] aint1 = aint2;
      this.spr_u2449__u2243_/* $VF was: spr⑉≃ */(aint, i, aint1);
      return aint2[0] * this.spr_u2018_.spr_u232D_;
   }

   public byte[] spr_u2590__u2242_/* $VF was: spr▐≂ */(int i) {
      int j = this.spr_u203C_ - this.spr_u2019_;
      return this.spr_u201C_[j + i];
   }

   public byte[][] spr_u2595__u2242_/* $VF was: spr▕≂ */() {
      return this.spr_u201C_;
   }

   public int spr_u2154__u2242_/* $VF was: spr⅔≂ */(int[] aint, int i, byte[] abyte, int j, byte[] abyte1, int k) {
      byte b0 = 0;
      int l = j;
      int[] aint3 = new int[1];
      boolean flag = true;
      int[] aint1 = aint3;
      aint1[0] = 0;
      int[] aint2 = this.spr_u25A7__u2242_/* $VF was: spr▧≂ */(aint, i, aint1);

      int i1;
      for (int j1 = i1 = 0; j1 < aint1[0]; j1 = i1) {
         if ((l -= this.spr_u2018_.spr_u2026_) < 0) {
            return -1;
         }

         System.arraycopy(abyte, i1 * this.spr_u2018_.spr_u2026_, this.spr_u201C_[aint2[i1]], 0, this.spr_u2018_.spr_u2026_);
         int k1 = aint2[i1];
         i1++;
         this.spr_u201D_[k1] = true;
      }

      this.spr_u251E__u2243_/* $VF was: spr┞≃ */(abyte1, k);
      return b0;
   }

   private int[] spr_u25A7__u2242_(int[] arg0, int arg1, int[] arg2) {
      int var4;
      int[][] var5 = new int[var4 = this.spr_u00B6_ - 1][arg1];

      int var6;
      for(int var10000 = var6 = 0; var10000 < arg1; var10000 = var6) {
         int var7 = 0;
         int var10002 = arg0[var6];
         sproag var15 = this;
         int var8 = var10002 + (this.spr_u203C_ - this.spr_u2019_);
         int[] var10001 = var5[var7];
         ++var7;

         for(var10001[var6] = var8; (var8 = var15.spr_u00AE__u2243_(var8)) != 0; var10001[var6] = var8) {
            var15 = this;
            var10001 = var5[var7];
            ++var7;
         }

         ++var6;
      }

      int[] var16 = new int[this.spr_u2019_];
      boolean var22 = true;
      int[] var11 = var16;
      int var13 = 0;

      int var14;
      for(int var17 = var14 = 0; var17 < var4; var17 = var14) {
         int var9;
         for(int var18 = var9 = 0; var18 < arg1; var18 = var9) {
            if (this.spr_u251B__u2242_(var5[var14][var9])) {
               int var10 = this.spr_u2586__u2242_(var5[var14][var9]);
               if (!this.spr_u2534__u2243_(var5[var14], arg1, var10)) {
                  for(sproag var19 = this; !var19.spr_u222C__u2243_(var10) && !this.spr_u258D__u2242_(var10); var19 = this) {
                     var10 = 2 * var10 + 1;
                  }

                  if (!this.spr_u2534__u2243_(var11, var13, var10)) {
                     var11[var13++] = var10;
                  }
               }
            }

            ++var9;
         }

         ++var14;
      }

      arg2[0] = var13;
      return var11;
   }

   private int[] spr_u2449__u2243_(int[] arg0, int arg1, int[] arg2) {
      int var4 = this.spr_u203C_ - this.spr_u2019_;
      boolean[] var10000 = new boolean[this.spr_u203C_];
      boolean var10002 = true;
      boolean[] var5 = var10000;

      int var6;
      for(int var12 = var6 = 0; var12 < arg1; var12 = var6) {
         int var10001 = var4 + arg0[var6];
         ++var6;
         var5[var10001] = true;
      }

      int var7 = this.spr_u00AE__u2243_(this.spr_u203C_ - 1);

      for(int var13 = var7; var13 > 0; var13 = var7) {
         if (this.spr_u2532__u2242_(var7)) {
            if (this.spr_u2532__u2242_(2 * var7 + 2)) {
               if (var5[2 * var7 + 1] && var5[2 * var7 + 2]) {
                  var5[var7] = true;
               }
            } else if (var5[2 * var7 + 1]) {
               var5[var7] = true;
            }
         }

         --var7;
      }

      int[] var14 = new int[this.spr_u2019_];
      var10002 = true;
      int[] var11 = var14;
      int var8 = 0;

      int var9;
      for(int var15 = var9 = 0; var15 < arg1; var15 = var9) {
         int var10 = arg0[var9] + var4;

         do {
            if (!var5[this.spr_u00AE__u2243_(var10)]) {
               if (!this.spr_u2534__u2243_(var11, var8, var10)) {
                  var11[var8++] = var10;
               }
               break;
            }
         } while((var10 = this.spr_u00AE__u2243_(var10)) != 0);

         ++var9;
      }

      arg2[0] = var8;
      return var11;
   }

   private boolean spr_u2532__u2242_(int arg0) {
      return arg0 >= this.spr_u203C_ ? false : this.spr_u2026_[arg0];
   }

   private boolean spr_u2534__u2243_(int[] arg0, int arg1, int arg2) {
      int var4;
      for(int var10000 = var4 = 0; var10000 < arg1; var10000 = var4) {
         if (arg0[var4] == arg2) {
            return true;
         }

         ++var4;
      }

      return false;
   }

   private int spr_u00AE__u2243_(int arg0) {
      return this.spr_u2519__u2243_(arg0) ? (arg0 - 1) / 2 : (arg0 - 2) / 2;
   }

   private /* synthetic */ void spr_u251E__u2243_(byte[] arg0, int arg1) {
        int n;
        byte[] byArray = new byte[64];
        sproag sproag2 = this;
        int n2 = sproag2.spr_u00AE__u2243_(sproag2.spr_u203C_ - 1);
        int n3 = n = 0;
        while (n3 <= n2) {
            if (this.spr_u201D_[n]) {
                sproag sproag3 = this;
                sproag3.spr_u2525__u2243_(byArray, sproag3.spr_u201C_[n], arg0, (byte)1, arg1, n);
                if (!this.spr_u201D_[2 * n + 1]) {
                    sproag sproag4 = this;
                    System.arraycopy(byArray, 0, sproag4.spr_u201C_[2 * n + 1], 0, this.spr_u2018_.spr_u2026_);
                    sproag4.spr_u201D_[2 * n + 1] = true;
                }
                if (this.spr_u2532__u2242_(2 * n + 2) && !this.spr_u201D_[2 * n + 2]) {
                    sproag sproag5 = this;
                    System.arraycopy(byArray, this.spr_u2018_.spr_u2026_, sproag5.spr_u201C_[2 * n + 2], 0, this.spr_u2018_.spr_u2026_);
                    sproag5.spr_u201D_[2 * n + 2] = true;
                }
            }
            n3 = ++n;
        }
    }

   private /* synthetic */ void spr_u232B__u2243_(int arg0, byte[] arg1) {
        if (!this.spr_u2532__u2242_(arg0)) {
            return;
        }
        sproag sproag2 = this;
        int n = sproag2.spr_u00AE__u2243_(arg0);
        if (sproag2.spr_u201D_[n]) {
            return;
        }
        if (!this.spr_u201D_[2 * n + 1]) {
            return;
        }
        if (this.spr_u2532__u2242_(2 * n + 2) && !this.spr_u201D_[2 * n + 2]) {
            return;
        }
        sproag sproag3 = this;
        sproag3.spr_u2018_.spr_u2122_.spr_u244A_((byte)3);
        sproag3.spr_u2018_.spr_u2122_.spr_u2449_(this.spr_u201C_[2 * n + 1], 0, this.spr_u2018_.spr_u232D_);
        if (this.spr_u222C__u2243_(n)) {
            this.spr_u2018_.spr_u2122_.spr_u2449_(this.spr_u201C_[2 * n + 2], 0, this.spr_u2018_.spr_u232D_);
        }
        sproag sproag4 = this;
        sproag4.spr_u2018_.spr_u2122_.spr_u2449_(arg1, 0, 32);
        sproag4.spr_u2018_.spr_u2122_.spr_u2449_(sprpxe.spr_u2512__u2021_((int)n), 0, 2);
        sproag4.spr_u2018_.spr_u2122_.spr_u2543__u2013_(this.spr_u201C_[n], 0, this.spr_u2018_.spr_u232D_);
        this.spr_u201D_[n] = true;
    }

   private boolean spr_u2519__u2243_(int arg0) {
      int recoveredValue0 = (arg0 % 2);
      if (recoveredValue0 != 1) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private boolean spr_u258D__u2242_(int arg0) {
      int recoveredValue0 = (2 * arg0);
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = this.spr_u203C_;
      if (recoveredValue1 < recoveredValue2) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private boolean spr_u222C__u2243_(int arg0) {
      int recoveredValue0 = (2 * arg0);
      int recoveredValue1 = (recoveredValue0 + 2);
      int recoveredValue2 = this.spr_u203C_;
      if (recoveredValue1 >= recoveredValue2) {
         return ((0 & 1) != 0);
      } else {
         boolean recoveredValue3 = this.spr_u2532__u2242_((int)(arg0));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private boolean spr_u251B__u2242_(int arg0) {
      boolean recoveredValue0 = this.spr_u2532__u2242_((int)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = this.spr_u2519__u2243_((int)(arg0));
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return ((1 & 1) != 0);
         } else {
            int recoveredValue2 = (arg0 + 1);
            boolean recoveredValue3 = this.spr_u2532__u2242_((int)(recoveredValue2));
            if ((recoveredValue3 ? 1 : 0) != 0) {
               return ((1 & 1) != 0);
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private int spr_u2586__u2242_(int arg0) {
      boolean recoveredValue0 = this.spr_u2519__u2243_((int)(arg0));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         int recoveredValue1 = (arg0 + 1);
         int recoveredValue2 = ((com.spire.presentation.packages.sproag)(this)).spr_u203C_;
         if (!(recoveredValue1 >= recoveredValue2)) {
            int recoveredValue3 = (arg0 + 1);
            return (int)(recoveredValue3);
         }
         java.util.logging.Logger recoveredValue4 = com.spire.presentation.packages.sproag.spr_u2020_;
         java.lang.String recoveredValue5 = "dkw]jlogmi9.qkr{f}w.eaq.magk#yjzk.maw.pgabj`d";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprhwia.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         ((java.util.logging.Logger)(recoveredValue4)).fine((java.lang.String)(recoveredValue6));
         return (int)(0);
      }
      int recoveredValue7 = (arg0 - 1);
      return (int)(recoveredValue7);
   }

   private void spr_u2525__u2243_(byte[] arg0, byte[] arg1, byte[] arg2, byte arg3, int arg4, int arg5) {
      com.spire.presentation.packages.sprqag recoveredValue0 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      com.spire.presentation.packages.sprud recoveredValue1 = ((com.spire.presentation.packages.sprqag)(recoveredValue0)).spr_u2122_;
      ((com.spire.presentation.packages.sprud)(recoveredValue1)).spr_u244A_((byte)(arg3));
      com.spire.presentation.packages.sprqag recoveredValue2 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      com.spire.presentation.packages.sprud recoveredValue3 = ((com.spire.presentation.packages.sprqag)(recoveredValue2)).spr_u2122_;
      com.spire.presentation.packages.sprqag recoveredValue4 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprqag)(recoveredValue4)).spr_u2026_;
      ((com.spire.presentation.packages.sprud)(recoveredValue3)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue5));
      com.spire.presentation.packages.sprqag recoveredValue6 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      com.spire.presentation.packages.sprud recoveredValue7 = ((com.spire.presentation.packages.sprqag)(recoveredValue6)).spr_u2122_;
      ((com.spire.presentation.packages.sprud)(recoveredValue7)).spr_u2449_((byte[])(arg2), (int)(0), (int)(32));
      com.spire.presentation.packages.sprqag recoveredValue8 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      com.spire.presentation.packages.sprud recoveredValue9 = ((com.spire.presentation.packages.sprqag)(recoveredValue8)).spr_u2122_;
      int recoveredValue10 = (arg4 & 65535);
      short recoveredValue11 = (short)(recoveredValue10);
      byte[] recoveredValue12 = com.spire.presentation.packages.sprpxe.spr_u2023__u222D_((short)(recoveredValue11));
      ((com.spire.presentation.packages.sprud)(recoveredValue9)).spr_u2449_((byte[])(recoveredValue12), (int)(0), (int)(2));
      com.spire.presentation.packages.sprqag recoveredValue13 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      com.spire.presentation.packages.sprud recoveredValue14 = ((com.spire.presentation.packages.sprqag)(recoveredValue13)).spr_u2122_;
      int recoveredValue15 = (arg5 & 65535);
      short recoveredValue16 = (short)(recoveredValue15);
      byte[] recoveredValue17 = com.spire.presentation.packages.sprpxe.spr_u2023__u222D_((short)(recoveredValue16));
      ((com.spire.presentation.packages.sprud)(recoveredValue14)).spr_u2449_((byte[])(recoveredValue17), (int)(0), (int)(2));
      com.spire.presentation.packages.sprqag recoveredValue18 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      com.spire.presentation.packages.sprud recoveredValue19 = ((com.spire.presentation.packages.sprqag)(recoveredValue18)).spr_u2122_;
      com.spire.presentation.packages.sprqag recoveredValue20 = ((com.spire.presentation.packages.sproag)(this)).spr_u2018_;
      int recoveredValue21 = ((com.spire.presentation.packages.sprqag)(recoveredValue20)).spr_u2026_;
      int recoveredValue22 = (2 * recoveredValue21);
      int recoveredValue23 = ((com.spire.presentation.packages.sprud)(recoveredValue19)).spr_u2543__u2013_((byte[])(arg0), (int)(0), (int)(recoveredValue22));
      return;
   }
}
