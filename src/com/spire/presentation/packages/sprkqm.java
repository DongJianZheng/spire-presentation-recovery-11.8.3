package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprkqm extends sprfnm {
   private int spr_u2018_ = 0;
   private BigInteger spr_u2020_;
   private static int spr_u2026_ = 1;
   private static int spr_u203C_ = 2;
   private sprlem spr_u201D_;
   private BigInteger spr_u2031_;

   public sprkqm(sprlem sprlem, BigInteger biginteger, BigInteger biginteger1) {
      this.spr_u201D_ = sprlem;
      this.spr_u2031_ = biginteger;
      this.spr_u2020_ = biginteger1;
   }

   @Override
   public sprlem spr_u2511__u21C6_/* $VF was: spr┑⇆ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u2020_;
   }

   public sprkqm(sprszm sprszm) {
      Enumeration enumeration;
      this.spr_u201D_ = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */((enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement());

      while (enumeration.hasMoreElements()) {
         sprgom sprgom;
         switch ((sprgom = com.spire.presentation.packages.sprgom.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement())).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 1:

               this.spr_u2521__u2500_/* $VF was: spr┡─ */(sprgom);
               break;
            case 2:
               this.spr_u215B__u2500_/* $VF was: spr⅛─ */(sprgom);
               break;
            default:
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'[\u0019[\u001dB\u001c\u00156P\u0000a\u0013R\u0015P\u0016z\u0010_\u0017V\u0006\u0015H"))
                     .append(sprgom.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                     .append(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0013rC=YrL<\r\u001b^=\u001aj\u001cd\u007f\u0001l\u0002X0A;N\u0019H+~&_'N&X H"))
                     .toString()
               );
         }
      }

      if (this.spr_u2018_ != 3) {
         throw new IllegalArgumentException(
            sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001f\\\u0001F\u001b[\u0015\u0015\u0013G\u0015@\u001fP\u001cAR\u0018L\u0015\u001cZ\u0006\u0015\u0013[R|\u0001ZE\rC\u0003 f3e\u0007W\u001e\\\u0011~\u0017L!A\u0000@\u0011A\u0007G\u0017"
            )
         );
      }
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local70_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local70_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local70_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprgom(1, this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprrvmx__local70_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprgom(2, this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      return new sprcen(sprrvmx__local70_14);
   }

   private void spr_u2521__u2500_(com.spire.presentation.packages.sprgom arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkqm)(this)).spr_u2018_;
      int recoveredValue1 = com.spire.presentation.packages.sprkqm.spr_u2026_;
      int recoveredValue2 = (recoveredValue0 & recoveredValue1);
      if (!(recoveredValue2 != 0)) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprkqm)(this)).spr_u2018_;
         int recoveredValue4 = com.spire.presentation.packages.sprkqm.spr_u2026_;
         int recoveredValue5 = (recoveredValue3 | recoveredValue4);
         ((com.spire.presentation.packages.sprkqm)(this)).spr_u2018_ = recoveredValue5;
         java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprgom)(arg0)).spr_u2540_();
         ((com.spire.presentation.packages.sprkqm)(this)).spr_u2031_ = recoveredValue6;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrbfa.spr_u2156__u201C_((java.lang.String)(("?Z\u0016@\u001e@\u0001\u0015\u0013Y\u0000P\u0013Q\u000b\u0015\u0001P\u0006"))))));
      throw recoveredValue10;
   }

   private void spr_u215B__u2500_(com.spire.presentation.packages.sprgom arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkqm)(this)).spr_u2018_;
      int recoveredValue1 = com.spire.presentation.packages.sprkqm.spr_u203C_;
      int recoveredValue2 = (recoveredValue0 & recoveredValue1);
      if (!(recoveredValue2 != 0)) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprkqm)(this)).spr_u2018_;
         int recoveredValue4 = com.spire.presentation.packages.sprkqm.spr_u203C_;
         int recoveredValue5 = (recoveredValue3 | recoveredValue4);
         ((com.spire.presentation.packages.sprkqm)(this)).spr_u2018_ = recoveredValue5;
         java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprgom)(arg0)).spr_u2540_();
         ((com.spire.presentation.packages.sprkqm)(this)).spr_u2020_ = recoveredValue6;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprfvca.spr_u2156__u201C_((java.lang.String)(("\u0017U\"B<H<YrL>_7L6Tr^7Y"))))));
      throw recoveredValue10;
   }
}
