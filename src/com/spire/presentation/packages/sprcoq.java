package com.spire.presentation.packages;

public class sprcoq extends sprboq {
   public int spr_u2543__u252D_/* $VF was: spr╃┭ */(sprupq sprupq, sprjsq sprjsq, int i, int j) {
      int k = 0;
      sprxrq sprxrq = null;
      sprqkq sprqkq = new sprqkq();
      sprntq sprntq = new sprntq();
      sprxrq = sprupq.spr_u2031_;
      if (sprjsq != null) {
         sprxrq.spr_u25A0__u252D_/* $VF was: spr■┭ */(sprjsq.spr_u201D_, sprjsq.spr_u203C_);
      }

      sprxrq.spr_u2546__u252D_/* $VF was: spr╆┭ */(sprqkq);
      sprqkq.spr_u2031_ = sprsnq.spr_u222D__u252C_/* $VF was: spr∭┬ */(sprqkq.spr_u2031_);
      sprqkq.spr_u203C_ = sprsnq.spr_u222D__u252C_/* $VF was: spr∭┬ */(sprqkq.spr_u203C_);
      sprqkq.spr_u201D_ = sprsnq.spr_u2510__u252C_/* $VF was: spr┐┬ */(sprqkq.spr_u201D_);
      sprqkq.spr_u2026_ = sprsnq.spr_u2510__u252C_/* $VF was: spr┐┬ */(sprqkq.spr_u2026_);
      long a = sprqkq.spr_u201D_ - sprqkq.spr_u2031_ >> 6;
      long ax = sprqkq.spr_u2026_ - sprqkq.spr_u203C_ >> 6;
      sprqjq axx = sprupq.spr_u2026_;
      if ((sprupq.spr_u201C_ & 4294967295L & 1L) != 0L) {
         sprupq.spr_u201C_ = sprupq.spr_u201C_ & 4294967295L & -2L;
      }

      long j1 = a;
      if (i != 0) {
         j1 = sprsnq.spr_u2587__u252D_/* $VF was: spr▇┭ */(a = (a & 4294967295L) * i, 4L);
      }

      if (j != 0) {
         ax = (ax & 4294967295L) * (j & 4294967295L);
      }

      axx = new sprqjq();
      axx.spr_u2031_ = (char)sprwlq.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      axx.spr_u2018_ = 256;
      axx.spr_u2026_ = (int)(a & 4294967295L);
      axx.spr_u203C_ = (int)(ax & 4294967295L);
      axx.spr_u201D_ = (int)(j1 & 4294967295L);
      sprupq.spr_u201C_ |= 1L;
      sprxrq.spr_u25A0__u252D_/* $VF was: spr■┭ */(-sprqkq.spr_u2031_, -sprqkq.spr_u203C_);
      sprntq.spr_u2026_ = sprupq.spr_u203C_;
      sprntq.spr_u2018_ = axx;
      sprntq.spr_u201D_ = sprxrq;
      sprntq.spr_u203C_ = 1;
      sprntq.spr_u2018_.spr_u00B6_ = (int)(sprqkq.spr_u2031_ >> 6);
      sprntq.spr_u2018_.spr_u201C_ = (int)(sprqkq.spr_u203C_ >> 6);
      if (i != 0) {
         int l1 = 0;

         int axxx;
         for (int j4 = axxx = 0; j4 < sprxrq.spr_u2020_; j4 = axxx) {
            sprjsq sprjsqx = sprxrq.spr_u203C_[l1];
            axxx++;
            sprjsqx.spr_u201D_ = sprxrq.spr_u203C_[l1].spr_u201D_ * i;
            l1++;
         }
      }

      if (j != 0) {
         int k2 = 0;

         int j2;
         for (int k3 = j2 = 0; k3 < sprxrq.spr_u2020_; k3 = j2) {
            sprjsq sprjsqx = sprxrq.spr_u203C_[k2];
            j2++;
            sprjsqx.spr_u203C_ = sprxrq.spr_u203C_[k2].spr_u203C_ * j;
            k2++;
         }
      }

      sprmqq sprmqq = new sprmqq();
      sprmqq.spr_u2327_ = sprxrq;
      k = sprmqq.spr_u2339__u252C_/* $VF was: spr⌹┬ */(sprntq);
      if (i != 0) {
         int i2 = 0;

         int l2;
         for (int l3 = l2 = 0; l3 < sprxrq.spr_u2020_; l3 = l2) {
            sprjsq sprjsqx = sprxrq.spr_u203C_[i2];
            l2++;
            sprjsqx.spr_u201D_ = sprxrq.spr_u203C_[i2].spr_u201D_ / i;
            i2++;
         }
      }

      if (j != 0) {
         int j3 = 0;

         int i3;
         for (int i4 = i3 = 0; i4 < sprxrq.spr_u2020_; i4 = i3) {
            sprjsq sprjsqx = sprxrq.spr_u203C_[j3];
            i3++;
            sprjsqx.spr_u203C_ = sprxrq.spr_u203C_[j3].spr_u203C_ / j;
            j3++;
         }
      }

      sprxrq.spr_u25A0__u252D_/* $VF was: spr■┭ */(sprqkq.spr_u2031_, sprqkq.spr_u203C_);
      if (k != 0) {
         if (sprxrq != null && sprjsq != null) {
            sprxrq.spr_u25A0__u252D_/* $VF was: spr■┭ */(-sprjsq.spr_u201D_, -sprjsq.spr_u203C_);
         }

         return k;
      } else {
         sprupq.spr_u2026_ = axx;
         if (sprxrq != null && sprjsq != null) {
            sprxrq.spr_u25A0__u252D_/* $VF was: spr■┭ */(-sprjsq.spr_u201D_, -sprjsq.spr_u203C_);
         }

         return k;
      }
   }
}
