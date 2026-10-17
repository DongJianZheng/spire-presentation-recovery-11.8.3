package com.spire.presentation.packages;

public class sprkdda extends sprryca {
   private final spruc spr_u2031_ = new sprced(new sprlid());

   @Deprecated
   @Override
   public sprt spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i + j);
      return new sprnjd(new sprnld(abyte, 0, i), abyte, i, j);
   }

   @Deprecated
   @Override
   public sprt spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      return this.spr_u257D__u2030_/* $VF was: spr╽‰ */(i);
   }

   @Override
   public sprt spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i);
      return new sprnld(abyte, 0, i);
   }

   public sprt spr_u222D__u215B_/* $VF was: spr∭⅛ */(String s, int i) {
      i /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i);
      return sprobda.spr_u2046__u215B_/* $VF was: spr⁆⅛ */(s, abyte, 0, i);
   }

   public sprt spr_u2540__u215A_/* $VF was: spr╀⅚ */(String s, int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i + j);
      sprnld sprnld = sprobda.spr_u2046__u215B_/* $VF was: spr⁆⅛ */(s, abyte, 0, i);
      return new sprnjd(sprnld, abyte, i, j);
   }

   private byte[] spr_u2031__u2447_(int arg0) {
      int var2 = this.spr_u2031_.spr_u2542__uFEFF__u2014_();
      int var3 = (arg0 + var2 - 1) / var2;
      byte[] var10000 = new byte[4];
      boolean var10002 = true;
      byte[] var4 = var10000;
      var10000 = new byte[var3 * var2];
      var10002 = true;
      byte[] var5 = var10000;

      int var6;
      for(int var8 = var6 = 1; var8 <= var3; var8 = var6) {
         this.spr_u00AC__u215A_(var4, var6);
         var10000 = this.spr_u2522_();
         byte[] var11 = this.spr_u2501__u2031_();
         int var10003 = this.spr_u25A7__u2030_();
         int var10006 = var6 - 1;
         ++var6;
         this.spr_u2532__u215A_(var10000, var11, var10003, var4, var5, var10006 * var2);
      }

      return var5;
   }

   private void spr_u00AC__u215A_(byte[] arg0, int arg1) {
      java.lang.Integer recoveredValue0 = java.lang.Integer.valueOf((int)(arg1));
      long recoveredValue1 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue0), (int)(9));
      java.lang.Long recoveredValue2 = java.lang.Long.valueOf((long)(recoveredValue1));
      long recoveredValue3 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue2), (int)(10));
      long recoveredValue4 = (recoveredValue3 >> 24);
      java.lang.Long recoveredValue5 = java.lang.Long.valueOf((long)(recoveredValue4));
      long recoveredValue6 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue5), (int)(10));
      java.lang.Long recoveredValue7 = java.lang.Long.valueOf((long)(recoveredValue6));
      byte recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue7), (int)(10));
      arg0[0] = recoveredValue8;
      java.lang.Integer recoveredValue10 = java.lang.Integer.valueOf((int)(arg1));
      long recoveredValue11 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue10), (int)(9));
      java.lang.Long recoveredValue12 = java.lang.Long.valueOf((long)(recoveredValue11));
      long recoveredValue13 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue12), (int)(10));
      long recoveredValue14 = (recoveredValue13 >> 16);
      java.lang.Long recoveredValue15 = java.lang.Long.valueOf((long)(recoveredValue14));
      long recoveredValue16 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue15), (int)(10));
      java.lang.Long recoveredValue17 = java.lang.Long.valueOf((long)(recoveredValue16));
      byte recoveredValue18 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue17), (int)(10));
      arg0[1] = recoveredValue18;
      java.lang.Integer recoveredValue20 = java.lang.Integer.valueOf((int)(arg1));
      long recoveredValue21 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue20), (int)(9));
      java.lang.Long recoveredValue22 = java.lang.Long.valueOf((long)(recoveredValue21));
      long recoveredValue23 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue22), (int)(10));
      long recoveredValue24 = (recoveredValue23 >> 8);
      java.lang.Long recoveredValue25 = java.lang.Long.valueOf((long)(recoveredValue24));
      long recoveredValue26 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue25), (int)(10));
      java.lang.Long recoveredValue27 = java.lang.Long.valueOf((long)(recoveredValue26));
      byte recoveredValue28 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue27), (int)(10));
      arg0[2] = recoveredValue28;
      java.lang.Integer recoveredValue30 = java.lang.Integer.valueOf((int)(arg1));
      byte recoveredValue31 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue30), (int)(9));
      arg0[3] = recoveredValue31;
      return;
   }

   private void spr_u2532__u215A_(byte[] arg0, byte[] arg1, int arg2, byte[] arg3, byte[] arg4, int arg5) {
      com.spire.presentation.packages.spruc recoveredValue0 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.spruc)(recoveredValue0)).spr_u2542__uFEFF__u2014_();
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprnld recoveredValue5 = new com.spire.presentation.packages.sprnld((byte[])(arg0));
      com.spire.presentation.packages.sprnld recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.spruc recoveredValue7 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
      ((com.spire.presentation.packages.spruc)(recoveredValue7)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue6));
      if (arg1 == null) {
         com.spire.presentation.packages.spruc recoveredValue8 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
         int recoveredValue9 = arg3.length;
         ((com.spire.presentation.packages.spruc)(recoveredValue8)).spr_u2449_((byte[])(arg3), (int)(0), (int)(recoveredValue9));
         com.spire.presentation.packages.spruc recoveredValue10 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
         int recoveredValue11 = ((com.spire.presentation.packages.spruc)(recoveredValue10)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
         com.spire.presentation.packages.sprvvja recoveredValue12 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprvvja recoveredValue13 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg4));
         int recoveredValue14 = recoveredValue3.length;
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue12), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue13), (int)(arg5), (int)(recoveredValue14));
         int recoveredValue15 = 1;
         int recoveredValue16 = (int)(recoveredValue15);
         int recoveredValue17 = (int)(1);
         looprecoveredValue18: while (true) {
            if (recoveredValue17 == arg2) {
               return;
            } else {
               com.spire.presentation.packages.spruc recoveredValue19 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
               ((com.spire.presentation.packages.spruc)(recoveredValue19)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue6));
               com.spire.presentation.packages.spruc recoveredValue20 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
               int recoveredValue21 = recoveredValue3.length;
               ((com.spire.presentation.packages.spruc)(recoveredValue20)).spr_u2449_((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue21));
               com.spire.presentation.packages.spruc recoveredValue22 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
               int recoveredValue23 = ((com.spire.presentation.packages.spruc)(recoveredValue22)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
               int recoveredValue24 = 0;
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = (int)(recoveredValue24);
               looprecoveredValue27: while (true) {
                  int recoveredValue28 = recoveredValue3.length;
                  if (recoveredValue26 == recoveredValue28) {
                     int recoveredValue29 = recoveredValue16 + (1);
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue16 = recoveredValue30;
                     recoveredValue17 = recoveredValue31;
                     continue looprecoveredValue18;
                  } else {
                     int recoveredValue32 = (arg5 + recoveredValue25);
                     int recoveredValue33 = (arg5 + recoveredValue25);
                     byte recoveredValue34 = arg4[recoveredValue33];
                     java.lang.Byte recoveredValue35 = java.lang.Byte.valueOf((byte)(recoveredValue34));
                     int recoveredValue36 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue35), (int)(6));
                     byte recoveredValue37 = recoveredValue3[recoveredValue25];
                     java.lang.Byte recoveredValue38 = java.lang.Byte.valueOf((byte)(recoveredValue37));
                     int recoveredValue39 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue38), (int)(6));
                     int recoveredValue40 = (recoveredValue36 ^ recoveredValue39);
                     byte recoveredValue41 = (byte)(recoveredValue40);
                     int recoveredValue42 = recoveredValue25 + (1);
                     arg4[recoveredValue32] = recoveredValue41;
                     int recoveredValue43 = (int)(recoveredValue42);
                     int recoveredValue44 = (int)(recoveredValue42);
                     recoveredValue25 = recoveredValue43;
                     recoveredValue26 = recoveredValue44;
                     continue looprecoveredValue27;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruc recoveredValue45 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
         int recoveredValue46 = arg1.length;
         ((com.spire.presentation.packages.spruc)(recoveredValue45)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue46));
         com.spire.presentation.packages.spruc recoveredValue47 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
         int recoveredValue48 = arg3.length;
         ((com.spire.presentation.packages.spruc)(recoveredValue47)).spr_u2449_((byte[])(arg3), (int)(0), (int)(recoveredValue48));
         com.spire.presentation.packages.spruc recoveredValue49 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
         int recoveredValue50 = ((com.spire.presentation.packages.spruc)(recoveredValue49)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
         com.spire.presentation.packages.sprvvja recoveredValue51 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprvvja recoveredValue52 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg4));
         int recoveredValue53 = recoveredValue3.length;
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue51), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue52), (int)(arg5), (int)(recoveredValue53));
         int recoveredValue54 = 1;
         int recoveredValue55 = (int)(recoveredValue54);
         int recoveredValue56 = (int)(1);
         looprecoveredValue57: while (true) {
            if (recoveredValue56 == arg2) {
               return;
            } else {
               com.spire.presentation.packages.spruc recoveredValue58 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
               ((com.spire.presentation.packages.spruc)(recoveredValue58)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue6));
               com.spire.presentation.packages.spruc recoveredValue59 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
               int recoveredValue60 = recoveredValue3.length;
               ((com.spire.presentation.packages.spruc)(recoveredValue59)).spr_u2449_((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue60));
               com.spire.presentation.packages.spruc recoveredValue61 = ((com.spire.presentation.packages.sprkdda)(this)).spr_u2031_;
               int recoveredValue62 = ((com.spire.presentation.packages.spruc)(recoveredValue61)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
               int recoveredValue63 = 0;
               int recoveredValue64 = (int)(recoveredValue63);
               int recoveredValue65 = (int)(recoveredValue63);
               looprecoveredValue66: while (true) {
                  int recoveredValue67 = recoveredValue3.length;
                  if (recoveredValue65 == recoveredValue67) {
                     int recoveredValue68 = recoveredValue55 + (1);
                     int recoveredValue69 = (int)(recoveredValue68);
                     int recoveredValue70 = (int)(recoveredValue68);
                     recoveredValue55 = recoveredValue69;
                     recoveredValue56 = recoveredValue70;
                     continue looprecoveredValue57;
                  } else {
                     int recoveredValue71 = (arg5 + recoveredValue64);
                     int recoveredValue72 = (arg5 + recoveredValue64);
                     byte recoveredValue73 = arg4[recoveredValue72];
                     java.lang.Byte recoveredValue74 = java.lang.Byte.valueOf((byte)(recoveredValue73));
                     int recoveredValue75 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue74), (int)(6));
                     byte recoveredValue76 = recoveredValue3[recoveredValue64];
                     java.lang.Byte recoveredValue77 = java.lang.Byte.valueOf((byte)(recoveredValue76));
                     int recoveredValue78 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue77), (int)(6));
                     int recoveredValue79 = (recoveredValue75 ^ recoveredValue78);
                     byte recoveredValue80 = (byte)(recoveredValue79);
                     int recoveredValue81 = recoveredValue64 + (1);
                     arg4[recoveredValue71] = recoveredValue80;
                     int recoveredValue82 = (int)(recoveredValue81);
                     int recoveredValue83 = (int)(recoveredValue81);
                     recoveredValue64 = recoveredValue82;
                     recoveredValue65 = recoveredValue83;
                     continue looprecoveredValue66;
                  }
               }
            }
         }
      }
   }
}
