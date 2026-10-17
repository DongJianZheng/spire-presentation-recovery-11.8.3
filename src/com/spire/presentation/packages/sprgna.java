package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprgna extends sprvqa {
   public BigInteger spr_u2031_;

   public static com.spire.presentation.packages.sprgna spr_u254B__u2021_(com.spire.presentation.packages.sprgna arg0, com.spire.presentation.packages.sprgna arg1) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprgna)(arg0)).spr_u2031_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((com.spire.presentation.packages.sprgna)(arg1)).spr_u2031_;
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue1)).multiply((java.math.BigInteger)(recoveredValue3));
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprfma recoveredValue6 = com.spire.presentation.packages.sprfma.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(recoveredValue1));
      com.spire.presentation.packages.sprfma recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprwna recoveredValue8 = ((com.spire.presentation.packages.sprvqa)(arg0)).spr_u2031_;
      java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprwna)(recoveredValue8)).clone();
      com.spire.presentation.packages.sprwna recoveredValue10 = (com.spire.presentation.packages.sprwna)(recoveredValue9);
      com.spire.presentation.packages.sprwna recoveredValue11 = recoveredValue10;
      java.math.BigInteger recoveredValue12 = ((com.spire.presentation.packages.sprfma)(recoveredValue7)).spr_u203C_;
      java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(recoveredValue12)).multiply((java.math.BigInteger)(recoveredValue3));
      ((com.spire.presentation.packages.sprwna)(recoveredValue11)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue13));
      com.spire.presentation.packages.sprwna recoveredValue14 = ((com.spire.presentation.packages.sprvqa)(arg1)).spr_u2031_;
      java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprwna)(recoveredValue14)).clone();
      com.spire.presentation.packages.sprwna recoveredValue16 = (com.spire.presentation.packages.sprwna)(recoveredValue15);
      com.spire.presentation.packages.sprwna recoveredValue17 = recoveredValue16;
      java.math.BigInteger recoveredValue18 = ((com.spire.presentation.packages.sprfma)(recoveredValue7)).spr_u201D_;
      java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).multiply((java.math.BigInteger)(recoveredValue1));
      ((com.spire.presentation.packages.sprwna)(recoveredValue17)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue19));
      ((com.spire.presentation.packages.sprwna)(recoveredValue11)).spr_u2546__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue17));
      ((com.spire.presentation.packages.sprwna)(recoveredValue11)).spr_u2103__u2021_((java.math.BigInteger)(recoveredValue5));
      com.spire.presentation.packages.sprgna recoveredValue21 = new com.spire.presentation.packages.sprgna((com.spire.presentation.packages.sprwna)(recoveredValue11), (java.math.BigInteger)(null), (java.math.BigInteger)(recoveredValue5));
      return (com.spire.presentation.packages.sprgna)(recoveredValue21);
   }

   public sprgna(sprwna sprwna, BigInteger biginteger, BigInteger biginteger1) {
      super(sprwna, biginteger);
      this.spr_u2031_ = biginteger1;
   }
}
