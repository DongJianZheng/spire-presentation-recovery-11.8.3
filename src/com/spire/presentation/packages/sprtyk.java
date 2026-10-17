package com.spire.presentation.packages;

public class sprtyk {
   private int spr_u00A7_;
   private sprsqk[] spr_u2046_;
   private static final int spr_u2122_ = 4;
   private static final int spr_u2021_ = 64;
   private static final int spr_u2022_ = 1024;
   private static final byte[] spr_u00AE_;
   private static final int spr_u00A9_ = 4;
   private sprqvk spr_u2019_;
   private static final int spr_u00B6_ = 128;
   private static final int spr_u201C_ = 1;
   private static final int spr_u2018_ = 1;
   private static final int spr_u2020_ = 128;
   private static final int spr_u2026_ = 72;
   private static final int spr_u203C_ = 16777216;
   private static final long spr_u201D_ = 4294967295L;
   private int spr_u2031_;

   public int spr_u2476__u2447_/* $VF was: spr⑶⑇ */(char[] achar, byte[] abyte) {
      return this.spr_u251C__u2447_/* $VF was: spr├⑇ */(this.spr_u2019_.spr_u25D1__u2447_/* $VF was: spr◑⑇ */().spr_u2524__u2013_/* $VF was: spr┤– */(achar), abyte);
   }

   public int spr_u00AE__u2449_(byte[] arg0, byte[] arg1, int arg2, int arg3) {
      if (!(arg3 >= 4)) {
         java.lang.IllegalStateException recoveredValue3 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprbim.spr_u2156__u201C_((java.lang.String)(("\u000b\u0004\u0010\u0001\u0011\u0005D\u001d\u0001\u001f\u0003\u0005\fQ\b\u0014\u0017\u0002D\u0005\f\u0010\nQP"))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = new byte[1024];
      byte[] recoveredValue5 = recoveredValue4;
      this.spr_u2021__u2447_((byte[])(recoveredValue5), (byte[])(arg0), (int)(arg3));
      this.spr_u2019__u2449_();
      this.spr_u215C__u2446_((byte[])(recoveredValue5), (byte[])(arg1), (int)(arg2), (int)(arg3));
      this.spr_u2504_();
      return (int)(arg3);
   }

   public void spr_u2501__u2447_/* $VF was: spr━⑇ */(sprqvk sprqvk) {
      if ((this.spr_u2019_ = sprqvk).spr_u257C__u2447_/* $VF was: spr╼⑇ */() < 1) {
         throw new IllegalStateException(spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("H<J8W}I(W)\u0004?A}C/A<P8V}P5E3\u0004l"));
      }

      if (sprqvk.spr_u257C__u2447_/* $VF was: spr╼⑇ */() > 16777216) {
         throw new IllegalStateException(
            sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001d\u0005\u001f\u0001\u0002D\u001c\u0011\u0002\u0010Q\u0006\u0014D\u001d\u0001\u0002\u0017Q\u0010\u0019\u0005\u001fD@RFSFV@R"
            )
         );
      }

      if (sprqvk.spr_uFEFF__u2014__u2447_/* $VF was: spr﻿—⑇ */() < 2 * sprqvk.spr_u257C__u2447_/* $VF was: spr╼⑇ */()) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("0A0K/]}M.\u00041A.W}P5E3\u001e}"))
               .append(2 * sprqvk.spr_u257C__u2447_/* $VF was: spr╼⑇ */())
               .append(sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0001\t\u0014\u0014\u0007\u0005\u0001\u0015D"))
               .append(2 * sprqvk.spr_u257C__u2447_/* $VF was: spr╼⑇ */())
               .toString()
         );
      }

      if (sprqvk.spr_u2243__u21C6_/* $VF was: spr≃⇆ */() < 1) {
         throw new IllegalStateException(spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("M)A/E)M2J.\u00044W}H8W.\u0004)L<Jg\u0004l"));
      }

