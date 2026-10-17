package com.spire.presentation.packages;


import com.spire.presentation.packages.sprced;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprlid;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprqad;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.sprxsb;
public class sprryca extends sprxsb {
   private spruc spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public sprt spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i + j);
      return new sprnjd(new sprnld(abyte, 0, i), abyte, i, j);
   }

   public sprryca() {
      this(new sprlid());
   }

   @Override
   public sprt spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i);
      return new sprnld(abyte, 0, i);
   }

   public sprryca(sprlc sprlc) {
      this.spr_u201D_ = new sprced(sprlc);
      byte[] abyte = new byte[this.spr_u201D_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   @Override
   public sprt spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      return this.spr_u2122__u2031_/* $VF was: spr™‱ */(i);
   }

   private byte[] spr_u2031__u2447_(int arg0) {
      com.spire.presentation.packages.spruc recoveredValue0 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.spruc)(recoveredValue0)).spr_u2542__uFEFF__u2014_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg0 + recoveredValue2);
      int recoveredValue4 = (recoveredValue3 - 1);
      int recoveredValue5 = (recoveredValue4 / recoveredValue2);
      int recoveredValue6 = recoveredValue5;
      byte[] recoveredValue7 = new byte[4];
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (recoveredValue6 * recoveredValue2);
      byte[] recoveredValue10 = new byte[recoveredValue9];
      byte[] recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 0;
      com.spire.presentation.packages.sprnld recoveredValue15 = new com.spire.presentation.packages.sprnld((byte[])((((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_)));
      com.spire.presentation.packages.sprnld recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.spruc recoveredValue17 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
      ((com.spire.presentation.packages.spruc)(recoveredValue17)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue16));
      int recoveredValue18 = 1;
      int recoveredValue19 = (int)(recoveredValue12);
      int recoveredValue20 = (int)(recoveredValue18);
      int recoveredValue21 = (int)(1);
      looprecoveredValue22: while (true) {
         if (recoveredValue21 > recoveredValue6) {
            return (byte[])(recoveredValue11);
         } else {
            int recoveredValue23 = 3;
            int recoveredValue24 = (int)(recoveredValue23);
            byte[] recoveredValue25 = (byte[])(recoveredValue8);
            looprecoveredValue26: while (true) {
               byte recoveredValue27 = recoveredValue25[recoveredValue24];
               int recoveredValue28 = (recoveredValue27 + 1);
               byte recoveredValue29 = (byte)(recoveredValue28);
               recoveredValue25[recoveredValue24] = recoveredValue29;
               if (recoveredValue29 != 0) {
                  byte[] recoveredValue30 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u201D_;
                  int recoveredValue31 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                  this.spr_u2590__u2446_((byte[])(recoveredValue30), (int)(recoveredValue31), (byte[])(recoveredValue8), (byte[])(recoveredValue11), (int)(recoveredValue19));
                  int recoveredValue32 = recoveredValue20 + (1);
                  int recoveredValue33 = (recoveredValue19 + recoveredValue2);
                  int recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = (int)(recoveredValue34);
                  int recoveredValue36 = (int)(recoveredValue32);
                  int recoveredValue37 = (int)(recoveredValue32);
                  recoveredValue19 = recoveredValue35;
                  recoveredValue20 = recoveredValue36;
                  recoveredValue21 = recoveredValue37;
                  continue looprecoveredValue22;
               } else {
                  int recoveredValue38 = recoveredValue24 + (-1);
                  int recoveredValue39 = (int)(recoveredValue38);
                  byte[] recoveredValue40 = (byte[])(recoveredValue8);
                  recoveredValue24 = recoveredValue39;
                  recoveredValue25 = recoveredValue40;
                  continue looprecoveredValue26;
               }
            }
         }
      }
   }

   private void spr_u2590__u2446_(byte[] arg0, int arg1, byte[] arg2, byte[] arg3, int arg4) {
      if (!(arg1 != 0)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqad.spr_u2156__u201C_((java.lang.String)(("\u000eP\u0002V\u0006P\u000eK\t\u0004\u0004K\u0012J\u0013\u0004\nQ\u0014PGF\u0002\u0004\u0006PGH\u0002E\u0014PG\u0015I"))))));
         throw recoveredValue3;
      }
      if (arg0 == null) {
         com.spire.presentation.packages.spruc recoveredValue4 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
         int recoveredValue5 = arg2.length;
         ((com.spire.presentation.packages.spruc)(recoveredValue4)).spr_u2449_((byte[])(arg2), (int)(0), (int)(recoveredValue5));
         com.spire.presentation.packages.spruc recoveredValue6 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
         int recoveredValue8 = ((com.spire.presentation.packages.spruc)(recoveredValue6)).spr_u257E_((byte[])(recoveredValue7), (int)(0));
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
         byte[] recoveredValue10 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
         int recoveredValue11 = recoveredValue10.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(arg3), (int)(arg4), (int)(recoveredValue11));
         int recoveredValue12 = 1;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(1);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 >= arg1) {
               return;
            } else {
               com.spire.presentation.packages.spruc recoveredValue16 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
               byte[] recoveredValue17 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
               byte[] recoveredValue18 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
               int recoveredValue19 = recoveredValue18.length;
               ((com.spire.presentation.packages.spruc)(recoveredValue16)).spr_u2449_((byte[])(recoveredValue17), (int)(0), (int)(recoveredValue19));
               com.spire.presentation.packages.spruc recoveredValue20 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
               byte[] recoveredValue21 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
               int recoveredValue22 = ((com.spire.presentation.packages.spruc)(recoveredValue20)).spr_u257E_((byte[])(recoveredValue21), (int)(0));
               int recoveredValue23 = 0;
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue23);
               looprecoveredValue26: while (true) {
                  byte[] recoveredValue27 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
                  int recoveredValue28 = recoveredValue27.length;
                  if (recoveredValue25 == recoveredValue28) {
                     int recoveredValue29 = recoveredValue13 + (1);
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue13 = recoveredValue30;
                     recoveredValue14 = recoveredValue31;
                     continue looprecoveredValue15;
                  } else {
                     int recoveredValue32 = (arg4 + recoveredValue24);
                     byte recoveredValue33 = arg3[recoveredValue32];
                     byte[] recoveredValue34 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
                     byte recoveredValue35 = recoveredValue34[recoveredValue24];
                     int recoveredValue36 = (recoveredValue33 ^ recoveredValue35);
                     byte recoveredValue37 = (byte)(recoveredValue36);
                     int recoveredValue38 = recoveredValue24 + (1);
                     arg3[recoveredValue32] = recoveredValue37;
                     int recoveredValue39 = (int)(recoveredValue38);
                     int recoveredValue40 = (int)(recoveredValue38);
                     recoveredValue24 = recoveredValue39;
                     recoveredValue25 = recoveredValue40;
                     continue looprecoveredValue26;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruc recoveredValue41 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
         int recoveredValue42 = arg0.length;
         ((com.spire.presentation.packages.spruc)(recoveredValue41)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue42));
         com.spire.presentation.packages.spruc recoveredValue43 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
         int recoveredValue44 = arg2.length;
         ((com.spire.presentation.packages.spruc)(recoveredValue43)).spr_u2449_((byte[])(arg2), (int)(0), (int)(recoveredValue44));
         com.spire.presentation.packages.spruc recoveredValue45 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
         byte[] recoveredValue46 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
         int recoveredValue47 = ((com.spire.presentation.packages.spruc)(recoveredValue45)).spr_u257E_((byte[])(recoveredValue46), (int)(0));
         byte[] recoveredValue48 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
         byte[] recoveredValue49 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
         int recoveredValue50 = recoveredValue49.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue48), (int)(0), (java.lang.Object)(arg3), (int)(arg4), (int)(recoveredValue50));
         int recoveredValue51 = 1;
         int recoveredValue52 = (int)(recoveredValue51);
         int recoveredValue53 = (int)(1);
         looprecoveredValue54: while (true) {
            if (recoveredValue53 >= arg1) {
               return;
            } else {
               com.spire.presentation.packages.spruc recoveredValue55 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
               byte[] recoveredValue56 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
               byte[] recoveredValue57 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
               int recoveredValue58 = recoveredValue57.length;
               ((com.spire.presentation.packages.spruc)(recoveredValue55)).spr_u2449_((byte[])(recoveredValue56), (int)(0), (int)(recoveredValue58));
               com.spire.presentation.packages.spruc recoveredValue59 = ((com.spire.presentation.packages.sprryca)(this)).spr_u201D_;
               byte[] recoveredValue60 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
               int recoveredValue61 = ((com.spire.presentation.packages.spruc)(recoveredValue59)).spr_u257E_((byte[])(recoveredValue60), (int)(0));
               int recoveredValue62 = 0;
               int recoveredValue63 = (int)(recoveredValue62);
               int recoveredValue64 = (int)(recoveredValue62);
               looprecoveredValue65: while (true) {
                  byte[] recoveredValue66 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
                  int recoveredValue67 = recoveredValue66.length;
                  if (recoveredValue64 == recoveredValue67) {
                     int recoveredValue68 = recoveredValue52 + (1);
                     int recoveredValue69 = (int)(recoveredValue68);
                     int recoveredValue70 = (int)(recoveredValue68);
                     recoveredValue52 = recoveredValue69;
                     recoveredValue53 = recoveredValue70;
                     continue looprecoveredValue54;
                  } else {
                     int recoveredValue71 = (arg4 + recoveredValue63);
                     byte recoveredValue72 = arg3[recoveredValue71];
                     byte[] recoveredValue73 = ((com.spire.presentation.packages.sprryca)(this)).spr_u2031_;
                     byte recoveredValue74 = recoveredValue73[recoveredValue63];
                     int recoveredValue75 = (recoveredValue72 ^ recoveredValue74);
                     byte recoveredValue76 = (byte)(recoveredValue75);
                     int recoveredValue77 = recoveredValue63 + (1);
                     arg3[recoveredValue71] = recoveredValue76;
                     int recoveredValue78 = (int)(recoveredValue77);
                     int recoveredValue79 = (int)(recoveredValue77);
                     recoveredValue63 = recoveredValue78;
                     recoveredValue64 = recoveredValue79;
                     continue looprecoveredValue65;
                  }
               }
            }
         }
      }
   }
}
