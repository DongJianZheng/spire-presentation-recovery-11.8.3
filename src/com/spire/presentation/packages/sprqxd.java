package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;

public class sprqxd implements sprb {
   private final Date spr_u201C_;
   private final Collection spr_u2018_;
   private final BigInteger spr_u2020_;
   private final Collection spr_u2026_;
   private final sprgsd spr_u203C_;
   private final sproqd spr_u201D_;
   private final sprmsd spr_u2031_;

   public sprgsd spr_u00AE_/* $VF was: spr® */() {
      return this.spr_u203C_;
   }

   public sproqd spr_u2582__u201C_/* $VF was: spr▂“ */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof sproqd)) {
         return false;
      }

      sproqd sproqd = (sproqd)object;
      if (this.spr_u201D_ != null && !this.spr_u201D_.equals(sproqd)) {
         return false;
      }

      if (this.spr_u2020_ != null && !sproqd.spr_u00AC_/* $VF was: spr¬ */().equals(this.spr_u2020_)) {
         return false;
      }

      if (this.spr_u203C_ != null && !sproqd.spr_u00AE_/* $VF was: spr® */().equals(this.spr_u203C_)) {
         return false;
      }

      if (this.spr_u2031_ != null && !sproqd.spr_u2022_/* $VF was: spr• */().equals(this.spr_u2031_)) {
         return false;
      }

      if (this.spr_u201C_ != null && !sproqd.spr_u2580__u21AE_/* $VF was: spr▀↮ */(this.spr_u201C_)) {
         return false;
      }

      sprtie sprtie;
      if ((!this.spr_u2026_.isEmpty() || !this.spr_u2018_.isEmpty()) && (sprtie = sproqd.spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u00A9_)) != null) {
         sprmae sprmae;
         try {
            sprmae = com.spire.presentation.packages.sprmae.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
         } catch (IllegalArgumentException illegalargumentexception) {
            return false;
         }

         spryfe[] aspryfe = sprmae.spr_u258F__u21AE_/* $VF was: spr▏↮ */();
         if (!this.spr_u2026_.isEmpty()) {
            boolean flag = false;

            int i;
            for (int l1 = i = 0; l1 < aspryfe.length; l1 = ++i) {
               spryfe spryfex;
               sprpbe[] asprpbe = (spryfex = aspryfe[i]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int j;
               for (int i1 = j = 0; i1 < asprpbe.length; i1 = ++j) {
                  if (this.spr_u2026_.contains(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(asprpbe[j].spr_u2536__u21AE_/* $VF was: spr┶↮ */()))) {
                     flag = true;
                     break;
                  }
               }
            }

            if (!flag) {
               return false;
            }
         }

         if (!this.spr_u2018_.isEmpty()) {
            boolean flag1 = false;

            int k;
            for (int j1 = k = 0; j1 < aspryfe.length; j1 = ++k) {
               spryfe spryfe;
               sprpbe[] asprpbe1 = (spryfe = aspryfe[k]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int l;
               for (int k1 = l = 0; k1 < asprpbe1.length; k1 = ++l) {
                  if (this.spr_u2018_.contains(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(asprpbe1[l].spr_u222B__u21AE_/* $VF was: spr∫↮ */()))) {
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

   public Collection spr_u2247__u201C_/* $VF was: spr≇“ */() {
      return this.spr_u2018_;
   }

   public sprqxd(sprgsd sprgsd, sprmsd sprmsd, BigInteger biginteger, Date date, sproqd sproqd, Collection collection, Collection collection1) {
      this.spr_u203C_ = sprgsd;
      this.spr_u2031_ = sprmsd;
      this.spr_u2020_ = biginteger;
      this.spr_u201C_ = date;
      this.spr_u201D_ = sproqd;
      this.spr_u2026_ = collection;
      this.spr_u2018_ = collection1;
   }

   public sprmsd spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_;
   }

   @Override
   public Object clone() {
      return new sprqxd(this.spr_u203C_, this.spr_u2031_, this.spr_u2020_, this.spr_u201C_, this.spr_u201D_, this.spr_u2026_, this.spr_u2018_);
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2020_;
   }

   public Date spr_u257E__u2019_/* $VF was: spr╾’ */() {
      return this.spr_u201C_ != null ? new Date(this.spr_u201C_.getTime()) : null;
   }

   public Collection spr_u251C__u201C_/* $VF was: spr├“ */() {
      return this.spr_u2026_;
   }
}