      this.spr_u215F__u2447_/* $VF was: spr⅟⑇ */(sprqvk);
   }

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      spr_u00AE_ = abyte;
   }

   public int spr_u251C__u2447_/* $VF was: spr├⑇ */(byte[] abyte, byte[] abyte1) {
      return this.spr_u00AE__u2449_/* $VF was: spr®⑉ */(abyte, abyte1, 0, abyte1.length);
   }

   public int spr_u2155__u2447_/* $VF was: spr⅕⑇ */(char[] achar, byte[] abyte, int i, int j) {
      return this.spr_u00AE__u2449_/* $VF was: spr®⑉ */(this.spr_u2019_.spr_u25D1__u2447_/* $VF was: spr◑⑇ */().spr_u2524__u2013_/* $VF was: spr┤– */(achar), abyte, i, j);
   }

   private void spr_u215F__u2447_(com.spire.presentation.packages.sprqvk arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprqvk)(arg0)).spr_uFEFF__u2014__u2447_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprqvk)(arg0)).spr_u257C__u2447_();
      int recoveredValue3 = (8 * recoveredValue2);
      if (recoveredValue0 >= recoveredValue3) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprqvk)(arg0)).spr_u257C__u2447_();
         int recoveredValue5 = (recoveredValue4 * 4);
         int recoveredValue6 = (recoveredValue1 / recoveredValue5);
         this.spr_u00A7_ = recoveredValue6;
         int recoveredValue7 = this.spr_u00A7_;
         int recoveredValue8 = (recoveredValue7 * 4);
         this.spr_u2031_ = recoveredValue8;
         int recoveredValue9 = this.spr_u00A7_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprqvk)(arg0)).spr_u257C__u2447_();
         int recoveredValue11 = (recoveredValue10 * 4);
         int recoveredValue12 = (recoveredValue9 * recoveredValue11);
         int recoveredValue13 = recoveredValue12;
         this.spr_u251D__u2447_((int)(recoveredValue12));
         return;
      } else {
         int recoveredValue14 = ((com.spire.presentation.packages.sprqvk)(arg0)).spr_u257C__u2447_();
         int recoveredValue15 = (8 * recoveredValue14);
         int recoveredValue16 = recoveredValue15;
         int recoveredValue17 = ((com.spire.presentation.packages.sprqvk)(arg0)).spr_u257C__u2447_();
         int recoveredValue18 = (recoveredValue17 * 4);
         int recoveredValue19 = (recoveredValue16 / recoveredValue18);
         this.spr_u00A7_ = recoveredValue19;
         int recoveredValue20 = this.spr_u00A7_;
         int recoveredValue21 = (recoveredValue20 * 4);
         this.spr_u2031_ = recoveredValue21;
         int recoveredValue22 = this.spr_u00A7_;
         int recoveredValue23 = ((com.spire.presentation.packages.sprqvk)(arg0)).spr_u257C__u2447_();
         int recoveredValue24 = (recoveredValue23 * 4);
         int recoveredValue25 = (recoveredValue22 * recoveredValue24);
         int recoveredValue26 = recoveredValue25;
         this.spr_u251D__u2447_((int)(recoveredValue25));
         return;
      }
   }

   private void spr_u2021__u2447_(byte[] arg0, byte[] arg1, int arg2) {
      com.spire.presentation.packages.sprzil recoveredValue1 = new com.spire.presentation.packages.sprzil((int)(512));
      com.spire.presentation.packages.sprzil recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = new int[6];
      com.spire.presentation.packages.sprqvk recoveredValue4 = this.spr_u2019_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprqvk)(recoveredValue4)).spr_u257C__u2447_();
      recoveredValue3[0] = recoveredValue5;
      recoveredValue3[1] = arg2;
      com.spire.presentation.packages.sprqvk recoveredValue6 = this.spr_u2019_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprqvk)(recoveredValue6)).spr_uFEFF__u2014__u2447_();
      recoveredValue3[2] = recoveredValue7;
      com.spire.presentation.packages.sprqvk recoveredValue8 = this.spr_u2019_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprqvk)(recoveredValue8)).spr_u2243__u21C6_();
      recoveredValue3[3] = recoveredValue9;
      com.spire.presentation.packages.sprqvk recoveredValue10 = this.spr_u2019_;
      int recoveredValue11 = ((com.spire.presentation.packages.sprqvk)(recoveredValue10)).spr_u201D_();
      recoveredValue3[4] = recoveredValue11;
      com.spire.presentation.packages.sprqvk recoveredValue12 = this.spr_u2019_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprqvk)(recoveredValue12)).spr_u2583_();
      recoveredValue3[5] = recoveredValue13;
      int[] recoveredValue14 = recoveredValue3;
      com.spire.presentation.packages.sprpxe.spr_u2440__u201D_((int[])(recoveredValue14), (byte[])(arg0), (int)(0));
      int recoveredValue15 = recoveredValue14.length;
      int recoveredValue16 = (recoveredValue15 * 4);
      ((com.spire.presentation.packages.sprzil)(recoveredValue2)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue16));
      com.spire.presentation.packages.sprtyk.spr_u21C7__u2449_((byte[])(arg0), (com.spire.presentation.packages.sprgf)(recoveredValue2), (byte[])(arg1));
      com.spire.presentation.packages.sprqvk recoveredValue17 = this.spr_u2019_;
      byte[] recoveredValue18 = ((com.spire.presentation.packages.sprqvk)(recoveredValue17)).spr_u2501__u2031_();
      com.spire.presentation.packages.sprtyk.spr_u21C7__u2449_((byte[])(arg0), (com.spire.presentation.packages.sprgf)(recoveredValue2), (byte[])(recoveredValue18));
      com.spire.presentation.packages.sprqvk recoveredValue19 = this.spr_u2019_;
      byte[] recoveredValue20 = ((com.spire.presentation.packages.sprqvk)(recoveredValue19)).spr_u2519__u2013_();
      com.spire.presentation.packages.sprtyk.spr_u21C7__u2449_((byte[])(arg0), (com.spire.presentation.packages.sprgf)(recoveredValue2), (byte[])(recoveredValue20));
      com.spire.presentation.packages.sprqvk recoveredValue21 = this.spr_u2019_;
      byte[] recoveredValue22 = ((com.spire.presentation.packages.sprqvk)(recoveredValue21)).spr_u2515__u2447_();
      com.spire.presentation.packages.sprtyk.spr_u21C7__u2449_((byte[])(arg0), (com.spire.presentation.packages.sprgf)(recoveredValue2), (byte[])(recoveredValue22));
      byte[] recoveredValue23 = new byte[72];
      byte[] recoveredValue24 = recoveredValue23;
      int recoveredValue25 = ((com.spire.presentation.packages.sprzil)(recoveredValue2)).spr_u257E_((byte[])(recoveredValue24), (int)(0));
      this.spr_u2508__u2447_((byte[])(arg0), (byte[])(recoveredValue24));
      return;
   }

   private static void spr_u21C7__u2449_(byte[] arg0, com.spire.presentation.packages.sprgf arg1, byte[] arg2) {
      if (((java.lang.Object)(null)) != ((java.lang.Object)(arg2))) {
         int recoveredValue0 = arg2.length;
         com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue0), (byte[])(arg0), (int)(0));
         ((com.spire.presentation.packages.sprgf)(arg1)).spr_u2449_((byte[])(arg0), (int)(0), (int)(4));
         int recoveredValue1 = arg2.length;
         ((com.spire.presentation.packages.sprgf)(arg1)).spr_u2449_((byte[])(arg2), (int)(0), (int)(recoveredValue1));
         return;
      } else {
         byte[] recoveredValue2 = com.spire.presentation.packages.sprtyk.spr_u00AE_;
         ((com.spire.presentation.packages.sprgf)(arg1)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(4));
         return;
      }
   }

   private void spr_u215C__u2446_(byte[] arg0, byte[] arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprsqk[] recoveredValue0 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
      int recoveredValue2 = (recoveredValue1 - 1);
      com.spire.presentation.packages.sprsqk recoveredValue3 = recoveredValue0[recoveredValue2];
      com.spire.presentation.packages.sprsqk recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 1;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(1);
      looprecoveredValue8: while (true) {
         com.spire.presentation.packages.sprqvk recoveredValue9 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprqvk)(recoveredValue9)).spr_u257C__u2447_();
         if (recoveredValue7 >= recoveredValue10) {
            ((com.spire.presentation.packages.sprsqk)(recoveredValue4)).spr_u2543__u2447_((byte[])(arg0));
            this.spr_u2585__u2447_((byte[])(arg0), (byte[])(arg1), (int)(arg2), (int)(arg3));
            return;
         } else {
            int recoveredValue11 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue12 = (recoveredValue6 * recoveredValue11);
            int recoveredValue13 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue14 = (recoveredValue13 - 1);
            int recoveredValue15 = (recoveredValue12 + recoveredValue14);
            int recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprsqk[] recoveredValue17 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
            int recoveredValue18 = recoveredValue6 + (1);
            com.spire.presentation.packages.sprsqk recoveredValue19 = recoveredValue17[recoveredValue16];
            com.spire.presentation.packages.sprsqk.spr_u215E__u2447_((com.spire.presentation.packages.sprsqk)(recoveredValue4), (com.spire.presentation.packages.sprsqk)(recoveredValue19));
            int recoveredValue20 = (int)(recoveredValue18);
            int recoveredValue21 = (int)(recoveredValue18);
            recoveredValue6 = recoveredValue20;
            recoveredValue7 = recoveredValue21;
            continue looprecoveredValue8;
         }
      }
   }

   private void spr_u2504_() {
      com.spire.presentation.packages.sprsqk[] recoveredValue0 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
      if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue0))) {
         return;
      } else {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            com.spire.presentation.packages.sprsqk[] recoveredValue5 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
            int recoveredValue6 = recoveredValue5.length;
            if (recoveredValue3 >= recoveredValue6) {
               return;
            } else {
               com.spire.presentation.packages.sprsqk[] recoveredValue7 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
               com.spire.presentation.packages.sprsqk recoveredValue8 = recoveredValue7[recoveredValue2];
               com.spire.presentation.packages.sprsqk recoveredValue9 = recoveredValue8;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue9))) {
                  int recoveredValue10 = recoveredValue2 + (1);
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(recoveredValue10);
                  recoveredValue2 = recoveredValue11;
                  recoveredValue3 = recoveredValue12;
                  continue looprecoveredValue4;
               } else {
                  com.spire.presentation.packages.sprsqk recoveredValue13 = ((com.spire.presentation.packages.sprsqk)(recoveredValue9)).spr_u222D_();
                  int recoveredValue14 = recoveredValue2 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue2 = recoveredValue15;
                  recoveredValue3 = recoveredValue16;
                  continue looprecoveredValue4;
               }
            }
         }
      }
   }

   private void spr_u2019__u2449_() {
      com.spire.presentation.packages.sprtuk recoveredValue1 = new com.spire.presentation.packages.sprtuk((com.spire.presentation.packages.sprbsk)(null));
      com.spire.presentation.packages.sprtuk recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprwal recoveredValue4 = new com.spire.presentation.packages.sprwal();
      com.spire.presentation.packages.sprwal recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         com.spire.presentation.packages.sprqvk recoveredValue10 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprqvk)(recoveredValue10)).spr_u2243__u21C6_();
         if (recoveredValue8 >= recoveredValue11) {
            return;
         } else {
            ((com.spire.presentation.packages.sprwal)(recoveredValue5)).spr_u201D_ = recoveredValue7;
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 >= 4) {
                  int recoveredValue16 = recoveredValue7 + (1);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue7 = recoveredValue17;
                  recoveredValue8 = recoveredValue18;
                  continue looprecoveredValue9;
               } else {
                  ((com.spire.presentation.packages.sprwal)(recoveredValue5)).spr_u203C_ = recoveredValue13;
                  int recoveredValue19 = 0;
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(0);
                  looprecoveredValue22: while (true) {
                     com.spire.presentation.packages.sprqvk recoveredValue23 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
                     int recoveredValue24 = ((com.spire.presentation.packages.sprqvk)(recoveredValue23)).spr_u257C__u2447_();
                     if (recoveredValue21 >= recoveredValue24) {
                        int recoveredValue25 = recoveredValue13 + (1);
                        int recoveredValue26 = (int)(recoveredValue25);
                        int recoveredValue27 = (int)(recoveredValue25);
                        recoveredValue13 = recoveredValue26;
                        recoveredValue14 = recoveredValue27;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue28 = recoveredValue20 + (1);
                        ((com.spire.presentation.packages.sprwal)(recoveredValue5)).spr_u2031_ = recoveredValue20;
                        this.spr_u251A__u2447_((com.spire.presentation.packages.sprtuk)(recoveredValue2), (com.spire.presentation.packages.sprwal)(recoveredValue5));
                        int recoveredValue29 = (int)(recoveredValue28);
                        int recoveredValue30 = (int)(recoveredValue28);
                        recoveredValue20 = recoveredValue29;
                        recoveredValue21 = recoveredValue30;
                        continue looprecoveredValue22;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2508__u2447_(byte[] arg0, byte[] arg1) {
      byte[] recoveredValue0 = new byte[72];
      byte[] recoveredValue1 = recoveredValue0;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(64));
      recoveredValue1[64] = (byte)(1);
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         com.spire.presentation.packages.sprqvk recoveredValue6 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprqvk)(recoveredValue6)).spr_u257C__u2447_();
         if (recoveredValue4 >= recoveredValue7) {
            return;
         } else {
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue3), (byte[])(arg1), (int)(68));
            com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue3), (byte[])(recoveredValue1), (int)(68));
            this.spr_u2585__u2447_((byte[])(arg1), (byte[])(arg0), (int)(0), (int)(1024));
            com.spire.presentation.packages.sprsqk[] recoveredValue8 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
            int recoveredValue9 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue10 = (recoveredValue3 * recoveredValue9);
            int recoveredValue11 = (recoveredValue10 + 0);
            com.spire.presentation.packages.sprsqk recoveredValue12 = recoveredValue8[recoveredValue11];
            ((com.spire.presentation.packages.sprsqk)(recoveredValue12)).spr_u2524__u2328_((byte[])(arg0));
            this.spr_u2585__u2447_((byte[])(recoveredValue1), (byte[])(arg0), (int)(0), (int)(1024));
            com.spire.presentation.packages.sprsqk[] recoveredValue13 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue15 = (recoveredValue3 * recoveredValue14);
            int recoveredValue16 = (recoveredValue15 + 1);
            int recoveredValue17 = recoveredValue3 + (1);
            com.spire.presentation.packages.sprsqk recoveredValue18 = recoveredValue13[recoveredValue16];
            ((com.spire.presentation.packages.sprsqk)(recoveredValue18)).spr_u2524__u2328_((byte[])(arg0));
            int recoveredValue19 = (int)(recoveredValue17);
            int recoveredValue20 = (int)(recoveredValue17);
            recoveredValue3 = recoveredValue19;
            recoveredValue4 = recoveredValue20;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u251D__u2447_(int arg0) {
      com.spire.presentation.packages.sprsqk[] recoveredValue0 = new com.spire.presentation.packages.sprsqk[arg0];
      ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         com.spire.presentation.packages.sprsqk[] recoveredValue5 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
         int recoveredValue6 = recoveredValue5.length;
         if (recoveredValue3 >= recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprsqk[] recoveredValue7 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
            com.spire.presentation.packages.sprsqk recoveredValue9 = new com.spire.presentation.packages.sprsqk((com.spire.presentation.packages.sprbsk)(null));
            int recoveredValue10 = recoveredValue2 + (1);
            ((java.lang.Object[])(recoveredValue7))[recoveredValue2] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue2 = recoveredValue11;
            recoveredValue3 = recoveredValue12;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u251A__u2447_(com.spire.presentation.packages.sprtuk arg0, com.spire.presentation.packages.sprwal arg1) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      boolean recoveredValue2 = this.spr_u3028__u2447_((com.spire.presentation.packages.sprwal)(arg1));
      boolean recoveredValue3 = recoveredValue2;
      int recoveredValue4 = com.spire.presentation.packages.sprtyk.spr_u2446__u2447_((com.spire.presentation.packages.sprwal)(arg1));
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u2031_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
      int recoveredValue8 = (recoveredValue6 * recoveredValue7);
      int recoveredValue9 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u203C_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
      int recoveredValue11 = (recoveredValue9 * recoveredValue10);
      int recoveredValue12 = (recoveredValue8 + recoveredValue11);
      int recoveredValue13 = (recoveredValue12 + recoveredValue5);
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = this.spr_u2156__u2447_((int)(recoveredValue13));
      int recoveredValue16 = recoveredValue15;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         boolean recoveredValue17 = this.spr_u2042__u2447_((com.spire.presentation.packages.sprwal)(arg1));
         boolean recoveredValue18 = recoveredValue17;
         int recoveredValue19 = recoveredValue5;
         int recoveredValue20 = (int)(recoveredValue14);
         int recoveredValue21 = (int)(recoveredValue16);
         int recoveredValue22 = (int)(recoveredValue19);
         int recoveredValue23 = (int)(recoveredValue5);
         looprecoveredValue24: while (true) {
            int recoveredValue25 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
            if (recoveredValue23 >= recoveredValue25) {
               return;
            } else {
               long recoveredValue26 = this.spr_u2020__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (int)(recoveredValue22), (com.spire.presentation.packages.sprsqk)((com.spire.presentation.packages.sprsqk)(recoveredValue0)), (com.spire.presentation.packages.sprsqk)((com.spire.presentation.packages.sprsqk)(recoveredValue1)), (int)(recoveredValue21), (boolean)(recoveredValue3));
               long recoveredValue27 = recoveredValue26;
               int recoveredValue28 = this.spr_u232D__u2447_((com.spire.presentation.packages.sprwal)(arg1), (long)(recoveredValue26));
               int recoveredValue29 = recoveredValue28;
               int recoveredValue30 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u2031_;
               if (recoveredValue29 != recoveredValue30) {
                  int recoveredValue31 = this.spr_u2593__u2447_((com.spire.presentation.packages.sprwal)(arg1), (int)(recoveredValue22), (long)(recoveredValue27), (boolean)(((0 & 1) != 0)));
                  int recoveredValue32 = recoveredValue31;
                  com.spire.presentation.packages.sprsqk[] recoveredValue33 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue34 = recoveredValue33[recoveredValue21];
                  com.spire.presentation.packages.sprsqk recoveredValue35 = recoveredValue34;
                  com.spire.presentation.packages.sprsqk[] recoveredValue36 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
                  int recoveredValue38 = (recoveredValue37 * recoveredValue29);
                  int recoveredValue39 = (recoveredValue38 + recoveredValue32);
                  com.spire.presentation.packages.sprsqk recoveredValue40 = recoveredValue36[recoveredValue39];
                  com.spire.presentation.packages.sprsqk recoveredValue41 = recoveredValue40;
                  com.spire.presentation.packages.sprsqk[] recoveredValue42 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue43 = recoveredValue42[recoveredValue20];
                  com.spire.presentation.packages.sprsqk recoveredValue44 = recoveredValue43;
                  if ((recoveredValue18 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprtuk.spr_u25CD__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue35), (com.spire.presentation.packages.sprsqk)(recoveredValue41), (com.spire.presentation.packages.sprsqk)(recoveredValue44));
                     int recoveredValue45 = recoveredValue20;
                     int recoveredValue46 = recoveredValue22 + (1);
                     int recoveredValue47 = recoveredValue20 + (1);
                     int recoveredValue48 = (int)(recoveredValue47);
                     int recoveredValue49 = (int)(recoveredValue45);
                     int recoveredValue50 = (int)(recoveredValue46);
                     int recoveredValue51 = (int)(recoveredValue46);
                     recoveredValue20 = recoveredValue48;
                     recoveredValue21 = recoveredValue49;
                     recoveredValue22 = recoveredValue50;
                     recoveredValue23 = recoveredValue51;
                     continue looprecoveredValue24;
                  } else {
                     com.spire.presentation.packages.sprtuk.spr_u2535__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue35), (com.spire.presentation.packages.sprsqk)(recoveredValue41), (com.spire.presentation.packages.sprsqk)(recoveredValue44));
                     int recoveredValue52 = recoveredValue20;
                     int recoveredValue53 = recoveredValue22 + (1);
                     int recoveredValue54 = recoveredValue20 + (1);
                     int recoveredValue55 = (int)(recoveredValue54);
                     int recoveredValue56 = (int)(recoveredValue52);
                     int recoveredValue57 = (int)(recoveredValue53);
                     int recoveredValue58 = (int)(recoveredValue53);
                     recoveredValue20 = recoveredValue55;
                     recoveredValue21 = recoveredValue56;
                     recoveredValue22 = recoveredValue57;
                     recoveredValue23 = recoveredValue58;
                     continue looprecoveredValue24;
                  }
               } else {
                  int recoveredValue59 = this.spr_u2593__u2447_((com.spire.presentation.packages.sprwal)(arg1), (int)(recoveredValue22), (long)(recoveredValue27), (boolean)(((1 & 1) != 0)));
                  int recoveredValue60 = recoveredValue59;
                  com.spire.presentation.packages.sprsqk[] recoveredValue61 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue62 = recoveredValue61[recoveredValue21];
                  com.spire.presentation.packages.sprsqk recoveredValue63 = recoveredValue62;
                  com.spire.presentation.packages.sprsqk[] recoveredValue64 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  int recoveredValue65 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
                  int recoveredValue66 = (recoveredValue65 * recoveredValue29);
                  int recoveredValue67 = (recoveredValue66 + recoveredValue60);
                  com.spire.presentation.packages.sprsqk recoveredValue68 = recoveredValue64[recoveredValue67];
                  com.spire.presentation.packages.sprsqk recoveredValue69 = recoveredValue68;
                  com.spire.presentation.packages.sprsqk[] recoveredValue70 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue71 = recoveredValue70[recoveredValue20];
                  com.spire.presentation.packages.sprsqk recoveredValue72 = recoveredValue71;
                  if ((recoveredValue18 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprtuk.spr_u25CD__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue63), (com.spire.presentation.packages.sprsqk)(recoveredValue69), (com.spire.presentation.packages.sprsqk)(recoveredValue72));
                     int recoveredValue73 = recoveredValue20;
                     int recoveredValue74 = recoveredValue22 + (1);
                     int recoveredValue75 = recoveredValue20 + (1);
                     int recoveredValue76 = (int)(recoveredValue75);
                     int recoveredValue77 = (int)(recoveredValue73);
                     int recoveredValue78 = (int)(recoveredValue74);
                     int recoveredValue79 = (int)(recoveredValue74);
                     recoveredValue20 = recoveredValue76;
                     recoveredValue21 = recoveredValue77;
                     recoveredValue22 = recoveredValue78;
                     recoveredValue23 = recoveredValue79;
                     continue looprecoveredValue24;
                  } else {
                     com.spire.presentation.packages.sprtuk.spr_u2535__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue63), (com.spire.presentation.packages.sprsqk)(recoveredValue69), (com.spire.presentation.packages.sprsqk)(recoveredValue72));
                     int recoveredValue80 = recoveredValue20;
                     int recoveredValue81 = recoveredValue22 + (1);
                     int recoveredValue82 = recoveredValue20 + (1);
                     int recoveredValue83 = (int)(recoveredValue82);
                     int recoveredValue84 = (int)(recoveredValue80);
                     int recoveredValue85 = (int)(recoveredValue81);
                     int recoveredValue86 = (int)(recoveredValue81);
                     recoveredValue20 = recoveredValue83;
                     recoveredValue21 = recoveredValue84;
                     recoveredValue22 = recoveredValue85;
                     recoveredValue23 = recoveredValue86;
                     continue looprecoveredValue24;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprsqk recoveredValue87 = ((com.spire.presentation.packages.sprtuk)(arg0)).spr_u2031_;
         com.spire.presentation.packages.sprsqk recoveredValue88 = ((com.spire.presentation.packages.sprsqk)(recoveredValue87)).spr_u222D_();
         com.spire.presentation.packages.sprsqk recoveredValue89 = recoveredValue88;
         com.spire.presentation.packages.sprsqk recoveredValue90 = ((com.spire.presentation.packages.sprtuk)(arg0)).spr_u2026_;
         com.spire.presentation.packages.sprsqk recoveredValue91 = ((com.spire.presentation.packages.sprsqk)(recoveredValue90)).spr_u222D_();
         com.spire.presentation.packages.sprsqk recoveredValue92 = recoveredValue91;
         this.spr_u2580__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprwal)(arg1), (com.spire.presentation.packages.sprsqk)(recoveredValue92), (com.spire.presentation.packages.sprsqk)(recoveredValue89));
         boolean recoveredValue93 = this.spr_u2042__u2447_((com.spire.presentation.packages.sprwal)(arg1));
         boolean recoveredValue94 = recoveredValue93;
         int recoveredValue95 = recoveredValue5;
         int recoveredValue96 = (int)(recoveredValue14);
         int recoveredValue97 = (int)(recoveredValue16);
         int recoveredValue98 = (int)(recoveredValue95);
         int recoveredValue99 = (int)(recoveredValue5);
         looprecoveredValue100: while (true) {
            int recoveredValue101 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
            if (recoveredValue99 >= recoveredValue101) {
               return;
            } else {
               long recoveredValue102 = this.spr_u2020__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (int)(recoveredValue98), (com.spire.presentation.packages.sprsqk)(recoveredValue89), (com.spire.presentation.packages.sprsqk)(recoveredValue92), (int)(recoveredValue97), (boolean)(recoveredValue3));
               long recoveredValue103 = recoveredValue102;
               int recoveredValue104 = this.spr_u232D__u2447_((com.spire.presentation.packages.sprwal)(arg1), (long)(recoveredValue102));
               int recoveredValue105 = recoveredValue104;
               int recoveredValue106 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u2031_;
               if (recoveredValue105 != recoveredValue106) {
                  int recoveredValue107 = this.spr_u2593__u2447_((com.spire.presentation.packages.sprwal)(arg1), (int)(recoveredValue98), (long)(recoveredValue103), (boolean)(((0 & 1) != 0)));
                  int recoveredValue108 = recoveredValue107;
                  com.spire.presentation.packages.sprsqk[] recoveredValue109 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue110 = recoveredValue109[recoveredValue97];
                  com.spire.presentation.packages.sprsqk recoveredValue111 = recoveredValue110;
                  com.spire.presentation.packages.sprsqk[] recoveredValue112 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  int recoveredValue113 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
                  int recoveredValue114 = (recoveredValue113 * recoveredValue105);
                  int recoveredValue115 = (recoveredValue114 + recoveredValue108);
                  com.spire.presentation.packages.sprsqk recoveredValue116 = recoveredValue112[recoveredValue115];
                  com.spire.presentation.packages.sprsqk recoveredValue117 = recoveredValue116;
                  com.spire.presentation.packages.sprsqk[] recoveredValue118 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue119 = recoveredValue118[recoveredValue96];
                  com.spire.presentation.packages.sprsqk recoveredValue120 = recoveredValue119;
                  if ((recoveredValue94 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprtuk.spr_u25CD__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue111), (com.spire.presentation.packages.sprsqk)(recoveredValue117), (com.spire.presentation.packages.sprsqk)(recoveredValue120));
                     int recoveredValue121 = recoveredValue96;
                     int recoveredValue122 = recoveredValue98 + (1);
                     int recoveredValue123 = recoveredValue96 + (1);
                     int recoveredValue124 = (int)(recoveredValue123);
                     int recoveredValue125 = (int)(recoveredValue121);
                     int recoveredValue126 = (int)(recoveredValue122);
                     int recoveredValue127 = (int)(recoveredValue122);
                     recoveredValue96 = recoveredValue124;
                     recoveredValue97 = recoveredValue125;
                     recoveredValue98 = recoveredValue126;
                     recoveredValue99 = recoveredValue127;
                     continue looprecoveredValue100;
                  } else {
                     com.spire.presentation.packages.sprtuk.spr_u2535__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue111), (com.spire.presentation.packages.sprsqk)(recoveredValue117), (com.spire.presentation.packages.sprsqk)(recoveredValue120));
                     int recoveredValue128 = recoveredValue96;
                     int recoveredValue129 = recoveredValue98 + (1);
                     int recoveredValue130 = recoveredValue96 + (1);
                     int recoveredValue131 = (int)(recoveredValue130);
                     int recoveredValue132 = (int)(recoveredValue128);
                     int recoveredValue133 = (int)(recoveredValue129);
                     int recoveredValue134 = (int)(recoveredValue129);
                     recoveredValue96 = recoveredValue131;
                     recoveredValue97 = recoveredValue132;
                     recoveredValue98 = recoveredValue133;
                     recoveredValue99 = recoveredValue134;
                     continue looprecoveredValue100;
                  }
               } else {
                  int recoveredValue135 = this.spr_u2593__u2447_((com.spire.presentation.packages.sprwal)(arg1), (int)(recoveredValue98), (long)(recoveredValue103), (boolean)(((1 & 1) != 0)));
                  int recoveredValue136 = recoveredValue135;
                  com.spire.presentation.packages.sprsqk[] recoveredValue137 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue138 = recoveredValue137[recoveredValue97];
                  com.spire.presentation.packages.sprsqk recoveredValue139 = recoveredValue138;
                  com.spire.presentation.packages.sprsqk[] recoveredValue140 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  int recoveredValue141 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
                  int recoveredValue142 = (recoveredValue141 * recoveredValue105);
                  int recoveredValue143 = (recoveredValue142 + recoveredValue136);
                  com.spire.presentation.packages.sprsqk recoveredValue144 = recoveredValue140[recoveredValue143];
                  com.spire.presentation.packages.sprsqk recoveredValue145 = recoveredValue144;
                  com.spire.presentation.packages.sprsqk[] recoveredValue146 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
                  com.spire.presentation.packages.sprsqk recoveredValue147 = recoveredValue146[recoveredValue96];
                  com.spire.presentation.packages.sprsqk recoveredValue148 = recoveredValue147;
                  if ((recoveredValue94 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprtuk.spr_u25CD__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue139), (com.spire.presentation.packages.sprsqk)(recoveredValue145), (com.spire.presentation.packages.sprsqk)(recoveredValue148));
                     int recoveredValue149 = recoveredValue96;
                     int recoveredValue150 = recoveredValue98 + (1);
                     int recoveredValue151 = recoveredValue96 + (1);
                     int recoveredValue152 = (int)(recoveredValue151);
                     int recoveredValue153 = (int)(recoveredValue149);
                     int recoveredValue154 = (int)(recoveredValue150);
                     int recoveredValue155 = (int)(recoveredValue150);
                     recoveredValue96 = recoveredValue152;
                     recoveredValue97 = recoveredValue153;
                     recoveredValue98 = recoveredValue154;
                     recoveredValue99 = recoveredValue155;
                     continue looprecoveredValue100;
                  } else {
                     com.spire.presentation.packages.sprtuk.spr_u2535__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(recoveredValue139), (com.spire.presentation.packages.sprsqk)(recoveredValue145), (com.spire.presentation.packages.sprsqk)(recoveredValue148));
                     int recoveredValue156 = recoveredValue96;
                     int recoveredValue157 = recoveredValue98 + (1);
                     int recoveredValue158 = recoveredValue96 + (1);
                     int recoveredValue159 = (int)(recoveredValue158);
                     int recoveredValue160 = (int)(recoveredValue156);
                     int recoveredValue161 = (int)(recoveredValue157);
                     int recoveredValue162 = (int)(recoveredValue157);
                     recoveredValue96 = recoveredValue159;
                     recoveredValue97 = recoveredValue160;
                     recoveredValue98 = recoveredValue161;
                     recoveredValue99 = recoveredValue162;
                     continue looprecoveredValue100;
                  }
               }
            }
         }
      }
   }

   private void spr_u2585__u2447_(byte[] arg0, byte[] arg1, int arg2, int arg3) {
      byte[] recoveredValue0 = new byte[4];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(arg3), (byte[])(recoveredValue1), (int)(0));
      int recoveredValue2 = 64;
      if (arg3 > recoveredValue2) {
         com.spire.presentation.packages.sprzil recoveredValue5 = new com.spire.presentation.packages.sprzil((int)(((recoveredValue2 * 8))));
         com.spire.presentation.packages.sprzil recoveredValue6 = recoveredValue5;
         byte[] recoveredValue7 = new byte[recoveredValue2];
         byte[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = recoveredValue1.length;
         ((com.spire.presentation.packages.sprzil)(recoveredValue6)).spr_u2449_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue9));
         int recoveredValue10 = arg0.length;
         ((com.spire.presentation.packages.sprzil)(recoveredValue6)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue10));
         int recoveredValue11 = ((com.spire.presentation.packages.sprzil)(recoveredValue6)).spr_u257E_((byte[])(recoveredValue8), (int)(0));
         int recoveredValue12 = (recoveredValue2 / 2);
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = arg2;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(arg1), (int)(recoveredValue14), (int)(recoveredValue13));
         int recoveredValue15 = (arg2 + recoveredValue13);
         int recoveredValue16 = recoveredValue15;
         int recoveredValue17 = (arg3 + 31);
         int recoveredValue18 = (recoveredValue17 / 32);
         int recoveredValue19 = (recoveredValue18 - 2);
         int recoveredValue20 = recoveredValue19;
         int recoveredValue21 = 2;
         int recoveredValue22 = (int)(recoveredValue16);
         int recoveredValue23 = (int)(recoveredValue21);
         int recoveredValue24 = (int)(recoveredValue21);
         looprecoveredValue25: while (true) {
            if (recoveredValue24 > recoveredValue20) {
               int recoveredValue26 = (32 * recoveredValue20);
               int recoveredValue27 = (arg3 - recoveredValue26);
               int recoveredValue28 = recoveredValue27;
               com.spire.presentation.packages.sprzil recoveredValue31 = new com.spire.presentation.packages.sprzil((int)(((recoveredValue28 * 8))));
               com.spire.presentation.packages.sprzil recoveredValue32 = recoveredValue31;
               int recoveredValue33 = recoveredValue8.length;
               ((com.spire.presentation.packages.sprzil)(recoveredValue31)).spr_u2449_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue33));
               int recoveredValue34 = ((com.spire.presentation.packages.sprzil)(recoveredValue32)).spr_u257E_((byte[])(arg1), (int)(recoveredValue22));
               return;
            } else {
               int recoveredValue35 = recoveredValue8.length;
               ((com.spire.presentation.packages.sprzil)(recoveredValue6)).spr_u2449_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue35));
               int recoveredValue36 = ((com.spire.presentation.packages.sprzil)(recoveredValue6)).spr_u257E_((byte[])(recoveredValue8), (int)(0));
               int recoveredValue37 = recoveredValue23 + (1);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(arg1), (int)(recoveredValue22), (int)(recoveredValue13));
               int recoveredValue38 = (recoveredValue22 + recoveredValue13);
               int recoveredValue39 = recoveredValue38;
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue41 = (int)(recoveredValue37);
               int recoveredValue42 = (int)(recoveredValue37);
               recoveredValue22 = recoveredValue40;
               recoveredValue23 = recoveredValue41;
               recoveredValue24 = recoveredValue42;
               continue looprecoveredValue25;
            }
         }
      } else {
         com.spire.presentation.packages.sprzil recoveredValue45 = new com.spire.presentation.packages.sprzil((int)(((arg3 * 8))));
         com.spire.presentation.packages.sprzil recoveredValue46 = recoveredValue45;
         int recoveredValue47 = recoveredValue1.length;
         ((com.spire.presentation.packages.sprzil)(recoveredValue45)).spr_u2449_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue47));
         int recoveredValue48 = arg0.length;
         ((com.spire.presentation.packages.sprzil)(recoveredValue46)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue48));
         int recoveredValue49 = ((com.spire.presentation.packages.sprzil)(recoveredValue46)).spr_u257E_((byte[])(arg1), (int)(arg2));
         return;
      }
   }

   private int spr_u2593__u2447_(com.spire.presentation.packages.sprwal arg0, int arg1, long arg2, boolean arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u201D_;
      if (recoveredValue0 != 0) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u203C_;
         int recoveredValue2 = (recoveredValue1 + 1);
         int recoveredValue3 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
         int recoveredValue4 = (recoveredValue2 * recoveredValue3);
         int recoveredValue5 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
         int recoveredValue6 = (recoveredValue4 % recoveredValue5);
         int recoveredValue7 = recoveredValue6;
         if ((arg3 ? 1 : 0) == 0) {
            int recoveredValue8 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue9 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
            int recoveredValue10 = (recoveredValue8 - recoveredValue9);
            if (arg1 != 0) {
               int recoveredValue11 = (recoveredValue10 + 0);
               int recoveredValue12 = recoveredValue11;
               long recoveredValue13 = (arg2 & 4294967295L);
               long recoveredValue14 = recoveredValue13;
               long recoveredValue15 = (recoveredValue13 * recoveredValue13);
               long recoveredValue16 = (recoveredValue15 >>> 32);
               long recoveredValue17 = recoveredValue16;
               int recoveredValue18 = (recoveredValue12 - 1);
               long recoveredValue19 = (long)(recoveredValue18);
               long recoveredValue20 = (long)(recoveredValue12);
               long recoveredValue21 = (recoveredValue20 * recoveredValue17);
               long recoveredValue22 = (recoveredValue21 >>> 32);
               long recoveredValue23 = (recoveredValue19 - recoveredValue22);
               long recoveredValue24 = recoveredValue23;
               long recoveredValue25 = (long)(recoveredValue7);
               long recoveredValue26 = (recoveredValue25 + recoveredValue24);
               int recoveredValue27 = (int)(recoveredValue26);
               int recoveredValue28 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
               int recoveredValue29 = (recoveredValue27 % recoveredValue28);
               return (int)(recoveredValue29);
            } else {
               int recoveredValue30 = (recoveredValue10 + -1);
               int recoveredValue31 = recoveredValue30;
               long recoveredValue32 = (arg2 & 4294967295L);
               long recoveredValue33 = recoveredValue32;
               long recoveredValue34 = (recoveredValue32 * recoveredValue32);
               long recoveredValue35 = (recoveredValue34 >>> 32);
               long recoveredValue36 = recoveredValue35;
               int recoveredValue37 = (recoveredValue31 - 1);
               long recoveredValue38 = (long)(recoveredValue37);
               long recoveredValue39 = (long)(recoveredValue31);
               long recoveredValue40 = (recoveredValue39 * recoveredValue36);
               long recoveredValue41 = (recoveredValue40 >>> 32);
               long recoveredValue42 = (recoveredValue38 - recoveredValue41);
               long recoveredValue43 = recoveredValue42;
               long recoveredValue44 = (long)(recoveredValue7);
               long recoveredValue45 = (recoveredValue44 + recoveredValue43);
               int recoveredValue46 = (int)(recoveredValue45);
               int recoveredValue47 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
               int recoveredValue48 = (recoveredValue46 % recoveredValue47);
               return (int)(recoveredValue48);
            }
         } else {
            int recoveredValue49 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue50 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
            int recoveredValue51 = (recoveredValue49 - recoveredValue50);
            int recoveredValue52 = (recoveredValue51 + arg1);
            int recoveredValue53 = (recoveredValue52 - 1);
            int recoveredValue54 = recoveredValue53;
            long recoveredValue55 = (arg2 & 4294967295L);
            long recoveredValue56 = recoveredValue55;
            long recoveredValue57 = (recoveredValue55 * recoveredValue55);
            long recoveredValue58 = (recoveredValue57 >>> 32);
            long recoveredValue59 = recoveredValue58;
            int recoveredValue60 = (recoveredValue54 - 1);
            long recoveredValue61 = (long)(recoveredValue60);
            long recoveredValue62 = (long)(recoveredValue54);
            long recoveredValue63 = (recoveredValue62 * recoveredValue59);
            long recoveredValue64 = (recoveredValue63 >>> 32);
            long recoveredValue65 = (recoveredValue61 - recoveredValue64);
            long recoveredValue66 = recoveredValue65;
            long recoveredValue67 = (long)(recoveredValue7);
            long recoveredValue68 = (recoveredValue67 + recoveredValue66);
            int recoveredValue69 = (int)(recoveredValue68);
            int recoveredValue70 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue71 = (recoveredValue69 % recoveredValue70);
            return (int)(recoveredValue71);
         }
      } else {
         int recoveredValue72 = 0;
         if ((arg3 ? 1 : 0) == 0) {
            int recoveredValue73 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u203C_;
            int recoveredValue74 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
            int recoveredValue75 = (recoveredValue73 * recoveredValue74);
            if (arg1 != 0) {
               int recoveredValue76 = (recoveredValue75 + 0);
               int recoveredValue77 = recoveredValue76;
               long recoveredValue78 = (arg2 & 4294967295L);
               long recoveredValue79 = recoveredValue78;
               long recoveredValue80 = (recoveredValue78 * recoveredValue78);
               long recoveredValue81 = (recoveredValue80 >>> 32);
               long recoveredValue82 = recoveredValue81;
               int recoveredValue83 = (recoveredValue77 - 1);
               long recoveredValue84 = (long)(recoveredValue83);
               long recoveredValue85 = (long)(recoveredValue77);
               long recoveredValue86 = (recoveredValue85 * recoveredValue82);
               long recoveredValue87 = (recoveredValue86 >>> 32);
               long recoveredValue88 = (recoveredValue84 - recoveredValue87);
               long recoveredValue89 = recoveredValue88;
               long recoveredValue90 = (long)(recoveredValue72);
               long recoveredValue91 = (recoveredValue90 + recoveredValue89);
               int recoveredValue92 = (int)(recoveredValue91);
               int recoveredValue93 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
               int recoveredValue94 = (recoveredValue92 % recoveredValue93);
               return (int)(recoveredValue94);
            } else {
               int recoveredValue95 = (recoveredValue75 + -1);
               int recoveredValue96 = recoveredValue95;
               long recoveredValue97 = (arg2 & 4294967295L);
               long recoveredValue98 = recoveredValue97;
               long recoveredValue99 = (recoveredValue97 * recoveredValue97);
               long recoveredValue100 = (recoveredValue99 >>> 32);
               long recoveredValue101 = recoveredValue100;
               int recoveredValue102 = (recoveredValue96 - 1);
               long recoveredValue103 = (long)(recoveredValue102);
               long recoveredValue104 = (long)(recoveredValue96);
               long recoveredValue105 = (recoveredValue104 * recoveredValue101);
               long recoveredValue106 = (recoveredValue105 >>> 32);
               long recoveredValue107 = (recoveredValue103 - recoveredValue106);
               long recoveredValue108 = recoveredValue107;
               long recoveredValue109 = (long)(recoveredValue72);
               long recoveredValue110 = (recoveredValue109 + recoveredValue108);
               int recoveredValue111 = (int)(recoveredValue110);
               int recoveredValue112 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
               int recoveredValue113 = (recoveredValue111 % recoveredValue112);
               return (int)(recoveredValue113);
            }
         } else {
            int recoveredValue114 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u203C_;
            int recoveredValue115 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u00A7_;
            int recoveredValue116 = (recoveredValue114 * recoveredValue115);
            int recoveredValue117 = (recoveredValue116 + arg1);
            int recoveredValue118 = (recoveredValue117 - 1);
            int recoveredValue119 = recoveredValue118;
            long recoveredValue120 = (arg2 & 4294967295L);
            long recoveredValue121 = recoveredValue120;
            long recoveredValue122 = (recoveredValue120 * recoveredValue120);
            long recoveredValue123 = (recoveredValue122 >>> 32);
            long recoveredValue124 = recoveredValue123;
            int recoveredValue125 = (recoveredValue119 - 1);
            long recoveredValue126 = (long)(recoveredValue125);
            long recoveredValue127 = (long)(recoveredValue119);
            long recoveredValue128 = (recoveredValue127 * recoveredValue124);
            long recoveredValue129 = (recoveredValue128 >>> 32);
            long recoveredValue130 = (recoveredValue126 - recoveredValue129);
            long recoveredValue131 = recoveredValue130;
            long recoveredValue132 = (long)(recoveredValue72);
            long recoveredValue133 = (recoveredValue132 + recoveredValue131);
            int recoveredValue134 = (int)(recoveredValue133);
            int recoveredValue135 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
            int recoveredValue136 = (recoveredValue134 % recoveredValue135);
            return (int)(recoveredValue136);
         }
      }
   }

   private boolean spr_u3028__u2447_(com.spire.presentation.packages.sprwal arg0) {
      com.spire.presentation.packages.sprqvk recoveredValue0 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprqvk)(recoveredValue0)).spr_u2583_();
      if (recoveredValue1 == 1) {
         return ((1 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprqvk recoveredValue2 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprqvk)(recoveredValue2)).spr_u2583_();
         if (recoveredValue3 != 2) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue4 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u201D_;
            if (recoveredValue4 != 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue5 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u203C_;
               if (recoveredValue5 >= 2) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private int spr_u232D__u2447_(com.spire.presentation.packages.sprwal arg0, long arg1) {
      long recoveredValue0 = (arg1 >>> 32);
      com.spire.presentation.packages.sprqvk recoveredValue1 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprqvk)(recoveredValue1)).spr_u257C__u2447_();
      long recoveredValue3 = (long)(recoveredValue2);
      long recoveredValue4 = (recoveredValue0 % recoveredValue3);
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u201D_;
      if (recoveredValue7 != 0) {
         return (int)(recoveredValue6);
      } else {
         int recoveredValue8 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u203C_;
         if (recoveredValue8 != 0) {
            return (int)(recoveredValue6);
         } else {
            int recoveredValue9 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u2031_;
            int recoveredValue10 = recoveredValue9;
            return (int)(recoveredValue10);
         }
      }
   }

   private int spr_u2156__u2447_(int arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
      int recoveredValue1 = (arg0 % recoveredValue0);
      if (recoveredValue1 != 0) {
         int recoveredValue2 = (arg0 - 1);
         return (int)(recoveredValue2);
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2031_;
         int recoveredValue4 = (arg0 + recoveredValue3);
         int recoveredValue5 = (recoveredValue4 - 1);
         return (int)(recoveredValue5);
      }
   }

   private boolean spr_u2042__u2447_(com.spire.presentation.packages.sprwal arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u201D_;
      if (recoveredValue0 == 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprqvk recoveredValue1 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprqvk)(recoveredValue1)).spr_u201D_();
         if (recoveredValue2 == 16) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private static int spr_u2446__u2447_(com.spire.presentation.packages.sprwal arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u201D_;
      if (recoveredValue0 != 0) {
         return (int)(0);
      } else {
         int recoveredValue1 = ((com.spire.presentation.packages.sprwal)(arg0)).spr_u203C_;
         if (recoveredValue1 != 0) {
            return (int)(0);
         } else {
            return (int)(2);
         }
      }
   }

   private void spr_u2580__u2447_(com.spire.presentation.packages.sprtuk arg0, com.spire.presentation.packages.sprwal arg1, com.spire.presentation.packages.sprsqk arg2, com.spire.presentation.packages.sprsqk arg3) {
      long[] recoveredValue0 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
      int recoveredValue1 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u201D_;
      long recoveredValue2 = this.spr_u3180__u2446_((int)(recoveredValue1));
      recoveredValue0[0] = recoveredValue2;
      long[] recoveredValue3 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
      int recoveredValue4 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u2031_;
      long recoveredValue5 = this.spr_u3180__u2446_((int)(recoveredValue4));
      recoveredValue3[1] = recoveredValue5;
      long[] recoveredValue6 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
      int recoveredValue7 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u203C_;
      long recoveredValue8 = this.spr_u3180__u2446_((int)(recoveredValue7));
      recoveredValue6[2] = recoveredValue8;
      long[] recoveredValue9 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
      com.spire.presentation.packages.sprsqk[] recoveredValue10 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
      int recoveredValue11 = recoveredValue10.length;
      long recoveredValue12 = this.spr_u3180__u2446_((int)(recoveredValue11));
      recoveredValue9[3] = recoveredValue12;
      long[] recoveredValue13 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
      com.spire.presentation.packages.sprqvk recoveredValue14 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
      int recoveredValue15 = ((com.spire.presentation.packages.sprqvk)(recoveredValue14)).spr_u2243__u21C6_();
      long recoveredValue16 = this.spr_u3180__u2446_((int)(recoveredValue15));
      recoveredValue13[4] = recoveredValue16;
      long[] recoveredValue17 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
      com.spire.presentation.packages.sprqvk recoveredValue18 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2019_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprqvk)(recoveredValue18)).spr_u2583_();
      long recoveredValue20 = this.spr_u3180__u2446_((int)(recoveredValue19));
      recoveredValue17[5] = recoveredValue20;
      int recoveredValue21 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u201D_;
      if (recoveredValue21 != 0) {
         return;
      } else {
         int recoveredValue22 = ((com.spire.presentation.packages.sprwal)(arg1)).spr_u203C_;
         if (recoveredValue22 != 0) {
            return;
         } else {
            this.spr_u2155__u2446_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(arg2), (com.spire.presentation.packages.sprsqk)(arg3));
            return;
         }
      }
   }

   private long spr_u2020__u2447_(com.spire.presentation.packages.sprtuk arg0, int arg1, com.spire.presentation.packages.sprsqk arg2, com.spire.presentation.packages.sprsqk arg3, int arg4, boolean arg5) {
      if ((arg5 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprsqk[] recoveredValue0 = ((com.spire.presentation.packages.sprtyk)(this)).spr_u2046_;
         com.spire.presentation.packages.sprsqk recoveredValue1 = recoveredValue0[arg4];
         long[] recoveredValue2 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(recoveredValue1));
         long recoveredValue3 = recoveredValue2[0];
         return (long)(recoveredValue3);
      } else {
         int recoveredValue4 = (arg1 % 128);
         int recoveredValue5 = recoveredValue4;
         if (recoveredValue4 != 0) {
            long[] recoveredValue6 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
            long recoveredValue7 = recoveredValue6[recoveredValue5];
            return (long)(recoveredValue7);
         } else {
            this.spr_u2155__u2446_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(arg3), (com.spire.presentation.packages.sprsqk)(arg2));
            long[] recoveredValue8 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg2));
            long recoveredValue9 = recoveredValue8[recoveredValue5];
            return (long)(recoveredValue9);
         }
      }
   }

   private void spr_u2155__u2446_(com.spire.presentation.packages.sprtuk arg0, com.spire.presentation.packages.sprsqk arg1, com.spire.presentation.packages.sprsqk arg2) {
      long[] recoveredValue0 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg1));
      long recoveredValue1 = recoveredValue0[6];
      long recoveredValue2 = (recoveredValue1 + 1L);
      recoveredValue0[6] = recoveredValue2;
      com.spire.presentation.packages.sprtuk.spr_u2545__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(arg1), (com.spire.presentation.packages.sprsqk)(arg2));
      com.spire.presentation.packages.sprtuk.spr_u2545__u2447_((com.spire.presentation.packages.sprtuk)(arg0), (com.spire.presentation.packages.sprsqk)(arg2), (com.spire.presentation.packages.sprsqk)(arg2));
      return;
   }

   private long spr_u3180__u2446_(int arg0) {
      long recoveredValue0 = (long)(arg0);
      long recoveredValue1 = (recoveredValue0 & 4294967295L);
      return (long)(recoveredValue1);
   }

   public static void spr_u25A2__u2447_(com.spire.presentation.packages.sprsqk arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16) {
      com.spire.presentation.packages.sprtyk.spr_u215B__u2446_((com.spire.presentation.packages.sprsqk)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (int)(arg4), (int)(arg5), (int)(arg6), (int)(arg7), (int)(arg8), (int)(arg9), (int)(arg10), (int)(arg11), (int)(arg12), (int)(arg13), (int)(arg14), (int)(arg15), (int)(arg16));
      return;
   }

   private static void spr_u215B__u2446_(com.spire.presentation.packages.sprsqk arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16) {
      long[] recoveredValue0 = com.spire.presentation.packages.sprsqk.spr_u2510__u2447_((com.spire.presentation.packages.sprsqk)(arg0));
      long[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg1), (int)(arg5), (int)(arg9), (int)(arg13));
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg2), (int)(arg6), (int)(arg10), (int)(arg14));
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg3), (int)(arg7), (int)(arg11), (int)(arg15));
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg4), (int)(arg8), (int)(arg12), (int)(arg16));
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg1), (int)(arg6), (int)(arg11), (int)(arg16));
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg2), (int)(arg7), (int)(arg12), (int)(arg13));
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg3), (int)(arg8), (int)(arg9), (int)(arg14));
      com.spire.presentation.packages.sprtyk.spr_u2026__u2449_((long[])(recoveredValue1), (int)(arg4), (int)(arg5), (int)(arg10), (int)(arg15));
      return;
   }

   private static void spr_u2026__u2449_(long[] arg0, int arg1, int arg2, int arg3, int arg4) {
      com.spire.presentation.packages.sprtyk.spr_u233C__u2447_((long[])(arg0), (int)(arg1), (int)(arg2), (int)(arg4), (int)(32));
      com.spire.presentation.packages.sprtyk.spr_u233C__u2447_((long[])(arg0), (int)(arg3), (int)(arg4), (int)(arg2), (int)(24));
      com.spire.presentation.packages.sprtyk.spr_u233C__u2447_((long[])(arg0), (int)(arg1), (int)(arg2), (int)(arg4), (int)(16));
      com.spire.presentation.packages.sprtyk.spr_u233C__u2447_((long[])(arg0), (int)(arg3), (int)(arg4), (int)(arg2), (int)(63));
      return;
   }

   private static void spr_u233C__u2447_(long[] arg0, int arg1, int arg2, int arg3, int arg4) {
      long recoveredValue0 = arg0[arg1];
      long recoveredValue1 = recoveredValue0;
      long recoveredValue2 = arg0[arg2];
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = arg0[arg3];
      long recoveredValue5 = recoveredValue4;
      long recoveredValue6 = (recoveredValue1 & 4294967295L);
      long recoveredValue7 = (2L * recoveredValue6);
      long recoveredValue8 = (recoveredValue3 & 4294967295L);
      long recoveredValue9 = (recoveredValue7 * recoveredValue8);
      long recoveredValue10 = (recoveredValue3 + recoveredValue9);
      long recoveredValue11 = (recoveredValue1 + recoveredValue10);
      long recoveredValue12 = recoveredValue11;
      long recoveredValue13 = (recoveredValue5 ^ recoveredValue12);
      long recoveredValue14 = com.spire.presentation.packages.sprtwe.spr_u233B__u222C_((long)(recoveredValue13), (int)(arg4));
      long recoveredValue15 = recoveredValue14;
      arg0[arg1] = recoveredValue12;
      arg0[arg3] = recoveredValue15;
      return;
   }
}
