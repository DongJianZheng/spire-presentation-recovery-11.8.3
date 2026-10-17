package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfqb extends sprwtb {
   public static final BigInteger spr_u2018_ = spremb.spr_u2020_;
   public int[] spr_u2031_;

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprsob.spr_u2512__u203C_/* $VF was: spr┒‼ */(this.spr_u2031_, aint);
      return new sprfqb(aint);
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprsob.spr_u258D__u203C_/* $VF was: spr▍‼ */(this.spr_u2031_, ((sprfqb)sprwtb).spr_u2031_, aint);
      return new sprfqb(aint);
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprsob.spr_u2031_, ((sprfqb)sprwtb).spr_u2031_, aint);
      sprsob.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint, this.spr_u2031_, aint);
      return new sprfqb(aint);
   }

   public sprfqb() {
      this.spr_u2031_ = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
   }

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprsob.spr_u2031_, this.spr_u2031_, aint);
      return new sprfqb(aint);
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(17, this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return spr_u2018_.hashCode() ^ sprzra.spr_u2505__u2021_/* $VF was: spr┅‡ */(this.spr_u2031_, 0, 17);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprfqb)) {
         return false;
      }

      sprfqb sprfqb = (sprfqb)object;
      return sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(17, this.spr_u2031_, sprfqb.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprsob.spr_u2327__u203B_/* $VF was: spr⌧※ */(this.spr_u2031_, aint);
      return new sprfqb(aint);
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      int[] aint = this.spr_u2031_;
      if (!sprrpb.spr_u2578__u2042_/* $VF was: spr╸⁂ */(17, aint) && !sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(17, aint)) {
         int[] aint1 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
         int[] aint2 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
         sprsob.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint, 519, aint1);
         sprsob.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         return sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(17, aint, aint2) ? new sprfqb(aint1) : null;
      } else {
         return this;
      }
   }

   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprsob.spr_u2542__u203C_/* $VF was: spr╂‼ */(this.spr_u2031_, ((sprfqb)sprwtb).spr_u2031_, aint);
      return new sprfqb(aint);
   }

   public sprfqb(int[] aint) {
      this.spr_u2031_ = aint;
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0019W,\u0001N\u0005.\u0005:]\u0019X\u0018");
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return sprrpb.spr_u2592__u2042_/* $VF was: spr▒⁂ */(this.spr_u2031_, 0) == 1;
   }

   public sprfqb(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(spr_u2018_) < 0) {
         this.spr_u2031_ = sprsob.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(
            sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("/Y!\u0018;\f2Y>\u0017!\u0018;\u00103Y1\u0016%Y\u0004\u001c4)bKf+f?>\u001c;\u001d\u0012\u00152\u00142\u0017#")
         );
      }
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return sprrpb.spr_u232D__u203C_/* $VF was: spr⌭‼ */(17, this.spr_u2031_);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u2018_.bitLength();
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return sprrpb.spr_u2578__u2042_/* $VF was: spr╸⁂ */(17, this.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprsob.spr_u2247__u203B_/* $VF was: spr≇※ */(this.spr_u2031_, ((sprfqb)sprwtb).spr_u2031_, aint);
      return new sprfqb(aint);
   }

   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(17);
      sprsob.spr_u2515__u203C_/* $VF was: spr┕‼ */(this.spr_u2031_, aint);
      return new sprfqb(aint);
   }
}
