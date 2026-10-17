package com.spire.presentation.packages;

public class sprzta extends sprula {
   private int[] spr_u201D_;
   private sprmpa spr_u2031_;

   

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() * 31 + this.spr_u201D_.hashCode();
   }

   @Override
   public com.spire.presentation.packages.sprula spr_u2153__u2046_(com.spire.presentation.packages.sprkqa arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprkqa)(arg0)).spr_u322F__u20E0__u2021_();
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprula)(this)).spr_u2031_;
      int recoveredValue3 = recoveredValue1.length;
      if (!(recoveredValue2 == recoveredValue3)) {
         java.lang.ArithmeticException recoveredValue7 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprtoba.spr_u2156__u201C_((java.lang.String)(("$j&b!{5{=`:/'f.jtn:kty1l `&/'f.jtb=|9n l<"))))));
         throw recoveredValue7;
      }
      int recoveredValue8 = ((com.spire.presentation.packages.sprula)(this)).spr_u2031_;
      int[] recoveredValue9 = new int[recoveredValue8];
      int[] recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         int recoveredValue15 = recoveredValue1.length;
         if (recoveredValue13 >= recoveredValue15) {
            com.spire.presentation.packages.sprzta recoveredValue18 = new com.spire.presentation.packages.sprzta((com.spire.presentation.packages.sprmpa)((((com.spire.presentation.packages.sprzta)(this)).spr_u2031_)), (int[])(recoveredValue10));
            return (com.spire.presentation.packages.sprula)(recoveredValue18);
         } else {
            int[] recoveredValue19 = ((com.spire.presentation.packages.sprzta)(this)).spr_u201D_;
            int recoveredValue20 = recoveredValue1[recoveredValue12];
            int recoveredValue21 = recoveredValue19[recoveredValue20];
            int recoveredValue22 = recoveredValue12 + (1);
            recoveredValue10[recoveredValue12] = recoveredValue21;
            int recoveredValue23 = (int)(recoveredValue22);
            int recoveredValue24 = (int)(recoveredValue22);
            recoveredValue12 = recoveredValue23;
            recoveredValue13 = recoveredValue24;
            continue looprecoveredValue14;
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprzta)) {
         return false;
      }

      sprzta sprzta = (sprzta)object;
      return !this.spr_u2031_.equals(sprzta.spr_u2031_) ? false : sprhva.spr_u2529__u2020_/* $VF was: spr┩† */(this.spr_u201D_, sprzta.spr_u201D_);
   }

   

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      int i;
      for (int j = i = this.spr_u201D_.length - 1; j >= 0; j = --i) {
         if (this.spr_u201D_[i] != 0) {
            return false;
         }
      }

      return true;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte b0 = 8;
      int i = 1;

      for (sprzta sprzta = this; sprzta.spr_u2031_.spr_u2528_/* $VF was: spr┨ */() > b0; i++) {
         b0 += 8;
         sprzta = this;
      }

      byte[] abyte1 = new byte[this.spr_u201D_.length * i];
      byte b3 = 1;
      byte[] abyte = abyte1;
      i = 0;

      int j;
      byte b1;
      for (int k = j = 0; k < this.spr_u201D_.length; k = ++j) {
         for (byte b2 = b1 = 0; b2 < b0; b2 = b1) {
            int l = i++;
            b3 = (byte)(this.spr_u201D_[j] >>> b1);
            b1 += 8;
            abyte[l] = b3;
         }
      }

      return abyte;
   }

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();

      int i;
      for (int j1 = i = 0; j1 < this.spr_u201D_.length; j1 = i) {
         int j;
         for (int i1 = j = 0; i1 < this.spr_u2031_.spr_u2528_/* $VF was: spr┨ */(); i1 = ++j) {
            int k = j & 31;
            int l = 1 << k;
            if ((this.spr_u201D_[i] & l) != 0) {
               stringbuffer.append('1');
            } else {
               stringbuffer.append('0');
            }
         }

         i++;
         stringbuffer.append(' ');
      }

      return stringbuffer.toString();
   }

   public int[] spr_u2242__u2046_/* $VF was: spr≂⁆ */() {
      return sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u201D_);
   }

   

   @Override
   public sprula spr_u2122__u2046_/* $VF was: spr™⁆ */(sprula sprula) {
      throw new RuntimeException(sprytp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013_\t\u0010\u0014]\r\\\u0018]\u0018^\tU\u0019"));
   }


   public sprzta(com.spire.presentation.packages.sprmpa arg0, int[] arg1) {
      super();
      this.spr_u2031_ = arg0;
      int recoveredValue0 = arg1.length;
      ((com.spire.presentation.packages.sprula)(this)).spr_u2031_ = recoveredValue0;
      int recoveredValue1 = arg1.length;
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(recoveredValue2);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 < 0) {
            int[] recoveredValue7 = com.spire.presentation.packages.sprhva.spr_u2247__u2021_((int[])(arg1));
            this.spr_u201D_ = recoveredValue7;
            return;
         } else {
            int recoveredValue8 = arg1[recoveredValue4];
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprmpa)(arg0)).spr_u250B__u2046_((int)(recoveredValue8));
            if (!((recoveredValue9 ? 1 : 0) != 0)) {
               java.lang.ArithmeticException recoveredValue13 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprytp.spr_u2156__u201C_((java.lang.String)(("8\\\u0018]\u0018^\t\u0010\u001cB\u000fQ\u0004\u0010\u0014C]^\u0012D]C\rU\u001eY\u001bY\u0018T]_\u000bU\u000f\u0010\tX\u0018\u0010\u001aY\u000bU\u0013\u0010\u001bY\u0013Y\tU]V\u0014U\u0011TS"))))));
               throw recoveredValue13;
            }
            int recoveredValue14 = recoveredValue4 + (-1);
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue4 = recoveredValue15;
            recoveredValue5 = recoveredValue16;
            continue looprecoveredValue6;
         }
      }
   }

   public sprzta(com.spire.presentation.packages.sprmpa arg0, byte[] arg1) {
      super();
      com.spire.presentation.packages.sprmpa recoveredValue1 = new com.spire.presentation.packages.sprmpa((com.spire.presentation.packages.sprmpa)(arg0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 8;
      int recoveredValue3 = 1;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      com.spire.presentation.packages.sprmpa recoveredValue6 = (com.spire.presentation.packages.sprmpa)(arg0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprmpa)(recoveredValue6)).spr_u2528_();
         if (recoveredValue8 <= recoveredValue4) {
            int recoveredValue9 = arg1.length;
            int recoveredValue10 = (recoveredValue9 % recoveredValue5);
            if (!(recoveredValue10 == 0)) {
               java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprytp.spr_u2156__u201C_((java.lang.String)(("r\u0004D\u0018\u0010\u001cB\u000fQ\u0004\u0010\u0014C]^\u0012D]Q\u0013\u0010\u0018^\u001e_\u0019U\u0019\u0010\u000bU\u001eD\u0012B]_\u000bU\u000f\u0010\tX\u0018\u0010\u001aY\u000bU\u0013\u0010\u001bY\u0013Y\tU]V\u0014U\u0011TS"))))));
               throw recoveredValue14;
            }
            int recoveredValue15 = arg1.length;
            int recoveredValue16 = (recoveredValue15 / recoveredValue5);
            ((com.spire.presentation.packages.sprula)(this)).spr_u2031_ = recoveredValue16;
            int recoveredValue17 = ((com.spire.presentation.packages.sprula)(this)).spr_u2031_;
            int[] recoveredValue18 = new int[recoveredValue17];
            this.spr_u201D_ = recoveredValue18;
            int recoveredValue19 = 0;
            int recoveredValue20 = 0;
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(recoveredValue20);
            int recoveredValue23 = (int)(0);
            looprecoveredValue24: while (true) {
               int[] recoveredValue25 = ((com.spire.presentation.packages.sprzta)(this)).spr_u201D_;
               int recoveredValue26 = recoveredValue25.length;
               if (recoveredValue23 >= recoveredValue26) {
                  return;
               } else {
                  int recoveredValue27 = 0;
                  int recoveredValue28 = (int)(recoveredValue21);
                  int recoveredValue29 = (int)(recoveredValue27);
                  int recoveredValue30 = (int)(0);
                  looprecoveredValue31: while (true) {
                     if (recoveredValue30 >= recoveredValue4) {
                        int[] recoveredValue32 = ((com.spire.presentation.packages.sprzta)(this)).spr_u201D_;
                        int recoveredValue33 = recoveredValue32[recoveredValue22];
                        boolean recoveredValue34 = ((com.spire.presentation.packages.sprmpa)(arg0)).spr_u250B__u2046_((int)(recoveredValue33));
                        if (!((recoveredValue34 ? 1 : 0) != 0)) {
                           java.lang.IllegalArgumentException recoveredValue38 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtoba.spr_u2156__u201C_((java.lang.String)(("M-{1/5}&n-/=|ta;{tn:/1a7`0j0/\"j7{;}t`\"j&/ g1/3f\"j:/2f:f jti=j8kz"))))));
                           throw recoveredValue38;
                        }
                        int recoveredValue39 = recoveredValue22 + (1);
                        int recoveredValue40 = (int)(recoveredValue28);
                        int recoveredValue41 = (int)(recoveredValue39);
                        int recoveredValue42 = (int)(recoveredValue39);
                        recoveredValue21 = recoveredValue40;
                        recoveredValue22 = recoveredValue41;
                        recoveredValue23 = recoveredValue42;
                        continue looprecoveredValue24;
                     } else {
                        int[] recoveredValue43 = ((com.spire.presentation.packages.sprzta)(this)).spr_u201D_;
                        int recoveredValue44 = recoveredValue43[recoveredValue22];
                        byte recoveredValue45 = arg1[recoveredValue28];
                        int recoveredValue46 = (recoveredValue45 & 255);
                        int recoveredValue47 = recoveredValue28 + (1);
                        int recoveredValue48 = (recoveredValue46 << recoveredValue29);
                        int recoveredValue49 = (recoveredValue44 | recoveredValue48);
                        int recoveredValue50 = recoveredValue29 + (8);
                        recoveredValue43[recoveredValue22] = recoveredValue49;
                        int recoveredValue51 = (int)(recoveredValue47);
                        int recoveredValue52 = (int)(recoveredValue50);
                        int recoveredValue53 = (int)(recoveredValue50);
                        recoveredValue28 = recoveredValue51;
                        recoveredValue29 = recoveredValue52;
                        recoveredValue30 = recoveredValue53;
                        continue looprecoveredValue31;
                     }
                  }
               }
            }
         } else {
            int recoveredValue54 = recoveredValue4 + (8);
            int recoveredValue55 = recoveredValue5 + (1);
            int recoveredValue56 = (int)(recoveredValue54);
            int recoveredValue57 = (int)(recoveredValue55);
            com.spire.presentation.packages.sprmpa recoveredValue58 = (com.spire.presentation.packages.sprmpa)(arg0);
            recoveredValue4 = recoveredValue56;
            recoveredValue5 = recoveredValue57;
            recoveredValue6 = recoveredValue58;
            continue looprecoveredValue7;
         }
      }
   }

   public sprzta(com.spire.presentation.packages.sprzta arg0) {
      super();
      com.spire.presentation.packages.sprmpa recoveredValue2 = new com.spire.presentation.packages.sprmpa((com.spire.presentation.packages.sprmpa)((((com.spire.presentation.packages.sprzta)(arg0)).spr_u2031_)));
      this.spr_u2031_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprula)(arg0)).spr_u2031_;
      ((com.spire.presentation.packages.sprula)(this)).spr_u2031_ = recoveredValue3;
      int[] recoveredValue4 = ((com.spire.presentation.packages.sprzta)(arg0)).spr_u201D_;
      int[] recoveredValue5 = com.spire.presentation.packages.sprhva.spr_u2247__u2021_((int[])(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      return;
   }
}
