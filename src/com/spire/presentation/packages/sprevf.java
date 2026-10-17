package com.spire.presentation.packages;

public class sprevf {
   public long spr_u201C_;
   public long spr_u2018_;
   public sprcag spr_u2020_;
   public byte[] spr_u2026_;
   public int spr_u203C_;
   public byte[] spr_u201D_;
   public int spr_u2031_;

   public void spr_u2501__u2247_/* $VF was: spr━≇ */() {
      int[] aint2 = new int[4];
      int i3 = 1;
      aint2[0] = 1634760805;
      aint2[1] = 857760878;
      aint2[2] = 2036477234;
      aint2[3] = 1797285236;
      int[] aint = aint2;
      long i = this.spr_u2020_.spr_u2153__u2247_/* $VF was: spr⅓≇ */(this.spr_u201D_, 48);

      int j;
      for (int i1 = j = 0; i1 < 8; i1 = ++j) {
         aint2 = new int[16];
         i3 = 1;
         int[] aint1 = aint2;
         System.arraycopy(aint, 0, aint1, 0, aint.length);
         int j1 = 0;
         System.arraycopy(this.spr_u2020_.spr_u2542__u2247_/* $VF was: spr╂≇ */(this.spr_u201D_, 0, 12), 0, aint1, 4, 12);
         aint1[14] ^= (int)i;
         aint1[15] ^= (int)(i >>> 32);

         for (int l = 0; j1 < 10; j1 = l) {
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(0, 4, 8, 12, aint1);
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(1, 5, 9, 13, aint1);
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(2, 6, 10, 14, aint1);
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(3, 7, 11, 15, aint1);
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(0, 5, 10, 15, aint1);
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(1, 6, 11, 12, aint1);
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(2, 7, 8, 13, aint1);
            l++;
            this.spr_u2122__u224C_/* $VF was: spr™≌ */(3, 4, 9, 14, aint1);
         }

         int k;
         for (int k1 = k = 0; k1 < 4; k1 = k) {
            int l2 = k;
            i3 = aint1[k] + aint[k];
            k++;
            aint1[l2] = i3;
         }

         for (int l1 = k = 4; l1 < 14; l1 = k) {
            int j2 = k;
            i3 = aint1[k] + this.spr_u2020_.spr_u2538__u2328_/* $VF was: spr┸⌨ */(this.spr_u201D_, 4 * k - 16);
            k++;
            aint1[j2] = i3;
         }

         aint1[14] += this.spr_u2020_.spr_u2538__u2328_/* $VF was: spr┸⌨ */(this.spr_u201D_, 40) ^ (int)i;
         aint1[15] += this.spr_u2020_.spr_u2538__u2328_/* $VF was: spr┸⌨ */(this.spr_u201D_, 44) ^ (int)(i >>> 32);
         i++;

         for (int i2 = k = 0; i2 < 16; i2 = k) {
            this.spr_u2026_[(j << 2) + (k << 5) + 0] = (byte)aint1[k];
            this.spr_u2026_[(j << 2) + (k << 5) + 1] = (byte)(aint1[k] >>> 8);
            this.spr_u2026_[(j << 2) + (k << 5) + 2] = (byte)(aint1[k] >>> 16);
            int k2 = (j << 2) + (k << 5) + 3;
            byte b0 = (byte)(aint1[k] >>> 24);
            k++;
            this.spr_u2026_[k2] = b0;
         }
      }

      System.arraycopy(this.spr_u2020_.spr_u222D__u2328_/* $VF was: spr∭⌨ */(i), 0, this.spr_u201D_, 48, 8);
      this.spr_u2031_ = 0;
   }

   public sprevf() {
      byte[] abyte1 = new byte[512];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      this.spr_u2018_ = 0L;
      this.spr_u2031_ = 0;
      byte[] abyte = new byte[256];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u201C_ = 0L;
      this.spr_u203C_ = 0;
      this.spr_u2020_ = new sprcag();
   }

