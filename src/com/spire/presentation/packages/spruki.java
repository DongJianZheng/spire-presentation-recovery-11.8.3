package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;

public class spruki extends sprodi {
   private int spr_u2042_;
   private int spr_u2030_;
   private int spr_uFE3C_;
   private int spr_u2023_;
   private boolean spr_u2031_;

   @Override
   public javax.crypto.SecretKey engineGenerateSecret(java.security.spec.KeySpec arg0) throws java.security.spec.InvalidKeySpecException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof javax.crypto.spec.PBEKeySpec);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         javax.crypto.spec.PBEKeySpec recoveredValue1 = (javax.crypto.spec.PBEKeySpec)((java.lang.Object)(arg0));
         javax.crypto.spec.PBEKeySpec recoveredValue2 = recoveredValue1;
         byte[] recoveredValue3 = ((javax.crypto.spec.PBEKeySpec)(recoveredValue1)).getSalt();
         if (!(recoveredValue3 != null)) {
            int recoveredValue4 = ((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_;
            if (recoveredValue4 == 0) {
               char[] recoveredValue6;
               int recoveredValue7;
               com.spire.presentation.packages.sprhhl recoveredValue13;
               com.spire.presentation.packages.sproak recoveredValue14 = new com.spire.presentation.packages.sproak((switch (0) { default -> {
                  recoveredValue6 = ((javax.crypto.spec.PBEKeySpec)(recoveredValue2)).getPassword();
                  recoveredValue7 = ((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_;
                  joinrecoveredValue8: {
         if (recoveredValue7 != 0) {
                  com.spire.presentation.packages.sprhhl recoveredValue9 = com.spire.presentation.packages.sprhhl.spr_u203C_;
                  recoveredValue13 = (com.spire.presentation.packages.sprhhl)(recoveredValue9);
                  break joinrecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprhhl recoveredValue11 = com.spire.presentation.packages.sprhhl.spr_u201D_;
                  recoveredValue13 = (com.spire.presentation.packages.sprhhl)(recoveredValue11);
                  break joinrecoveredValue8;
               }
               }
                  yield (char[])(recoveredValue6);
               } }), (com.spire.presentation.packages.sprgn)(recoveredValue13));
               return (javax.crypto.SecretKey)(recoveredValue14);
            } else {
               int recoveredValue15 = ((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_;
               if (!(recoveredValue15 != 4)) {
                  char[] recoveredValue17;
                  int recoveredValue18;
                  com.spire.presentation.packages.sprhhl recoveredValue24;
                  com.spire.presentation.packages.sproak recoveredValue25 = new com.spire.presentation.packages.sproak((switch (0) { default -> {
                     recoveredValue17 = ((javax.crypto.spec.PBEKeySpec)(recoveredValue2)).getPassword();
                     recoveredValue18 = ((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_;
                     joinrecoveredValue19: {
            if (recoveredValue18 != 0) {
                     com.spire.presentation.packages.sprhhl recoveredValue20 = com.spire.presentation.packages.sprhhl.spr_u203C_;
                     recoveredValue24 = (com.spire.presentation.packages.sprhhl)(recoveredValue20);
                     break joinrecoveredValue19;
                  } else {
                     com.spire.presentation.packages.sprhhl recoveredValue22 = com.spire.presentation.packages.sprhhl.spr_u201D_;
                     recoveredValue24 = (com.spire.presentation.packages.sprhhl)(recoveredValue22);
                     break joinrecoveredValue19;
                  }
                  }
                     yield (char[])(recoveredValue17);
                  } }), (com.spire.presentation.packages.sprgn)(recoveredValue24));
                  return (javax.crypto.SecretKey)(recoveredValue25);
               }
               com.spire.presentation.packages.sprgbi recoveredValue33 = new com.spire.presentation.packages.sprgbi((java.lang.String)((((com.spire.presentation.packages.sprodi)(this)).spr_u2031_)), (com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprodi)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_u2042_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_u2030_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_u2023_)), (javax.crypto.spec.PBEKeySpec)(recoveredValue2), (com.spire.presentation.packages.sprbj)(null));
               return (javax.crypto.SecretKey)(recoveredValue33);
            }
         }
         boolean recoveredValue34 = ((com.spire.presentation.packages.spruki)(this)).spr_u2031_;
         com.spire.presentation.packages.sprbj recoveredValue49;
         com.spire.presentation.packages.sprbj recoveredValue50;
         joinrecoveredValue35: {
   if ((recoveredValue34 ? 1 : 0) == 0) {
            int recoveredValue36 = ((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_;
            int recoveredValue37 = ((com.spire.presentation.packages.spruki)(this)).spr_u2042_;
            int recoveredValue38 = ((com.spire.presentation.packages.spruki)(this)).spr_u2030_;
            com.spire.presentation.packages.sprbj recoveredValue39 = com.spire.presentation.packages.sprjdi.spr_u00A9__u2022_((javax.crypto.spec.PBEKeySpec)(recoveredValue2), (int)(recoveredValue36), (int)(recoveredValue37), (int)(recoveredValue38));
            com.spire.presentation.packages.sprbj recoveredValue40 = recoveredValue39;
            recoveredValue49 = (com.spire.presentation.packages.sprbj)(recoveredValue40);
   recoveredValue50 = (com.spire.presentation.packages.sprbj)(recoveredValue39);
            break joinrecoveredValue35;
         } else {
            int recoveredValue42 = ((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_;
            int recoveredValue43 = ((com.spire.presentation.packages.spruki)(this)).spr_u2042_;
            int recoveredValue44 = ((com.spire.presentation.packages.spruki)(this)).spr_u2030_;
            int recoveredValue45 = ((com.spire.presentation.packages.spruki)(this)).spr_u2023_;
            com.spire.presentation.packages.sprbj recoveredValue46 = com.spire.presentation.packages.sprjdi.spr_u257E__u2031_((javax.crypto.spec.PBEKeySpec)(recoveredValue2), (int)(recoveredValue42), (int)(recoveredValue43), (int)(recoveredValue44), (int)(recoveredValue45));
            com.spire.presentation.packages.sprbj recoveredValue47 = recoveredValue46;
            recoveredValue49 = (com.spire.presentation.packages.sprbj)(recoveredValue47);
   recoveredValue50 = (com.spire.presentation.packages.sprbj)(recoveredValue46);
            break joinrecoveredValue35;
         }
         }
         boolean recoveredValue51 = ((java.lang.Object)(recoveredValue50) instanceof com.spire.presentation.packages.sprkpk);
         com.spire.presentation.packages.sprtpk recoveredValue61;
         com.spire.presentation.packages.sprtpk recoveredValue62;
         joinrecoveredValue52: {
   if ((recoveredValue51 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprtpk recoveredValue53 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue49));
            com.spire.presentation.packages.sprtpk recoveredValue54 = recoveredValue53;
            recoveredValue61 = (com.spire.presentation.packages.sprtpk)(recoveredValue54);
   recoveredValue62 = (com.spire.presentation.packages.sprtpk)(recoveredValue53);
            break joinrecoveredValue52;
         } else {
            com.spire.presentation.packages.sprkpk recoveredValue56 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue49));
            com.spire.presentation.packages.sprbj recoveredValue57 = ((com.spire.presentation.packages.sprkpk)(recoveredValue56)).spr_u25D1_();
            com.spire.presentation.packages.sprtpk recoveredValue58 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue57));
            com.spire.presentation.packages.sprtpk recoveredValue59 = recoveredValue58;
            recoveredValue61 = (com.spire.presentation.packages.sprtpk)(recoveredValue59);
   recoveredValue62 = (com.spire.presentation.packages.sprtpk)(recoveredValue58);
            break joinrecoveredValue52;
         }
         }
         byte[] recoveredValue63 = ((com.spire.presentation.packages.sprtpk)(recoveredValue62)).spr_u2447_();
         com.spire.presentation.packages.sproal.spr_u2509__u2030_((byte[])(recoveredValue63));
         com.spire.presentation.packages.sprgbi recoveredValue71 = new com.spire.presentation.packages.sprgbi((java.lang.String)((((com.spire.presentation.packages.sprodi)(this)).spr_u2031_)), (com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprodi)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_uFE3C_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_u2042_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_u2030_)), (int)((((com.spire.presentation.packages.spruki)(this)).spr_u2023_)), (javax.crypto.spec.PBEKeySpec)(recoveredValue2), (com.spire.presentation.packages.sprbj)(recoveredValue49));
         return (javax.crypto.SecretKey)(recoveredValue71);
      }
      java.security.spec.InvalidKeySpecException recoveredValue75 = new java.security.spec.InvalidKeySpecException((java.lang.String)((com.spire.presentation.packages.spruaka.spr_u2156__u201C_((java.lang.String)(("0\r\u000f\u0002\u0015\n\u001dC2\u0006\u00000\t\u0006\u001a"))))));
      throw recoveredValue75;
   }

   public spruki(String s, sprlem sprlem, boolean i, int j, int k, int l, int i1) {
      super(s, sprlem);
      this.spr_u2031_ = (boolean)i;
      this.spr_uFE3C_ = j;
      this.spr_u2042_ = k;
      this.spr_u2030_ = l;
      this.spr_u2023_ = i1;
   }
}
