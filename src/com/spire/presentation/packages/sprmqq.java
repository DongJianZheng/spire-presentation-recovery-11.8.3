package com.spire.presentation.packages;

public class sprmqq extends spreuq {
   public int spr_u2509_;
   public sprvqq spr_u233E_;
   public long spr_u2447_;
   public int spr_u246B_;
   public short spr_u233C_;
   public int spr_u2508_;
   public int spr_u2501_;
   public byte[] spr_u2449_;
   public int spr_u2500_;
   public int spr_u2503_;
   public long spr_u2507_;
   public sprzrq spr_u2444_;
   public int spr_u2440_;
   public long spr_u2505_;
   public Object spr_u2504_;
   public short spr_u250A_;
   public int spr_u250B_;
   public long spr_u250C_;
   public sprglq spr_u2506_;
   public long spr_u250D_;
   private int spr_u2511_;
   private sprqjq spr_u2510_;
   public long spr_u244A_;
   public sprxuq spr_u222F_;
   public int spr_u2242_;
   public long spr_u21C7_;
   public int[] spr_u21AE_;
   public int spr_u2247_;
   public int spr_u222D_;
   public int spr_u21A1_;
   public long spr_u2328_;
   public int spr_u232E_;
   public int spr_u222B_;
   public byte[] spr_u21C6_;
   public int spr_u06E9_;
   public boolean spr_u233A_;
   public long spr_u222C_;
   public int spr_u2326_;
   public int spr_u2243_;
   public sprxrq spr_u2327_;
   public sprvsq spr_u232B_;
   private int spr_u2339_;
   public short spr_u21A0_;
   public sprxuq spr_u233B_;
   private sprakq[] spr_u224C_;
   public long spr_u232D_;
   public byte spr_u222E_;
   public long spr_u232C_;
   public int[] spr_u224B_;
   public byte[] spr_uFE34_;
   public int spr_u2042_;
   public sprvea spr_u2030_;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public sprqkq spr_u2013_;
   public int spr_uFEFF__u2014_;
   public sprjsq[] spr_u00AC_;
   public boolean spr_uFE3B_;
   public long spr_u203B_;
   public int[] spr_u00A7_;
   public long spr_u2046_;
   public int spr_u2122_;
   public long spr_u2021_;
   public sprdtq[] spr_u2022_;
   public int spr_u00AE_;
   public int spr_u00A9_;
   public long spr_u2019_;
   private spramq[] spr_u00B6_;
   public long spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public boolean spr_u203C_;
   public spragp spr_u201D_ = new spragp(new sprjpq());
   public long spr_u2031_;

   public int spr_u2339__u252C_/* $VF was: spr⌹┬ */(sprntq sprntq) {
      sprxrq sprxrq = (sprxrq)sprntq.spr_u201D_;
      sprvea a = sprntq.spr_u2026_;
      sprntq.spr_u2026_.spr_u2516__u00AE_/* $VF was: spr┖® */(sprntq.spr_u2018_.spr_u00B6_, sprntq.spr_u2018_.spr_u201C_, sprntq.spr_u2018_.spr_u2026_, sprntq.spr_u2018_.spr_u203C_);
      if (sprxrq.spr_u2020_ == 0 || sprxrq.spr_u2031_ <= 0) {
         return 0;
      }

      if (sprxrq != null && sprxrq.spr_u2026_ != null && sprxrq.spr_u203C_ != null) {
         if (sprxrq.spr_u2020_ != sprxrq.spr_u2026_[sprxrq.spr_u2031_ - 1] + 1) {
            return spruoq.spr_u2502_.spr_u2540_/* $VF was: spr╀ */();
         }

         if ((sprntq.spr_u203C_ & 2) == 0 && a == null) {
            return -1;
         }

         this.spr_u2510_ = sprntq.spr_u2018_;
         this.spr_u2013_ = new sprqkq();
         sprmqq sprmqq;
         if ((sprntq.spr_u203C_ & 2) == 0) {
            sprmqq = this;
            this.spr_u2013_.spr_u2031_ = 0L;
            this.spr_u2013_.spr_u203C_ = 0L;
            this.spr_u2013_.spr_u201D_ = sprntq.spr_u2018_.spr_u2026_;
            this.spr_u2013_.spr_u2026_ = sprntq.spr_u2018_.spr_u203C_;
         } else if ((sprntq.spr_u203C_ & 4) != 0) {
            this.spr_u2013_ = sprntq.spr_u2020_;
            sprmqq = this;
         } else {
            this.spr_u2013_.spr_u2031_ = -32768L;
            sprmqq = this;
            this.spr_u2013_.spr_u203C_ = -32768L;
            this.spr_u2013_.spr_u201D_ = 32767L;
            this.spr_u2013_.spr_u2026_ = 32767L;
         }

         sprmqq.spr_u2020_ = 0;
         this.spr_u246B_ = 1;
         if (a != null) {
            this.spr_u2030_ = a;
         }

         if ((sprntq.spr_u203C_ & 2) != 0) {
            this.spr_u2504_ = sprntq.spr_u2031_;
         }

         return this.spr_u2585__u252D_/* $VF was: spr▅┭ */();
      } else {
         return spruoq.spr_u2502_.spr_u2540_/* $VF was: spr╀ */();
      }
   }

