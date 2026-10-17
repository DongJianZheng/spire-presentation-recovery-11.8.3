package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprytk extends sprhsk {
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(2L);
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private BigInteger spr_u2031_;

   public sprytk(BigInteger biginteger, sprmqk sprmqk) {
      super(false, sprmqk);
      this.spr_u2031_ = this.spr_u25A6__u2444_/* $VF was: spr▦⑄ */(biginteger, sprmqk);
   }

   public BigInteger spr_u3181_() {
      return this.spr_u2031_;
   }

   private java.math.BigInteger spr_u25A6__u2444_(java.math.BigInteger arg0, com.spire.presentation.packages.sprmqk arg1) {
      if (!(arg1 == null)) {
         java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprytk.spr_u203C_;
         int recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).compareTo((java.math.BigInteger)(arg0));
         if (recoveredValue1 > 0) {
            java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(("$\u0002+C1W8\u00029M8Q}L2V}C-R8C/\u0002)M}@8\u00024L}A2P/G>V}E/M(R"))))));
            throw recoveredValue5;
         } else {
            java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprmqk)(arg1)).spr_u2523__u2046_();
            java.math.BigInteger recoveredValue7 = com.spire.presentation.packages.sprytk.spr_u203C_;
            java.math.BigInteger recoveredValue8 = ((java.math.BigInteger)(recoveredValue6)).subtract((java.math.BigInteger)(recoveredValue7));
            int recoveredValue9 = ((java.math.BigInteger)(recoveredValue8)).compareTo((java.math.BigInteger)(arg0));
            if (recoveredValue9 < 0) {
               java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(("$\u0002+C1W8\u00029M8Q}L2V}C-R8C/\u0002)M}@8\u00024L}A2P/G>V}E/M(R"))))));
               throw recoveredValue13;
            } else {
               java.math.BigInteger recoveredValue14 = com.spire.presentation.packages.sprytk.spr_u201D_;
               java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprmqk)(arg1)).spr_u322C__u20DD_();
               java.math.BigInteger recoveredValue16 = ((com.spire.presentation.packages.sprmqk)(arg1)).spr_u2523__u2046_();
               java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue15), (java.math.BigInteger)(recoveredValue16));
               boolean recoveredValue18 = ((java.math.BigInteger)(recoveredValue14)).equals((java.lang.Object)(recoveredValue17));
               if (!((recoveredValue18 ? 1 : 0) == 0)) {
                  return (java.math.BigInteger)(arg0);
               }
               java.lang.IllegalArgumentException recoveredValue22 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(("$\u0002+C1W8\u00029M8Q}L2V}C-R8C/\u0002)M}@8\u00024L}A2P/G>V}E/M(R"))))));
               throw recoveredValue22;
            }
         }
      }
      return (java.math.BigInteger)(arg0);
   }
}
