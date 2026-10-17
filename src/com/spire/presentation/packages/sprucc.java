package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;

public class sprucc extends sprcrb {
   private int spr_u203B_;
   private int spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_;
   private boolean spr_u2031_;

   public sprucc(String s, sprtzd sprtzd, boolean i, int j, int k, int l, int i1) {
      super(s, sprtzd);
      this.spr_u2031_ = (boolean)i;
      this.spr_u2046_ = j;
      this.spr_u00A7_ = k;
      this.spr_u203B_ = l;
      this.spr_u2122_ = i1;
   }

   @Override
   public javax.crypto.SecretKey engineGenerateSecret(java.security.spec.KeySpec arg0) throws java.security.spec.InvalidKeySpecException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof javax.crypto.spec.PBEKeySpec);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         javax.crypto.spec.PBEKeySpec recoveredValue1 = (javax.crypto.spec.PBEKeySpec)((java.lang.Object)(arg0));
         javax.crypto.spec.PBEKeySpec recoveredValue2 = recoveredValue1;
         byte[] recoveredValue3 = ((javax.crypto.spec.PBEKeySpec)(recoveredValue1)).getSalt();
         if (!(recoveredValue3 != null)) {
            com.spire.presentation.packages.sprmpb recoveredValue11 = new com.spire.presentation.packages.sprmpb((java.lang.String)((((com.spire.presentation.packages.sprcrb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprcrb)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2046_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u00A7_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u203B_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2122_)), (javax.crypto.spec.PBEKeySpec)(recoveredValue2), (com.spire.presentation.packages.sprt)(null));
            return (javax.crypto.SecretKey)(recoveredValue11);
         }
         boolean recoveredValue12 = ((com.spire.presentation.packages.sprucc)(this)).spr_u2031_;
         if ((recoveredValue12 ? 1 : 0) == 0) {
            int recoveredValue13 = ((com.spire.presentation.packages.sprucc)(this)).spr_u2046_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprucc)(this)).spr_u00A7_;
            int recoveredValue15 = ((com.spire.presentation.packages.sprucc)(this)).spr_u203B_;
            com.spire.presentation.packages.sprt recoveredValue16 = com.spire.presentation.packages.sprvqb.spr_u00A9__u2022_((javax.crypto.spec.PBEKeySpec)(recoveredValue2), (int)(recoveredValue13), (int)(recoveredValue14), (int)(recoveredValue15));
            com.spire.presentation.packages.sprt recoveredValue17 = recoveredValue16;
            boolean recoveredValue18 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprnjd);
            if ((recoveredValue18 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprnld recoveredValue19 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.sprnld recoveredValue20 = recoveredValue19;
               byte[] recoveredValue21 = ((com.spire.presentation.packages.sprnld)(recoveredValue19)).spr_u2447_();
               com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue21));
               com.spire.presentation.packages.sprmpb recoveredValue29 = new com.spire.presentation.packages.sprmpb((java.lang.String)((((com.spire.presentation.packages.sprcrb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprcrb)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2046_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u00A7_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u203B_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2122_)), (javax.crypto.spec.PBEKeySpec)(recoveredValue2), (com.spire.presentation.packages.sprt)(recoveredValue17));
               return (javax.crypto.SecretKey)(recoveredValue29);
            } else {
               com.spire.presentation.packages.sprnjd recoveredValue30 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.sprt recoveredValue31 = ((com.spire.presentation.packages.sprnjd)(recoveredValue30)).spr_u25D1_();
               com.spire.presentation.packages.sprnld recoveredValue32 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue31));
               com.spire.presentation.packages.sprnld recoveredValue33 = recoveredValue32;
               byte[] recoveredValue34 = ((com.spire.presentation.packages.sprnld)(recoveredValue32)).spr_u2447_();
               com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue34));
               com.spire.presentation.packages.sprmpb recoveredValue42 = new com.spire.presentation.packages.sprmpb((java.lang.String)((((com.spire.presentation.packages.sprcrb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprcrb)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2046_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u00A7_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u203B_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2122_)), (javax.crypto.spec.PBEKeySpec)(recoveredValue2), (com.spire.presentation.packages.sprt)(recoveredValue17));
               return (javax.crypto.SecretKey)(recoveredValue42);
            }
         } else {
            int recoveredValue43 = ((com.spire.presentation.packages.sprucc)(this)).spr_u2046_;
            int recoveredValue44 = ((com.spire.presentation.packages.sprucc)(this)).spr_u00A7_;
            int recoveredValue45 = ((com.spire.presentation.packages.sprucc)(this)).spr_u203B_;
            int recoveredValue46 = ((com.spire.presentation.packages.sprucc)(this)).spr_u2122_;
            com.spire.presentation.packages.sprt recoveredValue47 = com.spire.presentation.packages.sprvqb.spr_u257E__u2031_((javax.crypto.spec.PBEKeySpec)(recoveredValue2), (int)(recoveredValue43), (int)(recoveredValue44), (int)(recoveredValue45), (int)(recoveredValue46));
            com.spire.presentation.packages.sprt recoveredValue48 = recoveredValue47;
            boolean recoveredValue49 = ((java.lang.Object)(recoveredValue47) instanceof com.spire.presentation.packages.sprnjd);
            if ((recoveredValue49 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprnld recoveredValue50 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue48));
               com.spire.presentation.packages.sprnld recoveredValue51 = recoveredValue50;
               byte[] recoveredValue52 = ((com.spire.presentation.packages.sprnld)(recoveredValue50)).spr_u2447_();
               com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue52));
               com.spire.presentation.packages.sprmpb recoveredValue60 = new com.spire.presentation.packages.sprmpb((java.lang.String)((((com.spire.presentation.packages.sprcrb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprcrb)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2046_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u00A7_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u203B_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2122_)), (javax.crypto.spec.PBEKeySpec)(recoveredValue2), (com.spire.presentation.packages.sprt)(recoveredValue48));
               return (javax.crypto.SecretKey)(recoveredValue60);
            } else {
               com.spire.presentation.packages.sprnjd recoveredValue61 = (com.spire.presentation.packages.sprnjd)((java.lang.Object)(recoveredValue48));
               com.spire.presentation.packages.sprt recoveredValue62 = ((com.spire.presentation.packages.sprnjd)(recoveredValue61)).spr_u25D1_();
               com.spire.presentation.packages.sprnld recoveredValue63 = (com.spire.presentation.packages.sprnld)((java.lang.Object)(recoveredValue62));
               com.spire.presentation.packages.sprnld recoveredValue64 = recoveredValue63;
               byte[] recoveredValue65 = ((com.spire.presentation.packages.sprnld)(recoveredValue63)).spr_u2447_();
               com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue65));
               com.spire.presentation.packages.sprmpb recoveredValue73 = new com.spire.presentation.packages.sprmpb((java.lang.String)((((com.spire.presentation.packages.sprcrb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprcrb)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2046_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u00A7_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u203B_)), (int)((((com.spire.presentation.packages.sprucc)(this)).spr_u2122_)), (javax.crypto.spec.PBEKeySpec)(recoveredValue2), (com.spire.presentation.packages.sprt)(recoveredValue48));
               return (javax.crypto.SecretKey)(recoveredValue73);
            }
         }
      }
      java.security.spec.InvalidKeySpecException recoveredValue77 = new java.security.spec.InvalidKeySpecException((java.lang.String)((com.spire.presentation.packages.sprhao.spr_u2156__u201C_((java.lang.String)(("@{\u007fte|m5BppFypj"))))));
      throw recoveredValue77;
   }
}