   public void spr_u3181__u224C_/* $VF was: sprㆁ≌ */(byte[] abyte, int i, int j) {
      int k = i;

      while (j > 0) {
         int l;
         if ((l = this.spr_u2026_.length - this.spr_u2031_) > j) {
            l = j;
         }

         System.arraycopy(this.spr_u2026_, 0, abyte, k, l);
         k += l;
         j -= l;
         this.spr_u2031_ += l;
         if (this.spr_u2031_ == this.spr_u2026_.length) {
            this.spr_u2501__u2247_/* $VF was: spr━≇ */();
         }
      }
   }

   public void spr_u2121__u224C_/* $VF was: spr℡≌ */(sprnvf sprnvf) {
      byte[] abyte1 = new byte[56];
      boolean flag = true;
      byte[] abyte = abyte1;
      int i1 = 0;
      sprnvf.spr_u2593__u224C_/* $VF was: spr▓≌ */(abyte, 0, 56);

      for (int k = 0; i1 < 14; i1 = k) {
         int l = abyte[(k << 2) + 0] & 255 | (abyte[(k << 2) + 1] & 255) << 8 | (abyte[(k << 2) + 2] & 255) << 16 | (abyte[(k << 2) + 3] & 255) << 24;
         System.arraycopy(this.spr_u2020_.spr_u25CF__u2247_/* $VF was: spr●≇ */(l), 0, this.spr_u201D_, k++ << 2, 4);
      }

      long j = this.spr_u2020_.spr_u2538__u2328_/* $VF was: spr┸⌨ */(this.spr_u201D_, 48) & 4294967295L;
      long i = this.spr_u2020_.spr_u2538__u2328_/* $VF was: spr┸⌨ */(this.spr_u201D_, 52) & 4294967295L;
      System.arraycopy(this.spr_u2020_.spr_u222D__u2328_/* $VF was: spr∭⌨ */(j + (i << 32)), 0, this.spr_u201D_, 48, 8);
      this.spr_u2501__u2247_/* $VF was: spr━≇ */();
   }

   public long spr_u2555__u224C_/* $VF was: spr╕≌ */() {
      int i = this.spr_u2031_;
      if (this.spr_u2031_ >= this.spr_u2026_.length - 9) {
         this.spr_u2501__u2247_/* $VF was: spr━≇ */();
         i = 0;
      }

      this.spr_u2031_ = i + 8;
      return this.spr_u2026_[i + 0] & 255L
         | (this.spr_u2026_[i + 1] & 255L) << 8
         | (this.spr_u2026_[i + 2] & 255L) << 16
         | (this.spr_u2026_[i + 3] & 255L) << 24
         | (this.spr_u2026_[i + 4] & 255L) << 32
         | (this.spr_u2026_[i + 5] & 255L) << 40
         | (this.spr_u2026_[i + 6] & 255L) << 48
         | (this.spr_u2026_[i + 7] & 255L) << 56;
   }

   public byte spr_u258B__u224C_/* $VF was: spr▋≌ */() {
      byte b0 = this.spr_u2026_[this.spr_u2031_++];
      if (this.spr_u2031_ == this.spr_u2026_.length) {
         this.spr_u2501__u2247_/* $VF was: spr━≇ */();
      }

      return b0;
   }

   private void spr_u2122__u224C_(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
      arg4[arg0] += arg4[arg1];
      arg4[arg3] ^= arg4[arg0];
      arg4[arg3] = arg4[arg3] << 16 | arg4[arg3] >>> 16;
      arg4[arg2] += arg4[arg3];
      arg4[arg1] ^= arg4[arg2];
      arg4[arg1] = arg4[arg1] << 12 | arg4[arg1] >>> 20;
      arg4[arg0] += arg4[arg1];
      arg4[arg3] ^= arg4[arg0];
      arg4[arg3] = arg4[arg3] << 8 | arg4[arg3] >>> 24;
      arg4[arg2] += arg4[arg3];
      arg4[arg1] ^= arg4[arg2];
      arg4[arg1] = arg4[arg1] << 7 | arg4[arg1] >>> 25;
   }
}
