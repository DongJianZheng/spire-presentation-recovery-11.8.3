package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprwnh extends sprrrh {
   public int[] spr_u00B6_;
   public static final BigInteger spr_u201C_ = new BigInteger(
      1, sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P%P%P%P&P%P%P%P%P%P%P%P%P%P%P%P%P%P%P%P%&S&S&S&SP%P%P%P%P%P%P%P%"))
   );

   public sprwnh() {
      this.spr_u00B6_ = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u201C_.bitLength();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprwnh)) {
         return false;
      }

      sprwnh sprwnh = (sprwnh)object;
      return sprmeh.spr_u251F__u2042_/* $VF was: spr┟⁂ */(this.spr_u00B6_, sprwnh.spr_u00B6_);
   }

   public sprwnh(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(spr_u201C_) < 0) {
         this.spr_u00B6_ = sprxxh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(
            sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001b6\u0015w\u000fc\u00066\nx\u0015w\u000f\u007f\u00076\u0005y\u001160[QFQ#U@RP\ns\u000fr&z\u0006{\u0006x\u0017"
            )
         );
      }
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return sprmeh.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u00B6_);
   }

   @Override
   public sprlsh spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlsh sprlsh) {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u2247__u203B_/* $VF was: spr≇※ */(this.spr_u00B6_, ((sprwnh)sprlsh).spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return sprmeh.spr_u2580__u2042_/* $VF was: spr▀⁂ */(this.spr_u00B6_);
   }

   @Override
   public sprlsh spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh sprlsh) {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(this.spr_u00B6_, ((sprwnh)sprlsh).spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return sprmeh.spr_u2592__u2042_/* $VF was: spr▒⁂ */(this.spr_u00B6_, 0) == 1;
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprpzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fzmgm\u0002ianq6R3S");
   }

   @Override
   public sprlsh spr_u2542__u233B_/* $VF was: spr╂⌻ */(sprlsh sprlsh) {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u21AE__u233A_/* $VF was: spr↮⌺ */(((sprwnh)sprlsh).spr_u00B6_, aint);
      sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint, this.spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public int hashCode() {
      return spr_u201C_.hashCode() ^ sproze.spr_u2505__u2021_/* $VF was: spr┅‡ */(this.spr_u00B6_, 0, 8);
   }

   public sprwnh(int[] aint) {
      this.spr_u00B6_ = aint;
   }

   @Override
   public sprlsh spr_u2585__u233B_/* $VF was: spr▅⌻ */(sprlsh sprlsh) {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u2542__u203C_/* $VF was: spr╂‼ */(this.spr_u00B6_, ((sprwnh)sprlsh).spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public sprlsh spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u2327__u203B_/* $VF was: spr⌧※ */(this.spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public sprlsh spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u2515__u203C_/* $VF was: spr┕‼ */(this.spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public sprlsh spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      int[] aint = this.spr_u00B6_;
      if (!sprmeh.spr_u2526__u2042_/* $VF was: spr┦⁂ */(this.spr_u00B6_) && !sprmeh.spr_u21A1__u203B_/* $VF was: spr↡※ */(aint)) {
         int[] aint1;
         int[] aint11 = aint1 = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprxxh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint1, aint, aint1);
         int[] aint2 = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint11, 2, aint2);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint2, aint1, aint2);
         int[] aint3 = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint2, 2, aint3);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint3, aint1, aint3);
         int[] aint4 = aint11;
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint3, 6, aint4);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint4, aint3, aint4);
         int[] aint5 = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint11, 12, aint5);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint5, aint4, aint5);
         int[] aint6 = aint11;
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint5, 6, aint6);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint6, aint3, aint6);
         int[] aint7 = aint3;
         sprxxh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint6, aint7);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint7, aint, aint7);
         int[] aint8 = aint5;
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint3, 31, aint8);
         int[] aint9 = aint6;
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint8, aint7, aint9);
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint8, 32, aint8);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint8, aint9, aint8);
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint8, 62, aint8);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint8, aint9, aint8);
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint8, 4, aint8);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint8, aint2, aint8);
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint8, 32, aint8);
         sprxxh.spr_u258D__u203C_/* $VF was: spr▍‼ */(aint8, aint, aint8);
         sprxxh.spr_u2534__u203C_/* $VF was: spr┴‼ */(aint8, 62, aint8);
         int[] aint10 = aint2;
         sprxxh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint8, aint2);
         return sprmeh.spr_u251F__u2042_/* $VF was: spr┟⁂ */(aint, aint10) ? new sprwnh(aint8) : null;
      } else {
         return this;
      }
   }

   @Override
   public sprlsh spr_u233A_/* $VF was: spr⌺ */() {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u21AE__u233A_/* $VF was: spr↮⌺ */(this.spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public sprlsh spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprxxh.spr_u2512__u203C_/* $VF was: spr┒‼ */(this.spr_u00B6_, aint);
      return new sprwnh(aint);
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return sprmeh.spr_u21A1__u203B_/* $VF was: spr↡※ */(this.spr_u00B6_);
   }
}
