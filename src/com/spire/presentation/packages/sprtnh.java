package com.spire.presentation.packages;

public class sprtnh extends sprqqh {
   public final sprgxh spr_u2026_;
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final byte[] spr_u2031_;

   public sprtnh(sprgxh sprgxh, int i, int j, byte[] abyte) {
      this.spr_u2026_ = sprgxh;
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
      this.spr_u2031_ = abyte;
   }

   @Override
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u203C_;
   }

   @Override
   public spreuh spr_u00B6__u2013_/* $VF was: spr¶– */(int i) {
      byte[] abyte3 = new byte[this.spr_u201D_];
      int j1 = 1;
      byte[] abyte = abyte3;
      byte[] abyte2 = new byte[this.spr_u201D_];
      byte b0 = 1;
      byte[] abyte1 = abyte2;
      int j = i * this.spr_u201D_ * 2;

      int k;
      for (int l = k = 0; l < this.spr_u201D_; l = k) {
         abyte[k] = this.spr_u2031_[j + k];
         j1 = j + this.spr_u201D_;
         int i1 = k;
         b0 = this.spr_u2031_[j1 + k];
         k++;
         abyte1[i1] = b0;
      }

      return this.spr_u06E9__u233C_/* $VF was: spr۩⌼ */(abyte, abyte1);
   }

   @Override
   public spreuh spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      byte[] abyte3 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte = abyte3;
      byte[] abyte2 = new byte[this.spr_u201D_];
      byte b0 = 1;
      byte[] abyte1 = abyte2;
      int j = 0;

      int k;
      for (int j1 = k = 0; j1 < this.spr_u203C_; j1 = k) {
         int l = (k ^ i) - 1 >> 31;

         int i1;
         for (int k1 = i1 = 0; k1 < this.spr_u201D_; k1 = i1) {
            int l1 = i1;
            abyte[i1] = (byte)(abyte[i1] ^ this.spr_u2031_[j + i1] & l);
            b0 = (byte)(abyte1[i1] ^ this.spr_u2031_[j + this.spr_u201D_ + i1] & l);
            i1++;
            abyte1[l1] = b0;
         }

         k++;
         j += this.spr_u201D_ * 2;
      }

      return this.spr_u06E9__u233C_/* $VF was: spr۩⌼ */(abyte, abyte1);
   }

   private com.spire.presentation.packages.spreuh spr_u06E9__u233C_(byte[] arg0, byte[] arg1) {
      com.spire.presentation.packages.sprgxh recoveredValue0 = this.spr_u2026_;
      com.spire.presentation.packages.sprgxh recoveredValue1 = this.spr_u2026_;
      java.math.BigInteger recoveredValue3 = new java.math.BigInteger((int)(1), (byte[])(arg0));
      com.spire.presentation.packages.sprlsh recoveredValue4 = ((com.spire.presentation.packages.sprgxh)(recoveredValue1)).spr_u2158__u2042_((java.math.BigInteger)(recoveredValue3));
      com.spire.presentation.packages.sprgxh recoveredValue5 = this.spr_u2026_;
      java.math.BigInteger recoveredValue7 = new java.math.BigInteger((int)(1), (byte[])(arg1));
      com.spire.presentation.packages.sprlsh recoveredValue8 = ((com.spire.presentation.packages.sprgxh)(recoveredValue5)).spr_u2158__u2042_((java.math.BigInteger)(recoveredValue7));
      com.spire.presentation.packages.spreuh recoveredValue9 = ((com.spire.presentation.packages.sprgxh)(recoveredValue0)).spr_u253B__u233B_((com.spire.presentation.packages.sprlsh)(recoveredValue4), (com.spire.presentation.packages.sprlsh)(recoveredValue8));
      return (com.spire.presentation.packages.spreuh)(recoveredValue9);
   }
}
