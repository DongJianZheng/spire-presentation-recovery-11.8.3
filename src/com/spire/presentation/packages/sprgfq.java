package com.spire.presentation.packages;

import java.io.IOException;

public class sprgfq extends sprcqp {
   // $VF: synthetic field
   public final sprfcq spr_u201D_;
   // $VF: synthetic field
   public final sprgjq spr_u2031_;

   public void close() throws IOException {
      this.spr_u201D_.close();
      super.close();
   }

   public sprgfq(sprgjq arg0, sprrca arg1, sprfcq arg2) {
      
      super(arg1);
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg2;
   }
}
