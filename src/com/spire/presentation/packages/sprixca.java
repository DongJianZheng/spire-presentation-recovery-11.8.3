package com.spire.presentation.packages;

public final class sprixca {
   public int spr_u233E_;
   public byte[] spr_u2447_;
   public int spr_u246B_;
   private static int spr_u233C_ = 0;
   public int spr_u2508_;
   public short[] spr_u2501_;
   public int spr_u2449_;
   private static int spr_u2500_ = 258;
   public int spr_u2503_;
   public int spr_u2507_;
   private spryyca spr_u2444_;
   public int spr_u2440_;
   public int spr_u2505_;
   public int spr_u2504_;
   public int spr_u250A_;
   public int spr_u250B_;
   public int spr_u250C_;
   public int spr_u2506_;
   public int spr_u250D_;
   private static int spr_u2511_ = 16;
   public sprzqca spr_u2510_;
   public int spr_u244A_;
   private static int spr_u222F_ = 42;
   private static String[] spr_u2242_;
   public int[] spr_u21C7_;
   public int spr_u21AE_;
   public int spr_u2247_;
   public int spr_u222D_;
   public sprkwca spr_u21A1_;
   public int spr_u2328_;
   public int spr_u232E_;
   public short[] spr_u222B_;
   public int spr_u21C6_;
   public byte[] spr_u06E9_;
   private static int spr_u233A_ = 666;
   private static int spr_u222C_ = 32;
   public short[] spr_u2326_;
   private static int spr_u2243_ = 1;
   public int spr_u2327_;
   private sprfha spr_u232B_;
   public int spr_u2339_;
   public int spr_u21A0_;
   private static int spr_u233B_ = 2;
   private static int spr_u224C_ = 3;
   private static int spr_u232D_ = 113;
   public int spr_u222E_;
   private static int spr_u232C_ = 2;
   public int spr_u224B_;
   public int spr_uFE34_;
   private static int spr_u2042_ = 9;
   public byte[] spr_u2030_;
   private static int spr_uFE3C_ = 1;
   private boolean spr_u2023_;
   public int spr_u2013_;
   private static int spr_uFEFF__u2014_ = spr_u2500_ + spr_u224C_ + 1;
   public short[] spr_u00AC_;
   public int spr_uFE3B_;
   public byte spr_u203B_;
   private static int spr_u00A7_ = 0;
   public int spr_u2046_;
   public sprkwca spr_u2122_;
   private static int spr_u2021_ = 256;
   private static int spr_u2022_ = 2 * sprivca.spr_u2018_ + 1;
   public short[] spr_u00AE_;
   public int spr_u00A9_;
   private static int spr_u2019_ = 8;
   private boolean spr_u00B6_;
   public short[] spr_u201C_;
   private static int spr_u2018_ = 8;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public sprkwca spr_u201D_ = new sprkwca();
   public short spr_u2031_;

   public int spr_u232C__u2159_/* $VF was: spr⌬⅙ */(sprzqca sprzqca, int i, int j) {
      return this.spr_u2579__u2158_/* $VF was: spr╹⅘ */(sprzqca, i, j, spr_u2018_, 0);
   }

   public void spr_u2556__u2504_/* $VF was: spr╖┄ */() {
      int i = 0;
      short short1 = 0;
      short short2 = 0;

      for (int j1 = i; j1 < 7; j1 = i) {
         int k1 = i * 2;
         i++;
         short2 += this.spr_u00AC_[k1];
      }

      for (int j = i; j < 128; j = i) {
         int l = i * 2;
         i++;
         short1 += this.spr_u00AC_[l];
      }

      for (int k = i; k < sprivca.spr_u00B6_; k = i) {
         int i1 = i * 2;
         i++;
         short2 += this.spr_u00AC_[i1];
      }

      this.spr_u203B_ = (byte)(short2 > short1 >> 2 ? spr_u233C_ : spr_u2243_);
   }

   public int spr_uFE3B__u2505_/* $VF was: spr︻┅ */(int i) {
      int j = this.spr_u2444_.spr_u201D_;
      int k = this.spr_u2327_;
      int j1 = this.spr_u2247_;
      int k1 = this.spr_u2327_ > this.spr_u2504_ - spr_uFEFF__u2014_ ? this.spr_u2327_ - (this.spr_u2504_ - spr_uFEFF__u2014_) : 0;
      int l1 = this.spr_u2444_.spr_u2020_;
      int i2 = this.spr_u00A9_;
      int j2 = this.spr_u2327_ + spr_u2500_;
      byte b0 = this.spr_u2030_[k + j1 - 1];
      byte b1 = this.spr_u2030_[k + j1];
      if (this.spr_u2247_ >= this.spr_u2444_.spr_u2026_) {
         j >>= 2;
      }

      if (l1 > this.spr_u21C6_) {
         l1 = this.spr_u21C6_;
      }

      int k2;
      while (true) {
         label80: {
            int l = i;
            if (this.spr_u2030_[l + j1] == b1 && this.spr_u2030_[l + j1 - 1] == b0 && this.spr_u2030_[l] == this.spr_u2030_[k]) {
               if (this.spr_u2030_[++l] != this.spr_u2030_[k + 1]) {
                  break label80;
               }

               k += 2;
               l++;

               do {
                  k++;
                  if (this.spr_u2030_[k] != this.spr_u2030_[++l]) {
                     break;
                  }

                  k++;
                  if (this.spr_u2030_[k] != this.spr_u2030_[++l]) {
                     break;
                  }

                  k++;
                  if (this.spr_u2030_[k] != this.spr_u2030_[++l]) {
                     break;
                  }

                  k++;
                  if (this.spr_u2030_[k] != this.spr_u2030_[++l]) {
                     break;
                  }

                  k++;
                  if (this.spr_u2030_[k] != this.spr_u2030_[++l]) {
                     break;
                  }

                  k++;
                  if (this.spr_u2030_[k] != this.spr_u2030_[++l]) {
                     break;
                  }

                  k++;
                  if (this.spr_u2030_[k] != this.spr_u2030_[++l]) {
                     break;
                  }

                  k++;
               } while (this.spr_u2030_[k] == this.spr_u2030_[++l] && k < j2);

               int i1 = spr_u2500_ - (j2 - k);
               k = j2 - spr_u2500_;
               if (i1 > j1) {
                  this.spr_u232E_ = i;
                  j1 = i1;
                  if (i1 >= l1) {
                     k2 = j1;
                     break;
                  }

                  b0 = this.spr_u2030_[k + j1 - 1];
                  b1 = this.spr_u2030_[k + j1];
               }
            }

         }

         if ((i = this.spr_u2326_[i & i2] & '\uffff') > k1) {
            if (--j != 0) {
               continue;
            }
         }

         k2 = j1;
         break;
      }

      return k2 <= this.spr_u21C6_ ? j1 : this.spr_u21C6_;
   }

   public void spr_u2153__u2504_/* $VF was: spr⅓┄ */(int i, int j, int k) {
      int i1 = 0;
      this.spr_u2103__u2504_/* $VF was: spr℃┄ */(i - 257, 5);
      this.spr_u2103__u2504_/* $VF was: spr℃┄ */(j - 1, 5);
      this.spr_u2103__u2504_/* $VF was: spr℃┄ */(k - 4, 4);

      for (int l = 0; i1 < k; i1 = l) {
         int j1 = sprkwca.spr_u2020_[l] * 2 + 1;
         l++;
         this.spr_u2103__u2504_/* $VF was: spr℃┄ */(this.spr_u00AE_[j1], 3);
      }

      this.spr_u2526__u2505_/* $VF was: spr┦┅ */(this.spr_u00AC_, i - 1);
      this.spr_u2526__u2505_/* $VF was: spr┦┅ */(this.spr_u2501_, j - 1);
   }

