package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprirb extends sprwtb {
   public static final BigInteger spr_u2018_ = sprmmb.spr_u2020_;
   public int[] spr_u2031_;

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprzjb.spr_u2031_, this.spr_u2031_, aint);
      return new sprirb(aint);
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return spryrb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u2031_);
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return spryrb.spr_u2580__u2042_/* $VF was: spr▀⁂ */(this.spr_u2031_);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u2018_.bitLength();
   }

   public sprirb() {
      this.spr_u2031_ = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return spryrb.spr_u21A1__u203B_/* $VF was: spr↡※ */(this.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprzjb.spr_u2327__u203B_/* $VF was: spr⌧※ */(this.spr_u2031_, aint);
      return new sprirb(aint);
   }

   public sprirb(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(spr_u2018_) < 0) {
         this.spr_u2031_ = sprzjb.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001cn]tI}\u001cqRn]tU|\u001c~Sj\u001cKY{l*\t.w)zqYtX]P}Q}Rl"));
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprirb)) {
         return false;
      }

      sprirb sprirb = (sprirb)object;
      return spryrb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(this.spr_u2031_, sprirb.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprzjb.spr_u2247__u203B_/* $VF was: spr≇※ */(this.spr_u2031_, ((sprirb)sprwtb).spr_u2031_, aint);
      return new sprirb(aint);
   }

   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprzjb.spr_u2542__u203C_/* $VF was: spr╂‼ */(this.spr_u2031_, ((sprirb)sprwtb).spr_u2031_, aint);
      return new sprirb(aint);
   }

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprzjb.spr_u2512__u203C_/* $VF was: spr┒‼ */(this.spr_u2031_, aint);
      return new sprirb(aint);
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6n\u0006[W>S@TM\fn\to");
   }

   public sprirb(int[] aint) {
      this.spr_u2031_ = aint;
   }

   @Override
   public int hashCode() {
      return spr_u2018_.hashCode() ^ sprzra.spr_u2505__u2021_/* $VF was: spr┅‡ */(this.spr_u2031_, 0, 8);
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      int[] aint = this.spr_u2031_;
      if (!spryrb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u2031_) && !spryrb.spr_u21A1__u203B_/* $VF was: spr↡※ */(aint)) {
         int[] aint1;
         int[] aint14 = aint1 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprzjb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint, aint1);
         int[] aint2;
         sprzjb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint14, aint2 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */());
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint, aint2);
         int[] aint3 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 3, aint3);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint3, aint2, aint3);
         int[] aint4 = aint3;
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint3, 3, aint4);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint4, aint2, aint4);
         int[] aint5 = aint4;
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint4, 2, aint5);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint5, aint1, aint5);
         int[] aint6 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint5, 11, aint6);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint6, aint5, aint6);
         int[] aint7 = aint5;
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint6, 22, aint7);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint7, aint6, aint7);
         int[] aint8 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint7, 44, aint8);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint8, aint7, aint8);
         int[] aint9 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint8, 88, aint9);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint9, aint8, aint9);
         int[] aint10 = aint8;
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint9, 44, aint10);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint8, aint7, aint10);
         int[] aint11 = aint7;
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint10, 3, aint11);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint11, aint2, aint11);
         int[] aint12 = aint11;
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint12, 23, aint12);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint12, aint6, aint12);
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint12, 6, aint12);
         sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint12, aint1, aint12);
         sprzjb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint12, 2, aint12);
         int[] aint13 = aint14;
         sprzjb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint12, aint13);
         return spryrb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(aint, aint13) ? new sprirb(aint12) : null;
      } else {
         return this;
      }
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprzjb.spr_u2031_, ((sprirb)sprwtb).spr_u2031_, aint);
      sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint, this.spr_u2031_, aint);
      return new sprirb(aint);
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprzjb.spr_u258D__u203C_/* $VF was: spr▍‼ */(this.spr_u2031_, ((sprirb)sprwtb).spr_u2031_, aint);
      return new sprirb(aint);
   }

   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      int[] aint = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprzjb.spr_u2515__u203C_/* $VF was: spr┕‼ */(this.spr_u2031_, aint);
      return new sprirb(aint);
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return spryrb.spr_u2592__u2042_/* $VF was: spr▒⁂ */(this.spr_u2031_, 0) == 1;
   }
}
