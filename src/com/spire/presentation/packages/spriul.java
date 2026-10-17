package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;

public class spriul implements sprhd {
   private final Collection spr_u201C_;
   private final Collection spr_u2018_;
   private final sprlpl spr_u2020_;
   private final Date spr_u2026_;
   private final BigInteger spr_u203C_;
   private final sprhwl spr_u201D_;
   private final sprypl spr_u2031_;

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u203C_;
   }

   public spriul(sprlpl sprlpl, sprhwl sprhwl, BigInteger biginteger, Date date, sprypl sprypl, Collection collection, Collection collection1) {
      this.spr_u2020_ = sprlpl;
      this.spr_u201D_ = sprhwl;
      this.spr_u203C_ = biginteger;
      this.spr_u2026_ = date;
      this.spr_u2031_ = sprypl;
      this.spr_u2018_ = collection;
      this.spr_u201C_ = collection1;
   }

   public sprlpl spr_u00AE_/* $VF was: spr® */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof sprypl)) {
         return false;
      }

      sprypl sprypl = (sprypl)object;
      if (this.spr_u2031_ != null && !this.spr_u2031_.equals(sprypl)) {
         return false;
      }

      if (this.spr_u203C_ != null && !sprypl.spr_u00AC_/* $VF was: spr¬ */().equals(this.spr_u203C_)) {
         return false;
      }

      if (this.spr_u2020_ != null && !sprypl.spr_u00AE_/* $VF was: spr® */().equals(this.spr_u2020_)) {
         return false;
      }

      if (this.spr_u201D_ != null && !sprypl.spr_u2022_/* $VF was: spr• */().equals(this.spr_u201D_)) {
         return false;
      }

      if (this.spr_u2026_ != null && !sprypl.spr_u2580__u21AE_/* $VF was: spr▀↮ */(this.spr_u2026_)) {
         return false;
      }

      sprrdm sprrdm;
      if ((!this.spr_u2018_.isEmpty() || !this.spr_u201C_.isEmpty()) && (sprrdm = sprypl.spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u2018_)) != null) {
         sprbjm sprbjm;
         try {
            sprbjm = com.spire.presentation.packages.sprbjm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
         } catch (IllegalArgumentException illegalargumentexception) {
            return false;
         }

         sprkem[] asprkem = sprbjm.spr_u258F__u21AE_/* $VF was: spr▏↮ */();
         if (!this.spr_u2018_.isEmpty()) {
            boolean flag = false;

            int i;
            for (int l1 = i = 0; l1 < asprkem.length; l1 = ++i) {
               sprkem sprkemx;
               sprijm[] asprijm = (sprkemx = asprkem[i]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int j;
               for (int i1 = j = 0; i1 < asprijm.length; i1 = ++j) {
                  if (this.spr_u2018_.contains(sprigm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprijm[j].spr_u2536__u21AE_/* $VF was: spr┶↮ */()))) {
                     flag = true;
                     break;
                  }
               }
            }

            if (!flag) {
               return false;
            }
         }

         if (!this.spr_u201C_.isEmpty()) {
            boolean flag1 = false;

            int k;
            for (int j1 = k = 0; j1 < asprkem.length; j1 = ++k) {
               sprkem sprkem;
               sprijm[] asprijm1 = (sprkem = asprkem[k]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int l;
               for (int k1 = l = 0; k1 < asprijm1.length; k1 = ++l) {
                  if (this.spr_u201C_.contains(sprigm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprijm1[l].spr_u222B__u21AE_/* $VF was: spr∫↮ */()))) {
                     flag1 = true;
                     break;
                  }
               }
            }

            if (!flag1) {
               return false;
            }
         }
      }

      return true;
   }

   public sprhwl spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   public sprypl spr_u2582__u201C_/* $VF was: spr▂“ */() {
      return this.spr_u2031_;
   }

   public Date spr_u257E__u2019_/* $VF was: spr╾’ */() {
      return this.spr_u2026_ != null ? new Date(this.spr_u2026_.getTime()) : null;
   }

   public Collection spr_u2247__u201C_/* $VF was: spr≇“ */() {
      return this.spr_u201C_;
   }

   public Collection spr_u251C__u201C_/* $VF was: spr├“ */() {
      return this.spr_u2018_;
   }

   @Override
   public Object clone() {
      return new spriul(this.spr_u2020_, this.spr_u201D_, this.spr_u203C_, this.spr_u2026_, this.spr_u2031_, this.spr_u2018_, this.spr_u201C_);
   }
}
