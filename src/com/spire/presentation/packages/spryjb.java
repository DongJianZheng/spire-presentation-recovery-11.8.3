package com.spire.presentation.packages;

import java.math.BigInteger;

public class spryjb extends sprwtb {
   public static final BigInteger spr_u2018_ = sprvjb.spr_u2031_;
   public int[] spr_u2031_;

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return spryrb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u2031_);
   }

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprdqb.spr_u201D_, this.spr_u2031_, aint);
      return new spryjb(aint);
   }

   public spryjb(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(spr_u2018_) < 0) {
         this.spr_u2031_ = sprdqb.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(
            sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004?\n~\u0010j\u0019?\u0015q\n~\u0010v\u0018?\u001ap\u000e?/z\u001fON*JMMY\u0015z\u0010{9s\u0019r\u0019q\b")
         );
      }
   }

   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprdqb.spr_u2515__u203C_/* $VF was: spr┕‼ */(this.spr_u2031_, aint);
      return new spryjb(aint);
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      int[] aint = this.spr_u2031_;
      if (!spryrb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u2031_) && !spryrb.spr_u21A1__u203B_/* $VF was: spr↡※ */(aint)) {
         int[] aint1 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         int[] aint2 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprdqb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
         sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint, aint1);
         sprdqb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 2, aint2);
         sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint1, aint2);
         sprdqb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 4, aint1);
         sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint2, aint1);
         sprdqb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 8, aint2);
         sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint1, aint2);
         sprdqb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 16, aint1);
         sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint2, aint1);
         sprdqb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 32, aint1);
         sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint, aint1);
         sprdqb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 96, aint1);
         sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint, aint1);
         sprdqb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 94, aint1);
         sprdqb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         return spryrb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(aint, aint2) ? new spryjb(aint1) : null;
      } else {
         return this;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof spryjb)) {
         return false;
      }

      spryjb spryjb = (spryjb)object;
      return spryrb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(this.spr_u2031_, spryjb.spr_u2031_);
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return spryrb.spr_u21A1__u203B_/* $VF was: spr↡※ */(this.spr_u2031_);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u2018_.bitLength();
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return spryrb.spr_u2580__u2042_/* $VF was: spr▀⁂ */(this.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprdqb.spr_u2512__u203C_/* $VF was: spr┒‼ */(this.spr_u2031_, aint);
      return new spryjb(aint);
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprdqb.spr_u201D_, ((spryjb)sprwtb).spr_u2031_, aint);
      sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint, this.spr_u2031_, aint);
      return new spryjb(aint);
   }

   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprdqb.spr_u2542__u203C_/* $VF was: spr╂‼ */(this.spr_u2031_, ((spryjb)sprwtb).spr_u2031_, aint);
      return new spryjb(aint);
   }

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprdqb.spr_u2247__u203B_/* $VF was: spr≇※ */(this.spr_u2031_, ((spryjb)sprwtb).spr_u2031_, aint);
      return new spryjb(aint);
   }

   public spryjb(int[] aint) {
      this.spr_u2031_ = aint;
   }

   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprdqb.spr_u2327__u203B_/* $VF was: spr⌧※ */(this.spr_u2031_, aint);
      return new spryjb(aint);
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprexl.spr_u2156__u201C_/* $VF was: spr⅖“ */("AKq~ \u001b$|#h{K~J");
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprdqb.spr_u258D__u203C_/* $VF was: spr▍‼ */(this.spr_u2031_, ((spryjb)sprwtb).spr_u2031_, aint);
      return new spryjb(aint);
   }

   public spryjb() {
      this.spr_u2031_ = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return spryrb.spr_u2592__u2042_/* $VF was: spr▒⁂ */(this.spr_u2031_, 0) == 1;
   }

   @Override
   public int hashCode() {
      return spr_u2018_.hashCode() ^ sprzra.spr_u2505__u2021_/* $VF was: spr┅‡ */(this.spr_u2031_, 0, 8);
   }
}