   public int spr_u2502__u00AE_/* $VF was: spr│® */() {
      if (this.spr_u21A0_ != spr_u222F_ && this.spr_u21A0_ != spr_u232D_ && this.spr_u21A0_ != spr_u233A_) {
         return -2;
      }

      this.spr_u2447_ = null;
      this.spr_u222B_ = null;
      this.spr_u2326_ = null;
      this.spr_u2030_ = null;
      return this.spr_u21A0_ == spr_u232D_ ? -3 : 0;
   }

   public int spr_u2555__u2159_/* $VF was: spr╕⅙ */(sprzqca sprzqca, int i, int j, int k) {
      return this.spr_u2579__u2158_/* $VF was: spr╹⅘ */(sprzqca, i, j, spr_u2018_, k);
   }

   public void spr_u253B__u2505_/* $VF was: spr┻┅ */(boolean i) {
      int j;
      sprixca sprixca;
      if (this.spr_u2503_ >= 0) {
         j = this.spr_u2503_;
         sprixca = this;
      } else {
         j = -1;
         sprixca = this;
      }

      this.spr_u215F__u2504_/* $VF was: spr⅟┄ */(j, sprixca.spr_u2327_ - this.spr_u2503_, (boolean)i);
      this.spr_u2503_ = this.spr_u2327_;
      this.spr_u2510_.spr_u2550__u2159_/* $VF was: spr═⅙ */();
   }

   public int spr_uFE34__u2159_/* $VF was: spr︴⅙ */(sprzqca sprzqca, int i) {
      return this.spr_u232C__u2159_/* $VF was: spr⌬⅙ */(sprzqca, i, 15);
   }

