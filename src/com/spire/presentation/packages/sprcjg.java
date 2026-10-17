package com.spire.presentation.packages;

public class sprcjg {
   private final sprygg spr_u2020_;
   private int[] spr_u2026_;
   private final int spr_u203C_ = 256;
   private final int spr_u201D_;
   private final sprvpg spr_u2031_;

   public void spr_u203B__u2328_/* $VF was: spr※⌨ */() {
      this.spr_u2579__u2247_/* $VF was: spr╹≇ */(sprfng.spr_uFEFF__u2014__u2328_/* $VF was: spr﻿—⌨ */(this.spr_u2516__u2020_/* $VF was: spr┖† */()));
   }

   public int[] spr_u2516__u2020_/* $VF was: spr┖† */() {
      return this.spr_u2026_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append("[");
      int i = 0;

      for (int j = i; j < this.spr_u2026_.length; j = ++i) {
         stringbuffer.append(this.spr_u2026_[i]);
         if (i != this.spr_u2026_.length - 1) {
            stringbuffer.append(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f-"));
         }
      }

      stringbuffer.append("]");
      return stringbuffer.toString();
   }

   public void spr_u21C6__u2328_/* $VF was: spr⇆⌨ */(byte[] abyte) {
      int i;
      if (this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() == 131072) {
         for (int i1 = i = 0; i1 < this.spr_u203C_ / 4; i1 = i) {
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(4 * i + 0, (abyte[9 * i + 0] & 255 | (abyte[9 * i + 1] & 255) << 8 | (abyte[9 * i + 2] & 255) << 16) & 262143);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(
               4 * i + 1, ((abyte[9 * i + 2] & 255) >>> 2 | (abyte[9 * i + 3] & 255) << 6 | (abyte[9 * i + 4] & 255) << 14) & 262143
            );
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(
               4 * i + 2, ((abyte[9 * i + 4] & 255) >>> 4 | (abyte[9 * i + 5] & 255) << 4 | (abyte[9 * i + 6] & 255) << 12) & 262143
            );
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(
               4 * i + 3, ((abyte[9 * i + 6] & 255) >>> 6 | (abyte[9 * i + 7] & 255) << 2 | (abyte[9 * i + 8] & 255) << 10) & 262143
            );
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(4 * i + 0, this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 0));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(4 * i + 1, this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 1));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(4 * i + 2, this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 2));
            i1 = 4 * i + 3;
            int j1 = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */();
            int k1 = 4 * i + 3;
            i++;
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i1, j1 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(k1));
         }
      } else {
         if (this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() != 524288) {
            throw new RuntimeException(sprmrg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f}'a//\ff$f<g!z%/\u000fn%b)>i"));
         }

         for (int j = i = 0; j < this.spr_u203C_ / 2; j = i) {
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(2 * i + 0, (abyte[5 * i + 0] & 255 | (abyte[5 * i + 1] & 255) << 8 | (abyte[5 * i + 2] & 255) << 16) & 1048575);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(
               2 * i + 1, ((abyte[5 * i + 2] & 255) >>> 4 | (abyte[5 * i + 3] & 255) << 4 | (abyte[5 * i + 4] & 255) << 12) & 1048575
            );
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(2 * i + 0, this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * i + 0));
            j = 2 * i + 1;
            int k = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */();
            int l = 2 * i + 1;
            i++;
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(j, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(l));
         }
      }
   }

   public void spr_u2521__u2328_/* $VF was: spr┡⌨ */(byte[] abyte, short i) {
      int i1;
      byte[] abyte2 = new byte[(i1 = this.spr_u201D_ * this.spr_u2020_.spr_u201D_) + 2];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2020_.spr_u252F__u2328_/* $VF was: spr┯⌨ */(abyte, (short)i);
      this.spr_u2020_.spr_u2022__u2328_/* $VF was: spr•⌨ */(abyte1, 0, i1);

      int k;
      for (int k1 = k = spr_u2156__u2247_/* $VF was: spr⅖≇ */(this, 0, this.spr_u203C_, abyte1, i1);
         k1 < this.spr_u203C_;
         k1 = k += spr_u2156__u2247_/* $VF was: spr⅖≇ */(this, k, this.spr_u203C_ - k, abyte1, i1)
      ) {
         int l = i1 % 3;

         int j;
         for (int j1 = j = 0; j1 < l; j1 = j) {
            int l1 = j;
            byte b0 = abyte1[i1 - l + j];
            j++;
            abyte1[l1] = b0;
         }

         this.spr_u2020_.spr_u2022__u2328_/* $VF was: spr•⌨ */(abyte1, l, this.spr_u2020_.spr_u201D_);
         i1 = this.spr_u2020_.spr_u201D_ + l;
      }
   }

   public void spr_u2546__u2247_(byte[] arg0, short arg1) {
      com.spire.presentation.packages.sprvpg recoveredValue0 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprvpg)(recoveredValue0)).spr_u3004__u2247_();
      com.spire.presentation.packages.sprygg recoveredValue2 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2020_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprygg)(recoveredValue2)).spr_u2031_;
      int recoveredValue4 = (recoveredValue1 * recoveredValue3);
      byte[] recoveredValue5 = new byte[recoveredValue4];
      byte[] recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprygg recoveredValue7 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2020_;
      ((com.spire.presentation.packages.sprygg)(recoveredValue7)).spr_u253F__u2247_((byte[])(arg0), (short)(arg1));
      com.spire.presentation.packages.sprygg recoveredValue8 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2020_;
      com.spire.presentation.packages.sprvpg recoveredValue9 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprvpg)(recoveredValue9)).spr_u3004__u2247_();
      com.spire.presentation.packages.sprygg recoveredValue11 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2020_;
      int recoveredValue12 = ((com.spire.presentation.packages.sprygg)(recoveredValue11)).spr_u2031_;
      int recoveredValue13 = (recoveredValue10 * recoveredValue12);
      ((com.spire.presentation.packages.sprygg)(recoveredValue8)).spr_u222E__u2328_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue13));
      this.spr_u2446__u2328_((byte[])(recoveredValue6));
      return;
   }

   public void spr_u253C__u2328_/* $VF was: spr┼⌨ */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i, sprjmg.spr_u2544__u2328_/* $VF was: spr╄⌨ */(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i++)));
      }
   }

   public void spr_u25A6__u2247_/* $VF was: spr▦≇ */(sprcjg sprcjg) {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         int[] aint = sprdqg.spr_u2557__u2328_/* $VF was: spr╗⌨ */(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i, aint[0]);
         sprcjg.spr_u2013__u2328_/* $VF was: spr–⌨ */(i++, aint[1]);
      }
   }

      public void spr_u2583__u2247_(com.spire.presentation.packages.sprcjg arg0, com.spire.presentation.packages.sprcjg arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u203C_;
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprcjg)(arg0)).spr_u2514__u2328_((int)(recoveredValue1));
            int recoveredValue6 = ((com.spire.presentation.packages.sprcjg)(arg1)).spr_u2514__u2328_((int)(recoveredValue1));
            com.spire.presentation.packages.sprvpg recoveredValue7 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
            int recoveredValue8 = recoveredValue1 + (1);
            int recoveredValue9 = ((com.spire.presentation.packages.sprvpg)(recoveredValue7)).spr_u2326__u2328_();
            int recoveredValue10 = com.spire.presentation.packages.sprdqg.spr_u254B__u2247_((int)(recoveredValue5), (int)(recoveredValue6), (int)(recoveredValue9));
            ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue1), (int)(recoveredValue10));
            int recoveredValue11 = (int)(recoveredValue8);
            int recoveredValue12 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue11;
            recoveredValue2 = recoveredValue12;
            continue looprecoveredValue3;
         }
      }
   }


   public void spr_u2013__u2328_/* $VF was: spr–⌨ */(int i, int j) {
      this.spr_u2026_[i] = j;
   }

   public sprcjg(sprvpg sprvpg) {
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = sprvpg;
      this.spr_u2020_ = sprvpg.spr_u2109__u2247_/* $VF was: spr℉≇ */();
      this.spr_u201D_ = (768 + this.spr_u2020_.spr_u201D_ - 1) / this.spr_u2020_.spr_u201D_;
   }

   public void spr_u2019__u2328_/* $VF was: spr’⌨ */(byte[] abyte, int i) {
      int j;
      for (int l = j = 0; l < this.spr_u203C_ / 8; l = j) {
         int k = i + 13 * j;
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 0, (abyte[k + 0] & 255 | (abyte[k + 1] & 255) << 8) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 1, ((abyte[k + 1] & 255) >> 5 | (abyte[k + 2] & 255) << 3 | (abyte[k + 3] & 255) << 11) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 2, ((abyte[k + 3] & 255) >> 2 | (abyte[k + 4] & 255) << 6) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 3, ((abyte[k + 4] & 255) >> 7 | (abyte[k + 5] & 255) << 1 | (abyte[k + 6] & 255) << 9) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 4, ((abyte[k + 6] & 255) >> 4 | (abyte[k + 7] & 255) << 4 | (abyte[k + 8] & 255) << 12) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 5, ((abyte[k + 8] & 255) >> 1 | (abyte[k + 9] & 255) << 7) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 6, ((abyte[k + 9] & 255) >> 6 | (abyte[k + 10] & 255) << 2 | (abyte[k + 11] & 255) << 10) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 7, ((abyte[k + 11] & 255) >> 3 | (abyte[k + 12] & 255) << 5) & 8191);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 0, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 0));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 1, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 1));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 2, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 2));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 3, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 3));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 4, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 4));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 5, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 5));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 6, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 6));
         int i1 = 8 * j + 7;
         int j1 = 8 * j + 7;
         j++;
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i1, 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(j1));
      }
   }

      public int spr_u254B__u2328_(com.spire.presentation.packages.sprcjg arg0, com.spire.presentation.packages.sprcjg arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u203C_;
         if (recoveredValue4 >= recoveredValue6) {
            return (int)(recoveredValue3);
         } else {
            int recoveredValue7 = ((com.spire.presentation.packages.sprcjg)(arg0)).spr_u2514__u2328_((int)(recoveredValue2));
            int recoveredValue8 = ((com.spire.presentation.packages.sprcjg)(arg1)).spr_u2514__u2328_((int)(recoveredValue2));
            com.spire.presentation.packages.sprvpg recoveredValue9 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
            int recoveredValue10 = com.spire.presentation.packages.sprdqg.spr_u2519__u2328_((int)(recoveredValue7), (int)(recoveredValue8), (com.spire.presentation.packages.sprvpg)(recoveredValue9));
            ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue2), (int)(recoveredValue10));
            int recoveredValue11 = recoveredValue2 + (1);
            int recoveredValue12 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2514__u2328_((int)(recoveredValue2));
            int recoveredValue13 = (recoveredValue3 + recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue11);
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(recoveredValue11);
            recoveredValue2 = recoveredValue15;
            recoveredValue3 = recoveredValue16;
            recoveredValue4 = recoveredValue17;
            continue looprecoveredValue5;
         }
      }
   }


   public boolean spr_u222C__u2328_/* $VF was: spr∬⌨ */(int i) {
      if (i > 1047552) {
         return true;
      }

      int j;
      for (int l = j = 0; l < this.spr_u203C_; l = ++j) {
         int k = this.spr_u2514__u2328_/* $VF was: spr└⌨ */(j) >> 31;
         if (this.spr_u2514__u2328_/* $VF was: spr└⌨ */(j) - (k & 2 * this.spr_u2514__u2328_/* $VF was: spr└⌨ */(j)) >= i) {
            return true;
         }
      }

      return false;
   }

   public byte[] spr_u250E__u2328_/* $VF was: spr┎⌨ */(byte[] abyte, int i) {
      int[] aint1 = new int[8];
      byte b0 = 1;
      int[] aint = aint1;

      int j;
      for (int l = j = 0; l < this.spr_u203C_ / 8; l = j) {
         aint[0] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 0);
         aint[1] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 1);
         aint[2] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 2);
         aint[3] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 3);
         aint[4] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 4);
         aint[5] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 5);
         aint[6] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 6);
         aint[7] = 4096 - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 7);
         int k;
         int i1 = k = i + 13 * j;
         abyte[k + 0] = (byte)aint[0];
         abyte[k + 1] = (byte)(aint[0] >> 8);
         abyte[k + 1] = (byte)(abyte[k + 1] | (byte)(aint[1] << 5));
         abyte[k + 2] = (byte)(aint[1] >> 3);
         abyte[k + 3] = (byte)(aint[1] >> 11);
         abyte[k + 3] = (byte)(abyte[k + 3] | (byte)(aint[2] << 2));
         abyte[k + 4] = (byte)(aint[2] >> 6);
         abyte[k + 4] = (byte)(abyte[k + 4] | (byte)(aint[3] << 7));
         abyte[k + 5] = (byte)(aint[3] >> 1);
         abyte[k + 6] = (byte)(aint[3] >> 9);
         abyte[k + 6] = (byte)(abyte[k + 6] | (byte)(aint[4] << 4));
         abyte[k + 7] = (byte)(aint[4] >> 4);
         abyte[k + 8] = (byte)(aint[4] >> 12);
         abyte[k + 8] = (byte)(abyte[k + 8] | (byte)(aint[5] << 1));
         abyte[k + 9] = (byte)(aint[5] >> 7);
         abyte[k + 9] = (byte)(abyte[k + 9] | (byte)(aint[6] << 6));
         abyte[k + 10] = (byte)(aint[6] >> 2);
         abyte[k + 11] = (byte)(aint[6] >> 10);
         abyte[k + 11] = (byte)(abyte[k + 11] | (byte)(aint[7] << 3));
         i1 += 12;
         b0 = (byte)(aint[7] >> 5);
         j++;
         abyte[i1] = b0;
      }

      return abyte;
   }

   public int spr_u2514__u2328_/* $VF was: spr└⌨ */(int i) {
      return this.spr_u2026_[i];
   }

   public void spr_u253C__u2247_/* $VF was: spr┼≇ */() {
      this.spr_u2579__u2247_/* $VF was: spr╹≇ */(sprfng.spr_u2547__u2247_/* $VF was: spr╇≇ */(this.spr_u2026_));
   }

   public void spr_u2531__u2247_/* $VF was: spr┱≇ */(sprcjg sprcjg) {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         int[] aint = sprdqg.spr_u2556__u2328_/* $VF was: spr╖⌨ */(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i), this.spr_u2031_.spr_u2326__u2328_/* $VF was: spr⌦⌨ */());
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i, aint[1]);
         sprcjg.spr_u2013__u2328_/* $VF was: spr–⌨ */(i++, aint[0]);
      }
   }

      public void spr_u2591__u2247_(com.spire.presentation.packages.sprcjg arg0, com.spire.presentation.packages.sprcjg arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u203C_;
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprcjg)(arg0)).spr_u2514__u2328_((int)(recoveredValue1));
            long recoveredValue6 = (long)(recoveredValue5);
            int recoveredValue7 = ((com.spire.presentation.packages.sprcjg)(arg1)).spr_u2514__u2328_((int)(recoveredValue1));
            long recoveredValue8 = (long)(recoveredValue7);
            int recoveredValue9 = recoveredValue1 + (1);
            long recoveredValue10 = (recoveredValue6 * recoveredValue8);
            int recoveredValue11 = com.spire.presentation.packages.sprjmg.spr_u215D__u2247_((long)(recoveredValue10));
            ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue1), (int)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue9);
            int recoveredValue13 = (int)(recoveredValue9);
            recoveredValue1 = recoveredValue12;
            recoveredValue2 = recoveredValue13;
            continue looprecoveredValue3;
         }
      }
   }


   public void spr_u258A__u2046_/* $VF was: spr▊⁆ */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         int k = i;
         int l = this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i);
         i++;
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(k, l << 13);
      }
   }

   public void spr_u2592__u2328_/* $VF was: spr▒⌨ */(sprcjg sprcjg) {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i, this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i) + sprcjg.spr_u2514__u2328_/* $VF was: spr└⌨ */(i++));
      }
   }

   public byte[] spr_u2595__u2247_/* $VF was: spr▕≇ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[8];
      byte b0 = 1;
      byte[] abyte1 = abyte2;
      int j;
      if (this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() == 2) {
         for (int k = j = 0; k < this.spr_u203C_ / 8; k = j) {
            abyte1[0] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 0));
            abyte1[1] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 1));
            abyte1[2] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 2));
            abyte1[3] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 3));
            abyte1[4] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 4));
            abyte1[5] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 5));
            abyte1[6] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 6));
            abyte1[7] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 7));
            abyte[i + 3 * j + 0] = (byte)(abyte1[0] >> 0 | abyte1[1] << 3 | abyte1[2] << 6);
            abyte[i + 3 * j + 1] = (byte)(abyte1[2] >> 2 | abyte1[3] << 1 | abyte1[4] << 4 | abyte1[5] << 7);
            int j1 = i + 3 * j + 2;
            b0 = (byte)(abyte1[5] >> 1 | abyte1[6] << 2 | abyte1[7] << 5);
            j++;
            abyte[j1] = b0;
         }
      } else {
         if (this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() != 4) {
            throw new RuntimeException(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("H'lsc6h7~sy<-1hs?sb!-g,"));
         }

         for (int l = j = 0; l < this.spr_u203C_ / 2; l = j) {
            abyte1[0] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * j + 0));
            abyte1[1] = (byte)(this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * j + 1));
            int i1 = i + j;
            b0 = (byte)(abyte1[0] | abyte1[1] << 4);
            j++;
            abyte[i1] = b0;
         }
      }

      return abyte;
   }

   public void spr_u2579__u2247_/* $VF was: spr╹≇ */(int[] aint) {
      this.spr_u2026_ = aint;
   }

   public void spr_u2515__u2328_/* $VF was: spr┕⌨ */(byte[] abyte) {
      int l1;
      int j = 0;
      byte[] abyte2 = new byte[this.spr_u2020_.spr_u2031_];
      int j2 = 1;
      byte[] abyte1 = abyte2;
      sprnil sprnil = new sprnil(256);
      sprnil.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, 32);
      sprnil.spr_u2511__u2013_/* $VF was: spr┑– */(abyte1, 0, this.spr_u2020_.spr_u2031_);
      long l = 0L;
      int i = 0;

      for (int i1 = i; i1 < 8; i1 = i) {
         long i2 = abyte1[i] & 0xFF;
         j2 = 8 * i;
         i++;
         l |= i2 << j2;
      }

      int k = 8;

      for (int j1 = i = 0; j1 < this.spr_u203C_; j1 = i) {
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i++, 0);
      }

      for (int k1 = i = this.spr_u203C_ - this.spr_u2031_.spr_u2122__u2328_/* $VF was: spr™⌨ */(); k1 < this.spr_u203C_; k1 = i) {
         do {
            if (k >= this.spr_u2020_.spr_u2031_) {
               sprnil.spr_u2511__u2013_/* $VF was: spr┑– */(abyte1, 0, this.spr_u2020_.spr_u2031_);
               k = 0;
            }

            l1 = abyte1[k] & 255;
            k++;
            j = l1;
         } while (l1 > i);

         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i, this.spr_u2514__u2328_/* $VF was: spr└⌨ */(j));
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(j, (int)(1L - 2L * (l & 1L)));
         i++;
         l >>= 1;
      }
   }

      public void spr_u2541__u2247_(com.spire.presentation.packages.sprfpg arg0, com.spire.presentation.packages.sprfpg arg1) {
      com.spire.presentation.packages.sprcjg recoveredValue2 = new com.spire.presentation.packages.sprcjg((com.spire.presentation.packages.sprvpg)((((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_)));
      com.spire.presentation.packages.sprcjg recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprcjg recoveredValue4 = ((com.spire.presentation.packages.sprfpg)(arg0)).spr_u215A__u2247_((int)(0));
      com.spire.presentation.packages.sprcjg recoveredValue5 = ((com.spire.presentation.packages.sprfpg)(arg1)).spr_u215A__u2247_((int)(0));
      ((com.spire.presentation.packages.sprcjg)(this)).spr_u2591__u2247_((com.spire.presentation.packages.sprcjg)(recoveredValue4), (com.spire.presentation.packages.sprcjg)(recoveredValue5));
      int recoveredValue6 = 1;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(1);
      looprecoveredValue9: while (true) {
         com.spire.presentation.packages.sprvpg recoveredValue10 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprvpg)(recoveredValue10)).spr_u253A__u2247_();
         if (recoveredValue8 >= recoveredValue11) {
            return;
         } else {
            com.spire.presentation.packages.sprcjg recoveredValue12 = ((com.spire.presentation.packages.sprfpg)(arg0)).spr_u215A__u2247_((int)(recoveredValue7));
            int recoveredValue13 = recoveredValue7 + (1);
            com.spire.presentation.packages.sprcjg recoveredValue14 = ((com.spire.presentation.packages.sprfpg)(arg1)).spr_u215A__u2247_((int)(recoveredValue7));
            ((com.spire.presentation.packages.sprcjg)(recoveredValue3)).spr_u2591__u2247_((com.spire.presentation.packages.sprcjg)(recoveredValue12), (com.spire.presentation.packages.sprcjg)(recoveredValue14));
            ((com.spire.presentation.packages.sprcjg)(this)).spr_u2592__u2328_((com.spire.presentation.packages.sprcjg)(recoveredValue3));
            int recoveredValue15 = (int)(recoveredValue13);
            int recoveredValue16 = (int)(recoveredValue13);
            recoveredValue7 = recoveredValue15;
            recoveredValue8 = recoveredValue16;
            continue looprecoveredValue9;
         }
      }
   }


   public void spr_u232E__u2328_/* $VF was: spr⌮⌨ */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i, sprjmg.spr_u2532__u2247_/* $VF was: spr┲≇ */(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i++)));
      }
   }

   public byte[] spr_u257E__u2328_/* $VF was: spr╾⌨ */() {
      byte[] aint1 = new byte[this.spr_u2031_.spr_u25A7__u2247_/* $VF was: spr▧≇ */()];
      boolean flag = true;
      byte[] abyte = (byte[])aint1;
      int[] aint1__int_array_735_407 = new int[4];
      flag = true;
      int[] aint = aint1__int_array_735_407;
      int i;
      if (this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() == 131072) {
         for (int i1 = i = 0; i1 < this.spr_u203C_ / 4; i1 = i) {
            aint[0] = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 0);
            aint[1] = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 1);
            aint[2] = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 2);
            aint[3] = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 3);
            abyte[9 * i + 0] = (byte)aint[0];
            abyte[9 * i + 1] = (byte)(aint[0] >> 8);
            abyte[9 * i + 2] = (byte)((byte)(aint[0] >> 16) | aint[1] << 2);
            abyte[9 * i + 3] = (byte)(aint[1] >> 6);
            abyte[9 * i + 4] = (byte)((byte)(aint[1] >> 14) | aint[2] << 4);
            abyte[9 * i + 5] = (byte)(aint[2] >> 4);
            abyte[9 * i + 6] = (byte)((byte)(aint[2] >> 12) | aint[3] << 6);
            abyte[9 * i + 7] = (byte)(aint[3] >> 2);
            int k = 9 * i + 8;
            byte b1 = (byte)(aint[3] >> 10);
            i++;
            abyte[k] = b1;
         }
      } else {
         if (this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() != 524288) {
            throw new RuntimeException(sprmrg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f}'a//\ff$f<g!z%/\u000fn%b)>i"));
         }

         for (int j = i = 0; j < this.spr_u203C_ / 2; j = i) {
            aint[0] = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * i + 0);
            aint[1] = this.spr_u2031_.spr_u2578__u2247_/* $VF was: spr╸≇ */() - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * i + 1);
            abyte[5 * i + 0] = (byte)aint[0];
            abyte[5 * i + 1] = (byte)(aint[0] >> 8);
            abyte[5 * i + 2] = (byte)((byte)(aint[0] >> 16) | aint[1] << 4);
            abyte[5 * i + 3] = (byte)(aint[1] >> 4);
            int l = 5 * i + 4;
            byte b0 = (byte)(aint[1] >> 12);
            i++;
            abyte[l] = b0;
         }
      }

      return abyte;
   }

   public byte[] spr_u2594__u2328_/* $VF was: spr▔⌨ */() {
      byte[] abyte1 = new byte[320];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < this.spr_u203C_ / 4; j = i) {
         abyte[5 * i + 0] = (byte)(this.spr_u2026_[4 * i + 0] >> 0);
         abyte[5 * i + 1] = (byte)(this.spr_u2026_[4 * i + 0] >> 8 | this.spr_u2026_[4 * i + 1] << 2);
         abyte[5 * i + 2] = (byte)(this.spr_u2026_[4 * i + 1] >> 6 | this.spr_u2026_[4 * i + 2] << 4);
         abyte[5 * i + 3] = (byte)(this.spr_u2026_[4 * i + 2] >> 4 | this.spr_u2026_[4 * i + 3] << 6);
         int k = 5 * i + 4;
         b0 = (byte)(this.spr_u2026_[4 * i + 3] >> 2);
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public void spr_u322F__u20E0__u2247_/* $VF was: spr㈯⃠≇ */(byte[] abyte, int i) {
      int k = this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */();
      int j;
      if (this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() == 2) {
         for (int l1 = j = 0; l1 < this.spr_u203C_ / 8; l1 = j) {
            int l = i + 3 * j;
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 0, (abyte[l + 0] & 255) >> 0 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 1, (abyte[l + 0] & 255) >> 3 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 2, (abyte[l + 0] & 255) >> 6 | (abyte[l + 1] & 255) << 2 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 3, (abyte[l + 1] & 255) >> 1 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 4, (abyte[l + 1] & 255) >> 4 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 5, (abyte[l + 1] & 255) >> 7 | (abyte[l + 2] & 255) << 1 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 6, (abyte[l + 2] & 255) >> 2 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 7, (abyte[l + 2] & 255) >> 5 & 7);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 0, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 0));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 1, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 1));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 2, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 2));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 3, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 3));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 4, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 4));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 5, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 5));
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(8 * j + 6, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(8 * j + 6));
            int i2 = 8 * j + 7;
            int j2 = 8 * j + 7;
            j++;
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i2, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(j2));
         }
      } else if (this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() == 4) {
         for (int i1 = j = 0; i1 < this.spr_u203C_ / 2; i1 = j) {
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(2 * j + 0, abyte[i + j] & 15);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(2 * j + 1, (abyte[i + j] & 255) >> 4);
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(2 * j + 0, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * j + 0));
            int j1 = 2 * j + 1;
            int k1 = 2 * j + 1;
            j++;
            this.spr_u2013__u2328_/* $VF was: spr–⌨ */(j1, k - this.spr_u2514__u2328_/* $VF was: spr└⌨ */(k1));
         }
      }
   }

   public void spr_u00AC__u2328_/* $VF was: spr¬⌨ */(byte[] abyte, short i) {
      int k = this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */();
      int j1;
      if (this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() == 2) {
         j1 = (136 + this.spr_u2020_.spr_u2031_ - 1) / this.spr_u2020_.spr_u2031_;
      } else {
         if (this.spr_u2031_.spr_u2503__u2328_/* $VF was: spr┃⌨ */() != 4) {
            throw new RuntimeException(sprmrg.spr_u2156__u201C_/* $VF was: spr⅖“ */("X:`&hhK!c!{ f=bhJ<ni"));
         }

         j1 = (227 + this.spr_u2020_.spr_u2031_ - 1) / this.spr_u2020_.spr_u2031_;
      }

      int l;
      byte[] abyte2 = new byte[l = j1 * this.spr_u2020_.spr_u2031_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2020_.spr_u253F__u2247_/* $VF was: spr┿≇ */(abyte, (short)i);
      this.spr_u2020_.spr_u222E__u2328_/* $VF was: spr∮⌨ */(abyte1, 0, l);

      int j;
      for (int i1 = j = spr_u250B__u2328_/* $VF was: spr┋⌨ */(this, 0, this.spr_u203C_, abyte1, l, k);
         i1 < 256;
         i1 = j += spr_u250B__u2328_/* $VF was: spr┋⌨ */(this, j, this.spr_u203C_ - j, abyte1, this.spr_u2020_.spr_u2031_, k)
      ) {
         this.spr_u2020_.spr_u222E__u2328_/* $VF was: spr∮⌨ */(abyte1, 0, this.spr_u2020_.spr_u2031_);
      }
   }

   public void spr_u2584__u2247_/* $VF was: spr▄≇ */(sprcjg sprcjg) {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(i, this.spr_u2514__u2328_/* $VF was: spr└⌨ */(i) - sprcjg.spr_u2514__u2328_/* $VF was: spr└⌨ */(i++));
      }
   }

   public byte[] spr_u3028__u2247_/* $VF was: spr〨≇ */() {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u257B__u2328_/* $VF was: spr╻⌨ */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      int i;
      if (this.spr_u2031_.spr_u2326__u2328_/* $VF was: spr⌦⌨ */() == 95232) {
         for (int i1 = i = 0; i1 < this.spr_u203C_ / 4; i1 = i) {
            abyte[3 * i + 0] = (byte)((byte)this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 0) | this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 1) << 6);
            abyte[3 * i + 1] = (byte)((byte)(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 1) >> 2) | this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 2) << 4);
            int k = 3 * i + 2;
            byte b1 = (byte)((byte)(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 2) >> 4) | this.spr_u2514__u2328_/* $VF was: spr└⌨ */(4 * i + 3) << 2);
            i++;
            abyte[k] = b1;
         }
      } else if (this.spr_u2031_.spr_u2326__u2328_/* $VF was: spr⌦⌨ */() == 261888) {
         for (int j = i = 0; j < this.spr_u203C_ / 2; j = i) {
            int l = i;
            byte b0 = (byte)(this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * i + 0) | this.spr_u2514__u2328_/* $VF was: spr└⌨ */(2 * i + 1) << 4);
            i++;
            abyte[l] = b0;
         }
      }

      return abyte;
   }

   public void spr_u2581__u2328_/* $VF was: spr▁⌨ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < this.spr_u203C_ / 4; j = i) {
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(4 * i + 0, ((abyte[5 * i + 0] & 255) >> 0 | (abyte[5 * i + 1] & 255) << 8) & 1023);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(4 * i + 1, ((abyte[5 * i + 1] & 255) >> 2 | (abyte[5 * i + 2] & 255) << 6) & 1023);
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(4 * i + 2, ((abyte[5 * i + 2] & 255) >> 4 | (abyte[5 * i + 3] & 255) << 4) & 1023);
         int k = 4 * i + 3;
         int l = (abyte[5 * i + 3] & 255) >> 6 | (abyte[5 * i + 4] & 255) << 2;
         i++;
         this.spr_u2013__u2328_/* $VF was: spr–⌨ */(k, l & 1023);
      }
   }

   private static int spr_u2156__u2247_(sprcjg arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      int var6 = 0;
      int var5 = 0;

      label21:
      while(true) {
         for(int var10000 = var5; var10000 < arg2 && var6 + 3 <= arg4; var10000 = var5) {
            var10000 = arg3[var6] & 255;
            ++var6;
            int var10001 = arg3[var6] & 255;
            ++var6;
            var10000 |= var10001 << 8;
            var10001 = arg3[var6] & 255;
            ++var6;
            int var7;
            if ((var7 = (var10000 | var10001 << 16) & 8388607) >= 8380417) {
               continue label21;
            }

            arg0.spr_u2013__u2328_(arg1 + var5++, var7);
         }

         return var5;
      }
   }

   private static int spr_u250B__u2328_(sprcjg arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5) {
      int var7 = 0;
      int var6 = 0;

      label45:
      while(true) {
         int var10000 = var6;

         while(var10000 < arg2 && var7 < arg4) {
            int var8 = arg3[var7] & 255 & 15;
            var10000 = arg3[var7] & 255;
            ++var7;
            int var9 = var10000 >> 4;
            if (arg5 == 2) {
               if (var8 < 15) {
                  var8 -= (205 * var8 >> 10) * 5;
                  int var10001 = arg1 + var6;
                  ++var6;
                  arg0.spr_u2013__u2328_(var10001, 2 - var8);
               }

               if (var9 >= 15 || var6 >= arg2) {
                  continue label45;
               }

               var9 -= (205 * var9 >> 10) * 5;
               int var13 = arg1 + var6;
               ++var6;
               arg0.spr_u2013__u2328_(var13, 2 - var9);
               var10000 = var6;
            } else {
               if (arg5 != 4) {
                  continue label45;
               }

               if (var8 < 9) {
                  int var14 = arg1 + var6;
                  ++var6;
                  arg0.spr_u2013__u2328_(var14, 4 - var8);
               }

               if (var9 >= 9 || var6 >= arg2) {
                  continue label45;
               }

               int var15 = arg1 + var6;
               ++var6;
               arg0.spr_u2013__u2328_(var15, 4 - var9);
               var10000 = var6;
            }
         }

         return var6;
      }
   }

   private void spr_u2446__u2328_(byte[] arg0) {
      com.spire.presentation.packages.sprvpg recoveredValue0 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprvpg)(recoveredValue0)).spr_u2578__u2247_();
      if (recoveredValue1 != 131072) {
         com.spire.presentation.packages.sprvpg recoveredValue2 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprvpg)(recoveredValue2)).spr_u2578__u2247_();
         if (recoveredValue3 != 524288) {
            java.lang.RuntimeException recoveredValue7 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprkep.spr_u2156__u201C_((java.lang.String)(("\u0004\u007f<c4-\u0017d?d'e:x>csJ2`>lb,"))))));
            throw recoveredValue7;
         } else {
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(0);
            looprecoveredValue11: while (true) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u203C_;
               int recoveredValue13 = (recoveredValue12 / 2);
               if (recoveredValue10 >= recoveredValue13) {
                  return;
               } else {
                  int recoveredValue14 = (2 * recoveredValue9);
                  int recoveredValue15 = (recoveredValue14 + 0);
                  int recoveredValue16 = (5 * recoveredValue9);
                  int recoveredValue17 = (recoveredValue16 + 0);
                  byte recoveredValue18 = arg0[recoveredValue17];
                  int recoveredValue19 = (recoveredValue18 & 255);
                  int recoveredValue20 = (5 * recoveredValue9);
                  int recoveredValue21 = (recoveredValue20 + 1);
                  byte recoveredValue22 = arg0[recoveredValue21];
                  int recoveredValue23 = (recoveredValue22 & 255);
                  int recoveredValue24 = (recoveredValue23 << 8);
                  int recoveredValue25 = (recoveredValue19 | recoveredValue24);
                  int recoveredValue26 = (5 * recoveredValue9);
                  int recoveredValue27 = (recoveredValue26 + 2);
                  byte recoveredValue28 = arg0[recoveredValue27];
                  int recoveredValue29 = (recoveredValue28 & 255);
                  int recoveredValue30 = (recoveredValue29 << 16);
                  int recoveredValue31 = (recoveredValue25 | recoveredValue30);
                  int recoveredValue32 = (recoveredValue31 & 1048575);
                  ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue15), (int)(recoveredValue32));
                  int recoveredValue33 = (2 * recoveredValue9);
                  int recoveredValue34 = (recoveredValue33 + 1);
                  int recoveredValue35 = (5 * recoveredValue9);
                  int recoveredValue36 = (recoveredValue35 + 2);
                  byte recoveredValue37 = arg0[recoveredValue36];
                  int recoveredValue38 = (recoveredValue37 & 255);
                  int recoveredValue39 = (recoveredValue38 >> 4);
                  int recoveredValue40 = (5 * recoveredValue9);
                  int recoveredValue41 = (recoveredValue40 + 3);
                  byte recoveredValue42 = arg0[recoveredValue41];
                  int recoveredValue43 = (recoveredValue42 & 255);
                  int recoveredValue44 = (recoveredValue43 << 4);
                  int recoveredValue45 = (recoveredValue39 | recoveredValue44);
                  int recoveredValue46 = (5 * recoveredValue9);
                  int recoveredValue47 = (recoveredValue46 + 4);
                  byte recoveredValue48 = arg0[recoveredValue47];
                  int recoveredValue49 = (recoveredValue48 & 255);
                  int recoveredValue50 = (recoveredValue49 << 12);
                  int recoveredValue51 = (recoveredValue45 | recoveredValue50);
                  int recoveredValue52 = (recoveredValue51 & 1048575);
                  ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue34), (int)(recoveredValue52));
                  int recoveredValue53 = (2 * recoveredValue9);
                  int recoveredValue54 = (recoveredValue53 + 0);
                  com.spire.presentation.packages.sprvpg recoveredValue55 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
                  int recoveredValue56 = ((com.spire.presentation.packages.sprvpg)(recoveredValue55)).spr_u2578__u2247_();
                  int recoveredValue57 = (2 * recoveredValue9);
                  int recoveredValue58 = (recoveredValue57 + 0);
                  int recoveredValue59 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2514__u2328_((int)(recoveredValue58));
                  int recoveredValue60 = (recoveredValue56 - recoveredValue59);
                  ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue54), (int)(recoveredValue60));
                  int recoveredValue61 = (2 * recoveredValue9);
                  int recoveredValue62 = (recoveredValue61 + 1);
                  com.spire.presentation.packages.sprvpg recoveredValue63 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
                  int recoveredValue64 = ((com.spire.presentation.packages.sprvpg)(recoveredValue63)).spr_u2578__u2247_();
                  int recoveredValue65 = (2 * recoveredValue9);
                  int recoveredValue66 = (recoveredValue65 + 1);
                  int recoveredValue67 = recoveredValue9 + (1);
                  int recoveredValue68 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2514__u2328_((int)(recoveredValue66));
                  int recoveredValue69 = (recoveredValue64 - recoveredValue68);
                  ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue62), (int)(recoveredValue69));
                  int recoveredValue70 = (int)(recoveredValue67);
                  int recoveredValue71 = (int)(recoveredValue67);
                  recoveredValue9 = recoveredValue70;
                  recoveredValue10 = recoveredValue71;
                  continue looprecoveredValue11;
               }
            }
         }
      } else {
         int recoveredValue72 = 0;
         int recoveredValue73 = (int)(recoveredValue72);
         int recoveredValue74 = (int)(0);
         looprecoveredValue75: while (true) {
            int recoveredValue76 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u203C_;
            int recoveredValue77 = (recoveredValue76 / 4);
            if (recoveredValue74 >= recoveredValue77) {
               return;
            } else {
               int recoveredValue78 = (4 * recoveredValue73);
               int recoveredValue79 = (recoveredValue78 + 0);
               int recoveredValue80 = (9 * recoveredValue73);
               int recoveredValue81 = (recoveredValue80 + 0);
               byte recoveredValue82 = arg0[recoveredValue81];
               int recoveredValue83 = (recoveredValue82 & 255);
               int recoveredValue84 = (9 * recoveredValue73);
               int recoveredValue85 = (recoveredValue84 + 1);
               byte recoveredValue86 = arg0[recoveredValue85];
               int recoveredValue87 = (recoveredValue86 & 255);
               int recoveredValue88 = (recoveredValue87 << 8);
               int recoveredValue89 = (recoveredValue83 | recoveredValue88);
               int recoveredValue90 = (9 * recoveredValue73);
               int recoveredValue91 = (recoveredValue90 + 2);
               byte recoveredValue92 = arg0[recoveredValue91];
               int recoveredValue93 = (recoveredValue92 & 255);
               int recoveredValue94 = (recoveredValue93 << 16);
               int recoveredValue95 = (recoveredValue89 | recoveredValue94);
               int recoveredValue96 = (recoveredValue95 & 262143);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue79), (int)(recoveredValue96));
               int recoveredValue97 = (4 * recoveredValue73);
               int recoveredValue98 = (recoveredValue97 + 1);
               int recoveredValue99 = (9 * recoveredValue73);
               int recoveredValue100 = (recoveredValue99 + 2);
               byte recoveredValue101 = arg0[recoveredValue100];
               int recoveredValue102 = (recoveredValue101 & 255);
               int recoveredValue103 = (recoveredValue102 >> 2);
               int recoveredValue104 = (9 * recoveredValue73);
               int recoveredValue105 = (recoveredValue104 + 3);
               byte recoveredValue106 = arg0[recoveredValue105];
               int recoveredValue107 = (recoveredValue106 & 255);
               int recoveredValue108 = (recoveredValue107 << 6);
               int recoveredValue109 = (recoveredValue103 | recoveredValue108);
               int recoveredValue110 = (9 * recoveredValue73);
               int recoveredValue111 = (recoveredValue110 + 4);
               byte recoveredValue112 = arg0[recoveredValue111];
               int recoveredValue113 = (recoveredValue112 & 255);
               int recoveredValue114 = (recoveredValue113 << 14);
               int recoveredValue115 = (recoveredValue109 | recoveredValue114);
               int recoveredValue116 = (recoveredValue115 & 262143);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue98), (int)(recoveredValue116));
               int recoveredValue117 = (4 * recoveredValue73);
               int recoveredValue118 = (recoveredValue117 + 2);
               int recoveredValue119 = (9 * recoveredValue73);
               int recoveredValue120 = (recoveredValue119 + 4);
               byte recoveredValue121 = arg0[recoveredValue120];
               int recoveredValue122 = (recoveredValue121 & 255);
               int recoveredValue123 = (recoveredValue122 >> 4);
               int recoveredValue124 = (9 * recoveredValue73);
               int recoveredValue125 = (recoveredValue124 + 5);
               byte recoveredValue126 = arg0[recoveredValue125];
               int recoveredValue127 = (recoveredValue126 & 255);
               int recoveredValue128 = (recoveredValue127 << 4);
               int recoveredValue129 = (recoveredValue123 | recoveredValue128);
               int recoveredValue130 = (9 * recoveredValue73);
               int recoveredValue131 = (recoveredValue130 + 6);
               byte recoveredValue132 = arg0[recoveredValue131];
               int recoveredValue133 = (recoveredValue132 & 255);
               int recoveredValue134 = (recoveredValue133 << 12);
               int recoveredValue135 = (recoveredValue129 | recoveredValue134);
               int recoveredValue136 = (recoveredValue135 & 262143);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue118), (int)(recoveredValue136));
               int recoveredValue137 = (4 * recoveredValue73);
               int recoveredValue138 = (recoveredValue137 + 3);
               int recoveredValue139 = (9 * recoveredValue73);
               int recoveredValue140 = (recoveredValue139 + 6);
               byte recoveredValue141 = arg0[recoveredValue140];
               int recoveredValue142 = (recoveredValue141 & 255);
               int recoveredValue143 = (recoveredValue142 >> 6);
               int recoveredValue144 = (9 * recoveredValue73);
               int recoveredValue145 = (recoveredValue144 + 7);
               byte recoveredValue146 = arg0[recoveredValue145];
               int recoveredValue147 = (recoveredValue146 & 255);
               int recoveredValue148 = (recoveredValue147 << 2);
               int recoveredValue149 = (recoveredValue143 | recoveredValue148);
               int recoveredValue150 = (9 * recoveredValue73);
               int recoveredValue151 = (recoveredValue150 + 8);
               byte recoveredValue152 = arg0[recoveredValue151];
               int recoveredValue153 = (recoveredValue152 & 255);
               int recoveredValue154 = (recoveredValue153 << 10);
               int recoveredValue155 = (recoveredValue149 | recoveredValue154);
               int recoveredValue156 = (recoveredValue155 & 262143);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue138), (int)(recoveredValue156));
               int recoveredValue157 = (4 * recoveredValue73);
               int recoveredValue158 = (recoveredValue157 + 0);
               com.spire.presentation.packages.sprvpg recoveredValue159 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
               int recoveredValue160 = ((com.spire.presentation.packages.sprvpg)(recoveredValue159)).spr_u2578__u2247_();
               int recoveredValue161 = (4 * recoveredValue73);
               int recoveredValue162 = (recoveredValue161 + 0);
               int recoveredValue163 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2514__u2328_((int)(recoveredValue162));
               int recoveredValue164 = (recoveredValue160 - recoveredValue163);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue158), (int)(recoveredValue164));
               int recoveredValue165 = (4 * recoveredValue73);
               int recoveredValue166 = (recoveredValue165 + 1);
               com.spire.presentation.packages.sprvpg recoveredValue167 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
               int recoveredValue168 = ((com.spire.presentation.packages.sprvpg)(recoveredValue167)).spr_u2578__u2247_();
               int recoveredValue169 = (4 * recoveredValue73);
               int recoveredValue170 = (recoveredValue169 + 1);
               int recoveredValue171 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2514__u2328_((int)(recoveredValue170));
               int recoveredValue172 = (recoveredValue168 - recoveredValue171);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue166), (int)(recoveredValue172));
               int recoveredValue173 = (4 * recoveredValue73);
               int recoveredValue174 = (recoveredValue173 + 2);
               com.spire.presentation.packages.sprvpg recoveredValue175 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
               int recoveredValue176 = ((com.spire.presentation.packages.sprvpg)(recoveredValue175)).spr_u2578__u2247_();
               int recoveredValue177 = (4 * recoveredValue73);
               int recoveredValue178 = (recoveredValue177 + 2);
               int recoveredValue179 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2514__u2328_((int)(recoveredValue178));
               int recoveredValue180 = (recoveredValue176 - recoveredValue179);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue174), (int)(recoveredValue180));
               int recoveredValue181 = (4 * recoveredValue73);
               int recoveredValue182 = (recoveredValue181 + 3);
               com.spire.presentation.packages.sprvpg recoveredValue183 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2031_;
               int recoveredValue184 = ((com.spire.presentation.packages.sprvpg)(recoveredValue183)).spr_u2578__u2247_();
               int recoveredValue185 = (4 * recoveredValue73);
               int recoveredValue186 = (recoveredValue185 + 3);
               int recoveredValue187 = recoveredValue73 + (1);
               int recoveredValue188 = ((com.spire.presentation.packages.sprcjg)(this)).spr_u2514__u2328_((int)(recoveredValue186));
               int recoveredValue189 = (recoveredValue184 - recoveredValue188);
               ((com.spire.presentation.packages.sprcjg)(this)).spr_u2013__u2328_((int)(recoveredValue182), (int)(recoveredValue189));
               int recoveredValue190 = (int)(recoveredValue187);
               int recoveredValue191 = (int)(recoveredValue187);
               recoveredValue73 = recoveredValue190;
               recoveredValue74 = recoveredValue191;
               continue looprecoveredValue75;
            }
         }
      }
   }
}
