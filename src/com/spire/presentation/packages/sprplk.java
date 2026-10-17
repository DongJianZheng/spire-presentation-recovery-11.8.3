package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprplk implements sprck, sprjp {
   private final sprgw spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprmuk spr_u2031_;

   public sprlsh spr_u2592__u2444_/* $VF was: spr▒⑄ */(int i, spreuh spreuh) {
      switch (i) {
         case 1:
         case 6:
         case 7:

            return spreuh.spr_u2533__u203C_/* $VF was: spr┳‼ */(0);
         case 2:
         case 3:
         case 4:
            return spreuh.spr_u2533__u203C_/* $VF was: spr┳‼ */(0).spr_u2584__u2021_/* $VF was: spr▄‡ */();
         case 5:
         default:
            return null;
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      SecureRandom securerandom = null;
      if (i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgk = (sprbgk)sprbj;
            this.spr_u2031_ = (sprzuk)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
            securerandom = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         } else {
            this.spr_u2031_ = (sprzuk)sprbj;
         }
      } else {
         this.spr_u2031_ = (sprnzk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u215A__u2444_/* $VF was: spr⅚⑄ */(sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("PuQeT"), this.spr_u2031_, (boolean)i));
      boolean flag;
      SecureRandom securerandom1;
      if (i && !this.spr_u203C_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         flag = true;
         securerandom1 = securerandom;
      } else {
         flag = false;
         securerandom1 = securerandom;
      }

      this.spr_u201D_ = this.spr_u2539__uFE34_/* $VF was: spr┹︴ */(flag, securerandom1);
   }

   public BigInteger spr_u2541__uFE3B_/* $VF was: spr╁︻ */(BigInteger biginteger, byte[] abyte) {
      int i = biginteger.bitLength();
      int j = abyte.length * 8;
      BigInteger biginteger1 = new BigInteger(1, abyte);
      if (i < j) {
         biginteger1 = biginteger1.shiftRight(j - i);
      }

      return biginteger1;
   }

   @Override
   public boolean spr_u252E_(byte[] arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      com.spire.presentation.packages.sprmuk recoveredValue0 = ((com.spire.presentation.packages.sprplk)(this)).spr_u2031_;
      com.spire.presentation.packages.sprqxk recoveredValue1 = ((com.spire.presentation.packages.sprmuk)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprqxk recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprqxk)(recoveredValue1)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue4 = recoveredValue3;
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprplk)(this)).spr_u2541__uFE3B_((java.math.BigInteger)(recoveredValue3), (byte[])(arg0));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      java.math.BigInteger recoveredValue7 = com.spire.presentation.packages.sprck.spr_u2031_;
      int recoveredValue8 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue7));
      if (recoveredValue8 < 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue9 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue4));
         if (!(recoveredValue9 < 0)) {
            return ((0 & 1) != 0);
         }
         java.math.BigInteger recoveredValue10 = com.spire.presentation.packages.sprck.spr_u2031_;
         int recoveredValue11 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue10));
         if (recoveredValue11 < 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue12 = ((java.math.BigInteger)(arg2)).compareTo((java.math.BigInteger)(recoveredValue4));
            if (!(recoveredValue12 < 0)) {
               return ((0 & 1) != 0);
            }
            java.math.BigInteger recoveredValue13 = com.spire.presentation.packages.sprhdf.spr_u2026__u222C_((java.math.BigInteger)(recoveredValue4), (java.math.BigInteger)(arg2));
            java.math.BigInteger recoveredValue14 = recoveredValue13;
            java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(recoveredValue6)).multiply((java.math.BigInteger)(recoveredValue14));
            java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue15)).mod((java.math.BigInteger)(recoveredValue4));
            java.math.BigInteger recoveredValue17 = recoveredValue16;
            java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(arg1)).multiply((java.math.BigInteger)(recoveredValue14));
            java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).mod((java.math.BigInteger)(recoveredValue4));
            java.math.BigInteger recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.spreuh recoveredValue21 = ((com.spire.presentation.packages.sprqxk)(recoveredValue2)).spr_u2584__u2020_();
            com.spire.presentation.packages.spreuh recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprmuk recoveredValue23 = ((com.spire.presentation.packages.sprplk)(this)).spr_u2031_;
            com.spire.presentation.packages.sprnzk recoveredValue24 = (com.spire.presentation.packages.sprnzk)((java.lang.Object)(recoveredValue23));
            com.spire.presentation.packages.spreuh recoveredValue25 = ((com.spire.presentation.packages.sprnzk)(recoveredValue24)).spr_u322C__u20DD_();
            com.spire.presentation.packages.spreuh recoveredValue26 = recoveredValue25;
            com.spire.presentation.packages.spreuh recoveredValue27 = com.spire.presentation.packages.sprmvh.spr_u2159__u233B_((com.spire.presentation.packages.spreuh)(recoveredValue22), (java.math.BigInteger)(recoveredValue17), (com.spire.presentation.packages.spreuh)(recoveredValue26), (java.math.BigInteger)(recoveredValue20));
            com.spire.presentation.packages.spreuh recoveredValue28 = recoveredValue27;
            boolean recoveredValue29 = ((com.spire.presentation.packages.spreuh)(recoveredValue27)).spr_uFE3C__u203C_();
            if (!((recoveredValue29 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprgxh recoveredValue30 = ((com.spire.presentation.packages.spreuh)(recoveredValue28)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprgxh recoveredValue31 = recoveredValue30;
            if (recoveredValue30 == null) {
               com.spire.presentation.packages.spreuh recoveredValue32 = ((com.spire.presentation.packages.spreuh)(recoveredValue28)).spr_u253D__u203C_();
               com.spire.presentation.packages.sprlsh recoveredValue33 = ((com.spire.presentation.packages.spreuh)(recoveredValue32)).spr_u25A8__u203B_();
               java.math.BigInteger recoveredValue34 = ((com.spire.presentation.packages.sprlsh)(recoveredValue33)).spr_u2158__u203C_();
               java.math.BigInteger recoveredValue35 = ((java.math.BigInteger)(recoveredValue34)).mod((java.math.BigInteger)(recoveredValue4));
               java.math.BigInteger recoveredValue36 = recoveredValue35;
               boolean recoveredValue37 = ((java.math.BigInteger)(recoveredValue35)).equals((java.lang.Object)(arg1));
               return recoveredValue37;
            } else {
               java.math.BigInteger recoveredValue38 = ((com.spire.presentation.packages.sprgxh)(recoveredValue31)).spr_u322D__u20DF__u203C_();
               java.math.BigInteger recoveredValue39 = recoveredValue38;
               if (recoveredValue38 == null) {
                  com.spire.presentation.packages.spreuh recoveredValue40 = ((com.spire.presentation.packages.spreuh)(recoveredValue28)).spr_u253D__u203C_();
                  com.spire.presentation.packages.sprlsh recoveredValue41 = ((com.spire.presentation.packages.spreuh)(recoveredValue40)).spr_u25A8__u203B_();
                  java.math.BigInteger recoveredValue42 = ((com.spire.presentation.packages.sprlsh)(recoveredValue41)).spr_u2158__u203C_();
                  java.math.BigInteger recoveredValue43 = ((java.math.BigInteger)(recoveredValue42)).mod((java.math.BigInteger)(recoveredValue4));
                  java.math.BigInteger recoveredValue44 = recoveredValue43;
                  boolean recoveredValue45 = ((java.math.BigInteger)(recoveredValue43)).equals((java.lang.Object)(arg1));
                  return recoveredValue45;
               } else {
                  java.math.BigInteger recoveredValue46 = com.spire.presentation.packages.sprck.spr_u201D_;
                  int recoveredValue47 = ((java.math.BigInteger)(recoveredValue39)).compareTo((java.math.BigInteger)(recoveredValue46));
                  if (recoveredValue47 > 0) {
                     com.spire.presentation.packages.spreuh recoveredValue48 = ((com.spire.presentation.packages.spreuh)(recoveredValue28)).spr_u253D__u203C_();
                     com.spire.presentation.packages.sprlsh recoveredValue49 = ((com.spire.presentation.packages.spreuh)(recoveredValue48)).spr_u25A8__u203B_();
                     java.math.BigInteger recoveredValue50 = ((com.spire.presentation.packages.sprlsh)(recoveredValue49)).spr_u2158__u203C_();
                     java.math.BigInteger recoveredValue51 = ((java.math.BigInteger)(recoveredValue50)).mod((java.math.BigInteger)(recoveredValue4));
                     java.math.BigInteger recoveredValue52 = recoveredValue51;
                     boolean recoveredValue53 = ((java.math.BigInteger)(recoveredValue51)).equals((java.lang.Object)(arg1));
                     return recoveredValue53;
                  } else {
                     int recoveredValue54 = ((com.spire.presentation.packages.sprgxh)(recoveredValue31)).spr_u257C__u203C_();
                     com.spire.presentation.packages.sprlsh recoveredValue55 = ((com.spire.presentation.packages.sprplk)(this)).spr_u2592__u2444_((int)(recoveredValue54), (com.spire.presentation.packages.spreuh)(recoveredValue28));
                     com.spire.presentation.packages.sprlsh recoveredValue56 = recoveredValue55;
                     if (recoveredValue55 == null) {
                        com.spire.presentation.packages.spreuh recoveredValue57 = ((com.spire.presentation.packages.spreuh)(recoveredValue28)).spr_u253D__u203C_();
                        com.spire.presentation.packages.sprlsh recoveredValue58 = ((com.spire.presentation.packages.spreuh)(recoveredValue57)).spr_u25A8__u203B_();
                        java.math.BigInteger recoveredValue59 = ((com.spire.presentation.packages.sprlsh)(recoveredValue58)).spr_u2158__u203C_();
                        java.math.BigInteger recoveredValue60 = ((java.math.BigInteger)(recoveredValue59)).mod((java.math.BigInteger)(recoveredValue4));
                        java.math.BigInteger recoveredValue61 = recoveredValue60;
                        boolean recoveredValue62 = ((java.math.BigInteger)(recoveredValue60)).equals((java.lang.Object)(arg1));
                        return recoveredValue62;
                     } else {
                        boolean recoveredValue63 = ((com.spire.presentation.packages.sprlsh)(recoveredValue56)).spr_u21AE_();
                        if ((recoveredValue63 ? 1 : 0) != 0) {
                           com.spire.presentation.packages.spreuh recoveredValue64 = ((com.spire.presentation.packages.spreuh)(recoveredValue28)).spr_u253D__u203C_();
                           com.spire.presentation.packages.sprlsh recoveredValue65 = ((com.spire.presentation.packages.spreuh)(recoveredValue64)).spr_u25A8__u203B_();
                           java.math.BigInteger recoveredValue66 = ((com.spire.presentation.packages.sprlsh)(recoveredValue65)).spr_u2158__u203C_();
                           java.math.BigInteger recoveredValue67 = ((java.math.BigInteger)(recoveredValue66)).mod((java.math.BigInteger)(recoveredValue4));
                           java.math.BigInteger recoveredValue68 = recoveredValue67;
                           boolean recoveredValue69 = ((java.math.BigInteger)(recoveredValue67)).equals((java.lang.Object)(arg1));
                           return recoveredValue69;
                        } else {
                           com.spire.presentation.packages.sprlsh recoveredValue70 = ((com.spire.presentation.packages.spreuh)(recoveredValue28)).spr_u2018__u2030_();
                           com.spire.presentation.packages.sprlsh recoveredValue71 = recoveredValue70;
                           java.math.BigInteger recoveredValue72 = (java.math.BigInteger)(arg1);
                           com.spire.presentation.packages.sprgxh recoveredValue73 = (com.spire.presentation.packages.sprgxh)(recoveredValue31);
                           looprecoveredValue74: while (true) {
                              boolean recoveredValue75 = ((com.spire.presentation.packages.sprgxh)(recoveredValue73)).spr_u2506__u233C_((java.math.BigInteger)(recoveredValue72));
                              if ((recoveredValue75 ? 1 : 0) == 0) {
                                 return ((0 & 1) != 0);
                              } else {
                                 com.spire.presentation.packages.sprlsh recoveredValue76 = ((com.spire.presentation.packages.sprgxh)(recoveredValue31)).spr_u2158__u2042_((java.math.BigInteger)(recoveredValue72));
                                 com.spire.presentation.packages.sprlsh recoveredValue77 = ((com.spire.presentation.packages.sprlsh)(recoveredValue76)).spr_u244A__u233C_((com.spire.presentation.packages.sprlsh)(recoveredValue56));
                                 boolean recoveredValue78 = ((java.lang.Object)(recoveredValue77)).equals((java.lang.Object)(recoveredValue71));
                                 if (!((recoveredValue78 ? 1 : 0) == 0)) {
                                    return ((1 & 1) != 0);
                                 }
                                 java.math.BigInteger recoveredValue79 = ((java.math.BigInteger)(recoveredValue72)).add((java.math.BigInteger)(recoveredValue4));
                                 java.math.BigInteger recoveredValue80 = recoveredValue79;
                                 java.math.BigInteger recoveredValue81 = (java.math.BigInteger)(recoveredValue80);
                                 com.spire.presentation.packages.sprgxh recoveredValue82 = (com.spire.presentation.packages.sprgxh)(recoveredValue31);
                                 recoveredValue72 = recoveredValue81;
                                 recoveredValue73 = recoveredValue82;
                                 continue looprecoveredValue74;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprqxk sprqxk;
      BigInteger biginteger;
      BigInteger biginteger1 = this.spr_u2541__uFE3B_/* $VF was: spr╁︻ */(biginteger = (sprqxk = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), abyte);
      BigInteger biginteger2 = ((sprzuk)this.spr_u2031_).spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprplk sprplk;
      if (this.spr_u203C_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         sprplk = this;
         this.spr_u203C_.spr_u2532__uFEFF__u2014_/* $VF was: spr┲﻿— */(biginteger, biginteger2, abyte);
      } else {
         sprplk = this;
         this.spr_u203C_.spr_u2556__uFEFF__u2014_/* $VF was: spr╖﻿— */(biginteger, this.spr_u201D_);
      }

      sprfe sprfe = sprplk.spr_u257D__uFE34_/* $VF was: spr╽︴ */();

      BigInteger biginteger3;
      BigInteger biginteger4;
      BigInteger biginteger5;
      do {
         biginteger5 = this.spr_u203C_.spr_u2556_/* $VF was: spr╖ */();
      } while (
         (biginteger3 = sprfe.spr_u2545__u2013_/* $VF was: spr╅– */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger5)
                  .spr_u253D__u203C_/* $VF was: spr┽‼ */()
                  .spr_u25A8__u203B_/* $VF was: spr▨※ */()
                  .spr_u2158__u203C_/* $VF was: spr⅘‼ */()
                  .mod(biginteger))
               .equals(spr_u2020_)
            || (biginteger4 = sprhdf.spr_u2502__u222C_/* $VF was: spr│∬ */(biginteger, biginteger5)
                  .multiply(biginteger1.add(biginteger2.multiply(biginteger3)))
                  .mod(biginteger))
               .equals(spr_u2020_)
      );

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger3;
      abiginteger[1] = biginteger4;
      return abiginteger;
   }

   public sprfe spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprzph();
   }

   @Override
   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
   }

   public SecureRandom spr_u2539__uFE34_/* $VF was: spr┹︴ */(boolean i, SecureRandom securerandom) {
      return i ? sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom) : null;
   }

   public sprplk(sprgw sprgw) {
      this.spr_u203C_ = sprgw;
   }

   public sprplk() {
      this.spr_u203C_ = new sprxlk();
   }
}
