package com.spire.presentation.packages;

public final class sprzml extends sprgcl {
   public static final int spr_u2026_ = 12;
   public int[] spr_u203C_;
   public int[] spr_u2046_;
   public static final int spr_u00A9_ = 16;
   public int[] spr_u201D_;
   public int[] spr_u2018_;
   private int[] spr_u2031_;

   @Override
   public int spr_u2501__uFE3C_/* $VF was: spr━︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int[] aint1 = new int[4];
      boolean flag = true;
      int[] aint = aint1;
      int k = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i);
      int l = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i + 4);
      int i1 = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i + 8);
      int j1 = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i + 12);
      this.spr_u322F__u20E0__u06E9_/* $VF was: spr㈯⃠۩ */(k, l, i1, j1, aint);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint[0], abyte1, j);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint[1], abyte1, j + 4);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint[2], abyte1, j + 8);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint1[3], abyte1, j + 12);
      return 16;
   }

   public sprzml() {
      int[] aint4 = new int[48];
      boolean flag4 = true;
      this.spr_u2046_ = aint4;
      int[] aint3 = new int[48];
      boolean flag3 = true;
      this.spr_u2018_ = aint3;
      int[] aint2 = new int[192];
      boolean flag2 = true;
      this.spr_u201D_ = aint2;
      int[] aint1 = new int[192];
      boolean flag1 = true;
      this.spr_u203C_ = aint1;
      int[] aint = new int[8];
      boolean flag = true;
      this.spr_u2031_ = aint;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   public final void spr_u322F__u20E0__u06E9_/* $VF was: spr㈯⃠۩ */(int i, int j, int k, int l, int[] aint) {
      int j1;
      for (int k2 = j1 = 0; k2 < 6; k2 = j1) {
         int i1 = j1 * 4;
         k ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(l, this.spr_u2018_[i1], this.spr_u2046_[i1]);
         j ^= this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(k, this.spr_u2018_[i1 + 1], this.spr_u2046_[i1 + 1]);
         i ^= this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(j, this.spr_u2018_[i1 + 2], this.spr_u2046_[i1 + 2]);
         int l2 = this.spr_u2018_[i1 + 3];
         int i3 = this.spr_u2046_[i1 + 3];
         j1++;
         l ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(i, l2, i3);
      }

      for (int l1 = j1 = 6; l1 < 12; l1 = j1) {
         int k1 = j1 * 4;
         l ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(i, this.spr_u2018_[k1 + 3], this.spr_u2046_[k1 + 3]);
         i ^= this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(j, this.spr_u2018_[k1 + 2], this.spr_u2046_[k1 + 2]);
         j ^= this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(k, this.spr_u2018_[k1 + 1], this.spr_u2046_[k1 + 1]);
         int i2 = this.spr_u2018_[k1];
         int j2 = this.spr_u2046_[k1];
         j1++;
         k ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(l, i2, j2);
      }

      aint[0] = i;
      aint[1] = j;
      aint[2] = k;
      aint[3] = l;
   }

   public final void spr_u2030__u06E9_/* $VF was: spr‰۩ */(int i, int j, int k, int l, int[] aint) {
      int j1;
      for (int k2 = j1 = 0; k2 < 6; k2 = j1) {
         int i1 = (11 - j1) * 4;
         k ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(l, this.spr_u2018_[i1], this.spr_u2046_[i1]);
         j ^= this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(k, this.spr_u2018_[i1 + 1], this.spr_u2046_[i1 + 1]);
         i ^= this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(j, this.spr_u2018_[i1 + 2], this.spr_u2046_[i1 + 2]);
         int l2 = this.spr_u2018_[i1 + 3];
         int i3 = this.spr_u2046_[i1 + 3];
         j1++;
         l ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(i, l2, i3);
      }

      for (int l1 = j1 = 6; l1 < 12; l1 = j1) {
         int k1 = (11 - j1) * 4;
         l ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(i, this.spr_u2018_[k1 + 3], this.spr_u2046_[k1 + 3]);
         i ^= this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(j, this.spr_u2018_[k1 + 2], this.spr_u2046_[k1 + 2]);
         j ^= this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(k, this.spr_u2018_[k1 + 1], this.spr_u2046_[k1 + 1]);
         int i2 = this.spr_u2018_[k1];
         int j2 = this.spr_u2046_[k1];
         j1++;
         k ^= this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(l, i2, j2);
      }

      aint[0] = i;
      aint[1] = j;
      aint[2] = k;
      aint[3] = l;
   }

   @Override
   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      int i = 1518500249;
      int j = 1859775393;
      int k = 19;
      byte b0 = 17;

      int l;
      int i1;
      for (int l2 = l = 0; l2 < 24; l2 = ++l) {
         for (l2 = i1 = 0; l2 < 8; l2 = i1) {
            this.spr_u203C_[l * 8 + i1] = i;
            i += j;
            this.spr_u201D_[l * 8 + i1] = k;
            l2 = k + b0;
            i1++;
            k = l2 & 31;
         }
      }

      byte[] aint = new byte[64];
      int j3 = 1;
      byte[] abyte1 = (byte[])aint;
      i1 = abyte.length;
      int i2 = 0;
      System.arraycopy(abyte, 0, abyte1, 0, i1);

      for (int j1 = 0; i2 < 8; i2 = j1) {
         int[] aint__int_owner_736 = this.spr_u2031_;
         int i3 = j1;
         j3 = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte1, j1 * 4);
         j1++;
         aint__int_owner_736[i3] = j3;
      }

      int l1;
      for (int j2 = l1 = 0; j2 < 12; j2 = l1) {
         int k1 = l1 * 2 * 8;
         this.spr_u2031_[6] = this.spr_u2031_[6] ^ this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(this.spr_u2031_[7], this.spr_u203C_[k1], this.spr_u201D_[k1]);
         this.spr_u2031_[5] = this.spr_u2031_[5] ^ this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(this.spr_u2031_[6], this.spr_u203C_[k1 + 1], this.spr_u201D_[k1 + 1]);
         this.spr_u2031_[4] = this.spr_u2031_[4] ^ this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(this.spr_u2031_[5], this.spr_u203C_[k1 + 2], this.spr_u201D_[k1 + 2]);
         this.spr_u2031_[3] = this.spr_u2031_[3] ^ this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(this.spr_u2031_[4], this.spr_u203C_[k1 + 3], this.spr_u201D_[k1 + 3]);
         this.spr_u2031_[2] = this.spr_u2031_[2] ^ this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(this.spr_u2031_[3], this.spr_u203C_[k1 + 4], this.spr_u201D_[k1 + 4]);
         this.spr_u2031_[1] = this.spr_u2031_[1] ^ this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(this.spr_u2031_[2], this.spr_u203C_[k1 + 5], this.spr_u201D_[k1 + 5]);
         this.spr_u2031_[0] = this.spr_u2031_[0] ^ this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(this.spr_u2031_[1], this.spr_u203C_[k1 + 6], this.spr_u201D_[k1 + 6]);
         this.spr_u2031_[7] = this.spr_u2031_[7] ^ this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(this.spr_u2031_[0], this.spr_u203C_[k1 + 7], this.spr_u201D_[k1 + 7]);
         k1 = (l1 * 2 + 1) * 8;
         this.spr_u2031_[6] = this.spr_u2031_[6] ^ this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(this.spr_u2031_[7], this.spr_u203C_[k1], this.spr_u201D_[k1]);
         this.spr_u2031_[5] = this.spr_u2031_[5] ^ this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(this.spr_u2031_[6], this.spr_u203C_[k1 + 1], this.spr_u201D_[k1 + 1]);
         this.spr_u2031_[4] = this.spr_u2031_[4] ^ this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(this.spr_u2031_[5], this.spr_u203C_[k1 + 2], this.spr_u201D_[k1 + 2]);
         this.spr_u2031_[3] = this.spr_u2031_[3] ^ this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(this.spr_u2031_[4], this.spr_u203C_[k1 + 3], this.spr_u201D_[k1 + 3]);
         this.spr_u2031_[2] = this.spr_u2031_[2] ^ this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(this.spr_u2031_[3], this.spr_u203C_[k1 + 4], this.spr_u201D_[k1 + 4]);
         this.spr_u2031_[1] = this.spr_u2031_[1] ^ this.spr_u2046__u21A1_/* $VF was: spr⁆↡ */(this.spr_u2031_[2], this.spr_u203C_[k1 + 5], this.spr_u201D_[k1 + 5]);
         this.spr_u2031_[0] = this.spr_u2031_[0] ^ this.spr_u250B__u21A1_/* $VF was: spr┋↡ */(this.spr_u2031_[1], this.spr_u203C_[k1 + 6], this.spr_u201D_[k1 + 6]);
         this.spr_u2031_[7] = this.spr_u2031_[7] ^ this.spr_u250F__u21A1_/* $VF was: spr┏↡ */(this.spr_u2031_[0], this.spr_u203C_[k1 + 7], this.spr_u201D_[k1 + 7]);
         this.spr_u2046_[l1 * 4] = this.spr_u2031_[0] & 31;
         this.spr_u2046_[l1 * 4 + 1] = this.spr_u2031_[2] & 31;
         this.spr_u2046_[l1 * 4 + 2] = this.spr_u2031_[4] & 31;
         this.spr_u2046_[l1 * 4 + 3] = this.spr_u2031_[6] & 31;
         this.spr_u2018_[l1 * 4] = this.spr_u2031_[7];
         this.spr_u2018_[l1 * 4 + 1] = this.spr_u2031_[5];
         this.spr_u2018_[l1 * 4 + 2] = this.spr_u2031_[3];
         int k2 = l1 * 4 + 3;
         j3 = this.spr_u2031_[1];
         l1++;
         this.spr_u2018_[k2] = j3;
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0003\u001e\u0016{");
   }

   @Override
   public int spr_u2103__uFE3C_/* $VF was: spr℃︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int[] aint1 = new int[4];
      boolean flag = true;
      int[] aint = aint1;
      int k = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i);
      int l = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i + 4);
      int i1 = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i + 8);
      int j1 = this.spr_u2121__u06E9_/* $VF was: spr℡۩ */(abyte, i + 12);
      this.spr_u2030__u06E9_/* $VF was: spr‰۩ */(k, l, i1, j1, aint);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint[0], abyte1, j);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint[1], abyte1, j + 4);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint[2], abyte1, j + 8);
      this.spr_u2591__uFE3C_/* $VF was: spr░︼ */(aint1[3], abyte1, j + 12);
      return 16;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }
}
