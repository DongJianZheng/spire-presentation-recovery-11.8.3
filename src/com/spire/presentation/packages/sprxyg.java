package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;

public class sprxyg extends sprerg {
   private final sprrbh spr_u2020_;
   private final OutputStream spr_u2026_;
   private final String spr_u203C_;
   private final Date spr_u201D_;
   private final char spr_u2031_;

   @Override
   public void close() throws java.io.IOException {
      super.close();
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprerg)(this)).spr_u201D_;
      com.spire.presentation.packages.sprzxg recoveredValue1 = (com.spire.presentation.packages.sprzxg)(recoveredValue0);
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprzxg)(recoveredValue1)).spr_u322B__u20E1__u232C_();
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprzxg)(recoveredValue1)).size();
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprrbh recoveredValue6 = ((com.spire.presentation.packages.sprxyg)(this)).spr_u2020_;
      java.io.OutputStream recoveredValue7 = ((com.spire.presentation.packages.sprxyg)(this)).spr_u2026_;
      char recoveredValue8 = ((com.spire.presentation.packages.sprxyg)(this)).spr_u2031_;
      java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprxyg)(this)).spr_u203C_;
      long recoveredValue10 = (long)(recoveredValue5);
      java.util.Date recoveredValue11 = ((com.spire.presentation.packages.sprxyg)(this)).spr_u201D_;
      java.io.OutputStream recoveredValue12 = ((com.spire.presentation.packages.sprrbh)(recoveredValue6)).spr_u215F__u232C_((java.io.OutputStream)(recoveredValue7), (char)(recoveredValue8), (java.lang.String)(recoveredValue9), (long)(recoveredValue10), (java.util.Date)(recoveredValue11));
      ((java.io.OutputStream)(recoveredValue12)).write((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue5));
      ((java.io.OutputStream)(recoveredValue12)).close();
      ((com.spire.presentation.packages.sprzxg)(recoveredValue1)).spr_u2510__u232C_();
      return;
   }

   public sprxyg(OutputStream outputstream, sprrbh sprrbh, char i, String s, Date date) {
      super(new sprzxg(), i == 98);
      this.spr_u2026_ = outputstream;
      this.spr_u2020_ = sprrbh;
      this.spr_u2031_ = (char)i;
      this.spr_u203C_ = s;
      this.spr_u201D_ = date;
   }
}
