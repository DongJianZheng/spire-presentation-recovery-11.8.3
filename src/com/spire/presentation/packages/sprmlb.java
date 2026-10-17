package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmlb extends sprwtb {
   public int[] spr_u201C_;
   public static final BigInteger spr_u2018_ = sprmob.spr_u201D_;

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("bfRS\u0000:\u0003Q\u0000EXf]g");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprmlb)) {
         return false;
      }

      sprmlb sprmlb = (sprmlb)object;
      return sprqlb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(this.spr_u201C_, sprmlb.spr_u201C_);
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return sprqlb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u201C_);
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      int[] aint = this.spr_u201C_;
      if (!sprqlb.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u201C_) && !sprqlb.spr_u21A1__u203B_/* $VF was: spr↡※ */(aint)) {
         int[] aint1 = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         int[] aint2 = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprujb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
         sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint, aint1);
         sprujb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 2, aint2);
         sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint1, aint2);
         sprujb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 4, aint1);
         sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint2, aint1);
         sprujb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 8, aint2);
         sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint1, aint2);
         sprujb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 16, aint1);
         sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint2, aint1);
         sprujb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 32, aint2);
         sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint1, aint2);
         sprujb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 64, aint1);
         sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint2, aint1);
         sprujb.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint1, 62, aint1);
         sprujb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint1, aint2);
         return sprqlb.spr_u251F__u2042_/* $VF was: spr┟⁂ */(aint, aint2) ? new sprmlb(aint1) : null;
      } else {
         return this;
      }
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return sprqlb.spr_u21A1__u203B_/* $VF was: spr↡※ */(this.spr_u201C_);
   }

   public sprmlb(int[] aint) {
      this.spr_u201C_ = aint;
   }

   public sprmlb() {
      this.spr_u201C_ = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
   }

   public sprmlb(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(spr_u2018_) < 0) {
         this.spr_u201C_ = sprujb.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(
            sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013w\u001d6\u0007\"\u000ew\u00029\u001d6\u0007>\u000fw\r8\u0019w82\b\u0007ZnY\u0005Z\u0011\u00022\u00073.;\u000e:\u000e9\u001f"
            )
         );
      }
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return sprqlb.spr_u2592__u2042_/* $VF was: spr▒⁂ */(this.spr_u201C_, 0) == 1;
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprujb.spr_u2026_, ((sprmlb)sprwtb).spr_u201C_, aint);
      sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint, this.spr_u201C_, aint);
      return new sprmlb(aint);
   }

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprujb.spr_u2247__u203B_/* $VF was: spr≇※ */(this.spr_u201C_, ((sprmlb)sprwtb).spr_u201C_, aint);
      return new sprmlb(aint);
   }

   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprujb.spr_u2542__u203C_/* $VF was: spr╂‼ */(this.spr_u201C_, ((sprmlb)sprwtb).spr_u201C_, aint);
      return new sprmlb(aint);
   }

   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprujb.spr_u2515__u203C_/* $VF was: spr┕‼ */(this.spr_u201C_, aint);
      return new sprmlb(aint);
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprujb.spr_u258D__u203C_/* $VF was: spr▍‼ */(this.spr_u201C_, ((sprmlb)sprwtb).spr_u201C_, aint);
      return new sprmlb(aint);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u2018_.bitLength();
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return sprqlb.spr_u2580__u2042_/* $VF was: spr▀⁂ */(this.spr_u201C_);
   }

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(sprujb.spr_u2026_, this.spr_u201C_, aint);
      return new sprmlb(aint);
   }

   @Override
   public int hashCode() {
      return spr_u2018_.hashCode() ^ sprzra.spr_u2505__u2021_/* $VF was: spr┅‡ */(this.spr_u201C_, 0, 6);
   }

   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprujb.spr_u2327__u203B_/* $VF was: spr⌧※ */(this.spr_u201C_, aint);
      return new sprmlb(aint);
   }

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      int[] aint = sprqlb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprujb.spr_u2512__u203C_/* $VF was: spr┒‼ */(this.spr_u201C_, aint);
      return new sprmlb(aint);
   }
}
