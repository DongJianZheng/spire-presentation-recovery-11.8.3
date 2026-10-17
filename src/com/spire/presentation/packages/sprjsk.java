package com.spire.presentation.packages;

public abstract class sprjsk implements sprfr {
   public final sprvxk spr_u2026_;

   public short[] spr_u00AE_;
   public final int spr_u00A9_;
   public short[] spr_u2019_;
   public short[] spr_u00B6_;
   private final int[] spr_u201C_;
   public short[] spr_u2018_;
   public short[] spr_u2020_;
   public short[] spr_u203C_;
   public short[] spr_u201D_;
   public short[] spr_u2031_;

   public void spr_u3004__u2449_/* $VF was: spr〄⑉ */(short[] ashort, short[] ashort1, short[] ashort2) {
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(12, ashort, ashort1, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(13, ashort1, ashort, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(14, ashort, ashort1, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(15, ashort1, ashort, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(16, ashort, ashort1, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(17, ashort1, ashort, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(18, ashort, ashort1, ashort2);
      this.spr_u251C__u2449_/* $VF was: spr├⑉ */(ashort1, ashort, ashort2);
   }

   public void spr_u2536__u2449_/* $VF was: spr┶⑉ */(short[] ashort, short[] ashort1, short[] ashort2) {
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(4, ashort, ashort1, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(5, ashort1, ashort, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(6, ashort, ashort1, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(7, ashort1, ashort, ashort2);
      this.spr_u25A7__u2449_/* $VF was: spr▧⑉ */(ashort, ashort1, ashort2);
   }

   public void spr_u25A7__u2449_/* $VF was: spr▧⑉ */(short[] ashort, short[] ashort1, short[] ashort2) {
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(8, ashort, ashort1, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(9, ashort1, ashort, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(10, ashort, ashort1, ashort2);
      this.spr_u222D__u244A_/* $VF was: spr∭⑊ */(11, ashort1, ashort, ashort2);
      this.spr_u3004__u2449_/* $VF was: spr〄⑉ */(ashort, ashort1, ashort2);
   }

   public void spr_u25A6__u2449_/* $VF was: spr▦⑉ */(short[] ashort, byte[] abyte, int i, short[] ashort1, short[] ashort2) {
      int j = i;
      int k = 0;

      for (int j1 = j; j1 > sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_); j1 = j) {
         this.spr_u2155__u2449_/* $VF was: spr⅕⑉ */(abyte, ashort, sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_) >> 1);
         k += sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_);
         j -= sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_);
         this.spr_u2512__u2449_/* $VF was: spr┒⑉ */(ashort, ashort1, ashort2);
      }

      if (j == sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_)) {
         this.spr_u2155__u2449_/* $VF was: spr⅕⑉ */(abyte, ashort, sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_) >> 1);
         this.spr_u2512__u2449_/* $VF was: spr┒⑉ */(ashort, ashort1, ashort2);
         ashort[0] = (short)(ashort[0] ^ 128);
         this.spr_u2512__u2449_/* $VF was: spr┒⑉ */(ashort, ashort1, ashort2);
      } else {
         int l;
         for (int i1 = l = 0; i1 < j; i1 = l) {
            int k1 = l >> 1;
            short short1 = ashort[l >> 1];
            int l1 = abyte[k] & 255;
            k++;
            short1 = (short)(short1 ^ l1 << ((l & 1) << 3));
            l++;
            ashort[k1] = short1;
         }

         ashort[j >> 1] = (short)(ashort[j >> 1] ^ 128 << ((j & 1) << 3));
         this.spr_u2512__u2449_/* $VF was: spr┒⑉ */(ashort, ashort1, ashort2);
      }
   }

   @Override
   public void spr_u2523__u2013_() {
      com.spire.presentation.packages.sprvxk recoveredValue0 = this.spr_u2026_;
      byte[] recoveredValue1 = com.spire.presentation.packages.sprvxk.spr_u2440__u2449_((com.spire.presentation.packages.sprvxk)(recoveredValue0));
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (recoveredValue2 >> 1);
      short[] recoveredValue4 = new short[recoveredValue3];
      this.spr_u2018_ = recoveredValue4;
      com.spire.presentation.packages.sprvxk recoveredValue5 = this.spr_u2026_;
      byte[] recoveredValue6 = com.spire.presentation.packages.sprvxk.spr_u2440__u2449_((com.spire.presentation.packages.sprvxk)(recoveredValue5));
      short[] recoveredValue7 = this.spr_u2018_;
      short[] recoveredValue8 = this.spr_u2018_;
      int recoveredValue9 = recoveredValue8.length;
      this.spr_u252C__u244A_((byte[])(recoveredValue6), (short[])(recoveredValue7), (int)(recoveredValue9));
      com.spire.presentation.packages.sprvxk recoveredValue10 = this.spr_u2026_;
      byte[] recoveredValue11 = com.spire.presentation.packages.sprvxk.spr_u258C__u2449_((com.spire.presentation.packages.sprvxk)(recoveredValue10));
      int recoveredValue12 = recoveredValue11.length;
      int recoveredValue13 = (recoveredValue12 >> 1);
      short[] recoveredValue14 = new short[recoveredValue13];
      this.spr_u00AE_ = recoveredValue14;
      com.spire.presentation.packages.sprvxk recoveredValue15 = this.spr_u2026_;
      byte[] recoveredValue16 = com.spire.presentation.packages.sprvxk.spr_u258C__u2449_((com.spire.presentation.packages.sprvxk)(recoveredValue15));
      short[] recoveredValue17 = this.spr_u00AE_;
      short[] recoveredValue18 = this.spr_u00AE_;
      int recoveredValue19 = recoveredValue18.length;
      this.spr_u252C__u244A_((byte[])(recoveredValue16), (short[])(recoveredValue17), (int)(recoveredValue19));
      ((com.spire.presentation.packages.sprjsk)(this)).spr_u2504_();
      return;
   }

   public sprjsk(sprvxk sprvxk) {
      this.spr_u2026_ = sprvxk;
      this.spr_u00A9_ = 24;
      this.spr_u201C_ = new int[]{1, 32898, 32906, 32768, 32907, 1, 32897, 32777, 138, 136, 32777, 10, 32907, 139, 32905, 32771, 32770, 128, 32778, 10};
      short[] ashort2 = new short[25];
      boolean flag2 = true;
      this.spr_u2031_ = ashort2;
      short[] ashort1 = new short[25];
      boolean flag1 = true;
      this.spr_u2020_ = ashort1;
      short[] ashort = new short[5];
      boolean flag = true;
      this.spr_u203C_ = ashort;
      sprvxk.spr_u252F__u2449_/* $VF was: spr┯⑉ */(sprvxk, 144);
      sprvxk.spr_u2247__u2449_/* $VF was: spr≇⑉ */(sprvxk, sprvxk.spr_u25A2__u2449_/* $VF was: spr▢⑉ */(sprvxk) + 7 >> 3);
   }

   public void spr_u251C__u2449_/* $VF was: spr├⑉ */(short[] ashort, short[] ashort1, short[] ashort2) {
      short short1 = (short)(ashort2[4] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[1], 1));
      short short2 = (short)(ashort2[0] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[2], 1));
      short short3 = (short)(ashort2[1] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[3], 1));
      short short4 = (short)(ashort2[2] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[4], 1));
      short short5 = (short)(ashort2[3] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[0], 1));
      short short6 = ashort[0] ^= short1;
      ashort[6] ^= short2;
      short short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[6], 12);
      ashort[12] ^= short3;
      short short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[12], 11);
      ashort[18] ^= short4;
      short short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[18], 5);
      ashort[24] ^= short5;
      short short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[24], 14);
      ashort1[0] = (short)(short6 ^ ~short7 & short8 ^ this.spr_u201C_[19]);
      ashort1[1] = (short)(short7 ^ ~short8 & short9);
      ashort1[2] = (short)(short8 ^ ~short9 & short10);
      ashort1[3] = (short)(short9 ^ ~short10 & short6);
      ashort1[4] = (short)(short10 ^ ~short6 & short7);
      ashort[3] ^= short4;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[3], 12);
      ashort[9] ^= short5;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[9], 4);
      ashort[10] ^= short1;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[10], 3);
      ashort[16] ^= short2;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[16], 13);
      ashort[22] ^= short3;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[22], 13);
      ashort1[5] = (short)(short6 ^ ~short7 & short8);
      ashort1[6] = (short)(short7 ^ ~short8 & short9);
      ashort1[7] = (short)(short8 ^ ~short9 & short10);
      ashort1[8] = (short)(short9 ^ ~short10 & short6);
      ashort1[9] = (short)(short10 ^ ~short6 & short7);
      ashort[1] ^= short2;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[1], 1);
      ashort[7] ^= short3;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[7], 6);
      ashort[13] ^= short4;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[13], 9);
      ashort[19] ^= short5;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[19], 8);
      ashort[20] ^= short1;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[20], 2);
      ashort1[10] = (short)(short6 ^ ~short7 & short8);
      ashort1[11] = (short)(short7 ^ ~short8 & short9);
      ashort1[12] = (short)(short8 ^ ~short9 & short10);
      ashort1[13] = (short)(short9 ^ ~short10 & short6);
      ashort1[14] = (short)(short10 ^ ~short6 & short7);
      ashort[4] ^= short5;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[4], 11);
      ashort[5] ^= short1;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[5], 4);
      ashort[11] ^= short2;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[11], 10);
      ashort[17] ^= short3;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[17], 15);
      ashort[23] ^= short4;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[23], 8);
      ashort1[15] = (short)(short6 ^ ~short7 & short8);
      ashort1[16] = (short)(short7 ^ ~short8 & short9);
      ashort1[17] = (short)(short8 ^ ~short9 & short10);
      ashort1[18] = (short)(short9 ^ ~short10 & short6);
      ashort1[19] = (short)(short10 ^ ~short6 & short7);
      ashort[2] ^= short3;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[2], 14);
      ashort[8] ^= short4;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[8], 7);
      ashort[14] ^= short5;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[14], 7);
      ashort[15] ^= short1;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[15], 9);
      ashort[21] ^= short2;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[21], 2);
      ashort1[20] = (short)(short6 ^ ~short7 & short8);
      ashort1[21] = (short)(short7 ^ ~short8 & short9);
      ashort1[22] = (short)(short8 ^ ~short9 & short10);
      ashort1[23] = (short)(short9 ^ ~short10 & short6);
      ashort1[24] = (short)(short10 ^ ~short6 & short7);
   }

   public void spr_u2449__u244A_/* $VF was: spr⑉⑊ */(short[] ashort, short[] ashort1, short[] ashort2) {
      this.spr_u253E__u2449_/* $VF was: spr┾⑉ */(ashort, ashort2);
      this.spr_u25A7__u2449_/* $VF was: spr▧⑉ */(ashort, ashort1, ashort2);
   }

   @Override
   public void spr_u2031__u00AC_/* $VF was: spr‱¬ */(byte[] abyte, int i, int j, byte[] abyte1, int k, int l) {
      int j2 = j;

      while (j2 >= sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_)) {
         int i1;
         for (int k1 = i1 = 0; k1 < sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_); k1 = i1) {
            int k2 = k++;
            byte b1 = (byte)(this.spr_u2031_[i1 >> 1] >>> ((i1 & 1) << 3) ^ abyte[i]);
            i++;
            i1++;
            abyte1[k2] = b1;
         }

         j2 = j -= sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u2026_);
         this.spr_u251E__u2449_/* $VF was: spr┞⑉ */(this.spr_u2031_, this.spr_u2020_, this.spr_u203C_);
      }

      int j1;
      for (int l1 = j1 = 0; l1 < j; l1 = j1) {
         int i2 = k++;
         byte b0 = (byte)(this.spr_u2031_[j1 >> 1] >>> ((j1 & 1) << 3) ^ abyte[i]);
         i++;
         j1++;
         abyte1[i2] = b0;
      }
   }

   public void spr_u222D__u244A_/* $VF was: spr∭⑊ */(int i, short[] ashort, short[] ashort1, short[] ashort2) {
      short short1 = (short)(ashort2[4] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[1], 1));
      short short2 = (short)(ashort2[0] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[2], 1));
      short short3 = (short)(ashort2[1] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[3], 1));
      short short4 = (short)(ashort2[2] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[4], 1));
      short short5 = (short)(ashort2[3] ^ this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort2[0], 1));
      short short6 = ashort[0] ^= short1;
      ashort[6] ^= short2;
      short short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[6], 12);
      ashort[12] ^= short3;
      short short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[12], 11);
      ashort[18] ^= short4;
      short short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[18], 5);
      ashort[24] ^= short5;
      short short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[24], 14);
      ashort2[0] = ashort1[0] = (short)(short6 ^ ~short7 & short8 ^ this.spr_u201C_[i]);
      ashort2[1] = ashort1[1] = (short)(short7 ^ ~short8 & short9);
      ashort2[2] = ashort1[2] = (short)(short8 ^ ~short9 & short10);
      ashort2[3] = ashort1[3] = (short)(short9 ^ ~short10 & short6);
      ashort2[4] = ashort1[4] = (short)(short10 ^ ~short6 & short7);
      ashort[3] ^= short4;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[3], 12);
      ashort[9] ^= short5;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[9], 4);
      ashort[10] ^= short1;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[10], 3);
      ashort[16] ^= short2;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[16], 13);
      ashort[22] ^= short3;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[22], 13);
      ashort1[5] = (short)(short6 ^ ~short7 & short8);
      ashort2[0] ^= ashort1[5];
      ashort1[6] = (short)(short7 ^ ~short8 & short9);
      ashort2[1] ^= ashort1[6];
      ashort1[7] = (short)(short8 ^ ~short9 & short10);
      ashort2[2] ^= ashort1[7];
      ashort1[8] = (short)(short9 ^ ~short10 & short6);
      ashort2[3] ^= ashort1[8];
      ashort1[9] = (short)(short10 ^ ~short6 & short7);
      ashort2[4] ^= ashort1[9];
      ashort[1] ^= short2;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[1], 1);
      ashort[7] ^= short3;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[7], 6);
      ashort[13] ^= short4;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[13], 9);
      ashort[19] ^= short5;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[19], 8);
      ashort[20] ^= short1;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[20], 2);
      ashort1[10] = (short)(short6 ^ ~short7 & short8);
      ashort2[0] ^= ashort1[10];
      ashort1[11] = (short)(short7 ^ ~short8 & short9);
      ashort2[1] ^= ashort1[11];
      ashort1[12] = (short)(short8 ^ ~short9 & short10);
      ashort2[2] ^= ashort1[12];
      ashort1[13] = (short)(short9 ^ ~short10 & short6);
      ashort2[3] ^= ashort1[13];
      ashort1[14] = (short)(short10 ^ ~short6 & short7);
      ashort2[4] ^= ashort1[14];
      ashort[4] ^= short5;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[4], 11);
      ashort[5] ^= short1;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[5], 4);
      ashort[11] ^= short2;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[11], 10);
      ashort[17] ^= short3;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[17], 15);
      ashort[23] ^= short4;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[23], 8);
      ashort1[15] = (short)(short6 ^ ~short7 & short8);
      ashort2[0] ^= ashort1[15];
      ashort1[16] = (short)(short7 ^ ~short8 & short9);
      ashort2[1] ^= ashort1[16];
      ashort1[17] = (short)(short8 ^ ~short9 & short10);
      ashort2[2] ^= ashort1[17];
      ashort1[18] = (short)(short9 ^ ~short10 & short6);
      ashort2[3] ^= ashort1[18];
      ashort1[19] = (short)(short10 ^ ~short6 & short7);
      ashort2[4] ^= ashort1[19];
      ashort[2] ^= short3;
      short6 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[2], 14);
      ashort[8] ^= short4;
      short7 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[8], 7);
      ashort[14] ^= short5;
      short8 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[14], 7);
      ashort[15] ^= short1;
      short9 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[15], 9);
      ashort[21] ^= short2;
      short10 = this.spr_u2042__u244A_/* $VF was: spr⁂⑊ */(ashort[21], 2);
      ashort1[20] = (short)(short6 ^ ~short7 & short8);
      ashort2[0] ^= ashort1[20];
      ashort1[21] = (short)(short7 ^ ~short8 & short9);
      ashort2[1] ^= ashort1[21];
      ashort1[22] = (short)(short8 ^ ~short9 & short10);
      ashort2[2] ^= ashort1[22];
      ashort1[23] = (short)(short9 ^ ~short10 & short6);
      ashort2[3] ^= ashort1[23];
      ashort1[24] = (short)(short10 ^ ~short6 & short7);
      ashort2[4] ^= ashort1[24];
   }

   public void spr_u253E__u2449_/* $VF was: spr┾⑉ */(short[] ashort, short[] ashort1) {
      ashort1[0] = (short)(ashort[0] ^ ashort[5] ^ ashort[10] ^ ashort[15] ^ ashort[20]);
      ashort1[1] = (short)(ashort[1] ^ ashort[6] ^ ashort[11] ^ ashort[16] ^ ashort[21]);
      ashort1[2] = (short)(ashort[2] ^ ashort[7] ^ ashort[12] ^ ashort[17] ^ ashort[22]);
      ashort1[3] = (short)(ashort[3] ^ ashort[8] ^ ashort[13] ^ ashort[18] ^ ashort[23]);
      ashort1[4] = (short)(ashort[4] ^ ashort[9] ^ ashort[14] ^ ashort[19] ^ ashort[24]);
   }

   public abstract void spr_u2242__u244A_/* $VF was: spr≂⑊ */(short[] ashort, short[] ashort1, short[] ashort2);

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      short[] ashort2 = new short[25];
      boolean flag2 = true;
      this.spr_u2031_ = ashort2;
      short[] ashort1 = new short[25];
      boolean flag1 = true;
      this.spr_u2020_ = ashort1;
      short[] ashort = new short[5];
      boolean flag = true;
      this.spr_u203C_ = ashort;
      this.spr_u2018__u244A_/* $VF was: spr‘⑊ */(this.spr_u2019_, sprvxk.spr_u258C__u2449_/* $VF was: spr▌⑉ */(this.spr_u2026_), 16, this.spr_u2031_, 24, this.spr_u203C_);
      System.arraycopy(this.spr_u00AE_, 0, this.spr_u2031_, 17, 8);
      this.spr_u251E__u2449_/* $VF was: spr┞⑉ */(this.spr_u2031_, this.spr_u2020_, this.spr_u203C_);
   }

   public abstract void spr_u2512__u2449_/* $VF was: spr┒⑉ */(short[] ashort, short[] ashort1, short[] ashort2);

   public abstract void spr_u251E__u2449_/* $VF was: spr┞⑉ */(short[] ashort, short[] ashort1, short[] ashort2);

   public void spr_u2018__u244A_/* $VF was: spr‘⑊ */(short[] ashort, byte[] abyte, int i, short[] ashort1, int j, short[] ashort2) {
      short[] ashort5 = new short[25];
      boolean flag = true;
      short[] ashort3 = ashort5;
      ashort5 = new short[25];
      flag = true;
      short[] ashort4 = ashort5;
      int l = 0;
      System.arraycopy(this.spr_u2018_, 0, ashort3, 0, 8);
      System.arraycopy(ashort, 0, ashort3, 8, 4);
      this.spr_u251E__u2449_/* $VF was: spr┞⑉ */(ashort3, ashort4, ashort2);

      for (int k = 0; l < (i << 3) - 1; l = k) {
         ashort3[0] = (short)(ashort3[0] ^ (abyte[k >> 3] >>> 7 - (k & 7) & 1) << 7);
         k++;
         this.spr_u2242__u244A_/* $VF was: spr≂⑊ */(ashort3, ashort4, ashort2);
      }

      ashort3[0] = (short)(ashort3[0] ^ (abyte[i - 1] & 1) << 7);
      this.spr_u251E__u2449_/* $VF was: spr┞⑉ */(ashort3, ashort4, ashort2);
      System.arraycopy(ashort3, 0, ashort1, 0, j == 24 ? 17 : 8);
   }

   @Override
   public void spr_u2557__u2013_(byte[] arg0, int arg1, byte[] arg2, int arg3, byte[] arg4, int arg5) {
      short[] recoveredValue0 = new short[25];
      this.spr_u2031_ = recoveredValue0;
      short[] recoveredValue1 = this.spr_u00AE_;
      short[] recoveredValue2 = this.spr_u2031_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(8));
      short[] recoveredValue3 = this.spr_u201D_;
      short[] recoveredValue4 = this.spr_u2031_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue4), (int)(8), (int)(4));
      short[] recoveredValue5 = this.spr_u2031_;
      short[] recoveredValue6 = this.spr_u2020_;
      short[] recoveredValue7 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprjsk)(this)).spr_u2512__u2449_((short[])(recoveredValue5), (short[])(recoveredValue6), (short[])(recoveredValue7));
      short[] recoveredValue8 = this.spr_u2031_;
      short[] recoveredValue9 = this.spr_u2020_;
      short[] recoveredValue10 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprjsk)(this)).spr_u25A6__u2449_((short[])(recoveredValue8), (byte[])(arg0), (int)(arg1), (short[])(recoveredValue9), (short[])(recoveredValue10));
      short[] recoveredValue11 = this.spr_u2031_;
      short recoveredValue12 = recoveredValue11[24];
      int recoveredValue13 = (recoveredValue12 ^ 256);
      short recoveredValue14 = (short)(recoveredValue13);
      recoveredValue11[24] = recoveredValue14;
      short[] recoveredValue15 = this.spr_u2031_;
      short[] recoveredValue16 = this.spr_u2020_;
      short[] recoveredValue17 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprjsk)(this)).spr_u25A6__u2449_((short[])(recoveredValue15), (byte[])(arg2), (int)(arg3), (short[])(recoveredValue16), (short[])(recoveredValue17));
      short[] recoveredValue18 = this.spr_u2031_;
      this.spr_u250E__u244A_((short[])(recoveredValue18), (byte[])(arg4), (int)(arg5));
      short[] recoveredValue19 = this.spr_u00B6_;
      short[] recoveredValue20 = this.spr_u2031_;
      short[] recoveredValue21 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprjsk)(this)).spr_u2018__u244A_((short[])(recoveredValue19), (byte[])(arg4), (int)(16), (short[])(recoveredValue20), (int)(16), (short[])(recoveredValue21));
      short[] recoveredValue22 = this.spr_u2031_;
      short[] recoveredValue23 = this.spr_u2020_;
      short[] recoveredValue24 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprjsk)(this)).spr_u2512__u2449_((short[])(recoveredValue22), (short[])(recoveredValue23), (short[])(recoveredValue24));
      short[] recoveredValue25 = this.spr_u2031_;
      this.spr_u250E__u244A_((short[])(recoveredValue25), (byte[])(arg4), (int)(arg5));
      return;
   }
   private short spr_u2042__u244A_(short value, int shift) {
      return (short)((value & 0xFFFF) << shift ^ (value & 0xFFFF) >>> 16 - shift);
   }

   private void spr_u250E__u244A_(short[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 8) {
            return;
         } else {
            short recoveredValue4 = arg0[recoveredValue1];
            int recoveredValue5 = recoveredValue1 + (1);
            int recoveredValue6 = (recoveredValue1 << 1);
            int recoveredValue7 = (arg2 + recoveredValue6);
            com.spire.presentation.packages.sprpxe.spr_u2514__u222C_((short)(recoveredValue4), (byte[])(arg1), (int)(recoveredValue7));
            int recoveredValue8 = (int)(recoveredValue5);
            int recoveredValue9 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2155__u2449_(byte[] arg0, short[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            short recoveredValue4 = arg1[recoveredValue1];
            int recoveredValue5 = (recoveredValue1 << 1);
            short recoveredValue6 = com.spire.presentation.packages.sprpxe.spr_u253B__u222C_((byte[])(arg0), (int)(recoveredValue5));
            int recoveredValue7 = (recoveredValue4 ^ recoveredValue6);
            short recoveredValue8 = (short)(recoveredValue7);
            int recoveredValue9 = recoveredValue1 + (1);
            arg1[recoveredValue1] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue1 = recoveredValue10;
            recoveredValue2 = recoveredValue11;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u252C__u244A_(byte[] arg0, short[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (recoveredValue1 << 1);
            short recoveredValue5 = com.spire.presentation.packages.sprpxe.spr_u253B__u222C_((byte[])(arg0), (int)(recoveredValue4));
            int recoveredValue6 = recoveredValue1 + (1);
            arg1[recoveredValue1] = recoveredValue5;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue6);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }
}
