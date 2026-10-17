package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.HashSet;
import java.util.Set;

public class sprrpf extends ObjectInputStream {
   private static final Set spr_u203C_ = new HashSet();
   private boolean spr_u201D_ = false;
   private final Class spr_u2031_;

   public sprrpf(Class oclass, InputStream inputstream) throws IOException {
      super(inputstream);
      this.spr_u2031_ = oclass;
   }

      public java.lang.Class<?> resolveClass(java.io.ObjectStreamClass arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprrpf)(this)).spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         java.util.Set recoveredValue1 = com.spire.presentation.packages.sprrpf.spr_u203C_;
         java.lang.String recoveredValue2 = ((java.io.ObjectStreamClass)(arg0)).getName();
         boolean recoveredValue3 = ((java.util.Set)(recoveredValue1)).contains((java.lang.Object)(recoveredValue2));
         if (!((recoveredValue3 ? 1 : 0) != 0)) {
            java.io.InvalidClassException recoveredValue8 = new java.io.InvalidClassException((java.lang.String)((com.spire.presentation.packages.sprdfaa.spr_u2156__u201C_((java.lang.String)(("\u0014Z\u0004L\u0011Q\u0002@\u0004PAW\rU\u0012G[\u0014"))))), (java.lang.String)((((java.io.ObjectStreamClass)(arg0)).getName())));
            throw recoveredValue8;
         }
         java.lang.Class recoveredValue9 = super.resolveClass((java.io.ObjectStreamClass)(arg0));
         return (java.lang.Class<?>)((java.lang.Class)(recoveredValue9));
      } else {
         java.lang.String recoveredValue10 = ((java.io.ObjectStreamClass)(arg0)).getName();
         java.lang.Class recoveredValue11 = ((com.spire.presentation.packages.sprrpf)(this)).spr_u2031_;
         java.lang.String recoveredValue12 = ((java.lang.Class)(recoveredValue11)).getName();
         boolean recoveredValue13 = ((java.lang.String)(recoveredValue10)).equals((java.lang.Object)(recoveredValue12));
         if (!((recoveredValue13 ? 1 : 0) != 0)) {
            java.io.InvalidClassException recoveredValue18 = new java.io.InvalidClassException((java.lang.String)((com.spire.presentation.packages.sprnraa.spr_u2156__u201C_((java.lang.String)(("K0[&N;]*[:\u001e=R?M-\u0004~"))))), (java.lang.String)((((java.io.ObjectStreamClass)(arg0)).getName())));
            throw recoveredValue18;
         }
         ((com.spire.presentation.packages.sprrpf)(this)).spr_u201D_ = ((1 & 1) != 0);
         java.lang.Class recoveredValue19 = super.resolveClass((java.io.ObjectStreamClass)(arg0));
         return (java.lang.Class<?>)((java.lang.Class)(recoveredValue19));
      }
   }


   static {
      spr_u203C_.add(sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4_(_pK*W2\u0010\nL;[\u0013_."));
      spr_u203C_.add(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0000B\u0000\u001a\rU\u000fSO}\u000f@\u0004S\u0004F"));
      spr_u203C_.add(sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("T?H?\u00102_0Ypp+S<[,"));
      spr_u203C_.add("com.spire.presentation.packages.sprqsf");
      spr_u203C_.add(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0000B\u0000\u001a\u0014@\bXOu\u0013F\u0000M-]\u0012@"));
      spr_u203C_.add("com.spire.presentation.packages.sprknf");
      spr_u203C_.add(sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001c"));
      spr_u203C_.add(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bU\u0017UOA\u0015]\r\u001a-]\u000f_\u0004P-]\u0012@"));
      spr_u203C_.add(sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4_(_pK*W2\u0010\rJ?]5"));
      spr_u203C_.add(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bU\u0017UOA\u0015]\r\u001a7Q\u0002@\u000eF"));
      spr_u203C_.add(sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005r4_(_pR?P9\u0010\u0011\\4[=Je"));
      spr_u203C_.add("com.spire.presentation.packages.sprrof");
   }
}
