package com.spire.presentation.packages;

@sprtea
public class spralo {
   private sprggo spr_u201D_;
   private sprhio spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprijo spr_u246B__u2518_/* $VF was: spr⑫┘ */(long i) {
      this.spr_u2031_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      switch (this.spr_u2031_.spr_u232C__u2503_/* $VF was: spr⌬┃ */()) {
         case 0:

            return null;
         case 1:
            return this.spr_u2021__u2514_/* $VF was: spr‡└ */(i);
         case 2:
            return this.spr_u251D__u2514_/* $VF was: spr┝└ */(i);
         default:
            throw new IllegalArgumentException();
      }
   }

   public spralo(sprhio sprhio, sprggo sprggo) {
      this.spr_u2031_ = sprhio;
      this.spr_u201D_ = sprggo;
   }

   private com.spire.presentation.packages.sprljo spr_u251D__u2514_(long arg0) {
      com.spire.presentation.packages.sprhio recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprhio recoveredValue3 = this.spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprhio)(recoveredValue3)).spr_u232C__u2503_();
      int recoveredValue5 = recoveredValue4;
      if (recoveredValue2 != 2) {
         com.spire.presentation.packages.sprhio recoveredValue6 = this.spr_u2031_;
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprhio)(recoveredValue6)).spr_u2046__u2514_((int)(recoveredValue5));
         byte[] recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprljo recoveredValue11 = new com.spire.presentation.packages.sprljo((byte[])(recoveredValue8), (com.spire.presentation.packages.sprggo)((this.spr_u201D_)));
         return (com.spire.presentation.packages.sprljo)(recoveredValue11);
      } else {
         byte[] recoveredValue12 = this.spr_u2021__u2518_((int)(recoveredValue5));
         byte[] recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprljo recoveredValue16 = new com.spire.presentation.packages.sprljo((byte[])(recoveredValue13), (com.spire.presentation.packages.sprggo)((this.spr_u201D_)));
         return (com.spire.presentation.packages.sprljo)(recoveredValue16);
      }
   }

   private com.spire.presentation.packages.sprzno spr_u2021__u2514_(long arg0) {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprhio recoveredValue3 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprhio)(recoveredValue3)).spr_u232C__u2503_();
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprhio recoveredValue6 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprhio)(recoveredValue6)).spr_u232C__u2503_();
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprhio recoveredValue9 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprhio)(recoveredValue9)).spr_u232C__u2503_();
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprhio recoveredValue12 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprhio)(recoveredValue12)).spr_u232C__u2503_();
      switch ((int)(recoveredValue13)) {
         case 0: {
         com.spire.presentation.packages.sprzno recoveredValue16 = new com.spire.presentation.packages.sprzno((byte[])((this.spr_u2018__u2514_((int)(recoveredValue2), (int)(recoveredValue5), (int)(recoveredValue8), (int)(recoveredValue11)))));
         return (com.spire.presentation.packages.sprzno)(recoveredValue16);
         }
         case 1: {
         com.spire.presentation.packages.sprzno recoveredValue19 = new com.spire.presentation.packages.sprzno((byte[])((this.spr_u2242__u2518_((long)(arg0)))));
         return (com.spire.presentation.packages.sprzno)(recoveredValue19);
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException();
         throw recoveredValue21;
         }
      }
   }

   private byte[] spr_u2242__u2518_(long arg0) {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      com.spire.presentation.packages.sprhio recoveredValue1 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      com.spire.presentation.packages.spreen recoveredValue2 = ((com.spire.presentation.packages.sprhio)(recoveredValue1)).spr_u251A__u250B_();
      long recoveredValue3 = ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u25A6_();
      long recoveredValue4 = (arg0 - recoveredValue3);
      int recoveredValue5 = (int)(recoveredValue4);
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u2046__u2514_((int)(recoveredValue5));
      return (byte[])(recoveredValue6);
   }

   private byte[] spr_u2021__u2518_(int arg0) {
      int recoveredValue0 = 22;
      int recoveredValue1 = 2;
      com.spire.presentation.packages.sprpdja recoveredValue4 = new com.spire.presentation.packages.sprpdja((int)(((arg0 + recoveredValue0))));
      com.spire.presentation.packages.sprpdja recoveredValue5 = recoveredValue4;
      byte[] recoveredValue21;
      byte[] recoveredValue22;
      byte[] recoveredValue23;
      tryExitrecoveredValue6: {
try {
         com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u2046__u2514_((int)(recoveredValue0));
         byte[] recoveredValue9 = recoveredValue8;
         int recoveredValue10 = recoveredValue9.length;
         ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u215F__u00A9_((byte[])(recoveredValue9), (int)(0), (int)(recoveredValue10));
         com.spire.presentation.packages.sprhio recoveredValue11 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
         byte[] recoveredValue12 = ((com.spire.presentation.packages.sprhio)(recoveredValue11)).spr_u2046__u2514_((int)(recoveredValue1));
         com.spire.presentation.packages.sprhio recoveredValue13 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprhio)(recoveredValue13)).spr_u2046__u2514_((int)(arg0));
         byte[] recoveredValue15 = recoveredValue14;
         int recoveredValue16 = recoveredValue15.length;
         ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u215F__u00A9_((byte[])(recoveredValue15), (int)(0), (int)(recoveredValue16));
         byte[] recoveredValue17 = ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u2584__u222B_();
         byte[] recoveredValue18 = recoveredValue17;
         recoveredValue21 = (byte[])(recoveredValue9);
recoveredValue22 = (byte[])(recoveredValue15);
recoveredValue23 = (byte[])(recoveredValue18);
         break tryExitrecoveredValue6;
      } catch (java.lang.Throwable recoveredValue20) {
         if (recoveredValue5 == null) {
            throw recoveredValue20;
         } else {
            ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue20;
         }
      }
      }
      if (recoveredValue5 == null) {
         return (byte[])(recoveredValue23);
      } else {
         ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u222C__uFEFF__u2014_();
         return (byte[])(recoveredValue23);
      }
   }

   private byte[] spr_u2018__u2514_(int arg0, int arg1, int arg2, int arg3) {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = (arg3 & 65536);
      if (recoveredValue1 != 65536) {
         int recoveredValue2 = (arg1 * arg2);
         int recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u2046__u2514_((int)(recoveredValue3));
         byte[] recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprvyo recoveredValue8 = new com.spire.presentation.packages.sprvyo((int)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (byte[])(recoveredValue6), (com.spire.presentation.packages.sprwbp[])((com.spire.presentation.packages.sprwbp[])(recoveredValue0)));
         com.spire.presentation.packages.sprvyo recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprpdja recoveredValue23;
         byte[] recoveredValue24;
         tryExitrecoveredValue10: {
   try {
            com.spire.presentation.packages.sprpdja recoveredValue12 = new com.spire.presentation.packages.sprpdja();
            com.spire.presentation.packages.sprpdja recoveredValue13 = recoveredValue12;
            byte[] recoveredValue19;
            tryExitrecoveredValue14: {
      try {
               ((com.spire.presentation.packages.sprvyo)(recoveredValue9)).spr_u233B__u251C_((com.spire.presentation.packages.spreen)(recoveredValue13));
               ((com.spire.presentation.packages.sprpdja)(recoveredValue13)).spr_u25CF__u2501_((long)(0L));
               byte[] recoveredValue15 = ((com.spire.presentation.packages.sprpdja)(recoveredValue13)).spr_u2584__u222B_();
               byte[] recoveredValue16 = recoveredValue15;
               recoveredValue19 = (byte[])(recoveredValue16);
               break tryExitrecoveredValue14;
            } catch (java.lang.Throwable recoveredValue18) {
               if (recoveredValue13 == null) {
                  throw recoveredValue18;
               } else {
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue13)).spr_u222C__uFEFF__u2014_();
                  throw recoveredValue18;
               }
            }
            }
            if (recoveredValue13 == null) {
               recoveredValue23 = (com.spire.presentation.packages.sprpdja)(recoveredValue13);
   recoveredValue24 = (byte[])(recoveredValue19);
               break tryExitrecoveredValue10;
            } else {
               ((com.spire.presentation.packages.sprpdja)(recoveredValue13)).spr_u222C__uFEFF__u2014_();
               recoveredValue23 = (com.spire.presentation.packages.sprpdja)(recoveredValue13);
   recoveredValue24 = (byte[])(recoveredValue19);
               break tryExitrecoveredValue10;
            }
         } catch (java.lang.Throwable recoveredValue22) {
            if (recoveredValue9 == null) {
               throw recoveredValue22;
            } else {
               ((com.spire.presentation.packages.sprvyo)(recoveredValue9)).spr_u215D__u2122_();
               throw recoveredValue22;
            }
         }
         }
         if (recoveredValue9 == null) {
            return (byte[])(recoveredValue24);
         } else {
            ((com.spire.presentation.packages.sprvyo)(recoveredValue9)).spr_u215D__u2122_();
            return (byte[])(recoveredValue24);
         }
      } else {
         com.spire.presentation.packages.sprwbp[] recoveredValue25 = this.spr_u2539__u2514_();
         com.spire.presentation.packages.sprwbp[] recoveredValue26 = recoveredValue25;
         int recoveredValue27 = (arg1 * arg2);
         int recoveredValue28 = recoveredValue27;
         com.spire.presentation.packages.sprhio recoveredValue29 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
         byte[] recoveredValue30 = ((com.spire.presentation.packages.sprhio)(recoveredValue29)).spr_u2046__u2514_((int)(recoveredValue28));
         byte[] recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.sprvyo recoveredValue33 = new com.spire.presentation.packages.sprvyo((int)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (byte[])(recoveredValue31), (com.spire.presentation.packages.sprwbp[])(recoveredValue26));
         com.spire.presentation.packages.sprvyo recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprpdja recoveredValue48;
         byte[] recoveredValue49;
         tryExitrecoveredValue35: {
   try {
            com.spire.presentation.packages.sprpdja recoveredValue37 = new com.spire.presentation.packages.sprpdja();
            com.spire.presentation.packages.sprpdja recoveredValue38 = recoveredValue37;
            byte[] recoveredValue44;
            tryExitrecoveredValue39: {
      try {
               ((com.spire.presentation.packages.sprvyo)(recoveredValue34)).spr_u233B__u251C_((com.spire.presentation.packages.spreen)(recoveredValue38));
               ((com.spire.presentation.packages.sprpdja)(recoveredValue38)).spr_u25CF__u2501_((long)(0L));
               byte[] recoveredValue40 = ((com.spire.presentation.packages.sprpdja)(recoveredValue38)).spr_u2584__u222B_();
               byte[] recoveredValue41 = recoveredValue40;
               recoveredValue44 = (byte[])(recoveredValue41);
               break tryExitrecoveredValue39;
            } catch (java.lang.Throwable recoveredValue43) {
               if (recoveredValue38 == null) {
                  throw recoveredValue43;
               } else {
                  ((com.spire.presentation.packages.sprpdja)(recoveredValue38)).spr_u222C__uFEFF__u2014_();
                  throw recoveredValue43;
               }
            }
            }
            if (recoveredValue38 == null) {
               recoveredValue48 = (com.spire.presentation.packages.sprpdja)(recoveredValue38);
   recoveredValue49 = (byte[])(recoveredValue44);
               break tryExitrecoveredValue35;
            } else {
               ((com.spire.presentation.packages.sprpdja)(recoveredValue38)).spr_u222C__uFEFF__u2014_();
               recoveredValue48 = (com.spire.presentation.packages.sprpdja)(recoveredValue38);
   recoveredValue49 = (byte[])(recoveredValue44);
               break tryExitrecoveredValue35;
            }
         } catch (java.lang.Throwable recoveredValue47) {
            if (recoveredValue34 == null) {
               throw recoveredValue47;
            } else {
               ((com.spire.presentation.packages.sprvyo)(recoveredValue34)).spr_u215D__u2122_();
               throw recoveredValue47;
            }
         }
         }
         if (recoveredValue34 == null) {
            return (byte[])(recoveredValue49);
         } else {
            ((com.spire.presentation.packages.sprvyo)(recoveredValue34)).spr_u215D__u2122_();
            return (byte[])(recoveredValue49);
         }
      }
   }

   private com.spire.presentation.packages.sprwbp[] spr_u2539__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      com.spire.presentation.packages.sprhio recoveredValue2 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprhio)(recoveredValue2)).spr_u232C__u2503_();
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprwbp[] recoveredValue5 = new com.spire.presentation.packages.sprwbp[recoveredValue4];
      com.spire.presentation.packages.sprwbp[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue4) {
            return (com.spire.presentation.packages.sprwbp[])(recoveredValue6);
         } else {
            com.spire.presentation.packages.sprhio recoveredValue11 = ((com.spire.presentation.packages.spralo)(this)).spr_u2031_;
            com.spire.presentation.packages.sprwbp recoveredValue12 = ((com.spire.presentation.packages.sprhio)(recoveredValue11)).spr_u244A__u2515_();
            int recoveredValue13 = recoveredValue8 + (1);
            ((java.lang.Object[])(recoveredValue6))[recoveredValue8] = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            recoveredValue8 = recoveredValue14;
            recoveredValue9 = recoveredValue15;
            continue looprecoveredValue10;
         }
      }
   }
}
