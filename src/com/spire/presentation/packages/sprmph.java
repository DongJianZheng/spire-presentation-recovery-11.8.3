package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmph extends sprcyh {
   public long[] spr_u2031_;

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return sprmeh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(this.spr_u2031_);
   }

   @Override
   public sprlsh spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      return this;
   }

   @Override
   public sprlsh spr_u2542__u233B_/* $VF was: spr╂⌻ */(sprlsh sprlsh) {
      return this.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh.spr_u233A_/* $VF was: spr⌺ */());
   }

   @Override
   public int spr_u2157__u2021_/* $VF was: spr⅗‡ */() {
      return spreqh.spr_u2512__u233C_/* $VF was: spr┒⌼ */(this.spr_u2031_);
   }

   public sprmph(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.bitLength() <= 233) {
         this.spr_u2031_ = spreqh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      } else {
         throw new IllegalArgumentException(sprvkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0012|SfGo\u0012c\\|Sf[n\u0012l]x\u0012YWif8\u00019tcWfVO^o_o\\~"));
      }
   }

   @Override
   public boolean spr_u2580__u233B_/* $VF was: spr▀⌻ */() {
      return true;
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return sprmeh.spr_u233B__u233A_/* $VF was: spr⌻⌺ */(this.spr_u2031_);
   }

   public int spr_uFE3B__u2031_/* $VF was: spr︻‱ */() {
      return 0;
   }

   @Override
   public sprlsh spr_u2538__u233C_/* $VF was: spr┸⌼ */(int i) {
      if (i < 1) {
         return this;
      }

      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(this.spr_u2031_, i, along);
      return new sprmph(along);
   }

   @Override
   public sprlsh spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_u2525__u233C_/* $VF was: spr┥⌼ */(this.spr_u2031_, along);
      return new sprmph(along);
   }

   @Override
   public int hashCode() {
      return 2330074 ^ sproze.spr_u224C__u222C_/* $VF was: spr≌∬ */(this.spr_u2031_, 0, 4);
   }

   @Override
   public sprlsh spr_u2585__u233B_/* $VF was: spr▅⌻ */(sprlsh sprlsh) {
      return this.spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlsh);
   }

   @Override
   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return (this.spr_u2031_[0] & 1L) != 0L;
   }

   public sprmph(long[] along) {
      this.spr_u2031_ = along;
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return 233;
   }

      public com.spire.presentation.packages.sprlsh spr_u253B__u233C_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprmph)(this)).spr_u2031_;
      long[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprmph recoveredValue2 = (com.spire.presentation.packages.sprmph)((java.lang.Object)(arg0));
      long[] recoveredValue3 = ((com.spire.presentation.packages.sprmph)(recoveredValue2)).spr_u2031_;
      long[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmph recoveredValue5 = (com.spire.presentation.packages.sprmph)((java.lang.Object)(arg1));
      long[] recoveredValue6 = ((com.spire.presentation.packages.sprmph)(recoveredValue5)).spr_u2031_;
      long[] recoveredValue7 = recoveredValue6;
      long[] recoveredValue8 = com.spire.presentation.packages.sprmeh.spr_u250C__u233A_();
      long[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spreqh.spr_u2516__u233C_((long[])(recoveredValue1), (long[])(recoveredValue9));
      com.spire.presentation.packages.spreqh.spr_u2531__u233C_((long[])(recoveredValue4), (long[])(recoveredValue7), (long[])(recoveredValue9));
      long[] recoveredValue10 = com.spire.presentation.packages.sprmeh.spr_u2328__u233A_();
      long[] recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.spreqh.spr_u2327__u2247_((long[])(recoveredValue9), (long[])(recoveredValue11));
      com.spire.presentation.packages.sprmph recoveredValue13 = new com.spire.presentation.packages.sprmph((long[])(recoveredValue11));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue13);
   }


   @Override
   public sprlsh spr_u233A_/* $VF was: spr⌺ */() {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_u2022__u233C_/* $VF was: spr•⌼ */(this.spr_u2031_, along);
      return new sprmph(along);
   }

   public int spr_u2585__u2030_/* $VF was: spr▅‰ */() {
      return 0;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprmph)) {
         return false;
      }

      sprmph sprmph = (sprmph)object;
      return sprmeh.spr_u2242__u233B_/* $VF was: spr≂⌻ */(this.spr_u2031_, sprmph.spr_u2031_);
   }

   public int spr_u244A__u2030_/* $VF was: spr⑊‰ */() {
      return 74;
   }

   @Override
   public sprlsh spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_u25A7__u2327_/* $VF was: spr▧⌧ */(this.spr_u2031_, along);
      return new sprmph(along);
   }

   @Override
   public sprlsh spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh sprlsh) {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_u25A5__u2327_/* $VF was: spr▥⌧ */(this.spr_u2031_, ((sprmph)sprlsh).spr_u2031_, along);
      return new sprmph(along);
   }

      public com.spire.presentation.packages.sprlsh spr_u2500__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh arg2) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprmph)(this)).spr_u2031_;
      long[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprmph recoveredValue2 = (com.spire.presentation.packages.sprmph)((java.lang.Object)(arg0));
      long[] recoveredValue3 = ((com.spire.presentation.packages.sprmph)(recoveredValue2)).spr_u2031_;
      long[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmph recoveredValue5 = (com.spire.presentation.packages.sprmph)((java.lang.Object)(arg1));
      long[] recoveredValue6 = ((com.spire.presentation.packages.sprmph)(recoveredValue5)).spr_u2031_;
      long[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprmph recoveredValue8 = (com.spire.presentation.packages.sprmph)((java.lang.Object)(arg2));
      long[] recoveredValue9 = ((com.spire.presentation.packages.sprmph)(recoveredValue8)).spr_u2031_;
      long[] recoveredValue10 = recoveredValue9;
      long[] recoveredValue11 = com.spire.presentation.packages.sprmeh.spr_u250C__u233A_();
      long[] recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.spreqh.spr_u2531__u233C_((long[])(recoveredValue1), (long[])(recoveredValue4), (long[])(recoveredValue12));
      com.spire.presentation.packages.spreqh.spr_u2531__u233C_((long[])(recoveredValue7), (long[])(recoveredValue10), (long[])(recoveredValue12));
      long[] recoveredValue13 = com.spire.presentation.packages.sprmeh.spr_u2328__u233A_();
      long[] recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.spreqh.spr_u2327__u2247_((long[])(recoveredValue12), (long[])(recoveredValue14));
      com.spire.presentation.packages.sprmph recoveredValue16 = new com.spire.presentation.packages.sprmph((long[])(recoveredValue14));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue16);
   }


      public com.spire.presentation.packages.sprlsh spr_u2525__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprlsh recoveredValue0 = ((com.spire.presentation.packages.sprmph)(this)).spr_u253B__u233C_((com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue0);
   }


   public sprmph() {
      this.spr_u2031_ = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return 233;
   }

      public com.spire.presentation.packages.sprlsh spr_u2339__u233C_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh arg2) {
      com.spire.presentation.packages.sprlsh recoveredValue0 = ((com.spire.presentation.packages.sprmph)(this)).spr_u2500__u233B_((com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh)(arg2));
      return (com.spire.presentation.packages.sprlsh)(recoveredValue0);
   }


   @Override
   public sprlsh spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_u25A8__u233B_/* $VF was: spr▨⌻ */(this.spr_u2031_, along);
      return new sprmph(along);
   }

   @Override
   public sprlsh spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlsh sprlsh) {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_u258B__u2327_/* $VF was: spr▋⌧ */(this.spr_u2031_, ((sprmph)sprlsh).spr_u2031_, along);
      return new sprmph(along);
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/M\u001f|N\u001bOn\u0015M\u0010L");
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return sprmeh.spr_u25D0__u233A_/* $VF was: spr◐⌺ */(this.spr_u2031_);
   }

   public int spr_u2046__u203B_/* $VF was: spr⁆※ */() {
      return 2;
   }

   @Override
   public sprlsh spr_u25CF__u2020_/* $VF was: spr●† */() {
      long[] along = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spreqh.spr_u258F__u233B_/* $VF was: spr▏⌻ */(this.spr_u2031_, along);
      return new sprmph(along);
   }
}