   public int spr_u2159__u2504_/* $VF was: spr⅙┄ */(int i) {
      int j = 0;

      while (true) {
         if (this.spr_u21C6_ < spr_uFEFF__u2014_) {
            this.spr_u2591__u2505_/* $VF was: spr░┅ */();
            if (this.spr_u21C6_ < spr_uFEFF__u2014_ && i == 0) {
               return 0;
            }

            if (this.spr_u21C6_ == 0) {
               this.spr_u253B__u2505_/* $VF was: spr┻┅ */(i == 4);
               if (this.spr_u2510_.spr_u00B6_ == 0) {
                  if (i == 4) {
                     return 2;
                  }

                  return 0;
               }

               if (i == 4) {
                  return 3;
               }

               return 1;
            }
         }

         if (this.spr_u21C6_ >= spr_u224C_) {
            this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[this.spr_u2327_ + (spr_u224C_ - 1)] & 255 & 0xFF) & this.spr_u2026_;
            j = this.spr_u222B_[this.spr_u2440_] & '\uffff';
            this.spr_u2326_[this.spr_u2327_ & this.spr_u00A9_] = this.spr_u222B_[this.spr_u2440_];
            this.spr_u222B_[this.spr_u2440_] = (short)this.spr_u2327_;
         }

         if (j != 0L && (this.spr_u2327_ - j & 65535) <= this.spr_u2504_ - spr_uFEFF__u2014_ && this.spr_u2020_ != 2) {
            this.spr_u250A_ = this.spr_uFE3B__u2505_/* $VF was: spr︻┅ */(j);
         }

         boolean flag2;
         if (this.spr_u250A_ < spr_u224C_) {
            boolean flag1 = this.spr_u2528__u2505_/* $VF was: spr┨┅ */(0, this.spr_u2030_[this.spr_u2327_] & 255 & 0xFF);
            this.spr_u21C6_--;
            this.spr_u2327_++;
            flag2 = flag1;
         } else {
            boolean flag = this.spr_u2528__u2505_/* $VF was: spr┨┅ */(this.spr_u2327_ - this.spr_u232E_, this.spr_u250A_ - spr_u224C_);
            this.spr_u21C6_ = this.spr_u21C6_ - this.spr_u250A_;
            if (this.spr_u250A_ <= this.spr_u2444_.spr_u2031_ && this.spr_u21C6_ >= spr_u224C_) {
               this.spr_u250A_--;

               do {
                  this.spr_u2327_++;
                  this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[this.spr_u2327_ + (spr_u224C_ - 1)] & 255 & 0xFF) & this.spr_u2026_;
                  j = this.spr_u222B_[this.spr_u2440_] & '\uffff';
                  this.spr_u2326_[this.spr_u2327_ & this.spr_u00A9_] = this.spr_u222B_[this.spr_u2440_];
                  this.spr_u222B_[this.spr_u2440_] = (short)this.spr_u2327_;
               } while (--this.spr_u250A_ != 0);

               flag2 = flag;
               this.spr_u2327_++;
            } else {
               this.spr_u2327_ = this.spr_u2327_ + this.spr_u250A_;
               this.spr_u250A_ = 0;
               this.spr_u2440_ = this.spr_u2030_[this.spr_u2327_] & 255 & 0xFF;
               this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[this.spr_u2327_ + 1] & 255 & 0xFF) & this.spr_u2026_;
               flag2 = flag;
            }
         }

         if (flag2) {
            this.spr_u253B__u2505_/* $VF was: spr┻┅ */(false);
            if (this.spr_u2510_.spr_u00B6_ == 0) {
               return 0;
            }
         }
      }
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2510_.spr_u2022_ = this.spr_u2510_.spr_u00AE_ = 0L;
      this.spr_u2510_.spr_u2019_ = null;
      this.spr_u2508_ = 0;
      this.spr_u224B_ = 0;
      this.spr_u2023_ = false;
      this.spr_u21A0_ = this.spr_u2587__u2505_/* $VF was: spr▇┅ */() ? spr_u222F_ : spr_u232D_;
      this.spr_u2510_.spr_u2031_ = sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(0L, null, 0, 0);
      this.spr_u233E_ = 0;
      this.spr_u25A1__u2505_/* $VF was: spr□┅ */();
      this.spr_u3180__u2505_/* $VF was: sprㆀ┅ */();
   }

   public void spr_u2103__u2504_/* $VF was: spr℃┄ */(int i, int j) {
      int k = j;
      if (this.spr_u2449_ > spr_u2511_ - k) {
         this.spr_u2031_ = (short)(this.spr_u2031_ | (short)(i << this.spr_u2449_ & 65535));
         this.spr_u2447_[this.spr_u2508_++] = (byte)this.spr_u2031_;
         this.spr_u2447_[this.spr_u2508_++] = (byte)(this.spr_u2031_ >> 8);
         this.spr_u2031_ = (short)((i & 4294967295L) >> spr_u2511_ - this.spr_u2449_);
         this.spr_u2449_ = this.spr_u2449_ + (k - spr_u2511_);
      } else {
         this.spr_u2031_ = (short)(this.spr_u2031_ | (short)(i << this.spr_u2449_ & 65535));
         this.spr_u2449_ += k;
      }
   }

   public void spr_u250D__u2505_/* $VF was: spr┍┅ */(short[] ashort, int i) {
      int j = this.spr_u21C7_[i];
      int k;
      int l = k = i << 1;

      while (true) {
         if (l > this.spr_u203C_) {
            break;
         }

         if (k < this.spr_u203C_ && spr_u2525__u2505_/* $VF was: spr┥┅ */(ashort, this.spr_u21C7_[k + 1], this.spr_u21C7_[k], this.spr_u06E9_)) {
            k++;
         }

         if (spr_u2525__u2505_/* $VF was: spr┥┅ */(ashort, j, this.spr_u21C7_[k], this.spr_u06E9_)) {
            break;
         }

         this.spr_u21C7_[i] = this.spr_u21C7_[k];
         i = k;
         l = k <<= 1;
      }

      this.spr_u21C7_[i] = j;
   }

   public boolean spr_u2528__u2505_/* $VF was: spr┨┅ */(int i, int j) {
      this.spr_u2447_[this.spr_u250C_ + this.spr_u244A_ * 2] = (byte)((i & 4294967295L) >> 8);
      this.spr_u2447_[this.spr_u250C_ + this.spr_u244A_ * 2 + 1] = (byte)i;
      this.spr_u2447_[this.spr_u2339_ + this.spr_u244A_] = (byte)j;
      this.spr_u244A_++;
      sprixca sprixca;
      if (i == 0) {
         sprixca = this;
         this.spr_u00AC_[j * 2]++;
      } else {
         sprixca = this;
         i--;
         this.spr_u250D_++;
         this.spr_u00AC_[(sprkwca.spr_u2031_[j] + sprivca.spr_u00B6_ + 1) * 2]++;
         this.spr_u2501_[sprkwca.spr_u2476__u2505_/* $VF was: spr⑶┅ */(i) * 2]++;
      }

      if ((sprixca.spr_u244A_ & 8191) == 0 && this.spr_uFE34_ > 2) {
         int k = this.spr_u244A_ << 3;
         int l = this.spr_u2327_ - this.spr_u2503_;

         int i1;
         for (int j1 = i1 = 0; j1 < sprivca.spr_u2031_; j1 = i1) {
            long k1 = k;
            long l1 = this.spr_u2501_[i1 * 2] * (5L + sprkwca.spr_u00A9_[i1]);
            i1++;
            k = (int)(k1 + l1);
         }

         k >>= 3;
         if (this.spr_u250D_ < this.spr_u244A_ / 2 && k < l / 2) {
            return true;
         }
      }

      return this.spr_u244A_ == this.spr_u2328_ - 1 || this.spr_u244A_ == this.spr_u2328_;
   }

   public void spr_u2514__u2505_/* $VF was: spr└┅ */(int i, int j, boolean k) {
      this.spr_u251C__u2505_/* $VF was: spr├┅ */();
      this.spr_u2505_ = 8;
      if (k) {
         this.spr_u2447_[this.spr_u2508_++] = (byte)j;
         this.spr_u2447_[this.spr_u2508_++] = (byte)(j >> 8);
         this.spr_u2447_[this.spr_u2508_++] = (byte)(~j);
         this.spr_u2447_[this.spr_u2508_++] = (byte)(~j >> 8);
      }

      this.spr_u2553__u2158_/* $VF was: spr╓⅘ */(this.spr_u2030_, i, j);
   }

   public int spr_u2588__u2503_/* $VF was: spr█┃ */(int i) {
      if (this.spr_u2510_.spr_u2046_ != null && (this.spr_u2510_.spr_u203C_ != null || this.spr_u2510_.spr_u2020_ == 0) && (this.spr_u21A0_ != spr_u233A_ || i == 4)) {
         if (this.spr_u2510_.spr_u00B6_ == 0) {
            this.spr_u2510_.spr_u2019_ = spr_u2242_[7];
            throw new sprurca(spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("J$q!p%G$c7`#%8vqc$i=%yD'd8i0g=`\u0013|%`\"J$qq8l%a,"));
         }

         int j = this.spr_u233E_;
         this.spr_u233E_ = i;
         if (this.spr_u21A0_ == spr_u222F_) {
            int k = spr_u2019_ + (this.spr_u2506_ - 8 << 4) << 8;
            int l;
            if ((l = (this.spr_uFE34_ - 1 & 0xFF) >> 1) > 3) {
               l = 3;
            }

            k |= l << 6;
            if (this.spr_u2327_ != 0) {
               k |= spr_u222C_;
            }

            k += 31 - k % 31;
            this.spr_u21A0_ = spr_u232D_;
            this.spr_u2447_[this.spr_u2508_++] = (byte)(k >> 8);
            this.spr_u2447_[this.spr_u2508_++] = (byte)k;
            if (this.spr_u2327_ != 0) {
               this.spr_u2447_[this.spr_u2508_++] = (byte)((this.spr_u2510_.spr_u2031_ & 4294967295L & 4278190080L) >> 24);
               this.spr_u2447_[this.spr_u2508_++] = (byte)((this.spr_u2510_.spr_u2031_ & 4294967295L & 16711680L) >> 16);
               this.spr_u2447_[this.spr_u2508_++] = (byte)((this.spr_u2510_.spr_u2031_ & 4294967295L & 65280L) >> 8);
               this.spr_u2447_[this.spr_u2508_++] = (byte)(this.spr_u2510_.spr_u2031_ & 4294967295L & 255L);
            }

            this.spr_u2510_.spr_u2031_ = sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(0L, null, 0, 0);
         }

         if (this.spr_u2508_ != 0) {
            this.spr_u2510_.spr_u2550__u2159_/* $VF was: spr═⅙ */();
            if (this.spr_u2510_.spr_u00B6_ == 0) {
               this.spr_u233E_ = -1;
               return 0;
            }
         } else if (this.spr_u2510_.spr_u2020_ == 0 && i <= j && i != 4) {
            return 0;
         }

         if (this.spr_u21A0_ == spr_u233A_ && this.spr_u2510_.spr_u2020_ != 0) {
            this.spr_u2510_.spr_u2019_ = spr_u2242_[7];
            throw new sprurca(
               sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nb\u0018b\feY+D6?_7_*^&E-W-SY0_6&u\u0016r\u001cuWW\u000fw\u0010z\u0018t\u0015s;o\rs\n_\u00176X+Y&")
            );
         }

         if (this.spr_u2510_.spr_u2020_ != 0 || this.spr_u21C6_ != 0 || i != 0 && this.spr_u21A0_ != spr_u233A_) {
            int i1;
            if ((i1 = this.spr_u232B_.spr_u224C__u00A7_/* $VF was: spr≌§ */(i)) == 2 || i1 == 3) {
               this.spr_u21A0_ = spr_u233A_;
            }

            if (i1 == 0 || i1 == 2) {
               if (this.spr_u2510_.spr_u00B6_ == 0) {
                  this.spr_u233E_ = -1;
               }

               return 0;
            }

            if (i1 == 1) {
               sprixca sprixca;
               if (i == 1) {
                  sprixca = this;
                  this.spr_u21AE__u2505_/* $VF was: spr↮┅ */();
               } else {
                  this.spr_u25D1__u2505_/* $VF was: spr◑┅ */(0, 0, false);
                  int j1;
                  if (i == 3) {
                     for (int k1 = j1 = 0; k1 < this.spr_u2507_; k1 = j1) {
                        this.spr_u222B_[j1++] = 0;
                     }
                  }

                  sprixca = this;
               }

               sprixca.spr_u2510_.spr_u2550__u2159_/* $VF was: spr═⅙ */();
               if (this.spr_u2510_.spr_u00B6_ == 0) {
                  this.spr_u233E_ = -1;
                  return 0;
               }
            }
         }

         if (i != 4) {
            return 0;
         } else if (this.spr_u2587__u2505_/* $VF was: spr▇┅ */() && !this.spr_u2023_) {
            this.spr_u2447_[this.spr_u2508_++] = (byte)((this.spr_u2510_.spr_u2031_ & 4294967295L & 4278190080L) >> 24);
            this.spr_u2447_[this.spr_u2508_++] = (byte)((this.spr_u2510_.spr_u2031_ & 4294967295L & 16711680L) >> 16);
            this.spr_u2447_[this.spr_u2508_++] = (byte)((this.spr_u2510_.spr_u2031_ & 4294967295L & 65280L) >> 8);
            this.spr_u2447_[this.spr_u2508_++] = (byte)(this.spr_u2510_.spr_u2031_ & 4294967295L & 255L);
            this.spr_u2510_.spr_u2550__u2159_/* $VF was: spr═⅙ */();
            this.spr_u2023_ = true;
            return this.spr_u2508_ != 0 ? 0 : 1;
         } else {
            return 1;
         }
      } else {
         this.spr_u2510_.spr_u2019_ = spr_u2242_[4];
         String s = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0016{\u001cb\u0011\u007f\u0017qY\u007f\n6\u001f\u007f\n~\u00008YM\u0002&\u0004K");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.spr_u2510_.spr_u2019_;
         throw new sprurca(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public int spr_u2579__u2158_/* $VF was: spr╹⅘ */(sprzqca sprzqca, int i, int j, int k, int l) {
      this.spr_u2510_ = sprzqca;
      this.spr_u2510_.spr_u2019_ = null;
      if (j < 9 || j > 15) {
         throw new sprurca(spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&l?a>r\u0013l%vqh$v%%3`ql?%%m4%#d?b4%h+\u007f4d+"));
      } else if (k >= 1 && k <= spr_u2042_) {
         this.spr_u2510_.spr_u2021_ = this;
         this.spr_u2506_ = j;
         this.spr_u2504_ = 1 << this.spr_u2506_;
         this.spr_u00A9_ = this.spr_u2504_ - 1;
         this.spr_uFE3B_ = k + 7;
         this.spr_u2507_ = 1 << this.spr_uFE3B_;
         this.spr_u2026_ = this.spr_u2507_ - 1;
         this.spr_u222D_ = (this.spr_uFE3B_ + spr_u224C_ - 1) / spr_u224C_;
         byte[] abyte1 = new byte[this.spr_u2504_ * 2];
         boolean flag4 = true;
         this.spr_u2030_ = abyte1;
         short[] ashort1 = new short[this.spr_u2504_];
         boolean flag1 = true;
         this.spr_u2326_ = ashort1;
         short[] ashort = new short[this.spr_u2507_];
         boolean flag = true;
         this.spr_u222B_ = ashort;
         this.spr_u2328_ = 1 << k + 6;
         byte[] abyte = new byte[this.spr_u2328_ * 4];
         boolean flag3 = true;
         this.spr_u2447_ = abyte;
         this.spr_u250C_ = this.spr_u2328_;
         this.spr_u2339_ = 3 * this.spr_u2328_;
         this.spr_uFE34_ = i;
         this.spr_u2020_ = l;
         this.spr_u2504_/* $VF was: spr┄ */();
         return 0;
      } else {
         String s = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u001c{5s\u000fs\u00156\u0014c\nbYt\u001c6\u0010xYb\u0011sYd\u0018x\u001esY'W8YmIk");
         Object[] aobject = new Object[1];
         boolean flag2 = true;
         aobject[0] = spr_u2042_;
         throw new sprurca(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public int spr_u222E__u2505_(int arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprixca)(this)).spr_uFE34_;
      if (recoveredValue1 == arg0) {
         ((com.spire.presentation.packages.sprixca)(this)).spr_u2020_ = arg1;
         return (int)(recoveredValue0);
      } else {
         com.spire.presentation.packages.spryyca recoveredValue2 = com.spire.presentation.packages.spryyca.spr_u2501__u2013_((int)(arg0));
         com.spire.presentation.packages.spryyca recoveredValue3 = recoveredValue2;
         int recoveredValue4 = ((com.spire.presentation.packages.spryyca)(recoveredValue2)).spr_u2018_;
         com.spire.presentation.packages.spryyca recoveredValue5 = ((com.spire.presentation.packages.sprixca)(this)).spr_u2444_;
         int recoveredValue6 = ((com.spire.presentation.packages.spryyca)(recoveredValue5)).spr_u2018_;
         if (recoveredValue4 == recoveredValue6) {
            ((com.spire.presentation.packages.sprixca)(this)).spr_uFE34_ = arg0;
            ((com.spire.presentation.packages.sprixca)(this)).spr_u2444_ = recoveredValue3;
            this.spr_u2589__u2158_();
            ((com.spire.presentation.packages.sprixca)(this)).spr_u2020_ = arg1;
            return (int)(recoveredValue0);
         } else {
            com.spire.presentation.packages.sprzqca recoveredValue7 = ((com.spire.presentation.packages.sprixca)(this)).spr_u2510_;
            long recoveredValue8 = ((com.spire.presentation.packages.sprzqca)(recoveredValue7)).spr_u2022_;
            int recoveredValue9 = (recoveredValue8 > 0L ? 1 : recoveredValue8 == 0L ? 0 : -1);
            if (recoveredValue9 == 0) {
               ((com.spire.presentation.packages.sprixca)(this)).spr_uFE34_ = arg0;
               ((com.spire.presentation.packages.sprixca)(this)).spr_u2444_ = recoveredValue3;
               this.spr_u2589__u2158_();
               ((com.spire.presentation.packages.sprixca)(this)).spr_u2020_ = arg1;
               return (int)(recoveredValue0);
            } else {
               com.spire.presentation.packages.sprzqca recoveredValue10 = ((com.spire.presentation.packages.sprixca)(this)).spr_u2510_;
               int recoveredValue11 = ((com.spire.presentation.packages.sprzqca)(recoveredValue10)).spr_u2588__u2503_((int)(1));
               int recoveredValue12 = recoveredValue11;
               ((com.spire.presentation.packages.sprixca)(this)).spr_uFE34_ = arg0;
               ((com.spire.presentation.packages.sprixca)(this)).spr_u2444_ = recoveredValue3;
               this.spr_u2589__u2158_();
               ((com.spire.presentation.packages.sprixca)(this)).spr_u2020_ = arg1;
               return (int)(recoveredValue12);
            }
         }
      }
   }

   public int spr_u244A__u2503_/* $VF was: spr⑊┃ */(byte[] abyte) {
      int i = abyte.length;
      int j = 0;
      if (abyte != null && this.spr_u21A0_ == spr_u222F_) {
         this.spr_u2510_.spr_u2031_ = sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(this.spr_u2510_.spr_u2031_, abyte, 0, abyte.length);
         if (i < spr_u224C_) {
            return 0;
         }

         if (i > this.spr_u2504_ - spr_uFEFF__u2014_) {
            i = this.spr_u2504_ - spr_uFEFF__u2014_;
            j = abyte.length - i;
         }

         System.arraycopy(abyte, j, this.spr_u2030_, 0, i);
         int l = 0;
         this.spr_u2327_ = i;
         this.spr_u2503_ = i;
         this.spr_u2440_ = this.spr_u2030_[0] & 255 & 0xFF;
         this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[1] & 255 & 0xFF) & this.spr_u2026_;

         for (int k = 0; l <= i - spr_u224C_; l = k) {
            this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[k + (spr_u224C_ - 1)] & 255 & 0xFF) & this.spr_u2026_;
            this.spr_u2326_[k & this.spr_u00A9_] = this.spr_u222B_[this.spr_u2440_];
            short short1 = (short)k;
            k++;
            this.spr_u222B_[this.spr_u2440_] = short1;
         }

         return 0;
      } else {
         throw new sprurca(spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("V%w4d<%4w#j#+"));
      }
   }

   public int spr_u21C7__u2505_/* $VF was: spr⇇┅ */(int i) {
      int j = 0;

      while (true) {
         sprixca sprixca = this;

         while (true) {
            if (sprixca.spr_u21C6_ < spr_uFEFF__u2014_) {
               this.spr_u2591__u2505_/* $VF was: spr░┅ */();
               if (this.spr_u21C6_ < spr_uFEFF__u2014_ && i == 0) {
                  return 0;
               }

               if (this.spr_u21C6_ == 0) {
                  if (this.spr_u2046_ != 0) {
                     boolean flag1 = this.spr_u2528__u2505_/* $VF was: spr┨┅ */(0, this.spr_u2030_[this.spr_u2327_ - 1] & 255 & 0xFF);
                     this.spr_u2046_ = 0;
                  }

                  this.spr_u253B__u2505_/* $VF was: spr┻┅ */(i == 4);
                  if (this.spr_u2510_.spr_u00B6_ == 0) {
                     if (i == 4) {
                        return 2;
                     }

                     return 0;
                  }

                  if (i == 4) {
                     return 3;
                  }

                  return 1;
               }
            }

            if (this.spr_u21C6_ >= spr_u224C_) {
               this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[this.spr_u2327_ + (spr_u224C_ - 1)] & 255 & 0xFF) & this.spr_u2026_;
               j = this.spr_u222B_[this.spr_u2440_] & '\uffff';
               this.spr_u2326_[this.spr_u2327_ & this.spr_u00A9_] = this.spr_u222B_[this.spr_u2440_];
               this.spr_u222B_[this.spr_u2440_] = (short)this.spr_u2327_;
            }

            this.spr_u2247_ = this.spr_u250A_;
            this.spr_u222E_ = this.spr_u232E_;
            this.spr_u250A_ = spr_u224C_ - 1;
            if (j != 0 && this.spr_u2247_ < this.spr_u2444_.spr_u2031_ && (this.spr_u2327_ - j & 65535) <= this.spr_u2504_ - spr_uFEFF__u2014_) {
               if (this.spr_u2020_ != 2) {
                  this.spr_u250A_ = this.spr_uFE3B__u2505_/* $VF was: spr︻┅ */(j);
               }

               if (this.spr_u250A_ <= 5 && (this.spr_u2020_ == 1 || this.spr_u250A_ == spr_u224C_ && this.spr_u2327_ - this.spr_u232E_ > 4096)) {
                  this.spr_u250A_ = spr_u224C_ - 1;
               }
            }

            if (this.spr_u2247_ >= spr_u224C_ && this.spr_u250A_ <= this.spr_u2247_) {
               int k = this.spr_u2327_ + this.spr_u21C6_ - spr_u224C_;
               boolean flag = this.spr_u2528__u2505_/* $VF was: spr┨┅ */(this.spr_u2327_ - 1 - this.spr_u222E_, this.spr_u2247_ - spr_u224C_);
               this.spr_u21C6_ = this.spr_u21C6_ - (this.spr_u2247_ - 1);
               this.spr_u2247_ -= 2;

               do {
                  if (++this.spr_u2327_ <= k) {
                     this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[this.spr_u2327_ + (spr_u224C_ - 1)] & 255 & 0xFF) & this.spr_u2026_;
                     j = this.spr_u222B_[this.spr_u2440_] & '\uffff';
                     this.spr_u2326_[this.spr_u2327_ & this.spr_u00A9_] = this.spr_u222B_[this.spr_u2440_];
                     this.spr_u222B_[this.spr_u2440_] = (short)this.spr_u2327_;
                  }
               } while (--this.spr_u2247_ != 0);

               this.spr_u2046_ = 0;
               this.spr_u250A_ = spr_u224C_ - 1;
               this.spr_u2327_++;
               if (flag) {
                  this.spr_u253B__u2505_/* $VF was: spr┻┅ */(false);
                  if (this.spr_u2510_.spr_u00B6_ == 0) {
                     return 0;
                  }
               }
               break;
            }

            if (this.spr_u2046_ != 0) {
               if (this.spr_u2528__u2505_/* $VF was: spr┨┅ */(0, this.spr_u2030_[this.spr_u2327_ - 1] & 255 & 0xFF)) {
                  this.spr_u253B__u2505_/* $VF was: spr┻┅ */(false);
               }

               this.spr_u2327_++;
               this.spr_u21C6_--;
               if (this.spr_u2510_.spr_u00B6_ == 0) {
                  return 0;
               }
               break;
            }

            sprixca = this;
            this.spr_u2046_ = 1;
            this.spr_u2327_++;
            this.spr_u21C6_--;
         }
      }
   }

   public void spr_u21AE__u2505_/* $VF was: spr↮┅ */() {
      this.spr_u2103__u2504_/* $VF was: spr℃┄ */(spr_uFE3C_ << 1, 3);
      this.spr_u2243__u2505_/* $VF was: spr≃┅ */(spr_u2021_, sprgcda.spr_u201C_);
      this.spr_u2529__u2505_/* $VF was: spr┩┅ */();
      if (1 + this.spr_u2505_ + 10 - this.spr_u2449_ < 9) {
         this.spr_u2103__u2504_/* $VF was: spr℃┄ */(spr_uFE3C_ << 1, 3);
         this.spr_u2243__u2505_/* $VF was: spr≃┅ */(spr_u2021_, sprgcda.spr_u201C_);
         this.spr_u2529__u2505_/* $VF was: spr┩┅ */();
      }

      this.spr_u2505_ = 7;
   }

   public void spr_u2526__u2505_/* $VF was: spr┦┅ */(short[] ashort, int i) {
      short short1 = -1;
      short short3 = ashort[1];
      int k = 0;
      short short4 = 7;
      byte b0 = 4;
      if (short3 == 0) {
         short4 = 138;
         b0 = 3;
      }

      int j;
      for (int l = j = 0; l <= i; l = ++j) {
         short short2 = short3;
         int i1 = (j + 1) * 2 + 1;
         k++;
         short3 = ashort[i1];
         if (k >= short4 || short2 != short3) {
            if (k < b0) {
               do {
                  k--;
                  this.spr_u2243__u2505_/* $VF was: spr≃┅ */(short2, this.spr_u00AE_);
               } while (k != 0);
            } else if (short2 != 0) {
               if (short2 != short1) {
                  k--;
                  this.spr_u2243__u2505_/* $VF was: spr≃┅ */(short2, this.spr_u00AE_);
               }

               this.spr_u2243__u2505_/* $VF was: spr≃┅ */(sprivca.spr_u201C_, this.spr_u00AE_);
               this.spr_u2103__u2504_/* $VF was: spr℃┄ */(k - 3, 2);
            } else if (k <= 10) {
               this.spr_u2243__u2505_/* $VF was: spr≃┅ */(sprivca.spr_u2019_, this.spr_u00AE_);
               this.spr_u2103__u2504_/* $VF was: spr℃┄ */(k - 3, 3);
            } else {
               this.spr_u2243__u2505_/* $VF was: spr≃┅ */(sprivca.spr_u2026_, this.spr_u00AE_);
               this.spr_u2103__u2504_/* $VF was: spr℃┄ */(k - 11, 7);
            }

            k = 0;
            short1 = short2;
            if (short3 == 0) {
               short4 = 138;
               b0 = 3;
            } else if (short2 == short3) {
               short4 = 6;
               b0 = 3;
            } else {
               short4 = 7;
               b0 = 4;
            }
         }
      }
   }

   public sprixca() {
      this.spr_u21A1_ = new sprkwca();
      this.spr_u2122_ = new sprkwca();
      short[] ashort3 = new short[sprivca.spr_u2020_ + 1];
      boolean flag5 = true;
      this.spr_u201C_ = ashort3;
      int[] aint = new int[2 * sprivca.spr_u2018_ + 1];
      boolean flag3 = true;
      this.spr_u21C7_ = aint;
      byte[] abyte = new byte[2 * sprivca.spr_u2018_ + 1];
      boolean flag2 = true;
      this.spr_u06E9_ = abyte;
      this.spr_u2023_ = false;
      this.spr_u00B6_ = true;
      short[] ashort2 = new short[spr_u2022_ * 2];
      boolean flag4 = true;
      this.spr_u00AC_ = ashort2;
      short[] ashort1 = new short[(2 * sprivca.spr_u2031_ + 1) * 2];
      boolean flag1 = true;
      this.spr_u2501_ = ashort1;
      short[] ashort = new short[(2 * sprivca.spr_u00A9_ + 1) * 2];
      boolean flag = true;
      this.spr_u00AE_ = ashort;
   }

   public void spr_u25D1__u2505_/* $VF was: spr◑┅ */(int i, int j, boolean k) {
      this.spr_u2103__u2504_/* $VF was: spr℃┄ */((spr_u00A7_ << 1) + (k ? 1 : 0), 3);
      this.spr_u2514__u2505_/* $VF was: spr└┅ */(i, j, true);
   }

   public void spr_u2529__u2505_/* $VF was: spr┩┅ */() {
      if (this.spr_u2449_ == 16) {
         this.spr_u2447_[this.spr_u2508_++] = (byte)this.spr_u2031_;
         this.spr_u2447_[this.spr_u2508_++] = (byte)(this.spr_u2031_ >> 8);
         this.spr_u2031_ = 0;
         this.spr_u2449_ = 0;
      } else {
         if (this.spr_u2449_ >= 8) {
            this.spr_u2447_[this.spr_u2508_++] = (byte)this.spr_u2031_;
            this.spr_u2031_ = (short)(this.spr_u2031_ >> 8);
            this.spr_u2449_ -= 8;
         }
      }
   }

   public void spr_u2557__u2504_/* $VF was: spr╗┄ */(short[] ashort, int i) {
      short short1 = -1;
      short short3 = ashort[1];
      int k = 0;
      short short4 = 7;
      byte b0 = 4;
      if (short3 == 0) {
         short4 = 138;
         b0 = 3;
      }

      ashort[(i + 1) * 2 + 1] = 32767;

      int j;
      for (int l = j = 0; l <= i; l = ++j) {
         short short2 = short3;
         int i1 = (j + 1) * 2 + 1;
         k++;
         short3 = ashort[i1];
         if (k >= short4 || short2 != short3) {
            if (k < b0) {
               this.spr_u00AE_[short2 * 2] = (short)(this.spr_u00AE_[short2 * 2] + k);
            } else if (short2 != 0) {
               if (short2 != short1) {
                  this.spr_u00AE_[short2 * 2]++;
               }

               this.spr_u00AE_[sprivca.spr_u201C_ * 2]++;
            } else if (k <= 10) {
               this.spr_u00AE_[sprivca.spr_u2019_ * 2]++;
            } else {
               this.spr_u00AE_[sprivca.spr_u2026_ * 2]++;
            }

            k = 0;
            short1 = short2;
            if (short3 == 0) {
               short4 = 138;
               b0 = 3;
            } else if (short2 == short3) {
               short4 = 6;
               b0 = 3;
            } else {
               short4 = 7;
               b0 = 4;
            }
         }
      }
   }

   public int spr_u258E__u2504_/* $VF was: spr▎┄ */() {
      this.spr_u2557__u2504_/* $VF was: spr╗┄ */(this.spr_u00AC_, this.spr_u201D_.spr_u203C_);
      this.spr_u2557__u2504_/* $VF was: spr╗┄ */(this.spr_u2501_, this.spr_u21A1_.spr_u203C_);
      this.spr_u2122_.spr_u222B__u2159_/* $VF was: spr∫⅙ */(this);
      int i;
      int j = i = sprivca.spr_u00A9_ - 1;

      while (true) {
         if (j < 3) {
            break;
         }

         if (this.spr_u00AE_[sprkwca.spr_u2020_[i] * 2 + 1] != 0) {
            break;
         }

         j = --i;
      }

      this.spr_u2013_ += 3 * (i + 1) + 5 + 5 + 4;
      return i;
   }

   public void spr_u2243__u2505_/* $VF was: spr≃┅ */(int i, short[] ashort) {
      int j = i * 2;
      this.spr_u2103__u2504_/* $VF was: spr℃┄ */(ashort[j] & 65535, ashort[j + 1] & 65535);
   }

   public int spr_u322E__u20DE__u2504_/* $VF was: spr㈮⃞┄ */(int i) {
      int j = 65535;
      if (65535 > this.spr_u2447_.length - 5) {
         j = this.spr_u2447_.length - 5;
      }

      while (true) {
         if (this.spr_u21C6_ <= 1) {
            this.spr_u2591__u2505_/* $VF was: spr░┅ */();
            if (this.spr_u21C6_ == 0 && i == 0) {
               return 0;
            }

            if (this.spr_u21C6_ == 0) {
               this.spr_u253B__u2505_/* $VF was: spr┻┅ */(i == 4);
               if (this.spr_u2510_.spr_u00B6_ == 0) {
                  if (i == 4) {
                     return 2;
                  }

                  return 0;
               }

               if (i == 4) {
                  return 3;
               }

               return 1;
            }
         }

         this.spr_u2327_ = this.spr_u2327_ + this.spr_u21C6_;
         this.spr_u21C6_ = 0;
         int k = this.spr_u2503_ + j;
         if (this.spr_u2327_ == 0 || this.spr_u2327_ >= k) {
            this.spr_u21C6_ = this.spr_u2327_ - k;
            this.spr_u2327_ = k;
            this.spr_u253B__u2505_/* $VF was: spr┻┅ */(false);
            if (this.spr_u2510_.spr_u00B6_ == 0) {
               return 0;
            }
         }

         if (this.spr_u2327_ - this.spr_u2503_ >= this.spr_u2504_ - spr_uFEFF__u2014_) {
            this.spr_u253B__u2505_/* $VF was: spr┻┅ */(false);
            if (this.spr_u2510_.spr_u00B6_ == 0) {
               return 0;
            }
         }
      }
   }

   public void spr_u251C__u2505_/* $VF was: spr├┅ */() {
      sprixca sprixca;
      if (this.spr_u2449_ > 8) {
         this.spr_u2447_[this.spr_u2508_++] = (byte)this.spr_u2031_;
         this.spr_u2447_[this.spr_u2508_++] = (byte)(this.spr_u2031_ >> 8);
         sprixca = this;
      } else {
         if (this.spr_u2449_ > 0) {
            this.spr_u2447_[this.spr_u2508_++] = (byte)this.spr_u2031_;
         }

         sprixca = this;
      }

      sprixca.spr_u2031_ = 0;
      this.spr_u2449_ = 0;
   }

   public void spr_u2595__u2505_/* $VF was: spr▕┅ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public void spr_u2513__u2505_/* $VF was: spr┓┅ */() {
      int i;
      for (int j1 = i = 0; j1 < sprivca.spr_u2018_; j1 = i) {
         int k1 = i * 2;
         i++;
         this.spr_u00AC_[k1] = 0;
      }

      for (int j = i = 0; j < sprivca.spr_u2031_; j = i) {
         int l = i * 2;
         i++;
         this.spr_u2501_[l] = 0;
      }

      for (int k = i = 0; k < sprivca.spr_u00A9_; k = i) {
         int i1 = i * 2;
         i++;
         this.spr_u00AE_[i1] = 0;
      }

      this.spr_u00AC_[spr_u2021_ * 2] = 1;
      this.spr_u2013_ = this.spr_u250B_ = 0;
      this.spr_u244A_ = this.spr_u250D_ = 0;
   }

   public boolean spr_u2587__u2505_/* $VF was: spr▇┅ */() {
      return this.spr_u00B6_;
   }

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = "need dictionary";
      astring[1] = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nb\u000bs\u0018{Ys\u0017r");
      astring[2] = "";
      astring[3] = spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7l=`q`#w>w");
      astring[4] = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nb\u000bs\u0018{Ys\u000bd\u0016d");
      astring[5] = spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5d%dq`#w>w");
      astring[6] = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0017e\fp\u001f\u007f\u001a\u007f\u001cx\r6\u0014s\u0014y\u000bo");
      astring[7] = spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("3p7c4wq`#w>w");
      astring[8] = sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010x\u001ay\u0014f\u0018b\u0010t\u0015sY`\u001cd\n\u007f\u0016x");
      astring[9] = "";
      spr_u2242_ = astring;
   }

   public void spr_u253C__u2505_/* $VF was: spr┼┅ */(short[] ashort, short[] ashort1) {
      int k = 0;
      int k1;
      if (this.spr_u244A_ != 0) {
         do {
            int j1 = this.spr_u250C_ + k * 2;
            int i = (this.spr_u2447_[j1] & 255) << 8 & 0xFF00 | this.spr_u2447_[j1 + 1] & 255 & 0xFF;
            k1 = this.spr_u2447_[this.spr_u2339_ + k] & 255;
            k++;
            int j = k1 & 0xFF;
            if (i == 0) {
               k1 = k;
               this.spr_u2243__u2505_/* $VF was: spr≃┅ */(j, ashort);
            } else {
               int l = sprkwca.spr_u2031_[j];
               this.spr_u2243__u2505_/* $VF was: spr≃┅ */(l + sprivca.spr_u00B6_ + 1, ashort);
               int i1;
               if ((i1 = sprkwca.spr_u2018_[l]) != 0) {
                  j -= sprkwca.spr_u201C_[l];
                  this.spr_u2103__u2504_/* $VF was: spr℃┄ */(j, i1);
               }

               l = sprkwca.spr_u2476__u2505_/* $VF was: spr⑶┅ */(--i);
               this.spr_u2243__u2505_/* $VF was: spr≃┅ */(l, ashort1);
               if ((i1 = sprkwca.spr_u00A9_[l]) != 0) {
                  i -= sprkwca.spr_u201D_[l];
                  this.spr_u2103__u2504_/* $VF was: spr℃┄ */(i, i1);
               }

               k1 = k;
            }
         } while (k1 < this.spr_u244A_);
      }

      this.spr_u2243__u2505_/* $VF was: spr≃┅ */(spr_u2021_, ashort);
      this.spr_u2505_ = ashort[spr_u2021_ * 2 + 1];
   }

   public static boolean spr_u2525__u2505_/* $VF was: spr┥┅ */(short[] ashort, int i, int j, byte[] abyte) {
      short short1 = ashort[i * 2];
      short short2 = ashort[j * 2];
      return short1 < short2 || short1 == short2 && abyte[i] <= abyte[j];
   }

   public void spr_u215F__u2504_/* $VF was: spr⅟┄ */(int i, int j, boolean k) {
      int l;
      int i1;
      int j1;
      int k1;
      label45: {
         j1 = 0;
         if (this.spr_uFE34_ > 0) {
            if (this.spr_u203B_ == spr_u233B_) {
               this.spr_u2556__u2504_/* $VF was: spr╖┄ */();
            }

            this.spr_u201D_.spr_u222B__u2159_/* $VF was: spr∫⅙ */(this);
            this.spr_u21A1_.spr_u222B__u2159_/* $VF was: spr∫⅙ */(this);
            j1 = this.spr_u258E__u2504_/* $VF was: spr▎┄ */();
            l = this.spr_u2013_ + 3 + 7 >> 3;
            if ((i1 = this.spr_u250B_ + 3 + 7 >> 3) <= l) {
               l = i1;
               k1 = j;
               break label45;
            }
         } else {
            l = i1 = j + 5;
         }

         k1 = j;
      }

      sprixca sprixca;
      if (k1 + 4 <= l && i != -1) {
         sprixca = this;
         this.spr_u25D1__u2505_/* $VF was: spr◑┅ */(i, j, (boolean)k);
      } else if (i1 == l) {
         this.spr_u2103__u2504_/* $VF was: spr℃┄ */((spr_uFE3C_ << 1) + (k ? 1 : 0), 3);
         sprixca = this;
         this.spr_u253C__u2505_/* $VF was: spr┼┅ */(sprgcda.spr_u201C_, sprgcda.spr_u2026_);
      } else {
         this.spr_u2103__u2504_/* $VF was: spr℃┄ */((spr_u232C_ << 1) + (k ? 1 : 0), 3);
         sprixca = this;
         this.spr_u2153__u2504_/* $VF was: spr⅓┄ */(this.spr_u201D_.spr_u203C_ + 1, this.spr_u21A1_.spr_u203C_ + 1, j1 + 1);
         this.spr_u253C__u2505_/* $VF was: spr┼┅ */(this.spr_u00AC_, this.spr_u2501_);
      }

      sprixca.spr_u2513__u2505_/* $VF was: spr┓┅ */();
      if (k) {
         this.spr_u251C__u2505_/* $VF was: spr├┅ */();
      }
   }

   private void spr_u2591__u2505_() {
      do {
         int var4;
         sprixca var10000;
         if ((var4 = this.spr_u21AE_ - this.spr_u21C6_ - this.spr_u2327_) == 0 && this.spr_u2327_ == 0 && this.spr_u21C6_ == 0) {
            var10000 = this;
            var4 = this.spr_u2504_;
         } else if (var4 == -1) {
            var10000 = this;
            --var4;
         } else {
            if (this.spr_u2327_ >= this.spr_u2504_ + this.spr_u2504_ - spr_uFEFF__u2014_) {
               System.arraycopy(this.spr_u2030_, this.spr_u2504_, this.spr_u2030_, 0, this.spr_u2504_);
               this.spr_u232E_ -= this.spr_u2504_;
               this.spr_u2327_ -= this.spr_u2504_;
               this.spr_u2503_ -= this.spr_u2504_;
               int var1;
               int var3 = var1 = this.spr_u2507_;

               do {
                  --var3;
                  int var2 = this.spr_u222B_[var3] & '\uffff';
                  short var10002 = (short)(var2 >= this.spr_u2504_ ? var2 - this.spr_u2504_ : 0);
                  --var1;
                  this.spr_u222B_[var3] = var10002;
               } while(var1 != 0);

               var3 = var1 = this.spr_u2504_;

               do {
                  --var3;
                  int var7 = this.spr_u2326_[var3] & '\uffff';
                  short var9 = (short)(var7 >= this.spr_u2504_ ? var7 - this.spr_u2504_ : 0);
                  --var1;
                  this.spr_u2326_[var3] = var9;
               } while(var1 != 0);

               var4 += this.spr_u2504_;
            }

            var10000 = this;
         }

         if (var10000.spr_u2510_.spr_u2020_ == 0) {
            return;
         }

         int var6 = this.spr_u2510_.spr_u2538__u2158_(this.spr_u2030_, this.spr_u2327_ + this.spr_u21C6_, var4);
         this.spr_u21C6_ += var6;
         if (this.spr_u21C6_ >= spr_u224C_) {
            this.spr_u2440_ = this.spr_u2030_[this.spr_u2327_] & 255 & 255;
            this.spr_u2440_ = (this.spr_u2440_ << this.spr_u222D_ ^ this.spr_u2030_[this.spr_u2327_ + 1] & 255 & 255) & this.spr_u2026_;
         }
      } while(this.spr_u21C6_ < spr_uFEFF__u2014_ && this.spr_u2510_.spr_u2020_ != 0);

   }

   private void spr_u3180__u2505_() {
      int recoveredValue0 = this.spr_u2504_;
      int recoveredValue1 = (2 * recoveredValue0);
      this.spr_u21AE_ = recoveredValue1;
      short[] recoveredValue3 = this.spr_u222B_;
      int recoveredValue4 = this.spr_u2507_;
      java.util.Arrays.fill((short[])(recoveredValue3), (int)(0), (int)(recoveredValue4), (short)((short)0));
      int recoveredValue6 = this.spr_uFE34_;
      com.spire.presentation.packages.spryyca recoveredValue7 = com.spire.presentation.packages.spryyca.spr_u2501__u2013_((int)(recoveredValue6));
      this.spr_u2444_ = recoveredValue7;
      this.spr_u2589__u2158_();
      this.spr_u2327_ = 0;
      this.spr_u2503_ = 0;
      this.spr_u21C6_ = 0;
      int recoveredValue13 = com.spire.presentation.packages.sprixca.spr_u224C_;
      int recoveredValue14 = (recoveredValue13 - 1);
      this.spr_u2247_ = recoveredValue14;
      this.spr_u250A_ = recoveredValue14;
      this.spr_u2046_ = 0;
      this.spr_u2440_ = 0;
      return;
   }

   private void spr_u2553__u2158_(byte[] arg0, int arg1, int arg2) {
      byte[] recoveredValue0 = this.spr_u2447_;
      int recoveredValue1 = this.spr_u2508_;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue0), (int)(recoveredValue1), (int)(arg2));
      int recoveredValue3 = this.spr_u2508_;
      int recoveredValue4 = (recoveredValue3 + arg2);
      this.spr_u2508_ = recoveredValue4;
      return;
   }

   private void spr_u25A1__u2505_() {
      com.spire.presentation.packages.sprkwca recoveredValue0 = ((com.spire.presentation.packages.sprixca)(this)).spr_u201D_;
      short[] recoveredValue1 = ((com.spire.presentation.packages.sprixca)(this)).spr_u00AC_;
      ((com.spire.presentation.packages.sprkwca)(recoveredValue0)).spr_u2026_ = recoveredValue1;
      com.spire.presentation.packages.sprkwca recoveredValue2 = ((com.spire.presentation.packages.sprixca)(this)).spr_u201D_;
      com.spire.presentation.packages.sprgcda recoveredValue3 = com.spire.presentation.packages.sprgcda.spr_u00A9_;
      ((com.spire.presentation.packages.sprkwca)(recoveredValue2)).spr_u2022_ = recoveredValue3;
      com.spire.presentation.packages.sprkwca recoveredValue4 = ((com.spire.presentation.packages.sprixca)(this)).spr_u21A1_;
      short[] recoveredValue5 = ((com.spire.presentation.packages.sprixca)(this)).spr_u2501_;
      ((com.spire.presentation.packages.sprkwca)(recoveredValue4)).spr_u2026_ = recoveredValue5;
      com.spire.presentation.packages.sprkwca recoveredValue6 = ((com.spire.presentation.packages.sprixca)(this)).spr_u21A1_;
      com.spire.presentation.packages.sprgcda recoveredValue7 = com.spire.presentation.packages.sprgcda.spr_u203C_;
      ((com.spire.presentation.packages.sprkwca)(recoveredValue6)).spr_u2022_ = recoveredValue7;
      com.spire.presentation.packages.sprkwca recoveredValue8 = ((com.spire.presentation.packages.sprixca)(this)).spr_u2122_;
      short[] recoveredValue9 = ((com.spire.presentation.packages.sprixca)(this)).spr_u00AE_;
      ((com.spire.presentation.packages.sprkwca)(recoveredValue8)).spr_u2026_ = recoveredValue9;
      com.spire.presentation.packages.sprkwca recoveredValue10 = ((com.spire.presentation.packages.sprixca)(this)).spr_u2122_;
      com.spire.presentation.packages.sprgcda recoveredValue11 = com.spire.presentation.packages.sprgcda.spr_u201D_;
      ((com.spire.presentation.packages.sprkwca)(recoveredValue10)).spr_u2022_ = recoveredValue11;
      ((com.spire.presentation.packages.sprixca)(this)).spr_u2031_ = (short)(0);
      ((com.spire.presentation.packages.sprixca)(this)).spr_u2449_ = 0;
      ((com.spire.presentation.packages.sprixca)(this)).spr_u2505_ = 8;
      ((com.spire.presentation.packages.sprixca)(this)).spr_u2513__u2505_();
      return;
   }

   private void spr_u2589__u2158_() {
      com.spire.presentation.packages.spryyca recoveredValue0 = ((com.spire.presentation.packages.sprixca)(this)).spr_u2444_;
      int recoveredValue1 = ((com.spire.presentation.packages.spryyca)(recoveredValue0)).spr_u2018_;
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprixca recoveredValue2 = (com.spire.presentation.packages.sprixca)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprixca recoveredValue4 = (com.spire.presentation.packages.sprixca)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprtwca recoveredValue6 = new com.spire.presentation.packages.sprtwca((com.spire.presentation.packages.sprixca)(this));
               ((com.spire.presentation.packages.sprixca)(recoveredValue2)).spr_u232B_ = recoveredValue6;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprabda recoveredValue8 = new com.spire.presentation.packages.sprabda((com.spire.presentation.packages.sprixca)(this));
         ((com.spire.presentation.packages.sprixca)(this)).spr_u232B_ = recoveredValue8;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprzwca recoveredValue10 = new com.spire.presentation.packages.sprzwca((com.spire.presentation.packages.sprixca)(this));
         ((com.spire.presentation.packages.sprixca)(this)).spr_u232B_ = recoveredValue10;
         return;
         }
         default: {
         return;
         }
      }
   }
}
