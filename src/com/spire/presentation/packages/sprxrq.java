package com.spire.presentation.packages;

public class sprxrq {
   public char[] spr_u2018_;
   public short spr_u2020_;
   public short[] spr_u2026_;
   public sprjsq[] spr_u203C_;
   public int spr_u201D_;
   public short spr_u2031_;

   public void spr_u2546__u252D_/* $VF was: spr╆┭ */(sprqkq sprqkq) {
      int i1 = 0;
      int j1 = 0;
      if (sprqkq != null) {
         long i;
         long j;
         long k;
         long l;
         sprqkq sprqkqx;
         if (this.spr_u2020_ == 0) {
            i = 0L;
            j = 0L;
            k = 0L;
            l = 0L;
            sprqkqx = sprqkq;
         } else {
            i1 = 0;
            int short1 = this.spr_u2020_;
            k = this.spr_u203C_[i1].spr_u201D_;
            i = this.spr_u203C_[i1].spr_u201D_;
            long j2 = this.spr_u203C_[i1].spr_u203C_;
            i1++;
            l = j2;
            j = j2;

            for (int i2 = i1; i2 < short1; i2 = ++i1) {
               long a = this.spr_u203C_[i1].spr_u201D_;
               if (this.spr_u203C_[i1].spr_u201D_ < i) {
                  i = a;
               }

               if (a > k) {
                  k = a;
               }

               long ax = this.spr_u203C_[i1].spr_u203C_;
               if (this.spr_u203C_[i1].spr_u203C_ < j) {
                  j = ax;
               }

               if (ax > l) {
                  l = ax;
               }
            }

            sprqkqx = sprqkq;
         }

         sprqkqx.spr_u2031_ = i;
         sprqkq.spr_u201D_ = k;
         sprqkq.spr_u203C_ = j;
         sprqkq.spr_u2026_ = l;
      }
   }