   public void spr_u252F__u252C_/* $VF was: spr┯┬ */(sprjsq[] asprjsq, int i) {
      asprjsq[i + 4].spr_u201D_ = asprjsq[i + 2].spr_u201D_;
      long a = asprjsq[i + 1].spr_u201D_;
      long j = asprjsq[i + 3].spr_u201D_ = (asprjsq[i + 2].spr_u201D_ + a) / 2L;
      a = asprjsq[i + 1].spr_u201D_ = (asprjsq[i + 0].spr_u201D_ + a) / 2L;
      asprjsq[i + 2].spr_u201D_ = (j + a) / 2L;
      asprjsq[i + 4].spr_u203C_ = asprjsq[i + 2].spr_u203C_;
      a = asprjsq[i + 1].spr_u203C_;
      j = asprjsq[i + 3].spr_u203C_ = (asprjsq[i + 2].spr_u203C_ + a) / 2L;
      a = asprjsq[i + 1].spr_u203C_ = (asprjsq[i + 0].spr_u203C_ + a) / 2L;
      asprjsq[i + 2].spr_u203C_ = (j + a) / 2L;
   }

   public void spr_u2554__u252D_/* $VF was: spr╔┭ */(sprvea sprvea) {
      if (this.spr_u2020_ != 0) {
         int i1 = 0;
         int j1 = this.spr_u2020_;
         int a = 0;
         this.spr_u2509_ = -1;
         this.spr_u2023_ = 0;

         int k1;
         do {
            sprxkq ax;
            sprxkq sprxkqx = ax = (sprxkq)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i1);
            int axx = sprxkqx.spr_u203C_;
            int axxx = sprxkqx.spr_u201D_;
            int l = sprxkqx.spr_u2031_;
            a += ax.spr_u2026_;

            label56: {
               while (++i1 < j1) {
                  sprxkq axxxx;
                  if ((axxxx = (sprxkq)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i1)).spr_u203C_ != ax.spr_u203C_) {
                     k1 = l;
                     break label56;
                  }

                  if (axxxx.spr_u201D_ != ax.spr_u201D_) {
                     k1 = l;
                     break label56;
                  }

                  l += axxxx.spr_u2031_;
                  a += axxxx.spr_u2026_;
               }

               k1 = l;
            }

            if (k1 != 0 && axxx >= 0) {
               int l1 = axxx;
               long i2 = a * 512L;
               long j2 = l;
               axxx++;
               this.spr_u21AE__u252C_/* $VF was: spr↮┬ */(l1, axx, i2 - j2, 1);
            }

            if (axxx < 0) {
               axxx = 0;
            }

            if (i1 < j1 && ax.spr_u203C_ == ((sprxkq)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i1)).spr_u203C_) {
               if (((sprxkq)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i1)).spr_u201D_ > axxx) {
                  this.spr_u21AE__u252C_/* $VF was: spr↮┬ */(axxx, axx, a * 512L, ((sprxkq)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i1)).spr_u201D_ - axxx);
                  k1 = i1;
                  continue;
               }
            } else {
               if (a != 0 && axxx < this.spr_u2021_ - this.spr_u232D_) {
                  this.spr_u21AE__u252C_/* $VF was: spr↮┬ */(axxx, axx, a * 512L, (int)(this.spr_u2021_ - axxx - this.spr_u232D_));
               }

               a = 0;
            }

            k1 = i1;
         } while (k1 < j1);

         if (this.spr_u2023_ > 0) {
            this.spr_u2550__u252D_/* $VF was: spr═┭ */(this.spr_u2509_, this.spr_u2023_, this.spr_u2022_);
         }
      }
   }

   public void spr_u21AE__u252C_/* $VF was: spr↮┬ */(int i, int j, long k, int l) {
      int i1 = 0;
      int a;
      if ((a = (int)(k >> 9)) < 0) {
         a = -a;
      }

      int l1;
      label51: {
         if ((this.spr_u2327_.spr_u201D_ & 2) != 0) {
            if ((a &= 511) > 256) {
               a = 512 - a;
               l1 = j;
               break label51;
            }

            if (a == 256) {
               a = 255;
               l1 = j;
               break label51;
            }
         } else if (a >= 256) {
            a = 255;
         }

         l1 = j;
      }

      j = l1 + (int)this.spr_u250D_;
      i += (int)this.spr_u232D_;
      if (a != 0) {
         int ax = this.spr_u2023_;
         i1 = this.spr_u2023_ - 1;
         if (ax > 0 && this.spr_u2509_ == j && this.spr_u2022_[i1].spr_u203C_ + (this.spr_u2022_[i1].spr_u201D_ & 65535) == i && (this.spr_u2022_[i1].spr_u2031_ & 255) == a) {
            this.spr_u2022_[i1].spr_u201D_ = (this.spr_u2022_[i1].spr_u201D_ & 65535) + l;
            return;
         }

         sprmqq sprmqq;
         if (this.spr_u2509_ == j && ax < 32) {
            i1++;
            sprmqq = this;
         } else {
            if (ax > 0) {
               this.spr_u2550__u252D_/* $VF was: spr═┭ */(this.spr_u2509_, ax, this.spr_u2022_);
            }

            sprmqq = this;
            this.spr_u2023_ = 0;
            this.spr_u2509_ = j;
            boolean flag = false;
            i1 = 0;
         }

         sprmqq.spr_u2022_[i1].spr_u203C_ = (short)i;
         this.spr_u2022_[i1].spr_u201D_ = l;
         this.spr_u2022_[i1].spr_u2031_ = (byte)a;
         this.spr_u2023_++;
      }
   }

   public int spr_u2594__u252D_/* $VF was: spr▔┭ */(sprjsq sprjsq, Object object) {
      this.spr_u322B__u20E1__u252D_/* $VF was: spr㈫⃡┭ */();
      long a = sprjsq.spr_u201D_ << 2;
      long ax = sprjsq.spr_u203C_ << 2;
      this.spr_u201C_ = a;
      this.spr_u232C_ = ax;
      this.spr_u2590__u252D_/* $VF was: spr▐┭ */((int)(this.spr_u201C_ >> 8), (int)(this.spr_u232C_ >> 8));
      return 0;
   }

   public void spr_u2580__u252C_/* $VF was: spr▀┬ */(int i, long j, int k, long l, int i1) {
      long i3 = l - j;
      int j1 = (int)(j >> 8);
      int k1 = (int)(l >> 8);
      int l1 = (int)(j - (j1 << 8));
      int i2 = (int)(l - (k1 << 8));
      if (k == i1) {
         this.spr_uFEFF__u2014__u252C_/* $VF was: spr﻿—┬ */(k1, i);
      } else if (j1 == k1) {
         int k4 = i1 - k;
         this.spr_u2018_ += (l1 + i2) * k4;
         this.spr_u2501_ += k4;
      } else {
         long k2 = (256L - l1) * (i1 - k);
         long l2 = 256L;
         int j3 = 1;
         if (i3 < 0L) {
            k2 = l1 * (i1 - k);
            l2 = 0L;
            j3 = -1;
            i3 = -i3;
         }

         int j2 = (int)(k2 / i3);
         int a;
         if ((a = (int)(k2 % i3)) < 0) {
            int j5 = (int)i3;
            j2--;
            a += j5;
         }

         this.spr_u2018_ += (int)(l1 + l2) * j2;
         this.spr_u2501_ += j2;
         int j4;
         this.spr_uFEFF__u2014__u252C_/* $VF was: spr﻿—┬ */(j4 = j1 + j3, i);
         k += j2;
         if (j4 != k1) {
            int k3 = (int)((k2 = 256L * (i1 - k + j2)) / i3);
            int ax;
            if ((ax = (int)(k2 % i3)) < 0) {
               int l4 = (int)i3;
               k3--;
               ax += l4;
            }

            a -= (int)i3;

            for (int i5 = j4; i5 != k1; i5 = j4) {
               j2 = k3;
               if ((a += ax) >= 0) {
                  j2++;
                  a -= (int)i3;
               }

               this.spr_u2018_ += 256 * j2;
               this.spr_u2501_ += j2;
               k += j2;
               this.spr_uFEFF__u2014__u252C_/* $VF was: spr﻿—┬ */(j4 += j3, i);
            }
         }

         j2 = i1 - k;
         this.spr_u2018_ += (int)(i2 + 256L - l2) * j2;
         this.spr_u2501_ += j2;
      }
   }

   public void spr_u2523__u252D_/* $VF was: spr┣┭ */(sprjsq[] asprjsq) {
      asprjsq[4].spr_u201D_ = asprjsq[2].spr_u201D_;
      long a = asprjsq[1].spr_u201D_;
      long i = asprjsq[3].spr_u201D_ = (asprjsq[2].spr_u201D_ + a) / 2L;
      a = asprjsq[1].spr_u201D_ = (asprjsq[0].spr_u201D_ + a) / 2L;
      asprjsq[2].spr_u201D_ = (i + a) / 2L;
      asprjsq[4].spr_u203C_ = asprjsq[2].spr_u203C_;
      a = asprjsq[1].spr_u203C_;
      i = asprjsq[3].spr_u203C_ = (asprjsq[2].spr_u203C_ + a) / 2L;
      a = asprjsq[1].spr_u203C_ = (asprjsq[0].spr_u203C_ + a) / 2L;
      asprjsq[2].spr_u203C_ = (i + a) / 2L;
   }

   public void spr_u2513__u252C_/* $VF was: spr┓┬ */(sprjsq[] asprjsq) {
      asprjsq[6].spr_u201D_ = asprjsq[3].spr_u201D_;
      long a = asprjsq[1].spr_u201D_;
      long ax = asprjsq[2].spr_u201D_;
      long i;
      asprjsq[1].spr_u201D_ = i = (asprjsq[0].spr_u201D_ + a) / 2L;
      long j;
      asprjsq[5].spr_u201D_ = j = (asprjsq[3].spr_u201D_ + ax) / 2L;
      a = (a + ax) / 2L;
      long i1;
      asprjsq[2].spr_u201D_ = i1 = (i + a) / 2L;
      long k1;
      asprjsq[4].spr_u201D_ = k1 = (j + a) / 2L;
      asprjsq[3].spr_u201D_ = (i1 + k1) / 2L;
      asprjsq[6].spr_u203C_ = asprjsq[3].spr_u203C_;
      a = asprjsq[1].spr_u203C_;
      ax = asprjsq[2].spr_u203C_;
      asprjsq[1].spr_u203C_ = i = (asprjsq[0].spr_u203C_ + a) / 2L;
      asprjsq[5].spr_u203C_ = j = (asprjsq[3].spr_u203C_ + ax) / 2L;
      a = (a + ax) / 2L;
      long j1;
      asprjsq[2].spr_u203C_ = j1 = (i + a) / 2L;
      long l1;
      asprjsq[4].spr_u203C_ = l1 = (j + a) / 2L;
      asprjsq[3].spr_u203C_ = (j1 + l1) / 2L;
   }

   public int spr_u2585__u252D_/* $VF was: spr▅┭ */() {
      sprakq[] asprakq1 = new sprakq[40];
      boolean flag = true;
      sprakq[] asprakq = asprakq1;
      int i = 0;
      this.spr_u25A8__u252C_/* $VF was: spr▨┬ */();
      sprqkq a = this.spr_u2013_;
      if (this.spr_u2021_ > a.spr_u2031_ && this.spr_u232D_ < a.spr_u201D_ && this.spr_u2046_ > a.spr_u203C_ && this.spr_u250D_ < a.spr_u2026_) {
         if (this.spr_u232D_ < a.spr_u2031_) {
            this.spr_u232D_ = a.spr_u2031_;
         }

         if (this.spr_u250D_ < a.spr_u203C_) {
            this.spr_u250D_ = a.spr_u203C_;
         }

         if (this.spr_u2021_ > a.spr_u201D_) {
            this.spr_u2021_ = a.spr_u201D_;
         }

         if (this.spr_u2046_ > a.spr_u2026_) {
            this.spr_u2046_ = a.spr_u2026_;
         }

         this.spr_uFE3C_ = 32;
         this.spr_u2503_ = 16;
         int ax = 0;
         if (this.spr_u2021_ > 24L || this.spr_u2046_ > 24L) {
            ax++;
         }

         if (this.spr_u2021_ > 120L || this.spr_u2046_ > 120L) {
            ax++;
         }

         this.spr_uFE3C_ <<= ax;
         this.spr_u2503_ <<= ax;
         int axx;
         if ((axx = (int)((this.spr_u2046_ - this.spr_u250D_) / this.spr_u00AE_)) == 0) {
            axx = 1;
         }

         if (axx >= 39) {
            int b0 = 39;
         }

         this.spr_u222D_ = 0;
         long axxx = this.spr_u250D_;
         long j1 = this.spr_u2046_;
         int b1 = 1;

         int axxxx;
         for (int k2 = axxxx = 0; k2 < b1; k2 = axxxx) {
            long i1 = axxx + this.spr_u00AE_;
            if (axxxx == b1 - 1 || i1 > j1) {
               i1 = j1;
            }

            asprakq[0].spr_u201D_ = axxx;
            asprakq[0].spr_u2031_ = i1;
            int l2 = i = 0;

            while (l2 >= 0) {
               this.spr_u2020_ = 0;
               this.spr_u246B_ = 1;
               this.spr_u250D_ = asprakq[i].spr_u201D_;
               this.spr_u2046_ = asprakq[i].spr_u2031_;
               if (this.spr_u2594__u252C_/* $VF was: spr▔┬ */() == 0) {
                  i--;
                  this.spr_u2554__u252D_/* $VF was: spr╔┭ */(this.spr_u2030_);
                  l2 = i;
               } else {
                  long j2 = asprakq[i].spr_u201D_;
                  long l1 = asprakq[i].spr_u2031_;
                  long axxxxx;
                  if ((axxxxx = j2 + (asprakq[i].spr_u2031_ - j2 >> 1)) == j2) {
                     return 1;
                  }

                  if (j2 - l1 >= this.spr_u00AE_) {
                     this.spr_u222D_++;
                  }

                  asprakq[i + 1].spr_u201D_ = j2;
                  asprakq[i + 1].spr_u2031_ = axxxxx;
                  asprakq[i + 0].spr_u201D_ = axxxxx;
                  int i3 = i + 0;
                  i++;
                  asprakq[i3].spr_u2031_ = l1;
                  l2 = i;
               }
            }

            axxxx++;
            axxx = i1;
         }

         if (this.spr_u222D_ > 8 && this.spr_u00AE_ > 16) {
            this.spr_u00AE_ /= 2;
         }

         return 0;
      } else {
         return 0;
      }
   }

   public void spr_u258F__u252D_/* $VF was: spr▏┭ */(sprjsq[] asprjsq, int i) {
      asprjsq[i + 6].spr_u201D_ = asprjsq[i + 3].spr_u201D_;
      long a = asprjsq[i + 1].spr_u201D_;
      long ax = asprjsq[i + 2].spr_u201D_;
      long j;
      asprjsq[i + 1].spr_u201D_ = j = (asprjsq[i + 0].spr_u201D_ + a) / 2L;
      long k;
      asprjsq[i + 5].spr_u201D_ = k = (asprjsq[i + 3].spr_u201D_ + ax) / 2L;
      a = (a + ax) / 2L;
      long j1;
      asprjsq[i + 2].spr_u201D_ = j1 = (j + a) / 2L;
      long l1;
      asprjsq[i + 4].spr_u201D_ = l1 = (k + a) / 2L;
      asprjsq[i + 3].spr_u201D_ = (j1 + l1) / 2L;
      asprjsq[i + 6].spr_u203C_ = asprjsq[i + 3].spr_u203C_;
      a = asprjsq[i + 1].spr_u203C_;
      ax = asprjsq[i + 2].spr_u203C_;
      asprjsq[i + 1].spr_u203C_ = j = (asprjsq[i + 0].spr_u203C_ + a) / 2L;
      asprjsq[i + 5].spr_u203C_ = k = (asprjsq[i + 3].spr_u203C_ + ax) / 2L;
      a = (a + ax) / 2L;
      long k1;
      asprjsq[i + 2].spr_u203C_ = k1 = (j + a) / 2L;
      long i2;
      asprjsq[i + 4].spr_u203C_ = i2 = (k + a) / 2L;
      asprjsq[i + 3].spr_u203C_ = (k1 + i2) / 2L;
   }

      public int spr_u2046__u252C_(com.spire.presentation.packages.sprjsq arg0, com.spire.presentation.packages.sprjsq arg1, java.lang.Object arg2) {
      ((com.spire.presentation.packages.sprmqq)(this)).spr_u2504__u252C_((com.spire.presentation.packages.sprjsq)(arg0), (com.spire.presentation.packages.sprjsq)(arg1));
      return (int)(0);
   }


   public void spr_u322B__u20E1__u252D_/* $VF was: spr㈫⃡┭ */() {
      sprxkq sprxkq = new sprxkq();
      if (this.spr_u246B_ == 0 && (this.spr_u2018_ | this.spr_u2501_) != 0) {
         sprxkq.spr_u201D_ = (int)(this.spr_u21A1_ - this.spr_u232D_);
         sprxkq.spr_u203C_ = (int)(this.spr_u00A9_ - this.spr_u250D_);
         sprxkq.spr_u2031_ = this.spr_u2018_;
         sprxkq.spr_u2026_ = this.spr_u2501_;
         this.spr_u2020_++;
         this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprxkq, sprxkq);
      }
   }

   public void spr_u3181__u252D_/* $VF was: sprㆁ┭ */(long i, long j) {
      long i2 = 0L;
      int k = (int)(this.spr_u250C_ >> 8);
      int a = (int)(j >> 8);
      int i1 = (int)(this.spr_u232C_ - this.spr_u250C_);
      int j1 = (int)(j - (a << 8));
      long k1 = i - this.spr_u201C_;
      long l1 = j - this.spr_u232C_;
      int j4 = k;
      int k4 = a;
      if (k > a) {
         j4 = a;
         k4 = k;
      }

      if (j4 >= this.spr_u2046_ || k4 < this.spr_u250D_) {
         this.spr_u201C_ = i;
         this.spr_u232C_ = j;
         this.spr_u250C_ = a << 8;
      } else if (k == a) {
         this.spr_u2580__u252C_/* $VF was: spr▀┬ */(k, this.spr_u201C_, i1, i, j1);
         this.spr_u201C_ = i;
         this.spr_u232C_ = j;
         this.spr_u250C_ = a << 8;
      } else {
         int i4 = 1;
         long k2 = (256L - i1) * k1;
         long l2 = 256L;
         int b0 = 1;
         if (l1 < 0L) {
            k2 = i1 * k1;
            l2 = 0L;
            b0 = -1;
            l1 = -l1;
         }

         int i3 = (int)(k2 / l1);
         int ax;
         if ((ax = (int)(k2 % l1)) < 0) {
            int k5 = (int)l1;
            i3--;
            ax += k5;
         }

         i2 = this.spr_u201C_ + i3;
         this.spr_u2580__u252C_/* $VF was: spr▀┬ */(k, this.spr_u201C_, i1, i2, (int)l2);
         k += b0;
         this.spr_uFEFF__u2014__u252C_/* $VF was: spr﻿—┬ */((int)(i2 >> 8), k);
         if (k != a) {
            int l3 = (int)((k2 = 256L * k1) / l1);
            int axx;
            if ((axx = (int)(k2 % l1)) < 0) {
               int l4 = (int)l1;
               l3--;
               axx += l4;
            }

            ax -= (int)l1;

            for (int j5 = k; j5 != a; j5 = k) {
               i3 = l3;
               if ((ax += axx) >= 0) {
                  i3++;
                  ax -= (int)l1;
               }

               long j2;
               long i5 = j2 = i2 + i3;
               this.spr_u2580__u252C_/* $VF was: spr▀┬ */(k, i2, (int)(256L - l2), j2, (int)l2);
               i2 = i5;
               k += b0;
               this.spr_uFEFF__u2014__u252C_/* $VF was: spr﻿—┬ */((int)(i2 >> 8), k);
            }
         }

         this.spr_u2580__u252C_/* $VF was: spr▀┬ */(k, i2, (int)(256L - l2), i, j1);
         this.spr_u201C_ = i;
         this.spr_u232C_ = j;
         this.spr_u250C_ = a << 8;
      }
   }

   public void spr_u2590__u252D_/* $VF was: spr▐┭ */(int i, int j) {
      if (i < this.spr_u232D_) {
         i = (int)(this.spr_u232D_ - 1L);
      }

      this.spr_u2018_ = 0;
      this.spr_u2501_ = 0;
      this.spr_u21A1_ = i;
      this.spr_u00A9_ = j;
      this.spr_u250C_ = this.spr_u00A9_ << 8;
      this.spr_u246B_ = 0;
      this.spr_uFEFF__u2014__u252C_/* $VF was: spr﻿—┬ */(i, j);
   }

   public void spr_uFEFF__u2014__u252C_/* $VF was: spr﻿—┬ */(int i, int j) {
      int k;
      int l;
      int i1;
      int j1;
      label41: {
         l = 0;
         i1 = 1;
         k = j >= this.spr_u250D_ && j <= this.spr_u2046_ && i <= this.spr_u2021_ ? 0 : 1;
         if (k == 0) {
            if (i < this.spr_u232D_) {
               i = (int)(this.spr_u232D_ - 1L);
            }

            if (i != this.spr_u21A1_ || j != this.spr_u00A9_) {
               l = 1;
               j1 = k;
               break label41;
            }

            i1 = k;
         }

         j1 = k;
      }

      if (j1 != k || l != 0) {
         this.spr_u322B__u20E1__u252D_/* $VF was: spr㈫⃡┭ */();
      }

      if (i1 != 0) {
         this.spr_u2018_ = 0;
         this.spr_u2501_ = 0;
      }

      this.spr_u21A1_ = i;
      this.spr_u00A9_ = j;
   }

   public sprmqq() {
      this.spr_uFEFF__u2014_ = 1024;
      this.spr_u00AE_ = 128;
      sprjsq[] asprjsq1 = new sprjsq[97];
      boolean flag = true;
      this.spr_u00AC_ = asprjsq1;

      int a;
      for (int i2 = a = 0; i2 < 97; i2 = a) {
         sprjsq[] asprjsq = this.spr_u00AC_;
         int i1 = a;
         sprjsq sprjsq = new sprjsq();
         a++;
         asprjsq[i1] = sprjsq;
      }

      int[] aint = new int[32];
      boolean flag1 = true;
      this.spr_u00A7_ = aint;
      sprdtq[] asprdtq1 = new sprdtq[32];
      flag = true;
      this.spr_u2022_ = asprdtq1;

      for (int j = a = 0; j < 32; j = a) {
         sprdtq[] asprdtq = this.spr_u2022_;
         int j1 = a;
         sprdtq sprdtq = new sprdtq();
         a++;
         asprdtq[j1] = sprdtq;
      }

      spramq[] aspramq1 = new spramq[97];
      flag = true;
      this.spr_u00B6_ = aspramq1;

      for (int k = a = 0; k < 97; k = a) {
         spramq[] aspramq = this.spr_u00B6_;
         int k1 = a;
         spramq spramq = new spramq();
         a++;
         aspramq[k1] = spramq;
      }

      sprakq[] asprakq1 = new sprakq[16];
      flag = true;
      this.spr_u224C_ = asprakq1;

      for (int l = a = 0; l < 16; l = a) {
         sprakq[] asprakq = this.spr_u224C_;
         int l1 = a;
         sprakq sprakq = new sprakq();
         a++;
         asprakq[l1] = sprakq;
      }

      int[] aint1 = new int[256];
      boolean flag2 = true;
      this.spr_u224B_ = aint1;
      this.spr_u232B_ = new sprvsq();
      this.spr_u232B_.spr_u2026_ = new sprvoq(this);
      this.spr_u232B_.spr_u203C_ = new spriuq(this);
      this.spr_u232B_.spr_u2020_ = new sprzoq(this);
      this.spr_u232B_.spr_u2018_ = new sprlrq(this);
   }

      public int spr_u2021__u252C_(com.spire.presentation.packages.sprjsq arg0, com.spire.presentation.packages.sprjsq arg1, com.spire.presentation.packages.sprjsq arg2, java.lang.Object arg3) {
      ((com.spire.presentation.packages.sprmqq)(this)).spr_u254B__u252C_((com.spire.presentation.packages.sprjsq)(arg0), (com.spire.presentation.packages.sprjsq)(arg1), (com.spire.presentation.packages.sprjsq)(arg2));
      return (int)(0);
   }


   public void spr_u2504__u252C_/* $VF was: spr┄┬ */(sprjsq sprjsq, sprjsq sprjsq2) {
      int i1 = 0;
      long a;
      if ((a = (this.spr_u201C_ >> 2) + sprjsq.spr_u201D_ - (sprjsq.spr_u201D_ << 1)) < 0L) {
         a = -a;
      }

      long ax;
      if ((ax = (this.spr_u232C_ >> 2) + sprjsq.spr_u203C_ - (sprjsq.spr_u203C_ << 1)) < 0L) {
         ax = -ax;
      }

      if (a < ax) {
         a = ax;
      }

      int l = 1;

      for (long k5 = a = a / this.spr_uFE3C_; k5 > 0L; k5 = a) {
         l++;
         a >>= 2;
      }

      if (l <= 1) {
         long k3 = sprjsq.spr_u201D_ << 2;
         long i4 = sprjsq.spr_u203C_ << 2;
         long k4 = (this.spr_u201C_ + k3 + 2L * (sprjsq.spr_u201D_ << 2)) / 4L;
         long i5 = (this.spr_u232C_ + i4 + 2L * (sprjsq.spr_u203C_ << 2)) / 4L;
         this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(k4, i5);
         this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(k3, i4);
      } else {
         int i3 = 0;
         int[] aint = this.spr_u00A7_;
         int k = 0;
         aint[0] = l;
         this.spr_u00AC_[i3 + 0].spr_u201D_ = sprjsq.spr_u201D_ << 2;
         this.spr_u00AC_[i3 + 0].spr_u203C_ = sprjsq.spr_u203C_ << 2;
         this.spr_u00AC_[i3 + 1].spr_u201D_ = sprjsq.spr_u201D_ << 2;
         this.spr_u00AC_[i3 + 1].spr_u203C_ = sprjsq.spr_u203C_ << 2;
         this.spr_u00AC_[i3 + 2].spr_u201D_ = this.spr_u201C_;
         this.spr_u00AC_[i3 + 2].spr_u203C_ = this.spr_u232C_;
         int j5 = k;

         while (j5 >= 0) {
            if ((l = aint[k]) > 1) {
               long l3 = this.spr_u00AC_[i3 + 0].spr_u203C_;
               long j3 = this.spr_u00AC_[i3 + 0].spr_u203C_;
               long j4 = this.spr_u00AC_[i3 + 1].spr_u203C_;
               if (this.spr_u00AC_[i3 + 1].spr_u203C_ < j3) {
                  j3 = j4;
               }

               if (j4 > l3) {
                  l3 = j4;
               }

               this.spr_u232C_ = this.spr_u00AC_[i3 + 2].spr_u203C_;
               if (j4 < j3) {
                  j3 = j4;
               }

               if (j4 > l3) {
                  l3 = j4;
               }

               if ((int)(j3 >> 8) >= this.spr_u2046_ || (int)(l3 >> 8) < this.spr_u250D_) {
                  long l4 = this.spr_u00AC_[i3 + 0].spr_u201D_;
                  long axx = this.spr_u00AC_[i3 + 0].spr_u203C_;
                  long axxx = (this.spr_u201C_ + l4 + 2L * this.spr_u00AC_[i3 + 1].spr_u201D_) / 4L;
                  long axxxx = (this.spr_u232C_ + axx + 2L * this.spr_u00AC_[i3 + 1].spr_u203C_) / 4L;
                  this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(axxx, axxxx);
                  k--;
                  this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(l4, axx);
                  i3 -= 2;
                  return;
               }

               this.spr_u252F__u252C_/* $VF was: spr┯┬ */(this.spr_u00AC_, i3);
               k++;
               i3 += 2;
               aint[k] = aint[k - 1] = l - 1;
               j5 = k;
            } else {
               long axx = this.spr_u00AC_[i3 + 0].spr_u201D_;
               long axxx = this.spr_u00AC_[i3 + 0].spr_u203C_;
               long axxxx = (this.spr_u201C_ + axx + 2L * this.spr_u00AC_[i3 + 1].spr_u201D_) / 4L;
               long axxxxx = (this.spr_u232C_ + axxx + 2L * this.spr_u00AC_[i3 + 1].spr_u203C_) / 4L;
               this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(axxxx, axxxxx);
               k--;
               this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(axx, axxx);
               i3 -= 2;
               j5 = k;
            }
         }
      }
   }

   public void spr_u2550__u252D_/* $VF was: spr═┭ */(int i, int j, sprdtq[] asprdtq) {
      int a = 0;
      sprvea sprvea = this.spr_u2030_;
      int l = 0;
      a = -i * this.spr_u2510_.spr_u201D_;
      if (this.spr_u2510_.spr_u201D_ >= 0) {
         a += (this.spr_u2510_.spr_u203C_ - 1) * this.spr_u2510_.spr_u201D_;
      }

      for (int k1 = j; k1 > 0; l++) {
         int ax = asprdtq[l].spr_u2031_;
         int axx;
         if (asprdtq[l].spr_u2031_ != 0) {
            for (int j1 = axx = 0; j1 < (asprdtq[l].spr_u201D_ & 65535); j1 = axx) {
               int l1 = asprdtq[l].spr_u203C_ + axx;
               axx++;
               this.spr_u2030_.spr_u252C__u00AE_/* $VF was: spr┬® */(l1, i, ax & 255);
            }
         }

         k1 = --j;
      }
   }

   public void spr_u25A8__u252C_/* $VF was: spr▨┬ */() {
      int i = 0;
      int a = this.spr_u2327_.spr_u2020_;
      if (this.spr_u2327_.spr_u2020_ <= 0) {
         this.spr_u232D_ = this.spr_u2021_ = 0L;
         this.spr_u250D_ = this.spr_u2046_ = 0L;
      } else {
         this.spr_u232D_ = this.spr_u2021_ = this.spr_u2327_.spr_u203C_[i].spr_u201D_;
         long i1 = this.spr_u2327_.spr_u203C_[i].spr_u203C_;
         i++;
         this.spr_u250D_ = this.spr_u2046_ = i1;

         for (int l = i; l < a; l = ++i) {
            long ax = this.spr_u2327_.spr_u203C_[i].spr_u201D_;
            long k = this.spr_u2327_.spr_u203C_[i].spr_u203C_;
            if (ax < this.spr_u232D_) {
               this.spr_u232D_ = ax;
            }

            if (ax > this.spr_u2021_) {
               this.spr_u2021_ = ax;
            }

            if (k < this.spr_u250D_) {
               this.spr_u250D_ = k;
            }

            if (k > this.spr_u2046_) {
               this.spr_u2046_ = k;
            }
         }

         this.spr_u232D_ >>= 6;
         this.spr_u250D_ >>= 6;
         this.spr_u2021_ = this.spr_u2021_ + 63L >> 6;
         this.spr_u2046_ = this.spr_u2046_ + 63L >> 6;
      }
   }

   public int spr_u2594__u252C_/* $VF was: spr▔┬ */() {
      int a = 0;
      a = this.spr_u2327_.spr_u25A1__u252C_/* $VF was: spr□┬ */(this.spr_u232B_, this);
      this.spr_u322B__u20E1__u252D_/* $VF was: spr㈫⃡┭ */();
      return a;
   }

   public void spr_u254B__u252C_/* $VF was: spr╋┬ */(sprjsq sprjsq, sprjsq sprjsq2, sprjsq sprjsq3) {
      int k1 = 0;
      long a;
      if ((a = (this.spr_u201C_ >> 2) + sprjsq.spr_u201D_ - (sprjsq.spr_u201D_ << 1)) < 0L) {
         a = -a;
      }

      long ax;
      if ((ax = (this.spr_u232C_ >> 2) + sprjsq.spr_u203C_ - (sprjsq.spr_u203C_ << 1)) < 0L) {
         ax = -ax;
      }

      if (a < ax) {
         a = ax;
      }

      long k = a;
      if ((a = (this.spr_u201C_ >> 2) + sprjsq.spr_u201D_ - 3L * (sprjsq.spr_u201D_ + sprjsq.spr_u201D_)) < 0L) {
         a = -a;
      }

      if ((ax = (this.spr_u232C_ >> 2) + sprjsq.spr_u203C_ - 3L * (sprjsq.spr_u201D_ + sprjsq.spr_u203C_)) < 0L) {
         ax = -ax;
      }

      if (a < ax) {
         a = ax;
      }

      long l = a;
      int j1 = 1;
      k /= this.spr_u2503_;
      l /= this.spr_uFE3C_;

      for (long l5 = k; l5 > 0L || l > 0L; l5 = k) {
         k >>= 2;
         j1++;
         l >>= 3;
      }

      if (j1 <= 1) {
         long l3 = sprjsq.spr_u201D_ << 2;
         long j4 = sprjsq.spr_u203C_ << 2;
         long l4 = (this.spr_u201C_ + l3 + 3L * (sprjsq.spr_u201D_ + sprjsq.spr_u201D_ << 2)) / 8L;
         long j5 = (this.spr_u232C_ + j4 + 3L * (sprjsq.spr_u203C_ + sprjsq.spr_u203C_ << 2)) / 8L;
         this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(l4, j5);
         this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(l3, j4);
      } else {
         this.spr_u00AC_[0].spr_u201D_ = sprjsq.spr_u201D_ << 2;
         this.spr_u00AC_[0].spr_u203C_ = sprjsq.spr_u203C_ << 2;
         this.spr_u00AC_[1].spr_u201D_ = sprjsq.spr_u201D_ << 2;
         this.spr_u00AC_[1].spr_u203C_ = sprjsq.spr_u203C_ << 2;
         this.spr_u00AC_[2].spr_u201D_ = sprjsq.spr_u201D_ << 2;
         this.spr_u00AC_[2].spr_u203C_ = sprjsq.spr_u203C_ << 2;
         this.spr_u00AC_[3].spr_u201D_ = this.spr_u201C_;
         this.spr_u00AC_[3].spr_u203C_ = this.spr_u232C_;
         int[] aint = this.spr_u00A7_;
         int i1;
         int k5 = i1 = 0;
         aint[0] = j1;

         while (k5 >= 0) {
            if ((j1 = aint[i1]) > 1) {
               long i4 = this.spr_u00AC_[k1 + 0].spr_u203C_;
               long k3 = this.spr_u00AC_[k1 + 0].spr_u203C_;
               long k4 = this.spr_u00AC_[k1 + 1].spr_u203C_;
               if (this.spr_u00AC_[k1 + 1].spr_u203C_ < k3) {
                  k3 = k4;
               }

               if (k4 > i4) {
                  i4 = k4;
               }

               k4 = this.spr_u00AC_[k1 + 2].spr_u203C_;
               if (this.spr_u00AC_[k1 + 2].spr_u203C_ < k3) {
                  k3 = k4;
               }

               if (k4 > i4) {
                  i4 = k4;
               }

               k4 = this.spr_u00AC_[k1 + 3].spr_u203C_;
               if (this.spr_u00AC_[k1 + 3].spr_u203C_ < k3) {
                  k3 = k4;
               }

               if (k4 > i4) {
                  i4 = k4;
               }

               if ((int)(k3 >> 8) >= this.spr_u2046_ || (int)(i4 >> 8) < 0) {
                  long i5 = this.spr_u00AC_[k1 + 0].spr_u201D_;
                  long axx = this.spr_u00AC_[k1 + 0].spr_u203C_;
                  long axxx = (this.spr_u201C_ + i5 + 2L * this.spr_u00AC_[k1 + 1].spr_u201D_) / 4L;
                  long axxxx = (this.spr_u232C_ + axx + 2L * this.spr_u00AC_[k1 + 1].spr_u203C_) / 4L;
                  this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(axxx, axxxx);
                  i1--;
                  this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(i5, axx);
                  k1 -= 2;
                  return;
               }

               this.spr_u258F__u252D_/* $VF was: spr▏┭ */(this.spr_u00AC_, k1);
               i1++;
               k1 += 3;
               aint[i1] = aint[i1 - 1] = j1 - 1;
               k5 = i1;
            } else {
               long axx = this.spr_u00AC_[k1 + 0].spr_u201D_;
               long axxx = this.spr_u00AC_[k1 + 0].spr_u203C_;
               long axxxx = (this.spr_u201C_ + axx + 3L * (this.spr_u00AC_[k1 + 1].spr_u201D_ + this.spr_u00AC_[k1 + 2].spr_u201D_)) / 8L;
               long axxxxx = (this.spr_u232C_ + axxx + 3L * (this.spr_u00AC_[k1 + 1].spr_u203C_ + this.spr_u00AC_[k1 + 2].spr_u203C_)) / 8L;
               this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(axxxx, axxxxx);
               i1--;
               this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(axx, axxx);
               k1 -= 3;
               k5 = i1;
            }
         }
      }
   }

   public int spr_u2579__u252C_/* $VF was: spr╹┬ */(sprjsq sprjsq, Object object) {
      this.spr_u3181__u252D_/* $VF was: sprㆁ┭ */(sprjsq.spr_u201D_ << 2, sprjsq.spr_u203C_ << 2);
      return 0;
   }
}
