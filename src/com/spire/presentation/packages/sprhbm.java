package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprhbm extends sprklk implements sprar {
   public sprghm spr_u201C_;
   public BigInteger spr_u2018_;
   public sprghm spr_u2020_;
   public BigInteger spr_u2026_;
   public sprghm spr_u203C_;
   public sprghm spr_u201D_;
   public BigInteger spr_u2031_;

   public sprhbm(sprmam sprmam) throws IOException {
      this.spr_u201C_ = new sprghm(sprmam);
      this.spr_u2020_ = new sprghm(sprmam);
      this.spr_u203C_ = new sprghm(sprmam);
      this.spr_u201D_ = new sprghm(sprmam);
      this.spr_u2026_ = this.spr_u201C_.spr_u2540_/* $VF was: spr╀ */().remainder(this.spr_u2020_.spr_u2540_/* $VF was: spr╀ */().subtract(BigInteger.valueOf(1L)));
      this.spr_u2018_ = this.spr_u201C_.spr_u2540_/* $VF was: spr╀ */().remainder(this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */().subtract(BigInteger.valueOf(1L)));
      this.spr_u2031_ = sprhdf.spr_u2502__u222C_/* $VF was: spr│∬ */(this.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
   }

   public BigInteger spr_u2581__u2476_/* $VF was: spr▁⑶ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u201C_);
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u2020_);
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u203C_);
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u201D_);
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return super.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public BigInteger spr_u233E__u2500_/* $VF was: spr⌾─ */() {
      return this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u2020_.spr_u2540_/* $VF was: spr╀ */().multiply(this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public String spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u007fy");
   }

   public BigInteger spr_uFE34__u2476_/* $VF was: spr︴⑶ */() {
      return this.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
   }

   public sprhbm(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      int i;
      if ((i = biginteger1.compareTo(biginteger2)) >= 0) {
         if (i == 0) {
            throw new IllegalArgumentException(spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0007HIM\u0007X\u0007JFGIFS\tEL\u0007LV\\FE"));
         }

         BigInteger biginteger3 = biginteger1;
         biginteger1 = biginteger2;
         biginteger2 = biginteger3;
      }

      this.spr_u201C_ = new sprghm(biginteger);
      this.spr_u2020_ = new sprghm(biginteger1);
      this.spr_u203C_ = new sprghm(biginteger2);
      this.spr_u201D_ = new sprghm(sprhdf.spr_u2502__u222C_/* $VF was: spr│∬ */(biginteger2, biginteger1));
      this.spr_u2026_ = biginteger.remainder(biginteger1.subtract(BigInteger.valueOf(1L)));
      this.spr_u2018_ = biginteger.remainder(biginteger2.subtract(BigInteger.valueOf(1L)));
      this.spr_u2031_ = sprhdf.spr_u2502__u222C_/* $VF was: spr│∬ */(biginteger1, biginteger2);
   }

   public BigInteger spr_u257C__u21C7_/* $VF was: spr╼⇇ */() {
      return this.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
   }

   public BigInteger spr_u252C__u2476_/* $VF was: spr┬⑶ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u2592__u2476_/* $VF was: spr▒⑶ */() {
      return this.spr_u2026_;
   }
}
