package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprvll implements sprfz {
   private sprddm spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private byte[] spr_u2018_;
   public char[] spr_u2020_;
   private SecureRandom spr_u2026_;
   private sprlem spr_u203C_;
   private int spr_u201D_;
   private spraol spr_u2031_;

   public abstract byte[] spr_u2026__u00AC_/* $VF was: spr…¬ */(int i, sprddm sprddm, int j) throws sprlyl;

   public sprvll(sprlem sprlem, char[] achar) {
      this(sprlem, achar, spr_u2586__u2013_/* $VF was: spr▆– */(sprlem), (Integer)sprtwl.spr_u201D_.get(sprlem));
   }

   public sprvll spr_u2533__u21A1_/* $VF was: spr┳↡ */(int i) {
      this.spr_u00B6_ = i;
      return this;
   }

   public sprvll spr_u21C6__u246B_/* $VF was: spr⇆⑫ */(spraol spraol) {
      this.spr_u2031_ = spraol;
      return this;
   }

   public sprvll spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   @Override
   public sprbpm spr_u233A__u2013_/* $VF was: spr⌺– */(sprnfg sprnfg) throws sprlyl {
      byte[] abyte3 = new byte[this.spr_u2019_];
      boolean flag = true;
      byte[] abyte = abyte3;
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new SecureRandom();
      }

      this.spr_u2026_.nextBytes(abyte);
      if (this.spr_u2018_ == null) {
         byte[] abyte4 = new byte[20];
         boolean flag1 = true;
         this.spr_u2018_ = abyte4;
         this.spr_u2026_.nextBytes(this.spr_u2018_);
      }

      this.spr_u00A9_ = new sprddm(sprdl.spr_u244A__uFEFF__u2014_, new spryrm(this.spr_u2018_, this.spr_u201C_, this.spr_u2031_.spr_u2026_));
      byte[] abyte1 = this.spr_u2026__u00AC_/* $VF was: spr…¬ */(this.spr_u00B6_, this.spr_u00A9_, this.spr_u201D_);
      byte[] abyte2 = this.spr_u3028__u244A_/* $VF was: spr〨⑊ */(new sprddm(this.spr_u203C_, new sprfvg(abyte)), abyte1, sprnfg);
      sprfvg sprfvg = new sprfvg(abyte2);
      sprrvm sprrvmx;
      sprrvm sprrvmx__local60_14 = sprrvmx = new sprrvm();
      sprrvmx__local60_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvmx__local60_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(abyte));
      sprddm sprddm = new sprddm(sprdl.spr_u2242__uFEFF__u2014_, new sprcen(sprrvmx__local60_14));
      return new sprbpm(new sprcmm(this.spr_u00A9_, sprddm, sprfvg));
   }

   public abstract byte[] spr_u3028__u244A_/* $VF was: spr〨⑊ */(sprddm sprddm, byte[] abyte, sprnfg sprnfg) throws sprlyl;

   public sprvll spr_u3004__u21A1_/* $VF was: spr〄↡ */(byte[] abyte, int i) {
      this.spr_u2018_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201C_ = i;
      return this;
   }

   public sprvll(sprlem sprlem, char[] achar, int i, int j) {
      this.spr_u2020_ = achar;
      this.spr_u00B6_ = 1;
      this.spr_u203C_ = sprlem;
      this.spr_u201D_ = i;
      this.spr_u2019_ = j;
      this.spr_u2031_ = spraol.spr_u2020_;
      this.spr_u201C_ = 1024;
   }

   private static int spr_u2586__u2013_(com.spire.presentation.packages.sprlem arg0) {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprtwl.spr_u2031_;
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg0));
      java.lang.Integer recoveredValue2 = (java.lang.Integer)((java.lang.Object)(recoveredValue1));
      java.lang.Integer recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 != null)) {
         java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("a\u0019l\u0016m\f\"\u001ek\u0016fXi\u001d{Xq\u0011x\u001d\"\u001em\n\"\u0019n\u001fm\nk\fj\u00158X"))))))))).append((java.lang.Object)(arg0))))).toString())));
         throw recoveredValue12;
      }
      int recoveredValue13 = ((java.lang.Integer)(recoveredValue3)).intValue();
      return (int)(recoveredValue13);
   }
}
