package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprgyh implements sprvg {
   private final OutputStream spr_u2031_;

   public sprgyh(OutputStream outputstream) {
      this.spr_u2031_ = outputstream;
   }

   @Override
   public void spr_u201D__u00AC_(com.spire.presentation.packages.sprho arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprfo recoveredValue0 = ((com.spire.presentation.packages.sprho)(arg0)).spr_u2242__u2013_();
      this.spr_u252D__u233C_((com.spire.presentation.packages.sprfo)(recoveredValue0));
      return;
   }

   private void spr_u252D__u233C_(com.spire.presentation.packages.sprfo arg0) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u232E__u00AC_();
      this.spr_u254B__u233B_((int)(recoveredValue0));
      java.io.OutputStream recoveredValue1 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      byte recoveredValue2 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2583_();
      ((java.io.OutputStream)(recoveredValue1)).write((int)(recoveredValue2));
      long recoveredValue3 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2031__u2013_();
      long recoveredValue4 = recoveredValue3;
      this.spr_u322D__u20DF__u233B_((long)(recoveredValue3));
      byte recoveredValue5 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2583_();
      switch (recoveredValue5) {
         case 1: {
         if (0 != 0) {
            com.spire.presentation.packages.sprfo recoveredValue6 = (com.spire.presentation.packages.sprfo)(arg0);
            looprecoveredValue7: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprfo recoveredValue8 = (com.spire.presentation.packages.sprfo)(recoveredValue6);
                  recoveredValue6 = recoveredValue8;
                  continue looprecoveredValue7;
               } else {
                  java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprfo)(recoveredValue6)).spr_u2540_();
                  java.util.List recoveredValue10 = (java.util.List)((java.lang.Object)(recoveredValue9));
                  java.util.Iterator recoveredValue11 = ((java.util.List)(recoveredValue10)).iterator();
                  java.util.Iterator recoveredValue12 = recoveredValue11;
                  java.util.Iterator recoveredValue13 = (java.util.Iterator)(recoveredValue11);
                  looprecoveredValue14: while (true) {
                     boolean recoveredValue15 = ((java.util.Iterator)(recoveredValue13)).hasNext();
                     if ((recoveredValue15 ? 1 : 0) == 0) {
                        return;
                     } else {
                        java.lang.Object recoveredValue16 = ((java.util.Iterator)(recoveredValue12)).next();
                        com.spire.presentation.packages.sprfo recoveredValue17 = (com.spire.presentation.packages.sprfo)((java.lang.Object)(recoveredValue16));
                        this.spr_u252D__u233C_((com.spire.presentation.packages.sprfo)(recoveredValue17));
                        java.util.Iterator recoveredValue18 = (java.util.Iterator)(recoveredValue12);
                        recoveredValue13 = recoveredValue18;
                        continue looprecoveredValue14;
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue19 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
            java.util.List recoveredValue20 = (java.util.List)((java.lang.Object)(recoveredValue19));
            java.util.Iterator recoveredValue21 = ((java.util.List)(recoveredValue20)).iterator();
            java.util.Iterator recoveredValue22 = recoveredValue21;
            java.util.Iterator recoveredValue23 = (java.util.Iterator)(recoveredValue21);
            looprecoveredValue24: while (true) {
               boolean recoveredValue25 = ((java.util.Iterator)(recoveredValue23)).hasNext();
               if ((recoveredValue25 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue26 = ((java.util.Iterator)(recoveredValue22)).next();
                  com.spire.presentation.packages.sprfo recoveredValue27 = (com.spire.presentation.packages.sprfo)((java.lang.Object)(recoveredValue26));
                  this.spr_u252D__u233C_((com.spire.presentation.packages.sprfo)(recoveredValue27));
                  java.util.Iterator recoveredValue28 = (java.util.Iterator)(recoveredValue22);
                  recoveredValue23 = recoveredValue28;
                  continue looprecoveredValue24;
               }
            }
         }
         }
         case 2: {
         java.lang.Object recoveredValue29 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.lang.Integer recoveredValue30 = (java.lang.Integer)((java.lang.Object)(recoveredValue29));
         int recoveredValue31 = ((java.lang.Integer)(recoveredValue30)).intValue();
         this.spr_u2536__u00AE_((int)(recoveredValue31));
         return;
         }
         case 3: {
         java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.lang.Long recoveredValue33 = (java.lang.Long)((java.lang.Object)(recoveredValue32));
         long recoveredValue34 = ((java.lang.Long)(recoveredValue33)).longValue();
         this.spr_u2542__u00AE_((long)(recoveredValue34));
         return;
         }
         case 4: {
         java.lang.Object recoveredValue35 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.math.BigInteger recoveredValue36 = (java.math.BigInteger)((java.lang.Object)(recoveredValue35));
         byte[] recoveredValue37 = ((java.math.BigInteger)(recoveredValue36)).toByteArray();
         byte[] recoveredValue38 = recoveredValue37;
         int recoveredValue39 = recoveredValue38.length;
         long recoveredValue40 = (long)(recoveredValue39);
         long recoveredValue41 = (recoveredValue4 - recoveredValue40);
         int recoveredValue42 = (int)(recoveredValue41);
         int recoveredValue43 = recoveredValue42;
         if (recoveredValue42 == 0) {
            java.io.OutputStream recoveredValue44 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
            ((java.io.OutputStream)(recoveredValue44)).write((byte[])(recoveredValue38));
            return;
         } else {
            byte recoveredValue45 = recoveredValue38[0];
            if (recoveredValue45 >= 0) {
               byte recoveredValue46 = (byte)(0);
               byte recoveredValue47 = recoveredValue46;
               int recoveredValue48 = 0;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(0);
               looprecoveredValue51: while (true) {
                  if (recoveredValue50 == recoveredValue43) {
                     java.io.OutputStream recoveredValue52 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
                     ((java.io.OutputStream)(recoveredValue52)).write((byte[])(recoveredValue38));
                     return;
                  } else {
                     int recoveredValue53 = recoveredValue49 + (1);
                     java.io.OutputStream recoveredValue54 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
                     ((java.io.OutputStream)(recoveredValue54)).write((int)(recoveredValue47));
                     int recoveredValue55 = (int)(recoveredValue53);
                     int recoveredValue56 = (int)(recoveredValue53);
                     recoveredValue49 = recoveredValue55;
                     recoveredValue50 = recoveredValue56;
                     continue looprecoveredValue51;
                  }
               }
            } else {
               byte recoveredValue57 = (byte)(255);
               byte recoveredValue58 = recoveredValue57;
               int recoveredValue59 = 0;
               int recoveredValue60 = (int)(recoveredValue59);
               int recoveredValue61 = (int)(0);
               looprecoveredValue62: while (true) {
                  if (recoveredValue61 == recoveredValue43) {
                     java.io.OutputStream recoveredValue63 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
                     ((java.io.OutputStream)(recoveredValue63)).write((byte[])(recoveredValue38));
                     return;
                  } else {
                     int recoveredValue64 = recoveredValue60 + (1);
                     java.io.OutputStream recoveredValue65 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
                     ((java.io.OutputStream)(recoveredValue65)).write((int)(recoveredValue58));
                     int recoveredValue66 = (int)(recoveredValue64);
                     int recoveredValue67 = (int)(recoveredValue64);
                     recoveredValue60 = recoveredValue66;
                     recoveredValue61 = recoveredValue67;
                     continue looprecoveredValue62;
                  }
               }
            }
         }
         }
         case 5: {
         java.lang.Object recoveredValue68 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.lang.Integer recoveredValue69 = (java.lang.Integer)((java.lang.Object)(recoveredValue68));
         int recoveredValue70 = ((java.lang.Integer)(recoveredValue69)).intValue();
         this.spr_u2536__u00AE_((int)(recoveredValue70));
         return;
         }
         case 6: {
         java.lang.Object recoveredValue71 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.lang.Boolean recoveredValue72 = (java.lang.Boolean)((java.lang.Object)(recoveredValue71));
         boolean recoveredValue73 = ((java.lang.Boolean)(recoveredValue72)).booleanValue();
         if ((recoveredValue73 ? 1 : 0) == 0) {
            this.spr_u2542__u00AE_((long)(0L));
            return;
         } else {
            this.spr_u2542__u00AE_((long)(1L));
            return;
         }
         }
         case 7: {
         java.io.OutputStream recoveredValue74 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
         java.lang.Object recoveredValue75 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.lang.String recoveredValue76 = (java.lang.String)((java.lang.Object)(recoveredValue75));
         byte[] recoveredValue77 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(recoveredValue76));
         ((java.io.OutputStream)(recoveredValue74)).write((byte[])(recoveredValue77));
         this.spr_uFE3C__u233C_((long)(recoveredValue4));
         return;
         }
         case 8: {
         java.io.OutputStream recoveredValue78 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
         java.lang.Object recoveredValue79 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         byte[] recoveredValue80 = (byte[])((java.lang.Object)(recoveredValue79));
         byte[] recoveredValue81 = (byte[])((java.lang.Object)(recoveredValue80));
         ((java.io.OutputStream)(recoveredValue78)).write((byte[])(recoveredValue81));
         this.spr_uFE3C__u233C_((long)(recoveredValue4));
         return;
         }
         case 9: {
         java.lang.Object recoveredValue82 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.util.Date recoveredValue83 = (java.util.Date)((java.lang.Object)(recoveredValue82));
         long recoveredValue84 = ((java.util.Date)(recoveredValue83)).getTime();
         this.spr_u2542__u00AE_((long)(recoveredValue84));
         return;
         }
         case 10: {
         java.lang.Object recoveredValue85 = ((com.spire.presentation.packages.sprfo)(arg0)).spr_u2540_();
         java.lang.Long recoveredValue86 = (java.lang.Long)((java.lang.Object)(recoveredValue85));
         int recoveredValue87 = ((java.lang.Long)(recoveredValue86)).intValue();
         this.spr_u2536__u00AE_((int)(recoveredValue87));
         return;
         }
         default: {
         return;
         }
      }
   }

   private void spr_u322D__u20DF__u233B_(long arg0) throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue1 = (arg0 >> 24);
      int recoveredValue2 = (int)(recoveredValue1);
      ((java.io.OutputStream)(recoveredValue0)).write((int)(recoveredValue2));
      java.io.OutputStream recoveredValue3 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue4 = (arg0 >> 16);
      int recoveredValue5 = (int)(recoveredValue4);
      ((java.io.OutputStream)(recoveredValue3)).write((int)(recoveredValue5));
      java.io.OutputStream recoveredValue6 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue7 = (arg0 >> 8);
      int recoveredValue8 = (int)(recoveredValue7);
      ((java.io.OutputStream)(recoveredValue6)).write((int)(recoveredValue8));
      java.io.OutputStream recoveredValue9 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      int recoveredValue10 = (int)(arg0);
      ((java.io.OutputStream)(recoveredValue9)).write((int)(recoveredValue10));
      return;
   }

   private void spr_u254B__u233B_(int arg0) throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      int recoveredValue1 = (arg0 >> 16);
      ((java.io.OutputStream)(recoveredValue0)).write((int)(recoveredValue1));
      java.io.OutputStream recoveredValue2 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      int recoveredValue3 = (arg0 >> 8);
      ((java.io.OutputStream)(recoveredValue2)).write((int)(recoveredValue3));
      java.io.OutputStream recoveredValue4 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      ((java.io.OutputStream)(recoveredValue4)).write((int)(arg0));
      return;
   }

   private void spr_u2542__u00AE_(long arg0) throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue1 = (arg0 >> 56);
      int recoveredValue2 = (int)(recoveredValue1);
      ((java.io.OutputStream)(recoveredValue0)).write((int)(recoveredValue2));
      java.io.OutputStream recoveredValue3 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue4 = (arg0 >> 48);
      int recoveredValue5 = (int)(recoveredValue4);
      ((java.io.OutputStream)(recoveredValue3)).write((int)(recoveredValue5));
      java.io.OutputStream recoveredValue6 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue7 = (arg0 >> 40);
      int recoveredValue8 = (int)(recoveredValue7);
      ((java.io.OutputStream)(recoveredValue6)).write((int)(recoveredValue8));
      java.io.OutputStream recoveredValue9 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue10 = (arg0 >> 32);
      int recoveredValue11 = (int)(recoveredValue10);
      ((java.io.OutputStream)(recoveredValue9)).write((int)(recoveredValue11));
      java.io.OutputStream recoveredValue12 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue13 = (arg0 >> 24);
      int recoveredValue14 = (int)(recoveredValue13);
      ((java.io.OutputStream)(recoveredValue12)).write((int)(recoveredValue14));
      java.io.OutputStream recoveredValue15 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue16 = (arg0 >> 16);
      int recoveredValue17 = (int)(recoveredValue16);
      ((java.io.OutputStream)(recoveredValue15)).write((int)(recoveredValue17));
      java.io.OutputStream recoveredValue18 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      long recoveredValue19 = (arg0 >> 8);
      int recoveredValue20 = (int)(recoveredValue19);
      ((java.io.OutputStream)(recoveredValue18)).write((int)(recoveredValue20));
      java.io.OutputStream recoveredValue21 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      int recoveredValue22 = (int)(arg0);
      ((java.io.OutputStream)(recoveredValue21)).write((int)(recoveredValue22));
      return;
   }

   private void spr_u2536__u00AE_(int arg0) throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      int recoveredValue1 = (arg0 >> 24);
      ((java.io.OutputStream)(recoveredValue0)).write((int)(recoveredValue1));
      java.io.OutputStream recoveredValue2 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      int recoveredValue3 = (arg0 >> 16);
      ((java.io.OutputStream)(recoveredValue2)).write((int)(recoveredValue3));
      java.io.OutputStream recoveredValue4 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      int recoveredValue5 = (arg0 >> 8);
      ((java.io.OutputStream)(recoveredValue4)).write((int)(recoveredValue5));
      java.io.OutputStream recoveredValue6 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      ((java.io.OutputStream)(recoveredValue6)).write((int)(arg0));
      java.io.OutputStream recoveredValue7 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      ((java.io.OutputStream)(recoveredValue7)).write((int)(0));
      java.io.OutputStream recoveredValue8 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      ((java.io.OutputStream)(recoveredValue8)).write((int)(0));
      java.io.OutputStream recoveredValue9 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      ((java.io.OutputStream)(recoveredValue9)).write((int)(0));
      java.io.OutputStream recoveredValue10 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
      ((java.io.OutputStream)(recoveredValue10)).write((int)(0));
      return;
   }

   private void spr_uFE3C__u233C_(long arg0) throws java.io.IOException {
      long recoveredValue0 = (arg0 % 8L);
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (8 - recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == 8) {
         return;
      } else {
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            if (recoveredValue6 == recoveredValue3) {
               return;
            } else {
               int recoveredValue8 = recoveredValue5 + (1);
               java.io.OutputStream recoveredValue9 = ((com.spire.presentation.packages.sprgyh)(this)).spr_u2031_;
               ((java.io.OutputStream)(recoveredValue9)).write((int)(0));
               int recoveredValue10 = (int)(recoveredValue8);
               int recoveredValue11 = (int)(recoveredValue8);
               recoveredValue5 = recoveredValue10;
               recoveredValue6 = recoveredValue11;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
