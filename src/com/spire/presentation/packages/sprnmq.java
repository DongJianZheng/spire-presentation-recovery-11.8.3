package com.spire.presentation.packages;

public class sprnmq extends sprfmq {
   private sprtar spr_u2018_;
   private sprxsq spr_u2020_;
   private sprovq spr_u2026_;
   private Object spr_u203C_;
   @Deprecated
   private sprqpq spr_u201D_;
   private Object spr_u2031_ = new Object();

   @Override
   public double spr_u215E__u00A9_/* $VF was: spr⅞© */() {
      return this.spr_u2020_.spr_u2539__u252E_/* $VF was: spr┹┮ */() != null
         ? this.spr_u2020_.spr_u2539__u252E_/* $VF was: spr┹┮ */().spr_u2519__u252D_/* $VF was: spr┙┭ */()
         : this.spr_u2526__u00AE_/* $VF was: spr┦® */();
   }

   @Override
   public long spr_u2158__u00AE_/* $VF was: spr⅘® */() {
      return this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */() == null ? 1000L : this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u2505__u2507_/* $VF was: spr┅┇ */();
   }

   @Override
   public int spr_u2506__u252E_/* $VF was: spr┆┮ */(sprver sprver) {
      sprdfr a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class)) != null ? a.spr_u2540_/* $VF was: spr╀ */() : sprver.hashCode();
   }

   @Override
   public double spr_u2247__u00AE_/* $VF was: spr≇® */() {
      return this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */() != null ? this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */() : 0.0;
   }

   @Override
   public double spr_u2446__u00AE_/* $VF was: spr⑆® */(sprver sprver) {
      sprdfr a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class)) != null) {
         if (this.spr_u2020_.spr_u250C__u252E_/* $VF was: spr┌┮ */().spr_u2509__u252E_/* $VF was: spr┉┮ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1) {
            return this.spr_u2020_.spr_u250C__u252E_/* $VF was: spr┌┮ */().spr_u2509__u252E_/* $VF was: spr┉┮ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_ & 65535;
         } else {
            return a.spr_u2540_/* $VF was: spr╀ */() <= this.spr_u2020_.spr_u250C__u252E_/* $VF was: spr┌┮ */().spr_u2509__u252E_/* $VF was: spr┉┮ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1
               ? this.spr_u2020_.spr_u250C__u252E_/* $VF was: spr┌┮ */().spr_u2509__u252E_/* $VF was: spr┉┮ */().spr_u2534_/* $VF was: spr┴ */(a.spr_u2540_/* $VF was: spr╀ */()).spr_u201D_ & 65535
               : this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u2591__u252D_/* $VF was: spr░┭ */() & 65535;
         }
      } else {
         return super.spr_u2446__u00AE_/* $VF was: spr⑆® */(sprver);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public sprtar spr_u2476__u00AE_/* $VF was: spr⑶® */() {
      sprnmq sprnmq;
      if (this.spr_u2018_ == null) {
         Object object = this.spr_u2031_;
         synchronized (this.spr_u2031_) {
            label25: {
               if (this.spr_u2018_ == null) {
                  if (this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */() != null) {
                     sprnmq = (sprnmq)object;
                     this.spr_u2018_ = new sprtar(
                        this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u2527__u2524_/* $VF was: spr┧┤ */(),
                        this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u250E__u2524_/* $VF was: spr┎┤ */(),
                        this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u2544__u251C_/* $VF was: spr╄├ */(),
                        this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_uFEFF__u2014__u2524_/* $VF was: spr﻿—┤ */()
                     );
                     break label25;
                  }

                  this.spr_u2018_ = new sprtar(0.0, 0.0, 0.0, 0.0);
               }

               sprnmq = (sprnmq)object;
            }

            // $VF: monitorexit
         }

         sprnmq = this;
      } else {
         sprnmq = this;
      }

      return sprnmq.spr_u2018_;
   }

   @Override
   public void spr_u2521__u00AE_/* $VF was: spr┡® */(double d0) {
      if (this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */() != null) {
         this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u2327__u252C_/* $VF was: spr⌧┬ */((short)d0);
         super.spr_u2521__u00AE_/* $VF was: spr┡® */((short)d0);
      }
   }

   @Override
   public double spr_u2154__u00AE_/* $VF was: spr⅔® */() {
      return this.spr_u2020_.spr_u2539__u252E_/* $VF was: spr┹┮ */() != null
         ? this.spr_u2020_.spr_u2539__u252E_/* $VF was: spr┹┮ */().spr_u251E__u252E_/* $VF was: spr┞┮ */()
         : this.spr_u2526__u00AE_/* $VF was: spr┦® */();
   }

   @Override
   public double spr_u258F__u00AE_/* $VF was: spr▏® */() {
      return this.spr_u2020_.spr_u2539__u252E_/* $VF was: spr┹┮ */() != null
         ? this.spr_u2020_.spr_u2539__u252E_/* $VF was: spr┹┮ */().spr_u2328__u252E_/* $VF was: spr⌨┮ */()
         : this.spr_u25A9__u00AE_/* $VF was: spr▩® */();
   }

   public sprnmq(sprxsq sprxsq) {
      this.spr_u203C_ = new Object();
      this.spr_u2020_ = sprxsq;
      sprqpq[] a;
      if (sprxsq != null
         && sprxsq.spr_u233A__u252D_/* $VF was: spr⌺┭ */() != null
         && (a = sprxsq.spr_u233A__u252D_/* $VF was: spr⌺┭ */().spr_u257F__u252C_/* $VF was: spr╿┬ */(3, 1)) != null
         && a.length > 0) {
         this.spr_u201D_ = a[0];
      }
   }

   @Override
   public double spr_u2526__u00AE_/* $VF was: spr┦® */() {
      return this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */() != null ? this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u258F__u00AC_/* $VF was: spr▏¬ */() : 0.0;
   }

   @Override
   public void spr_u2154__u00A9_/* $VF was: spr⅔© */(long i) {
      if (this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */() != null) {
         this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u322E__u20DE__u252D_/* $VF was: spr㈮⃞┭ */(i);
      }
   }

   @Override
   public sprovq spr_u222E__u00AE_/* $VF was: spr∮® */() {
      sprnmq sprnmq;
      if (this.spr_u2026_ == null) {
         synchronized (this.spr_u203C_) {
            if (this.spr_u2026_ == null) {
               double[] adouble = new double[6];
               boolean flag = true;
               adouble[0] = 1.0 / (this.spr_u2158__u00AE_/* $VF was: spr⅘® */() & 4294967295L);
               adouble[1] = 0.0;
               adouble[2] = 0.0;
               adouble[3] = 1.0 / (this.spr_u2158__u00AE_/* $VF was: spr⅘® */() & 4294967295L);
               adouble[4] = 0.0;
               adouble[5] = 0.0;
               this.spr_u2026_ = new sprovq(adouble);
            }
         }

         sprnmq = this;
      } else {
         sprnmq = this;
      }

      return sprnmq.spr_u2026_;
   }

   @Override
   public double spr_u2529__u00AE_(com.spire.presentation.packages.sprver arg0, com.spire.presentation.packages.sprver arg1) {
      com.spire.presentation.packages.sprlkq recoveredValue0 = ((com.spire.presentation.packages.sprfmq)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprlkq)(recoveredValue0)).size();
      if (recoveredValue1 <= 0) {
         com.spire.presentation.packages.sprxsq recoveredValue2 = ((com.spire.presentation.packages.sprnmq)(this)).spr_u2020_;
         com.spire.presentation.packages.sprwnq recoveredValue3 = ((com.spire.presentation.packages.sprxsq)(recoveredValue2)).spr_u2520__u252E_();
         if (recoveredValue3 == null) {
            return (double)(0.0D);
         } else {
            com.spire.presentation.packages.sprxsq recoveredValue4 = ((com.spire.presentation.packages.sprnmq)(this)).spr_u2020_;
            com.spire.presentation.packages.sprwnq recoveredValue5 = ((com.spire.presentation.packages.sprxsq)(recoveredValue4)).spr_u2520__u252E_();
            com.spire.presentation.packages.sprnmq recoveredValue6 = ((com.spire.presentation.packages.sprwnq)(recoveredValue5)).spr_u246B__u00AE_();
            com.spire.presentation.packages.sprlkq recoveredValue7 = ((com.spire.presentation.packages.sprfmq)(recoveredValue6)).spr_u203C_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprlkq)(recoveredValue7)).size();
            if (recoveredValue8 <= 0) {
               return (double)(0.0D);
            } else {
               com.spire.presentation.packages.sprxsq recoveredValue9 = ((com.spire.presentation.packages.sprnmq)(this)).spr_u2020_;
               com.spire.presentation.packages.sprwnq recoveredValue10 = ((com.spire.presentation.packages.sprxsq)(recoveredValue9)).spr_u2520__u252E_();
               com.spire.presentation.packages.sprnmq recoveredValue11 = ((com.spire.presentation.packages.sprwnq)(recoveredValue10)).spr_u246B__u00AE_();
               double recoveredValue12 = ((com.spire.presentation.packages.sprnmq)(recoveredValue11)).spr_u2529__u00AE_((com.spire.presentation.packages.sprver)(arg0), (com.spire.presentation.packages.sprver)(arg1));
               return (double)(recoveredValue12);
            }
         }
      } else {
         double recoveredValue13 = super.spr_u2529__u00AE_((com.spire.presentation.packages.sprver)(arg0), (com.spire.presentation.packages.sprver)(arg1));
         return (double)(recoveredValue13);
      }
   }

   @Deprecated
   public double spr_u2153__u252D_/* $VF was: spr⅓┭ */(char i) {
      if (this.spr_u201D_ != null && i != 0) {
         int a = this.spr_u201D_.spr_u232D__u252D_/* $VF was: spr⌭┭ */((char)i);
         return (double)(this.spr_u2020_.spr_u250C__u252E_/* $VF was: spr┌┮ */().spr_u2509__u252E_/* $VF was: spr┉┮ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u201D_ & 65535)
            / (this.spr_u2020_.spr_uFE3B__u252E_/* $VF was: spr︻┮ */().spr_u2505__u2507_/* $VF was: spr┅┇ */() & 4294967295L);
      } else {
         return 0.0;
      }
   }

   @Override
   public double spr_u25A9__u00AE_/* $VF was: spr▩® */() {
      return this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */() != null ? this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u25A9__u00AE_/* $VF was: spr▩® */() : 0.0;
   }

   @Override
   public void spr_u222F__u00AE_/* $VF was: spr∯® */(double d0) {
      if (this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */() != null) {
         this.spr_u2020_.spr_u2031__u252D_/* $VF was: spr‱┭ */().spr_u2529__u252D_/* $VF was: spr┩┭ */((short)d0);
         super.spr_u222F__u00AE_/* $VF was: spr∯® */((short)d0);
      }
   }
}
