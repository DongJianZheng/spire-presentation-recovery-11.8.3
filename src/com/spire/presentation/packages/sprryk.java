package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprryk extends sprztk {
   private BigInteger spr_u203C_;
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(2L);

   public sprryk(BigInteger biginteger, sprwsk sprwsk) {
      super(false, sprwsk);
      this.spr_u203C_ = this.spr_u2546__u2444_/* $VF was: spr╆⑄ */(biginteger, sprwsk);
   }

   public BigInteger spr_u3181_() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode() ^ super.hashCode();
   }

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprryk) ? false : ((sprryk)object).spr_u3181_().equals(this.spr_u203C_) && super.equals(object);
   }

   private java.math.BigInteger spr_u2546__u2444_(java.math.BigInteger arg0, com.spire.presentation.packages.sprwsk arg1) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprcvo.spr_u2156__u201C_((java.lang.String)(("H1Gp]dT1Rp_\u007f^e\u0011sT1_d]}"))))));
         throw recoveredValue3;
      }
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprwsk)(arg1)).spr_u2523__u2046_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = com.spire.presentation.packages.sprryk.spr_u2031_;
      int recoveredValue7 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue6));
      if (recoveredValue7 < 0) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxaea.spr_u2156__u201C_((java.lang.String)(("\u001fC\u0000L\u001aD\u0012\r2eV]\u0003O\u001aD\u0015\r\u001dH\u000f"))))));
         throw recoveredValue11;
      } else {
         java.math.BigInteger recoveredValue12 = com.spire.presentation.packages.sprryk.spr_u2031_;
         java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(recoveredValue5)).subtract((java.math.BigInteger)(recoveredValue12));
         int recoveredValue14 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue13));
         if (!(recoveredValue14 <= 0)) {
            java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxaea.spr_u2156__u201C_((java.lang.String)(("\u001fC\u0000L\u001aD\u0012\r2eV]\u0003O\u001aD\u0015\r\u001dH\u000f"))))));
            throw recoveredValue18;
         }
         java.math.BigInteger recoveredValue19 = ((com.spire.presentation.packages.sprwsk)(arg1)).spr_u322C__u20DD_();
         java.math.BigInteger recoveredValue20 = recoveredValue19;
         if (!(recoveredValue19 != null)) {
            return (java.math.BigInteger)(arg0);
         }
         boolean recoveredValue21 = ((java.math.BigInteger)(recoveredValue5)).testBit((int)(0));
         if ((recoveredValue21 ? 1 : 0) == 0) {
            java.math.BigInteger recoveredValue22 = com.spire.presentation.packages.sprryk.spr_u201D_;
            java.math.BigInteger recoveredValue23 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue20), (java.math.BigInteger)(recoveredValue5));
            boolean recoveredValue24 = ((java.math.BigInteger)(recoveredValue22)).equals((java.lang.Object)(recoveredValue23));
            if (!((recoveredValue24 ? 1 : 0) == 0)) {
               return (java.math.BigInteger)(arg0);
            }
            java.lang.IllegalArgumentException recoveredValue28 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcvo.spr_u2156__u201C_((java.lang.String)(("h1Gp]dT1U~Tb\u0011\u007f^e\u0011pAaTpC1E~\u0011sT1X\u007f\u0011r^cCtRe\u0011vC~Da"))))));
            throw recoveredValue28;
         } else {
            int recoveredValue29 = ((java.math.BigInteger)(recoveredValue5)).bitLength();
            int recoveredValue30 = (recoveredValue29 - 1);
            int recoveredValue31 = ((java.math.BigInteger)(recoveredValue20)).bitLength();
            if (recoveredValue30 != recoveredValue31) {
               java.math.BigInteger recoveredValue32 = com.spire.presentation.packages.sprryk.spr_u201D_;
               java.math.BigInteger recoveredValue33 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue20), (java.math.BigInteger)(recoveredValue5));
               boolean recoveredValue34 = ((java.math.BigInteger)(recoveredValue32)).equals((java.lang.Object)(recoveredValue33));
               if (!((recoveredValue34 ? 1 : 0) == 0)) {
                  return (java.math.BigInteger)(arg0);
               }
               java.lang.IllegalArgumentException recoveredValue38 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcvo.spr_u2156__u201C_((java.lang.String)(("h1Gp]dT1U~Tb\u0011\u007f^e\u0011pAaTpC1E~\u0011sT1X\u007f\u0011r^cCtRe\u0011vC~Da"))))));
               throw recoveredValue38;
            } else {
               java.math.BigInteger recoveredValue39 = ((java.math.BigInteger)(recoveredValue5)).shiftRight((int)(1));
               boolean recoveredValue40 = ((java.math.BigInteger)(recoveredValue39)).equals((java.lang.Object)(recoveredValue20));
               if ((recoveredValue40 ? 1 : 0) == 0) {
                  java.math.BigInteger recoveredValue41 = com.spire.presentation.packages.sprryk.spr_u201D_;
                  java.math.BigInteger recoveredValue42 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue20), (java.math.BigInteger)(recoveredValue5));
                  boolean recoveredValue43 = ((java.math.BigInteger)(recoveredValue41)).equals((java.lang.Object)(recoveredValue42));
                  if (!((recoveredValue43 ? 1 : 0) == 0)) {
                     return (java.math.BigInteger)(arg0);
                  }
                  java.lang.IllegalArgumentException recoveredValue47 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcvo.spr_u2156__u201C_((java.lang.String)(("h1Gp]dT1U~Tb\u0011\u007f^e\u0011pAaTpC1E~\u0011sT1X\u007f\u0011r^cCtRe\u0011vC~Da"))))));
                  throw recoveredValue47;
               } else {
                  int recoveredValue48 = com.spire.presentation.packages.sprryk.spr_u257B__u2446_((java.math.BigInteger)(arg0), (java.math.BigInteger)(recoveredValue5));
                  if (!(1 != recoveredValue48)) {
                     return (java.math.BigInteger)(arg0);
                  }
                  java.lang.IllegalArgumentException recoveredValue52 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcvo.spr_u2156__u201C_((java.lang.String)(("h1Gp]dT1U~Tb\u0011\u007f^e\u0011pAaTpC1E~\u0011sT1X\u007f\u0011r^cCtRe\u0011vC~Da"))))));
                  throw recoveredValue52;
               }
            }
         }
      }
   }

   private static int spr_u257B__u2446_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      int recoveredValue0 = ((java.math.BigInteger)(arg1)).bitLength();
      int recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprvih.spr_u2554__u2042_((int)(recoveredValue0), (java.math.BigInteger)(arg0));
      int[] recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = com.spire.presentation.packages.sprvih.spr_u2554__u2042_((int)(recoveredValue1), (java.math.BigInteger)(arg1));
      int[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = recoveredValue5.length;
      int recoveredValue8 = recoveredValue7;
      int[] recoveredValue9 = (int[])(recoveredValue3);
      int[] recoveredValue10 = (int[])(recoveredValue5);
      int recoveredValue11 = (int)(recoveredValue6);
      int recoveredValue12 = (int)(recoveredValue8);
      int[] recoveredValue13 = (int[])(recoveredValue3);
      looprecoveredValue14: while (true) {
         int recoveredValue15 = recoveredValue13[0];
         if (recoveredValue15 != 0) {
            int recoveredValue16 = recoveredValue9[0];
            int recoveredValue17 = com.spire.presentation.packages.spruaf.spr_u2506__u222D_((int)(recoveredValue16));
            int recoveredValue18 = recoveredValue17;
            if (recoveredValue17 <= 0) {
               int recoveredValue19 = com.spire.presentation.packages.sprvih.spr_u2030__u233A_((int)(recoveredValue12), (int[])(recoveredValue9), (int[])(recoveredValue10));
               int recoveredValue20 = recoveredValue19;
               if (recoveredValue19 != 0) {
                  if (recoveredValue20 >= 0) {
                     int recoveredValue21 = (int)(recoveredValue12);
                     int[] recoveredValue22 = (int[])(recoveredValue9);
                     looprecoveredValue23: while (true) {
                        int recoveredValue24 = (recoveredValue21 - 1);
                        int recoveredValue25 = recoveredValue22[recoveredValue24];
                        if (recoveredValue25 != 0) {
                           int recoveredValue26 = com.spire.presentation.packages.sprvih.spr_u2580__u203C_((int)(recoveredValue21), (int[])(recoveredValue9), (int[])(recoveredValue10), (int[])(recoveredValue9));
                           int[] recoveredValue27 = (int[])(recoveredValue9);
                           int[] recoveredValue28 = (int[])(recoveredValue10);
                           int recoveredValue29 = (int)(recoveredValue11);
                           int recoveredValue30 = (int)(recoveredValue21);
                           int[] recoveredValue31 = (int[])(recoveredValue9);
                           recoveredValue9 = recoveredValue27;
                           recoveredValue10 = recoveredValue28;
                           recoveredValue11 = recoveredValue29;
                           recoveredValue12 = recoveredValue30;
                           recoveredValue13 = recoveredValue31;
                           continue looprecoveredValue14;
                        } else {
                           int recoveredValue32 = (recoveredValue21 - 1);
                           int recoveredValue33 = recoveredValue32;
                           int recoveredValue34 = (int)(recoveredValue33);
                           int[] recoveredValue35 = (int[])(recoveredValue9);
                           recoveredValue21 = recoveredValue34;
                           recoveredValue22 = recoveredValue35;
                           continue looprecoveredValue23;
                        }
                     }
                  } else {
                     int recoveredValue36 = recoveredValue9[0];
                     int recoveredValue37 = recoveredValue10[0];
                     int recoveredValue38 = (recoveredValue36 & recoveredValue37);
                     int recoveredValue39 = (recoveredValue11 ^ recoveredValue38);
                     int recoveredValue40 = recoveredValue39;
                     int[] recoveredValue41 = recoveredValue10;
                     int[] recoveredValue42 = recoveredValue9;
                     int recoveredValue43 = (int)(recoveredValue12);
                     int[] recoveredValue44 = (int[])(recoveredValue41);
                     looprecoveredValue45: while (true) {
                        int recoveredValue46 = (recoveredValue43 - 1);
                        int recoveredValue47 = recoveredValue44[recoveredValue46];
                        if (recoveredValue47 != 0) {
                           int recoveredValue48 = com.spire.presentation.packages.sprvih.spr_u2580__u203C_((int)(recoveredValue43), (int[])(recoveredValue41), (int[])(recoveredValue42), (int[])(recoveredValue41));
                           int[] recoveredValue49 = (int[])(recoveredValue41);
                           int[] recoveredValue50 = (int[])(recoveredValue42);
                           int recoveredValue51 = (int)(recoveredValue40);
                           int recoveredValue52 = (int)(recoveredValue43);
                           int[] recoveredValue53 = (int[])(recoveredValue41);
                           recoveredValue9 = recoveredValue49;
                           recoveredValue10 = recoveredValue50;
                           recoveredValue11 = recoveredValue51;
                           recoveredValue12 = recoveredValue52;
                           recoveredValue13 = recoveredValue53;
                           continue looprecoveredValue14;
                        } else {
                           int recoveredValue54 = (recoveredValue43 - 1);
                           int recoveredValue55 = recoveredValue54;
                           int recoveredValue56 = (int)(recoveredValue55);
                           int[] recoveredValue57 = (int[])(recoveredValue41);
                           recoveredValue43 = recoveredValue56;
                           recoveredValue44 = recoveredValue57;
                           continue looprecoveredValue45;
                        }
                     }
                  }
               } else {
                  boolean recoveredValue58 = com.spire.presentation.packages.sprvih.spr_u253F__u203C_((int)(recoveredValue12), (int[])(recoveredValue10));
                  if ((recoveredValue58 ? 1 : 0) == 0) {
                     return (int)(0);
                  } else {
                     int recoveredValue59 = (recoveredValue11 & 2);
                     int recoveredValue60 = (1 - recoveredValue59);
                     return (int)(recoveredValue60);
                  }
               }
            } else {
               int recoveredValue61 = com.spire.presentation.packages.sprvih.spr_u2550__u203B_((int)(recoveredValue12), (int[])(recoveredValue9), (int)(recoveredValue18), (int)(0));
               int recoveredValue62 = recoveredValue10[0];
               int recoveredValue63 = recoveredValue62;
               int recoveredValue64 = (recoveredValue63 >>> 1);
               int recoveredValue65 = (recoveredValue63 ^ recoveredValue64);
               int recoveredValue66 = (recoveredValue18 << 1);
               int recoveredValue67 = (recoveredValue65 & recoveredValue66);
               int recoveredValue68 = (recoveredValue11 ^ recoveredValue67);
               int recoveredValue69 = recoveredValue68;
               int recoveredValue70 = com.spire.presentation.packages.sprvih.spr_u2030__u233A_((int)(recoveredValue12), (int[])(recoveredValue9), (int[])(recoveredValue10));
               int recoveredValue71 = recoveredValue70;
               if (recoveredValue70 != 0) {
                  if (recoveredValue71 >= 0) {
                     int recoveredValue72 = (int)(recoveredValue12);
                     int[] recoveredValue73 = (int[])(recoveredValue9);
                     looprecoveredValue74: while (true) {
                        int recoveredValue75 = (recoveredValue72 - 1);
                        int recoveredValue76 = recoveredValue73[recoveredValue75];
                        if (recoveredValue76 != 0) {
                           int recoveredValue77 = com.spire.presentation.packages.sprvih.spr_u2580__u203C_((int)(recoveredValue72), (int[])(recoveredValue9), (int[])(recoveredValue10), (int[])(recoveredValue9));
                           int[] recoveredValue78 = (int[])(recoveredValue9);
                           int[] recoveredValue79 = (int[])(recoveredValue10);
                           int recoveredValue80 = (int)(recoveredValue69);
                           int recoveredValue81 = (int)(recoveredValue72);
                           int[] recoveredValue82 = (int[])(recoveredValue9);
                           recoveredValue9 = recoveredValue78;
                           recoveredValue10 = recoveredValue79;
                           recoveredValue11 = recoveredValue80;
                           recoveredValue12 = recoveredValue81;
                           recoveredValue13 = recoveredValue82;
                           continue looprecoveredValue14;
                        } else {
                           int recoveredValue83 = (recoveredValue72 - 1);
                           int recoveredValue84 = recoveredValue83;
                           int recoveredValue85 = (int)(recoveredValue84);
                           int[] recoveredValue86 = (int[])(recoveredValue9);
                           recoveredValue72 = recoveredValue85;
                           recoveredValue73 = recoveredValue86;
                           continue looprecoveredValue74;
                        }
                     }
                  } else {
                     int recoveredValue87 = recoveredValue9[0];
                     int recoveredValue88 = recoveredValue10[0];
                     int recoveredValue89 = (recoveredValue87 & recoveredValue88);
                     int recoveredValue90 = (recoveredValue69 ^ recoveredValue89);
                     int recoveredValue91 = recoveredValue90;
                     int[] recoveredValue92 = recoveredValue10;
                     int[] recoveredValue93 = recoveredValue9;
                     int recoveredValue94 = (int)(recoveredValue12);
                     int[] recoveredValue95 = (int[])(recoveredValue92);
                     looprecoveredValue96: while (true) {
                        int recoveredValue97 = (recoveredValue94 - 1);
                        int recoveredValue98 = recoveredValue95[recoveredValue97];
                        if (recoveredValue98 != 0) {
                           int recoveredValue99 = com.spire.presentation.packages.sprvih.spr_u2580__u203C_((int)(recoveredValue94), (int[])(recoveredValue92), (int[])(recoveredValue93), (int[])(recoveredValue92));
                           int[] recoveredValue100 = (int[])(recoveredValue92);
                           int[] recoveredValue101 = (int[])(recoveredValue93);
                           int recoveredValue102 = (int)(recoveredValue91);
                           int recoveredValue103 = (int)(recoveredValue94);
                           int[] recoveredValue104 = (int[])(recoveredValue92);
                           recoveredValue9 = recoveredValue100;
                           recoveredValue10 = recoveredValue101;
                           recoveredValue11 = recoveredValue102;
                           recoveredValue12 = recoveredValue103;
                           recoveredValue13 = recoveredValue104;
                           continue looprecoveredValue14;
                        } else {
                           int recoveredValue105 = (recoveredValue94 - 1);
                           int recoveredValue106 = recoveredValue105;
                           int recoveredValue107 = (int)(recoveredValue106);
                           int[] recoveredValue108 = (int[])(recoveredValue92);
                           recoveredValue94 = recoveredValue107;
                           recoveredValue95 = recoveredValue108;
                           continue looprecoveredValue96;
                        }
                     }
                  }
               } else {
                  boolean recoveredValue109 = com.spire.presentation.packages.sprvih.spr_u253F__u203C_((int)(recoveredValue12), (int[])(recoveredValue10));
                  if ((recoveredValue109 ? 1 : 0) == 0) {
                     return (int)(0);
                  } else {
                     int recoveredValue110 = (recoveredValue69 & 2);
                     int recoveredValue111 = (1 - recoveredValue110);
                     return (int)(recoveredValue111);
                  }
               }
            }
         } else {
            int recoveredValue112 = com.spire.presentation.packages.sprvih.spr_u246B__u203B_((int)(recoveredValue12), (int[])(recoveredValue9), (int)(0));
            int[] recoveredValue113 = (int[])(recoveredValue9);
            int[] recoveredValue114 = (int[])(recoveredValue10);
            int recoveredValue115 = (int)(recoveredValue11);
            int recoveredValue116 = (int)(recoveredValue12);
            int[] recoveredValue117 = (int[])(recoveredValue9);
            recoveredValue9 = recoveredValue113;
            recoveredValue10 = recoveredValue114;
            recoveredValue11 = recoveredValue115;
            recoveredValue12 = recoveredValue116;
            recoveredValue13 = recoveredValue117;
            continue looprecoveredValue14;
         }
      }
   }
}
