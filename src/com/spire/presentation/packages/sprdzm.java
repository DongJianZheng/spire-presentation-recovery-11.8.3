package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import java.util.Iterator;

@sprtea
public class sprdzm implements sprlp {
   private sprvp spr_u00A7_;
   private sprrw spr_u2046_;
   private boolean spr_u2122_;
   private int spr_u2021_;
   private sprigp spr_u2022_;
   private double spr_u00AE_;
   private boolean spr_u00A9_;
   private double spr_u2019_;
   private spralq spr_u00B6_;
   private int spr_u201C_;
   private sprtz spr_u2018_;
   private double spr_u2020_;
   private sprvp spr_u2026_;
   private byte[] spr_u203C_;
   private String spr_u201D_;
   private sprlp spr_u2031_;

   @Override
   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u203C_;
   }

   @Override
   public double spr_uFE3B__u2013_/* $VF was: spr︻– */() {
      double d0;
      return !this.spr_u00A9_ ? this.spr_u00AE_ : ((d0 = this.spr_u00AE_) + this.spr_u2018_.spr_u252B__u00AC_/* $VF was: spr┫¬ */()) * (this.spr_u2018_.spr_u252C__u00AC_/* $VF was: spr┬¬ */() / 100.0);
   }

   @Override
   public int spr_u215B__u2013_/* $VF was: spr⅛– */() {
      return this.spr_u2021_;
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   @Override
   public boolean spr_u258F__u2013_/* $VF was: spr▏– */() {
      return this.spr_u2122_;
   }

   @Override
   public double spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */() {
      double d0 = 0.0;
      double d1 = 0.0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u3027__u2013_/* $VF was: spr〧– */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprhs sprhs;
         if ((sprhs = (sprhs)iterator.next()).spr_u2030__u00A9_/* $VF was: spr‰© */() == 32) {
            d1 += sprhs.spr_u257D__u00AC_/* $VF was: spr╽¬ */();
         }

         d1 += sprhs.spr_u2595__u00AC_/* $VF was: spr▕¬ */();
         d0 += d1 + sprhs.spr_u2581__u2013_/* $VF was: spr▁– */().spr_u203C_;
         d1 = 0.0;
      }

      return d0;
   }

   @Override
   public double spr_u258B__u2013_/* $VF was: spr▋– */() {
      if (!this.spr_u00A9_) {
         return this.spr_u258F__u2013_/* $VF was: spr▏– */() ? this.spr_u2019_ : -this.spr_u2019_;
      }

      double d0 = this.spr_u2019_;
      d0 = this.spr_u2019_ / 1000.0 * this.spr_u2018_.spr_u3004__u2013_/* $VF was: spr〄– */() * (this.spr_u2018_.spr_u252C__u00AC_/* $VF was: spr┬¬ */() / 100.0);
      return this.spr_u258F__u2013_/* $VF was: spr▏– */() ? d0 : -d0;
   }

   @Override
   public sprvp spr_u244A__u00AC_/* $VF was: spr⑊¬ */() {
      return this.spr_u2018_.spr_u244A__u00AC_/* $VF was: spr⑊¬ */();
   }

   @Override
   public double spr_u3004__u2013_/* $VF was: spr〄– */() {
      return this.spr_u2018_.spr_u3004__u2013_/* $VF was: spr〄– */();
   }

   @Override
   public sprvt spr_u3027__u2013_/* $VF was: spr〧– */() {
      return new sprban(this);
   }

   @Override
   public sprvp spr_u224C__u2013_/* $VF was: spr≌– */() {
      return this.spr_u2018_.spr_u224C__u2013_/* $VF was: spr≌– */();
   }

   public sprigp spr_uFE3C__u2506_/* $VF was: spr︼┆ */() {
      return this.spr_u2022_;
   }

   @Override
   public double spr_u232E__u2013_/* $VF was: spr⌮– */() {
      double d0 = 0.0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u3027__u2013_/* $VF was: spr〧– */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprhs sprhs = (sprhs)iterator.next();
         d0 += sprhs.spr_u2581__u2013_/* $VF was: spr▁– */().spr_u2020_;
      }

      return d0;
   }

   @Override
   public spralq spr_u2581__u2013_/* $VF was: spr▁– */() {
      return this.spr_u00B6_;
   }

   @Override
   public int spr_u2539__u2013_/* $VF was: spr┹– */() {
      return this.spr_u201C_;
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u201D_;
   }

   public sprdzm(
      sprrw sprrw, String s, byte[] abyte, int i, double d0, spralq spralq, double d1, int j, double d2, sprvp sprvp, boolean k, boolean l, sprigp sprigp
   ) {
      if (sprrw == null) {
         throw new NullPointerException(sprpmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")z<{<f-m+"));
      }

      if (abyte == null) {
         throw new NullPointerException(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\\4@3"));
      }

      this.spr_u2018_ = (sprtz)(this.spr_u2046_ = sprrw).spr_u2554__u2013_/* $VF was: spr╔– */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      this.spr_u00A7_ = sprrw.spr_u2042__u2013_/* $VF was: spr⁂– */().spr_u2540__u00AC_/* $VF was: spr╀¬ */();
      this.spr_u2026_ = sprvp;
      this.spr_u2020_ = d0;
      this.spr_u2021_ = j;
      this.spr_u00B6_ = spralq;
      this.spr_u00AE_ = d1;
      this.spr_u201D_ = s;
      this.spr_u203C_ = abyte;
      this.spr_u201C_ = i;
      this.spr_u2019_ = d2;
      this.spr_u2122_ = (boolean)k;
      this.spr_u00A9_ = (boolean)l;
      this.spr_u2022_ = sprigp;
   }
}
