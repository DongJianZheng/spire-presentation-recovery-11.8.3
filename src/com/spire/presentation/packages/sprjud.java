package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprjud {
   private final List spr_u201D_;
   private final List spr_u2031_;

      public sprjud(com.spire.presentation.packages.sprcyd arg0) {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList((int)(1));
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2031_ = null;
      java.util.List recoveredValue2 = ((com.spire.presentation.packages.sprjud)(this)).spr_u201D_;
      com.spire.presentation.packages.sprcge recoveredValue3 = ((com.spire.presentation.packages.sprcyd)(arg0)).spr_u2509__u201D_();
      boolean recoveredValue4 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue3));
      return;
   }


      public sprjud(com.spire.presentation.packages.spro arg0, com.spire.presentation.packages.spro arg1) throws com.spire.presentation.packages.sprlqd {
      super();
      java.util.List recoveredValue0 = com.spire.presentation.packages.sprerd.spr_u2242__u21A0_((com.spire.presentation.packages.spro)(arg0));
      this.spr_u201D_ = recoveredValue0;
      if (!(arg1 == null)) {
         java.util.List recoveredValue1 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg1));
         this.spr_u2031_ = recoveredValue1;
         return;
      }
      this.spr_u2031_ = null;
      return;
   }


   public sprzsd spr_u2023_/* $VF was: spr‣ */() {
      return this.spr_u2031_ != null
         ? new sprzsd(new sprrve(sprerd.spr_u2013__u21A0_/* $VF was: spr–↠ */(this.spr_u201D_), sprerd.spr_u2013__u21A0_/* $VF was: spr–↠ */(this.spr_u2031_)))
         : new sprzsd(new sprrve(sprerd.spr_u2013__u21A0_/* $VF was: spr–↠ */(this.spr_u201D_), null));
   }

      public sprjud(com.spire.presentation.packages.spro arg0) throws com.spire.presentation.packages.sprlqd {
      this((com.spire.presentation.packages.spro)(arg0), (com.spire.presentation.packages.spro)(null));
      return;
   }

}
