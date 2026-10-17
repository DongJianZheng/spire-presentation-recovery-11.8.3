package com.spire.presentation.packages;

import com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod;

public final class sprstp {
   public final sprvrp spr_u00A9_;
   public static final sprvrp spr_u2019_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0003&\u00070\u001c,\u001b"));
   public final sprvrp spr_u00B6_;
   public static final sprvrp spr_u201C_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("O3\u00147\u001d"));
   public static final sprvrp spr_u2018_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u00146\u0001+\u001a1\u001c7\f"));
   public static final sprvrp spr_u2020_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("0ziaodo"));
   public static final sprvrp spr_u2026_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("O0\u0001\"\u00016\u0006"));
   public final int spr_u203C_;
   public static final sprvrp spr_u201D_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("0aez~"));
   public static final sprvrp spr_u2031_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("0do}bfn"));

      public sprstp(java.lang.String arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprvrp recoveredValue0 = com.spire.presentation.packages.sprvrp.spr_u253C__u2536_((java.lang.String)(arg0));
      com.spire.presentation.packages.sprvrp recoveredValue1 = com.spire.presentation.packages.sprvrp.spr_u253C__u2536_((java.lang.String)(arg1));
      this((com.spire.presentation.packages.sprvrp)(recoveredValue0), (com.spire.presentation.packages.sprvrp)(recoveredValue1));
      return;
   }


   @Override
   public int hashCode() {
      int i = 17;
      i = 31 * i + this.spr_u00B6_.hashCode();
      return 31 * i + this.spr_u00A9_.hashCode();
   }

   @Override
   public String toString() {
      String s = sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */(",y3*,y");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u00B6_.spr_u3180__u252B_/* $VF was: sprㆀ┫ */();
      aobject[1] = this.spr_u00A9_.spr_u3180__u252B_/* $VF was: sprㆀ┫ */();
      return String.format(s, aobject);
   }

      public sprstp(com.spire.presentation.packages.sprvrp arg0, com.spire.presentation.packages.sprvrp arg1) {
      super();
      this.spr_u00B6_ = arg0;
      this.spr_u00A9_ = arg1;
      int recoveredValue0 = ((com.spire.presentation.packages.sprvrp)(arg0)).spr_u2339_();
      int recoveredValue1 = (32 + recoveredValue0);
      int recoveredValue2 = ((com.spire.presentation.packages.sprvrp)(arg1)).spr_u2339_();
      int recoveredValue3 = (recoveredValue1 + recoveredValue2);
      this.spr_u203C_ = recoveredValue3;
      return;
   }


      public sprstp(com.spire.presentation.packages.sprvrp arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprvrp recoveredValue0 = com.spire.presentation.packages.sprvrp.spr_u253C__u2536_((java.lang.String)(arg1));
      this((com.spire.presentation.packages.sprvrp)(arg0), (com.spire.presentation.packages.sprvrp)(recoveredValue0));
      return;
   }


   @Override
   public boolean equals(Object object) {
      if (object instanceof sprstp) {
         sprstp sprstp = (sprstp)object;
         return this.spr_u00B6_.equals(sprstp.spr_u00B6_) && this.spr_u00A9_.equals(sprstp.spr_u00A9_);
      } else {
         return false;
      }
   }
}