   public int spr_u25A1__u252C_/* $VF was: spr□┬ */(sprvsq sprvsq, Object object) {
      new sprjsq();
      sprjsq sprjsq = new sprjsq();
      new sprjsq();
      int i = 0;
      int j = 0;
      int k = 0;
      int a = sprvsq.spr_u201D_;
      long i2 = sprvsq.spr_u2031_;
      long j1 = 0L;

      int ax;
      for (int l2 = ax = 0; l2 < this.spr_u2031_; l2 = ax) {
         short axx;
         i = axx = this.spr_u2026_[ax];
         sprjsq axxx = this.spr_u203C_[i];
         sprjsq axxxx = this.spr_u203C_[(int)j1];
         sprjsq axxxxx = this.spr_u203C_[axx];
         sprjsq.spr_u201D_ = axxxx.spr_u201D_;
         sprjsq.spr_u203C_ = axxxx.spr_u203C_;
         j = (int)(j1 & 4294967295L);
         k = (int)(j1 & 4294967295L);
         int axxxxxx;
         if ((axxxxxx = this.spr_u2018_[k] & 3) == spraqq.spr_u2019_.spr_u2540_/* $VF was: spr╀ */()) {
            return spruoq.spr_u2502_.spr_u2540_/* $VF was: spr╀ */();
         }

         if (axxxxxx == spraqq.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()) {
            if ((this.spr_u2018_[axx] & 3) == spraqq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) {
               i--;
               axxxx = axxxxx;
            } else {
               axxxx.spr_u201D_ = (axxxx.spr_u201D_ + axxxxx.spr_u201D_) / 2L;
               axxxx.spr_u203C_ = (axxxx.spr_u203C_ + axxxxx.spr_u203C_) / 2L;
            }

            j--;
            k--;
         }

         int axxxxxxx;
         if ((axxxxxxx = sprvsq.spr_u2026_.spr_u252D__u252C_/* $VF was: spr┭┬ */(axxxx, object)) != 0) {
            return axxxxxxx;
         }

         while (j < i) {
            k++;
            j++;
            switch (this.spr_u2018_[k] & 3) {
               case 0:

                  sprjsq.spr_u201D_ = this.spr_u203C_[j].spr_u201D_;
                  sprjsq.spr_u203C_ = this.spr_u203C_[j].spr_u203C_;

                  label80:
                  while (true) {
                     for (int j2 = j; j2 < i; j2 = j) {
                        sprjsq sprjsqx = new sprjsq();
                        j++;
                        sprjsq sprjsqxxxxxx = new sprjsq();
                        axxxxxx = this.spr_u2018_[++k] & 3;
                        sprjsqx.spr_u201D_ = this.spr_u203C_[j].spr_u201D_;
                        sprjsqx.spr_u203C_ = this.spr_u203C_[j].spr_u203C_;
                        if (axxxxxx == spraqq.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) {
                           if ((axxxxxxx = sprvsq.spr_u2020_.spr_u222F__u252C_/* $VF was: spr∯┬ */(sprjsq, sprjsqx, object)) != 0) {
                              return axxxxxxx;
                           }
                           continue label80;
                        }

                        if (axxxxxx != spraqq.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()) {
                           return spruoq.spr_u2502_.spr_u2540_/* $VF was: spr╀ */();
                        }

                        sprjsqxxxxxx.spr_u201D_ = (sprjsq.spr_u201D_ + sprjsqx.spr_u201D_) / 2L;
                        sprjsqxxxxxx.spr_u203C_ = (sprjsq.spr_u203C_ + sprjsqx.spr_u203C_) / 2L;
                        if ((axxxxxxx = sprvsq.spr_u2020_.spr_u222F__u252C_/* $VF was: spr∯┬ */(sprjsq, sprjsqxxxxxx, object)) != 0) {
                           return axxxxxxx;
                        }

                        sprjsq = sprjsqx;
                     }

                     if ((axxxxxxx = sprvsq.spr_u2020_.spr_u222F__u252C_/* $VF was: spr∯┬ */(sprjsq, axxxx, object)) != 0) {
                        return axxxxxxx;
                     }

                     j1 = (axx & 4294967295L) + 1L;
                     return 0;
                  }
               case 1:
                  sprjsq sprjsqxxxx = new sprjsq();
                  sprjsqxxxx.spr_u201D_ = this.spr_u203C_[j].spr_u201D_;
                  sprjsqxxxx.spr_u203C_ = this.spr_u203C_[j].spr_u203C_;
                  if ((axxxxxxx = sprvsq.spr_u203C_.spr_u252D__u252C_/* $VF was: spr┭┬ */(sprjsqxxxx, object)) != 0) {
                     return axxxxxxx;
                  }
                  break;
               default:
                  sprjsq sprjsqx = new sprjsq();
                  sprjsq sprjsqxx = new sprjsq();
                  if (j + 1 > i || (this.spr_u2018_[k + 1] & 3) != spraqq.spr_u2019_.spr_u2540_/* $VF was: spr╀ */()) {
                     return spruoq.spr_u2502_.spr_u2540_/* $VF was: spr╀ */();
                  }

                  j += 2;
                  k += 2;
                  sprjsqx.spr_u201D_ = this.spr_u203C_[j - 2].spr_u201D_;
                  sprjsqx.spr_u203C_ = this.spr_u203C_[j - 2].spr_u203C_;
                  sprjsqxx.spr_u201D_ = this.spr_u203C_[j - 1].spr_u201D_;
                  sprjsqxx.spr_u203C_ = this.spr_u203C_[j - 1].spr_u203C_;
                  if (j > i) {
                     if ((axxxxxxx = sprvsq.spr_u2018_.spr_u252D__u252D_/* $VF was: spr┭┭ */(sprjsqx, sprjsqxx, axxxx, object)) != 0) {
                        return axxxxxxx;
                     }

                     j1 = (axx & 4294967295L) + 1L;
                     return 0;
                  }

                  sprjsq axxxxxxxx = new sprjsq();
                  axxxxxxxx.spr_u201D_ = this.spr_u203C_[j].spr_u201D_;
                  axxxxxxxx.spr_u203C_ = this.spr_u203C_[j].spr_u203C_;
                  if ((axxxxxxx = sprvsq.spr_u2018_.spr_u252D__u252D_/* $VF was: spr┭┭ */(sprjsqx, sprjsqxx, axxxxxxxx, object)) != 0) {
                     return axxxxxxx;
                  }
            }
         }

         if ((axxxxxxx = sprvsq.spr_u203C_.spr_u252D__u252C_/* $VF was: spr┭┬ */(axxxx, object)) != 0) {
            return axxxxxxx;
         }

         long k2 = axx & 4294967295L;
         ax++;
         j1 = k2 + 1L;
      }

      return 0;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = (2 ^ 5) << 3;
      int i2 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u25A0__u252D_/* $VF was: spr■┭ */(long i, long j) {
      int l = 0;

      int a;
      for (int i1 = a = 0; (i1 & 65535) < this.spr_u2020_; i1 = ++a) {
         this.spr_u203C_[l].spr_u201D_ += i;
         sprjsq sprjsq = this.spr_u203C_[l];
         long j1 = this.spr_u203C_[l].spr_u203C_;
         l++;
         sprjsq.spr_u203C_ = j1 + j;
      }
   }

   public void spr_u203B__u252C_/* $VF was: spr※┬ */(sprfsq sprfsq) {
      int a = 0;
      int ax = this.spr_u2020_;
      if (sprfsq != null) {
         for (int j = a; j < ax; j = a) {
            this.spr_u203C_[a++].spr_u2589__u252C_/* $VF was: spr▉┬ */(sprfsq);
         }
      }
   }
}
