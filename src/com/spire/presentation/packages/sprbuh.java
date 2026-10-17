package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbuh extends sprcyh {
   public long[] spr_u2031_;

   public sprbuh() {
      this.spr_u2031_ = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprbuh)) {
         return false;
      }

      sprbuh sprbuh = (sprbuh)object;
      return sprinh.spr_u2242__u233B_/* $VF was: spr≂⌻ */(this.spr_u2031_, sprbuh.spr_u2031_);
   }

   @Override
   public sprlsh spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh sprlsh) {
      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_u25A5__u2327_/* $VF was: spr▥⌧ */(this.spr_u2031_, ((sprbuh)sprlsh).spr_u2031_, along);
      return new sprbuh(along);
   }

   @Override
   public sprlsh spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlsh sprlsh) {
      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_u258B__u2327_/* $VF was: spr▋⌧ */(this.spr_u2031_, ((sprbuh)sprlsh).spr_u2031_, along);
      return new sprbuh(along);
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return sprinh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(this.spr_u2031_);
   }

   public int spr_uFE3B__u2031_/* $VF was: spr︻‱ */() {
      return 6;
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return (this.spr_u2031_[0] & 1L) != 0L;
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return sprinh.spr_u233B__u233A_/* $VF was: spr⌻⌺ */(this.spr_u2031_);
   }

   @Override
   public sprlsh spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_u25A8__u233B_/* $VF was: spr▨⌻ */(this.spr_u2031_, along);
      return new sprbuh(along);
   }

   public int spr_u2585__u2030_/* $VF was: spr▅‰ */() {
      return 7;
   }

   public sprbuh(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.bitLength() <= 163) {
         this.spr_u2031_ = sprfsh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0002(C2W;\u00027L(C2K:\u00028M,\u0002\rG=vo\u0014md7G2F\u001bN;O;L*"));
      }
   }

      public com.spire.presentation.packages.sprlsh spr_u2525__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprlsh recoveredValue0 = ((com.spire.presentation.packages.sprbuh)(this)).spr_u253B__u233C_((com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue0);
   }


   @Override
   public sprlsh spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_u25A7__u2327_/* $VF was: spr▧⌧ */(this.spr_u2031_, along);
      return new sprbuh(along);
   }

   @Override
   public sprlsh spr_u2538__u233C_/* $VF was: spr┸⌼ */(int i) {
      if (i < 1) {
         return this;
      }

      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(this.spr_u2031_, i, along);
      return new sprbuh(along);
   }

   public sprbuh(long[] along) {
      this.spr_u2031_ = along;
   }

      public com.spire.presentation.packages.sprlsh spr_u253B__u233C_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprbuh)(this)).spr_u2031_;
      long[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprbuh recoveredValue2 = (com.spire.presentation.packages.sprbuh)((java.lang.Object)(arg0));
      long[] recoveredValue3 = ((com.spire.presentation.packages.sprbuh)(recoveredValue2)).spr_u2031_;
      long[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprbuh recoveredValue5 = (com.spire.presentation.packages.sprbuh)((java.lang.Object)(arg1));
      long[] recoveredValue6 = ((com.spire.presentation.packages.sprbuh)(recoveredValue5)).spr_u2031_;
      long[] recoveredValue7 = recoveredValue6;
      long[] recoveredValue8 = com.spire.presentation.packages.sprinh.spr_u250C__u233A_();
      long[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprfsh.spr_u2516__u233C_((long[])(recoveredValue1), (long[])(recoveredValue9));
      com.spire.presentation.packages.sprfsh.spr_u2531__u233C_((long[])(recoveredValue4), (long[])(recoveredValue7), (long[])(recoveredValue9));
      long[] recoveredValue10 = com.spire.presentation.packages.sprinh.spr_u2328__u233A_();
      long[] recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprfsh.spr_u2327__u2247_((long[])(recoveredValue9), (long[])(recoveredValue11));
      com.spire.presentation.packages.sprbuh recoveredValue13 = new com.spire.presentation.packages.sprbuh((long[])(recoveredValue11));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue13);
   }


      public com.spire.presentation.packages.sprlsh spr_u2339__u233C_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh arg2) {
      com.spire.presentation.packages.sprlsh recoveredValue0 = ((com.spire.presentation.packages.sprbuh)(this)).spr_u2500__u233B_((com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh)(arg2));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue0);
   }


   @Override
   public int hashCode() {
      return 163763 ^ sproze.spr_u224C__u222C_/* $VF was: spr≌∬ */(this.spr_u2031_, 0, 3);
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */(">+\u000e\u001a\\x^\b\u0004+\u0001*");
   }

   @Override
   public sprlsh spr_u233A_/* $VF was: spr⌺ */() {
      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_u2022__u233C_/* $VF was: spr•⌼ */(this.spr_u2031_, along);
      return new sprbuh(along);
   }

   @Override
   public sprlsh spr_u2542__u233B_/* $VF was: spr╂⌻ */(sprlsh sprlsh) {
      return this.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh.spr_u233A_/* $VF was: spr⌺ */());
   }

   @Override
   public int spr_u2157__u2021_/* $VF was: spr⅗‡ */() {
      return sprfsh.spr_u2512__u233C_/* $VF was: spr┒⌼ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2580__u233B_/* $VF was: spr▀⌻ */() {
      return true;
   }

   public int spr_u244A__u2030_/* $VF was: spr⑊‰ */() {
      return 3;
   }

   @Override
   public sprlsh spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      return this;
   }

   public int spr_u2046__u203B_/* $VF was: spr⁆※ */() {
      return 3;
   }

   @Override
   public sprlsh spr_u2585__u233B_/* $VF was: spr▅⌻ */(sprlsh sprlsh) {
      return this.spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlsh);
   }

      public com.spire.presentation.packages.sprlsh spr_u2500__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh arg2) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprbuh)(this)).spr_u2031_;
      long[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprbuh recoveredValue2 = (com.spire.presentation.packages.sprbuh)((java.lang.Object)(arg0));
      long[] recoveredValue3 = ((com.spire.presentation.packages.sprbuh)(recoveredValue2)).spr_u2031_;
      long[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprbuh recoveredValue5 = (com.spire.presentation.packages.sprbuh)((java.lang.Object)(arg1));
      long[] recoveredValue6 = ((com.spire.presentation.packages.sprbuh)(recoveredValue5)).spr_u2031_;
      long[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprbuh recoveredValue8 = (com.spire.presentation.packages.sprbuh)((java.lang.Object)(arg2));
      long[] recoveredValue9 = ((com.spire.presentation.packages.sprbuh)(recoveredValue8)).spr_u2031_;
      long[] recoveredValue10 = recoveredValue9;
      long[] recoveredValue11 = com.spire.presentation.packages.sprinh.spr_u250C__u233A_();
      long[] recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprfsh.spr_u2531__u233C_((long[])(recoveredValue1), (long[])(recoveredValue4), (long[])(recoveredValue12));
      com.spire.presentation.packages.sprfsh.spr_u2531__u233C_((long[])(recoveredValue7), (long[])(recoveredValue10), (long[])(recoveredValue12));
      long[] recoveredValue13 = com.spire.presentation.packages.sprinh.spr_u2328__u233A_();
      long[] recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprfsh.spr_u2327__u2247_((long[])(recoveredValue12), (long[])(recoveredValue14));
      com.spire.presentation.packages.sprbuh recoveredValue16 = new com.spire.presentation.packages.sprbuh((long[])(recoveredValue14));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue16);
   }


   @Override
   public sprlsh spr_u25CF__u2020_/* $VF was: spr●† */() {
      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_u258F__u233B_/* $VF was: spr▏⌻ */(this.spr_u2031_, along);
      return new sprbuh(along);
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return sprinh.spr_u25D0__u233A_/* $VF was: spr◐⌺ */(this.spr_u2031_);
   }

   @Override
   public sprlsh spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      long[] along = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      sprfsh.spr_u2525__u233C_/* $VF was: spr┥⌼ */(this.spr_u2031_, along);
      return new sprbuh(along);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return 163;
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return 163;
   }
}
