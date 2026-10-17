package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrff extends sprhhf {
   public BigInteger spr_u201D_;

   public static com.spire.presentation.packages.sprrff spr_u3181__u222D_(com.spire.presentation.packages.sprrff arg0, com.spire.presentation.packages.sprrff arg1) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprrff)(arg0)).spr_u201D_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((com.spire.presentation.packages.sprrff)(arg1)).spr_u201D_;
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue1)).multiply((java.math.BigInteger)(recoveredValue3));
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprxaf recoveredValue6 = com.spire.presentation.packages.sprxaf.spr_u250A__u2020_((java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(recoveredValue1));
      com.spire.presentation.packages.sprxaf recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprsgf recoveredValue8 = ((com.spire.presentation.packages.sprhhf)(arg0)).spr_u201D_;
      java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprsgf)(recoveredValue8)).clone();
      com.spire.presentation.packages.sprsgf recoveredValue10 = (com.spire.presentation.packages.sprsgf)(recoveredValue9);
      com.spire.presentation.packages.sprsgf recoveredValue11 = recoveredValue10;
      java.math.BigInteger recoveredValue12 = ((com.spire.presentation.packages.sprxaf)(recoveredValue7)).spr_u201D_;
      java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(recoveredValue12)).multiply((java.math.BigInteger)(recoveredValue3));
      ((com.spire.presentation.packages.sprsgf)(recoveredValue11)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue13));
      com.spire.presentation.packages.sprsgf recoveredValue14 = ((com.spire.presentation.packages.sprhhf)(arg1)).spr_u201D_;
      java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprsgf)(recoveredValue14)).clone();
      com.spire.presentation.packages.sprsgf recoveredValue16 = (com.spire.presentation.packages.sprsgf)(recoveredValue15);
      com.spire.presentation.packages.sprsgf recoveredValue17 = recoveredValue16;
      java.math.BigInteger recoveredValue18 = ((com.spire.presentation.packages.sprxaf)(recoveredValue7)).spr_u2031_;
      java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).multiply((java.math.BigInteger)(recoveredValue1));
      ((com.spire.presentation.packages.sprsgf)(recoveredValue17)).spr_u232D__u2020_((java.math.BigInteger)(recoveredValue19));
      ((com.spire.presentation.packages.sprsgf)(recoveredValue11)).spr_u2555__u222D_((com.spire.presentation.packages.sprsgf)(recoveredValue17));
      ((com.spire.presentation.packages.sprsgf)(recoveredValue11)).spr_u2103__u2021_((java.math.BigInteger)(recoveredValue5));
      com.spire.presentation.packages.sprrff recoveredValue21 = new com.spire.presentation.packages.sprrff((com.spire.presentation.packages.sprsgf)(recoveredValue11), (java.math.BigInteger)(null), (java.math.BigInteger)(recoveredValue5));
      return (com.spire.presentation.packages.sprrff)(recoveredValue21);
   }

   public sprrff(sprsgf sprsgf, BigInteger biginteger, BigInteger biginteger1) {
      super(sprsgf, biginteger);
      this.spr_u201D_ = biginteger1;
   }
}
