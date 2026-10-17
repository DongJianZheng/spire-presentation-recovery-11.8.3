package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprssb extends sprwtb {
   public static final BigInteger spr_u2018_ = sprglb.spr_u2020_;
   public int[] spr_u2031_;

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprnlb.spr_u2512__u203C_/* $VF was: spr┒‼ */(this.spr_u2031_, aint);
      return new sprssb(aint);
   }

   public sprssb(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(spr_u2018_) < 0) {
         this.spr_u2031_ = sprnlb.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(
            sprsmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000bk\u0005*\u001f>\u0016k\u001a%\u0005*\u001f\"\u0017k\u0015$\u0001k .\u0010\u001b@sG\u0019B\r\u001a.\u001f/6'\u0016&\u0016%\u0007"
            )
         );
      }
   }

   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprnlb.spr_u2515__u203C_/* $VF was: spr┕‼ */(this.spr_u2031_, aint);
      return new sprssb(aint);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u2018_.bitLength();
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(this.spr_u2031_, ((sprssb)sprwtb).spr_u2031_, aint);
      return new sprssb(aint);
   }

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprnlb.spr_u2020_, this.spr_u2031_, aint);
      return new sprssb(aint);
   }

   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprnlb.spr_u2327__u203B_/* $VF was: spr⌧※ */(this.spr_u2031_, aint);
      return new sprssb(aint);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprssb)) {
         return false;
      }

      sprssb sprssb = (sprssb)object;
      return sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(12, this.spr_u2031_, sprssb.spr_u2031_);
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return sprrpb.spr_u2578__u2042_/* $VF was: spr╸⁂ */(12, this.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      int[] aint = this.spr_u2031_;
      if (!sprrpb.spr_u2578__u2042_/* $VF was: spr╸⁂ */(12, aint) && !sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(12, aint)) {
         int[] aint1 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
         int[] aint2 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
         int[] aint3 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
         int[] aint4 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
         sprnlb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint, aint1);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 2, aint2);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint1, aint2);
         sprnlb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint2, aint2);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint, aint2);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 5, aint3);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint3, aint2, aint3);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint3, 5, aint4);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint4, aint2, aint4);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint4, 15, aint2);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint4, aint2);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 2, aint3);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint3, aint1);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint3, 28, aint3);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint3, aint2);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 60, aint3);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint3, aint2, aint3);
         int[] aint5 = aint2;
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint3, 120, aint5);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint5, aint3, aint5);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint5, 15, aint5);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint5, aint4, aint5);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint5, 33, aint5);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint5, aint1, aint5);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint5, 64, aint5);
         sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint5, aint, aint5);
         sprnlb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint5, 30, aint1);
         sprnlb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         return sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(12, aint, aint2) ? new sprssb(aint1) : null;
      } else {
         return this;
      }
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprnlb.spr_u2020_, ((sprssb)sprwtb).spr_u2031_, aint);
      sprnlb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint, this.spr_u2031_, aint);
      return new sprssb(aint);
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return sprrpb.spr_u2592__u2042_/* $VF was: spr▒⁂ */(this.spr_u2031_, 0) == 1;
   }

   public sprssb() {
      this.spr_u2031_ = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
   }

   public sprssb(int[] aint) {
      this.spr_u2031_ = aint;
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return sprrpb.spr_u253F__u203C_/* $VF was: spr┿‼ */(12, this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return spr_u2018_.hashCode() ^ sprzra.spr_u2505__u2021_/* $VF was: spr┅‡ */(this.spr_u2031_, 0, 12);
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("md]Q\r9\nS\u000fGWdRe");
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return sprrpb.spr_u232D__u203C_/* $VF was: spr⌭‼ */(12, this.spr_u2031_);
   }

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprnlb.spr_u2247__u203B_/* $VF was: spr≇※ */(this.spr_u2031_, ((sprssb)sprwtb).spr_u2031_, aint);
      return new sprssb(aint);
   }

   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      int[] aint = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(12);
      sprnlb.spr_u2542__u203C_/* $VF was: spr╂‼ */(this.spr_u2031_, ((sprssb)sprwtb).spr_u2031_, aint);
      return new sprssb(aint);
   }
}
