package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprwum extends sprqqe {
   public static final sprwum spr_u2020_ = new sprwum(3);
   public static final sprwum spr_u2026_ = new sprwum(1);
   private sprqvg spr_u203C_;
   public static final sprwum spr_u201D_ = new sprwum(4);
   public static final sprwum spr_u2031_ = new sprwum(2);

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprwum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprwum)(null);
         } else {
            com.spire.presentation.packages.sprwum recoveredValue3 = new com.spire.presentation.packages.sprwum((com.spire.presentation.packages.sprqvg)((com.spire.presentation.packages.sprqvg.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprwum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwum recoveredValue4 = (com.spire.presentation.packages.sprwum)(arg0);
         return (com.spire.presentation.packages.sprwum)(recoveredValue4);
      }
   }

   

   @Override
   public String toString() {
      int i = this.spr_u203C_.spr_u2122__u232E_/* $VF was: spr™⌮ */();
      return new StringBuilder()
         .insert(0, "")
         .append(i)
         .append(
            i == spr_u2026_.spr_u203C_.spr_u2122__u232E_/* $VF was: spr™⌮ */()
               ? sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001d\u0018\u001aa")
               : (
                  i == spr_u2031_.spr_u203C_.spr_u2122__u232E_/* $VF was: spr™⌮ */()
                     ? sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013:h(\u0012")
                     : (
                        i == spr_u2020_.spr_u203C_.spr_u2122__u232E_/* $VF was: spr™⌮ */()
                           ? sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001e\u000e\u0003\u001da")
                           : (
                              i == spr_u201D_.spr_u203C_.spr_u2122__u232E_/* $VF was: spr™⌮ */()
                                 ? sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dx/k(\u0012")
                                 : sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("w")
                           )
                     )
               )
         )
         .toString();
   }

   public static sprwum spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprqvg.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   private sprwum(com.spire.presentation.packages.sprqvg arg0) {
      super();
      this.spr_u203C_ = arg0;
      return;
   }

   public sprwum(int arg0) {
      super();
      com.spire.presentation.packages.sprqvg recoveredValue1 = new com.spire.presentation.packages.sprqvg((int)(arg0));
      this.spr_u203C_ = recoveredValue1;
      return;
   }
}
