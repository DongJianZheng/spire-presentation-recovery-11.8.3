package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprhpk implements sprvm, sprck {
   private sprqxk spr_u201C_;
   private spreuh spr_u2018_;
   private final sprgw spr_u2020_ = new sprxlk();
   private byte[] spr_u2026_;
   private final sprys spr_u203C_;
   private sprmuk spr_u201D_;
   private final sprgf spr_u2031_;

   public sprhpk(sprys sprys, sprgf sprgf) {
      this.spr_u203C_ = sprys;
      this.spr_u2031_ = sprgf;
   }

   public BigInteger spr_u2541__uFE3B_/* $VF was: spr╁︻ */(BigInteger biginteger, byte[] abyte) {
      return new BigInteger(1, abyte);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      if (this.spr_u2026_ != null) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
      }
   }

   public sprhpk() {
      this(sprkmk.spr_u2031_, new sprkll());
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprhpk(sprys sprys) {
      this.spr_u203C_ = sprys;
      this.spr_u2031_ = new sprkll();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      try {
         BigInteger[] abiginteger;
         return this.spr_u2242__u2446_/* $VF was: spr≂⑆ */(
            (abiginteger = this.spr_u203C_.spr_u2517__u2013_/* $VF was: spr┗– */(this.spr_u201C_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), abyte))[0], abiginteger[1]
         );
      } catch (Exception exception) {
         return false;
      }
   }

   @Override
   public byte[] spr_u2511_() throws com.spire.presentation.packages.sprmml {
      byte[] recoveredValue0 = this.spr_u2554__u2444_();
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprqxk recoveredValue2 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprqxk)(recoveredValue2)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue4 = recoveredValue3;
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2541__uFE3B_((java.math.BigInteger)(recoveredValue3), (byte[])(recoveredValue1));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprmuk recoveredValue7 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
      com.spire.presentation.packages.sprzuk recoveredValue8 = (com.spire.presentation.packages.sprzuk)((java.lang.Object)(recoveredValue7));
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprzuk)(recoveredValue8)).spr_u2026__uFEFF__u2014_();
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprfe recoveredValue11 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u257D__uFE34_();
      com.spire.presentation.packages.sprfe recoveredValue12 = recoveredValue11;
      looprecoveredValue13: while (true) {
         com.spire.presentation.packages.sprgw recoveredValue14 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2020_;
         java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprgw)(recoveredValue14)).spr_u2556_();
         java.math.BigInteger recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprqxk recoveredValue17 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
         com.spire.presentation.packages.spreuh recoveredValue18 = ((com.spire.presentation.packages.sprqxk)(recoveredValue17)).spr_u2584__u2020_();
         com.spire.presentation.packages.spreuh recoveredValue19 = ((com.spire.presentation.packages.sprfe)(recoveredValue12)).spr_u2545__u2013_((com.spire.presentation.packages.spreuh)(recoveredValue18), (java.math.BigInteger)(recoveredValue16));
         com.spire.presentation.packages.spreuh recoveredValue20 = ((com.spire.presentation.packages.spreuh)(recoveredValue19)).spr_u253D__u203C_();
         com.spire.presentation.packages.spreuh recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprlsh recoveredValue22 = ((com.spire.presentation.packages.spreuh)(recoveredValue21)).spr_u25A8__u203B_();
         java.math.BigInteger recoveredValue23 = ((com.spire.presentation.packages.sprlsh)(recoveredValue22)).spr_u2158__u203C_();
         java.math.BigInteger recoveredValue24 = ((java.math.BigInteger)(recoveredValue6)).add((java.math.BigInteger)(recoveredValue23));
         java.math.BigInteger recoveredValue25 = ((java.math.BigInteger)(recoveredValue24)).mod((java.math.BigInteger)(recoveredValue4));
         java.math.BigInteger recoveredValue26 = recoveredValue25;
         java.math.BigInteger recoveredValue27 = com.spire.presentation.packages.sprck.spr_u2020_;
         boolean recoveredValue28 = ((java.math.BigInteger)(recoveredValue25)).equals((java.lang.Object)(recoveredValue27));
         if ((recoveredValue28 ? 1 : 0) != 0) {
            continue looprecoveredValue13;
         } else {
            java.math.BigInteger recoveredValue29 = ((java.math.BigInteger)(recoveredValue26)).add((java.math.BigInteger)(recoveredValue16));
            boolean recoveredValue30 = ((java.math.BigInteger)(recoveredValue29)).equals((java.lang.Object)(recoveredValue4));
            if ((recoveredValue30 ? 1 : 0) != 0) {
               continue looprecoveredValue13;
            } else {
               java.math.BigInteger recoveredValue31 = com.spire.presentation.packages.sprck.spr_u2031_;
               java.math.BigInteger recoveredValue32 = ((java.math.BigInteger)(recoveredValue10)).add((java.math.BigInteger)(recoveredValue31));
               java.math.BigInteger recoveredValue33 = com.spire.presentation.packages.sprhdf.spr_u2502__u222C_((java.math.BigInteger)(recoveredValue4), (java.math.BigInteger)(recoveredValue32));
               java.math.BigInteger recoveredValue34 = recoveredValue33;
               java.math.BigInteger recoveredValue35 = ((java.math.BigInteger)(recoveredValue26)).multiply((java.math.BigInteger)(recoveredValue10));
               java.math.BigInteger recoveredValue36 = ((java.math.BigInteger)(recoveredValue16)).subtract((java.math.BigInteger)(recoveredValue35));
               java.math.BigInteger recoveredValue37 = ((java.math.BigInteger)(recoveredValue36)).mod((java.math.BigInteger)(recoveredValue4));
               java.math.BigInteger recoveredValue38 = recoveredValue37;
               java.math.BigInteger recoveredValue39 = ((java.math.BigInteger)(recoveredValue34)).multiply((java.math.BigInteger)(recoveredValue38));
               java.math.BigInteger recoveredValue40 = ((java.math.BigInteger)(recoveredValue39)).mod((java.math.BigInteger)(recoveredValue4));
               java.math.BigInteger recoveredValue41 = recoveredValue40;
               java.math.BigInteger recoveredValue42 = com.spire.presentation.packages.sprck.spr_u2020_;
               boolean recoveredValue43 = ((java.math.BigInteger)(recoveredValue40)).equals((java.lang.Object)(recoveredValue42));
               if ((recoveredValue43 ? 1 : 0) != 0) {
                  continue looprecoveredValue13;
               } else {
                  try {
                     com.spire.presentation.packages.sprys recoveredValue44 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprqxk recoveredValue45 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
                     java.math.BigInteger recoveredValue46 = ((com.spire.presentation.packages.sprqxk)(recoveredValue45)).spr_u2444__u00AC_();
                     byte[] recoveredValue47 = ((com.spire.presentation.packages.sprys)(recoveredValue44)).spr_u2158__u2013_((java.math.BigInteger)(recoveredValue46), (java.math.BigInteger)(recoveredValue26), (java.math.BigInteger)(recoveredValue41));
                     return (byte[])(recoveredValue47);
                  } catch (java.lang.Exception recoveredValue48) {
                     com.spire.presentation.packages.sprmml recoveredValue58 = new com.spire.presentation.packages.sprmml((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(("\u0014m\u0000a\rfAw\u000e#\u0004m\u0002l\u0005fAp\bd\u000fb\u0015v\u0013f[#"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue48)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue48));
                     throw recoveredValue58;
                  }
               }
            }
         }
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprgnk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprbj recoveredValue1 = arg1;
         java.lang.String recoveredValue2 = "R2R1R0R7R6R5R4R;R2R1R0R7R6R5R4R;";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         byte[] recoveredValue4 = com.spire.presentation.packages.sprfqe.spr_uFE3B__u222D_((java.lang.String)(recoveredValue3));
         byte[] recoveredValue5 = recoveredValue4;
         if ((arg0 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprmuk recoveredValue6 = (com.spire.presentation.packages.sprmuk)((java.lang.Object)(recoveredValue1));
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_ = recoveredValue6;
            com.spire.presentation.packages.sprmuk recoveredValue7 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
            com.spire.presentation.packages.sprqxk recoveredValue8 = ((com.spire.presentation.packages.sprmuk)(recoveredValue7)).spr_u25D1_();
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_ = recoveredValue8;
            com.spire.presentation.packages.sprmuk recoveredValue9 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
            com.spire.presentation.packages.sprnzk recoveredValue10 = (com.spire.presentation.packages.sprnzk)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.spreuh recoveredValue11 = ((com.spire.presentation.packages.sprnzk)(recoveredValue10)).spr_u322C__u20DD_();
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u2018_ = recoveredValue11;
            java.lang.String recoveredValue12 = "$@/Q";
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
            com.spire.presentation.packages.sprmuk recoveredValue14 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
            com.spire.presentation.packages.sprxq recoveredValue15 = com.spire.presentation.packages.sprsmk.spr_u215A__u2444_((java.lang.String)(recoveredValue13), (com.spire.presentation.packages.sprmuk)(recoveredValue14), (boolean)(arg0));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue15));
            byte[] recoveredValue16 = this.spr_u2555__u2446_((byte[])(recoveredValue5));
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_ = recoveredValue16;
            com.spire.presentation.packages.sprgf recoveredValue17 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2031_;
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
            byte[] recoveredValue19 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
            int recoveredValue20 = recoveredValue19.length;
            ((com.spire.presentation.packages.sprgf)(recoveredValue17)).spr_u2449_((byte[])(recoveredValue18), (int)(0), (int)(recoveredValue20));
            return;
         } else {
            boolean recoveredValue21 = ((java.lang.Object)(recoveredValue1) instanceof com.spire.presentation.packages.sprbgk);
            if ((recoveredValue21 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprmuk recoveredValue22 = (com.spire.presentation.packages.sprmuk)((java.lang.Object)(recoveredValue1));
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_ = recoveredValue22;
               com.spire.presentation.packages.sprmuk recoveredValue23 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprqxk recoveredValue24 = ((com.spire.presentation.packages.sprmuk)(recoveredValue23)).spr_u25D1_();
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_ = recoveredValue24;
               com.spire.presentation.packages.sprgw recoveredValue25 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2020_;
               com.spire.presentation.packages.sprqxk recoveredValue26 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue27 = ((com.spire.presentation.packages.sprqxk)(recoveredValue26)).spr_u2444__u00AC_();
               java.security.SecureRandom recoveredValue28 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprgw)(recoveredValue25)).spr_u2556__uFEFF__u2014_((java.math.BigInteger)(recoveredValue27), (java.security.SecureRandom)(recoveredValue28));
               com.spire.presentation.packages.sprmuk recoveredValue29 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprzuk recoveredValue30 = (com.spire.presentation.packages.sprzuk)((java.lang.Object)(recoveredValue29));
               java.math.BigInteger recoveredValue31 = ((com.spire.presentation.packages.sprzuk)(recoveredValue30)).spr_u2026__uFEFF__u2014_();
               java.math.BigInteger recoveredValue32 = recoveredValue31;
               com.spire.presentation.packages.sprqxk recoveredValue33 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue34 = ((com.spire.presentation.packages.sprqxk)(recoveredValue33)).spr_u2444__u00AC_();
               java.math.BigInteger recoveredValue35 = com.spire.presentation.packages.sprhdf.spr_u203C_;
               java.math.BigInteger recoveredValue36 = ((java.math.BigInteger)(recoveredValue34)).subtract((java.math.BigInteger)(recoveredValue35));
               java.math.BigInteger recoveredValue37 = recoveredValue36;
               java.math.BigInteger recoveredValue38 = com.spire.presentation.packages.sprck.spr_u2031_;
               int recoveredValue39 = ((java.math.BigInteger)(recoveredValue32)).compareTo((java.math.BigInteger)(recoveredValue38));
               if (recoveredValue39 < 0) {
                  java.lang.IllegalArgumentException recoveredValue43 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                  throw recoveredValue43;
               } else {
                  int recoveredValue44 = ((java.math.BigInteger)(recoveredValue32)).compareTo((java.math.BigInteger)(recoveredValue37));
                  if (!(recoveredValue44 < 0)) {
                     java.lang.IllegalArgumentException recoveredValue48 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                     throw recoveredValue48;
                  }
                  com.spire.presentation.packages.sprfe recoveredValue49 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u257D__uFE34_();
                  com.spire.presentation.packages.sprqxk recoveredValue50 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
                  com.spire.presentation.packages.spreuh recoveredValue51 = ((com.spire.presentation.packages.sprqxk)(recoveredValue50)).spr_u2584__u2020_();
                  com.spire.presentation.packages.spreuh recoveredValue52 = ((com.spire.presentation.packages.sprfe)(recoveredValue49)).spr_u2545__u2013_((com.spire.presentation.packages.spreuh)(recoveredValue51), (java.math.BigInteger)(recoveredValue32));
                  com.spire.presentation.packages.spreuh recoveredValue53 = ((com.spire.presentation.packages.spreuh)(recoveredValue52)).spr_u253D__u203C_();
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2018_ = recoveredValue53;
                  java.lang.String recoveredValue54 = "$@/Q";
                  java.lang.String recoveredValue55 = com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
                  com.spire.presentation.packages.sprmuk recoveredValue56 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprxq recoveredValue57 = com.spire.presentation.packages.sprsmk.spr_u215A__u2444_((java.lang.String)(recoveredValue55), (com.spire.presentation.packages.sprmuk)(recoveredValue56), (boolean)(arg0));
                  com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue57));
                  byte[] recoveredValue58 = this.spr_u2555__u2446_((byte[])(recoveredValue5));
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_ = recoveredValue58;
                  com.spire.presentation.packages.sprgf recoveredValue59 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2031_;
                  byte[] recoveredValue60 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  byte[] recoveredValue61 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  int recoveredValue62 = recoveredValue61.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue59)).spr_u2449_((byte[])(recoveredValue60), (int)(0), (int)(recoveredValue62));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprbgk recoveredValue63 = (com.spire.presentation.packages.sprbgk)((java.lang.Object)(recoveredValue1));
               com.spire.presentation.packages.sprbgk recoveredValue64 = recoveredValue63;
               com.spire.presentation.packages.sprbj recoveredValue65 = ((com.spire.presentation.packages.sprbgk)(recoveredValue64)).spr_u25D1_();
               com.spire.presentation.packages.sprmuk recoveredValue66 = (com.spire.presentation.packages.sprmuk)((java.lang.Object)(recoveredValue65));
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_ = recoveredValue66;
               com.spire.presentation.packages.sprmuk recoveredValue67 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprqxk recoveredValue68 = ((com.spire.presentation.packages.sprmuk)(recoveredValue67)).spr_u25D1_();
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_ = recoveredValue68;
               com.spire.presentation.packages.sprgw recoveredValue69 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2020_;
               com.spire.presentation.packages.sprqxk recoveredValue70 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue71 = ((com.spire.presentation.packages.sprqxk)(recoveredValue70)).spr_u2444__u00AC_();
               java.security.SecureRandom recoveredValue72 = ((com.spire.presentation.packages.sprbgk)(recoveredValue64)).spr_u257D__u2046_();
               ((com.spire.presentation.packages.sprgw)(recoveredValue69)).spr_u2556__uFEFF__u2014_((java.math.BigInteger)(recoveredValue71), (java.security.SecureRandom)(recoveredValue72));
               com.spire.presentation.packages.sprmuk recoveredValue73 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprzuk recoveredValue74 = (com.spire.presentation.packages.sprzuk)((java.lang.Object)(recoveredValue73));
               java.math.BigInteger recoveredValue75 = ((com.spire.presentation.packages.sprzuk)(recoveredValue74)).spr_u2026__uFEFF__u2014_();
               java.math.BigInteger recoveredValue76 = recoveredValue75;
               com.spire.presentation.packages.sprqxk recoveredValue77 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue78 = ((com.spire.presentation.packages.sprqxk)(recoveredValue77)).spr_u2444__u00AC_();
               java.math.BigInteger recoveredValue79 = com.spire.presentation.packages.sprhdf.spr_u203C_;
               java.math.BigInteger recoveredValue80 = ((java.math.BigInteger)(recoveredValue78)).subtract((java.math.BigInteger)(recoveredValue79));
               java.math.BigInteger recoveredValue81 = recoveredValue80;
               java.math.BigInteger recoveredValue82 = com.spire.presentation.packages.sprck.spr_u2031_;
               int recoveredValue83 = ((java.math.BigInteger)(recoveredValue76)).compareTo((java.math.BigInteger)(recoveredValue82));
               if (recoveredValue83 < 0) {
                  java.lang.IllegalArgumentException recoveredValue87 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                  throw recoveredValue87;
               } else {
                  int recoveredValue88 = ((java.math.BigInteger)(recoveredValue76)).compareTo((java.math.BigInteger)(recoveredValue81));
                  if (!(recoveredValue88 < 0)) {
                     java.lang.IllegalArgumentException recoveredValue92 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                     throw recoveredValue92;
                  }
                  com.spire.presentation.packages.sprfe recoveredValue93 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u257D__uFE34_();
                  com.spire.presentation.packages.sprqxk recoveredValue94 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
                  com.spire.presentation.packages.spreuh recoveredValue95 = ((com.spire.presentation.packages.sprqxk)(recoveredValue94)).spr_u2584__u2020_();
                  com.spire.presentation.packages.spreuh recoveredValue96 = ((com.spire.presentation.packages.sprfe)(recoveredValue93)).spr_u2545__u2013_((com.spire.presentation.packages.spreuh)(recoveredValue95), (java.math.BigInteger)(recoveredValue76));
                  com.spire.presentation.packages.spreuh recoveredValue97 = ((com.spire.presentation.packages.spreuh)(recoveredValue96)).spr_u253D__u203C_();
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2018_ = recoveredValue97;
                  java.lang.String recoveredValue98 = "$@/Q";
                  java.lang.String recoveredValue99 = com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(recoveredValue98));
                  com.spire.presentation.packages.sprmuk recoveredValue100 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprxq recoveredValue101 = com.spire.presentation.packages.sprsmk.spr_u215A__u2444_((java.lang.String)(recoveredValue99), (com.spire.presentation.packages.sprmuk)(recoveredValue100), (boolean)(arg0));
                  com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue101));
                  byte[] recoveredValue102 = this.spr_u2555__u2446_((byte[])(recoveredValue5));
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_ = recoveredValue102;
                  com.spire.presentation.packages.sprgf recoveredValue103 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2031_;
                  byte[] recoveredValue104 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  byte[] recoveredValue105 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  int recoveredValue106 = recoveredValue105.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue103)).spr_u2449_((byte[])(recoveredValue104), (int)(0), (int)(recoveredValue106));
                  return;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprgnk recoveredValue107 = (com.spire.presentation.packages.sprgnk)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprbj recoveredValue108 = ((com.spire.presentation.packages.sprgnk)(recoveredValue107)).spr_u25D1_();
         com.spire.presentation.packages.sprbj recoveredValue109 = recoveredValue108;
         com.spire.presentation.packages.sprgnk recoveredValue110 = (com.spire.presentation.packages.sprgnk)((java.lang.Object)(arg1));
         byte[] recoveredValue111 = ((com.spire.presentation.packages.sprgnk)(recoveredValue110)).spr_u2544__u00B6_();
         byte[] recoveredValue112 = recoveredValue111;
         int recoveredValue113 = recoveredValue111.length;
         if (!(recoveredValue113 < 8192)) {
            java.lang.IllegalArgumentException recoveredValue117 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001aQ\nPOk+\u0002\u0002W\u001cVO@\n\u0002\u0003G\u001cQOV\u0007C\u0001\u0002]|^\u0011O@\u0006V\u001c\u0002\u0003M\u0001E"))))));
            throw recoveredValue117;
         }
         if ((arg0 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprmuk recoveredValue118 = (com.spire.presentation.packages.sprmuk)((java.lang.Object)(recoveredValue109));
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_ = recoveredValue118;
            com.spire.presentation.packages.sprmuk recoveredValue119 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
            com.spire.presentation.packages.sprqxk recoveredValue120 = ((com.spire.presentation.packages.sprmuk)(recoveredValue119)).spr_u25D1_();
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_ = recoveredValue120;
            com.spire.presentation.packages.sprmuk recoveredValue121 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
            com.spire.presentation.packages.sprnzk recoveredValue122 = (com.spire.presentation.packages.sprnzk)((java.lang.Object)(recoveredValue121));
            com.spire.presentation.packages.spreuh recoveredValue123 = ((com.spire.presentation.packages.sprnzk)(recoveredValue122)).spr_u322C__u20DD_();
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u2018_ = recoveredValue123;
            java.lang.String recoveredValue124 = "$@/Q";
            java.lang.String recoveredValue125 = com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(recoveredValue124));
            com.spire.presentation.packages.sprmuk recoveredValue126 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
            com.spire.presentation.packages.sprxq recoveredValue127 = com.spire.presentation.packages.sprsmk.spr_u215A__u2444_((java.lang.String)(recoveredValue125), (com.spire.presentation.packages.sprmuk)(recoveredValue126), (boolean)(arg0));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue127));
            byte[] recoveredValue128 = this.spr_u2555__u2446_((byte[])(recoveredValue112));
            ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_ = recoveredValue128;
            com.spire.presentation.packages.sprgf recoveredValue129 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2031_;
            byte[] recoveredValue130 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
            byte[] recoveredValue131 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
            int recoveredValue132 = recoveredValue131.length;
            ((com.spire.presentation.packages.sprgf)(recoveredValue129)).spr_u2449_((byte[])(recoveredValue130), (int)(0), (int)(recoveredValue132));
            return;
         } else {
            boolean recoveredValue133 = ((java.lang.Object)(recoveredValue109) instanceof com.spire.presentation.packages.sprbgk);
            if ((recoveredValue133 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprmuk recoveredValue134 = (com.spire.presentation.packages.sprmuk)((java.lang.Object)(recoveredValue109));
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_ = recoveredValue134;
               com.spire.presentation.packages.sprmuk recoveredValue135 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprqxk recoveredValue136 = ((com.spire.presentation.packages.sprmuk)(recoveredValue135)).spr_u25D1_();
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_ = recoveredValue136;
               com.spire.presentation.packages.sprgw recoveredValue137 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2020_;
               com.spire.presentation.packages.sprqxk recoveredValue138 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue139 = ((com.spire.presentation.packages.sprqxk)(recoveredValue138)).spr_u2444__u00AC_();
               java.security.SecureRandom recoveredValue140 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprgw)(recoveredValue137)).spr_u2556__uFEFF__u2014_((java.math.BigInteger)(recoveredValue139), (java.security.SecureRandom)(recoveredValue140));
               com.spire.presentation.packages.sprmuk recoveredValue141 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprzuk recoveredValue142 = (com.spire.presentation.packages.sprzuk)((java.lang.Object)(recoveredValue141));
               java.math.BigInteger recoveredValue143 = ((com.spire.presentation.packages.sprzuk)(recoveredValue142)).spr_u2026__uFEFF__u2014_();
               java.math.BigInteger recoveredValue144 = recoveredValue143;
               com.spire.presentation.packages.sprqxk recoveredValue145 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue146 = ((com.spire.presentation.packages.sprqxk)(recoveredValue145)).spr_u2444__u00AC_();
               java.math.BigInteger recoveredValue147 = com.spire.presentation.packages.sprhdf.spr_u203C_;
               java.math.BigInteger recoveredValue148 = ((java.math.BigInteger)(recoveredValue146)).subtract((java.math.BigInteger)(recoveredValue147));
               java.math.BigInteger recoveredValue149 = recoveredValue148;
               java.math.BigInteger recoveredValue150 = com.spire.presentation.packages.sprck.spr_u2031_;
               int recoveredValue151 = ((java.math.BigInteger)(recoveredValue144)).compareTo((java.math.BigInteger)(recoveredValue150));
               if (recoveredValue151 < 0) {
                  java.lang.IllegalArgumentException recoveredValue155 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                  throw recoveredValue155;
               } else {
                  int recoveredValue156 = ((java.math.BigInteger)(recoveredValue144)).compareTo((java.math.BigInteger)(recoveredValue149));
                  if (!(recoveredValue156 < 0)) {
                     java.lang.IllegalArgumentException recoveredValue160 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                     throw recoveredValue160;
                  }
                  com.spire.presentation.packages.sprfe recoveredValue161 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u257D__uFE34_();
                  com.spire.presentation.packages.sprqxk recoveredValue162 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
                  com.spire.presentation.packages.spreuh recoveredValue163 = ((com.spire.presentation.packages.sprqxk)(recoveredValue162)).spr_u2584__u2020_();
                  com.spire.presentation.packages.spreuh recoveredValue164 = ((com.spire.presentation.packages.sprfe)(recoveredValue161)).spr_u2545__u2013_((com.spire.presentation.packages.spreuh)(recoveredValue163), (java.math.BigInteger)(recoveredValue144));
                  com.spire.presentation.packages.spreuh recoveredValue165 = ((com.spire.presentation.packages.spreuh)(recoveredValue164)).spr_u253D__u203C_();
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2018_ = recoveredValue165;
                  java.lang.String recoveredValue166 = "$@/Q";
                  java.lang.String recoveredValue167 = com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(recoveredValue166));
                  com.spire.presentation.packages.sprmuk recoveredValue168 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprxq recoveredValue169 = com.spire.presentation.packages.sprsmk.spr_u215A__u2444_((java.lang.String)(recoveredValue167), (com.spire.presentation.packages.sprmuk)(recoveredValue168), (boolean)(arg0));
                  com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue169));
                  byte[] recoveredValue170 = this.spr_u2555__u2446_((byte[])(recoveredValue112));
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_ = recoveredValue170;
                  com.spire.presentation.packages.sprgf recoveredValue171 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2031_;
                  byte[] recoveredValue172 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  byte[] recoveredValue173 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  int recoveredValue174 = recoveredValue173.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue171)).spr_u2449_((byte[])(recoveredValue172), (int)(0), (int)(recoveredValue174));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprbgk recoveredValue175 = (com.spire.presentation.packages.sprbgk)((java.lang.Object)(recoveredValue109));
               com.spire.presentation.packages.sprbgk recoveredValue176 = recoveredValue175;
               com.spire.presentation.packages.sprbj recoveredValue177 = ((com.spire.presentation.packages.sprbgk)(recoveredValue176)).spr_u25D1_();
               com.spire.presentation.packages.sprmuk recoveredValue178 = (com.spire.presentation.packages.sprmuk)((java.lang.Object)(recoveredValue177));
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_ = recoveredValue178;
               com.spire.presentation.packages.sprmuk recoveredValue179 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprqxk recoveredValue180 = ((com.spire.presentation.packages.sprmuk)(recoveredValue179)).spr_u25D1_();
               ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_ = recoveredValue180;
               com.spire.presentation.packages.sprgw recoveredValue181 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2020_;
               com.spire.presentation.packages.sprqxk recoveredValue182 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue183 = ((com.spire.presentation.packages.sprqxk)(recoveredValue182)).spr_u2444__u00AC_();
               java.security.SecureRandom recoveredValue184 = ((com.spire.presentation.packages.sprbgk)(recoveredValue176)).spr_u257D__u2046_();
               ((com.spire.presentation.packages.sprgw)(recoveredValue181)).spr_u2556__uFEFF__u2014_((java.math.BigInteger)(recoveredValue183), (java.security.SecureRandom)(recoveredValue184));
               com.spire.presentation.packages.sprmuk recoveredValue185 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
               com.spire.presentation.packages.sprzuk recoveredValue186 = (com.spire.presentation.packages.sprzuk)((java.lang.Object)(recoveredValue185));
               java.math.BigInteger recoveredValue187 = ((com.spire.presentation.packages.sprzuk)(recoveredValue186)).spr_u2026__uFEFF__u2014_();
               java.math.BigInteger recoveredValue188 = recoveredValue187;
               com.spire.presentation.packages.sprqxk recoveredValue189 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
               java.math.BigInteger recoveredValue190 = ((com.spire.presentation.packages.sprqxk)(recoveredValue189)).spr_u2444__u00AC_();
               java.math.BigInteger recoveredValue191 = com.spire.presentation.packages.sprhdf.spr_u203C_;
               java.math.BigInteger recoveredValue192 = ((java.math.BigInteger)(recoveredValue190)).subtract((java.math.BigInteger)(recoveredValue191));
               java.math.BigInteger recoveredValue193 = recoveredValue192;
               java.math.BigInteger recoveredValue194 = com.spire.presentation.packages.sprck.spr_u2031_;
               int recoveredValue195 = ((java.math.BigInteger)(recoveredValue188)).compareTo((java.math.BigInteger)(recoveredValue194));
               if (recoveredValue195 < 0) {
                  java.lang.IllegalArgumentException recoveredValue199 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                  throw recoveredValue199;
               } else {
                  int recoveredValue200 = ((java.math.BigInteger)(recoveredValue188)).compareTo((java.math.BigInteger)(recoveredValue193));
                  if (!(recoveredValue200 < 0)) {
                     java.lang.IllegalArgumentException recoveredValue204 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprraz.spr_u2156__u201C_((java.lang.String)(("<o]\u0002\u001fP\u0006T\u000eV\n\u0002\u0004G\u0016\u0002\u0000W\u001b\u0002\u0000DOP\u000eL\bG"))))));
                     throw recoveredValue204;
                  }
                  com.spire.presentation.packages.sprfe recoveredValue205 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u257D__uFE34_();
                  com.spire.presentation.packages.sprqxk recoveredValue206 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
                  com.spire.presentation.packages.spreuh recoveredValue207 = ((com.spire.presentation.packages.sprqxk)(recoveredValue206)).spr_u2584__u2020_();
                  com.spire.presentation.packages.spreuh recoveredValue208 = ((com.spire.presentation.packages.sprfe)(recoveredValue205)).spr_u2545__u2013_((com.spire.presentation.packages.spreuh)(recoveredValue207), (java.math.BigInteger)(recoveredValue188));
                  com.spire.presentation.packages.spreuh recoveredValue209 = ((com.spire.presentation.packages.spreuh)(recoveredValue208)).spr_u253D__u203C_();
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2018_ = recoveredValue209;
                  java.lang.String recoveredValue210 = "$@/Q";
                  java.lang.String recoveredValue211 = com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(recoveredValue210));
                  com.spire.presentation.packages.sprmuk recoveredValue212 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprxq recoveredValue213 = com.spire.presentation.packages.sprsmk.spr_u215A__u2444_((java.lang.String)(recoveredValue211), (com.spire.presentation.packages.sprmuk)(recoveredValue212), (boolean)(arg0));
                  com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue213));
                  byte[] recoveredValue214 = this.spr_u2555__u2446_((byte[])(recoveredValue112));
                  ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_ = recoveredValue214;
                  com.spire.presentation.packages.sprgf recoveredValue215 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2031_;
                  byte[] recoveredValue216 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  byte[] recoveredValue217 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2026_;
                  int recoveredValue218 = recoveredValue217.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue215)).spr_u2449_((byte[])(recoveredValue216), (int)(0), (int)(recoveredValue218));
                  return;
               }
            }
         }
      }
   }

   public sprfe spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprzph();
   }

   public sprhpk(sprgf sprgf) {
      this(sprkmk.spr_u2031_, sprgf);
   }

   private byte[] spr_u2554__u2444_() {
      com.spire.presentation.packages.sprgf recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprgf recoveredValue4 = this.spr_u2031_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprgf)(recoveredValue4)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
      ((com.spire.presentation.packages.sprhpk)(this)).spr_u2504_();
      return (byte[])(recoveredValue3);
   }

   private byte[] spr_u2555__u2446_(byte[] arg0) {
      com.spire.presentation.packages.sprgf recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2504_();
      com.spire.presentation.packages.sprgf recoveredValue1 = this.spr_u2031_;
      this.spr_u2584__u2444_((com.spire.presentation.packages.sprgf)(recoveredValue1), (byte[])(arg0));
      com.spire.presentation.packages.sprgf recoveredValue2 = this.spr_u2031_;
      com.spire.presentation.packages.sprqxk recoveredValue3 = this.spr_u201C_;
      com.spire.presentation.packages.sprgxh recoveredValue4 = ((com.spire.presentation.packages.sprqxk)(recoveredValue3)).spr_u00AC__u203C_();
      com.spire.presentation.packages.sprlsh recoveredValue5 = ((com.spire.presentation.packages.sprgxh)(recoveredValue4)).spr_u2026__u00A9_();
      this.spr_u2547__u2446_((com.spire.presentation.packages.sprgf)(recoveredValue2), (com.spire.presentation.packages.sprlsh)(recoveredValue5));
      com.spire.presentation.packages.sprgf recoveredValue6 = this.spr_u2031_;
      com.spire.presentation.packages.sprqxk recoveredValue7 = this.spr_u201C_;
      com.spire.presentation.packages.sprgxh recoveredValue8 = ((com.spire.presentation.packages.sprqxk)(recoveredValue7)).spr_u00AC__u203C_();
      com.spire.presentation.packages.sprlsh recoveredValue9 = ((com.spire.presentation.packages.sprgxh)(recoveredValue8)).spr_u2512__u00AC_();
      this.spr_u2547__u2446_((com.spire.presentation.packages.sprgf)(recoveredValue6), (com.spire.presentation.packages.sprlsh)(recoveredValue9));
      com.spire.presentation.packages.sprgf recoveredValue10 = this.spr_u2031_;
      com.spire.presentation.packages.sprqxk recoveredValue11 = this.spr_u201C_;
      com.spire.presentation.packages.spreuh recoveredValue12 = ((com.spire.presentation.packages.sprqxk)(recoveredValue11)).spr_u2584__u2020_();
      com.spire.presentation.packages.sprlsh recoveredValue13 = ((com.spire.presentation.packages.spreuh)(recoveredValue12)).spr_u25A8__u203B_();
      this.spr_u2547__u2446_((com.spire.presentation.packages.sprgf)(recoveredValue10), (com.spire.presentation.packages.sprlsh)(recoveredValue13));
      com.spire.presentation.packages.sprgf recoveredValue14 = this.spr_u2031_;
      com.spire.presentation.packages.sprqxk recoveredValue15 = this.spr_u201C_;
      com.spire.presentation.packages.spreuh recoveredValue16 = ((com.spire.presentation.packages.sprqxk)(recoveredValue15)).spr_u2584__u2020_();
      com.spire.presentation.packages.sprlsh recoveredValue17 = ((com.spire.presentation.packages.spreuh)(recoveredValue16)).spr_u2578__u203C_();
      this.spr_u2547__u2446_((com.spire.presentation.packages.sprgf)(recoveredValue14), (com.spire.presentation.packages.sprlsh)(recoveredValue17));
      com.spire.presentation.packages.sprgf recoveredValue18 = this.spr_u2031_;
      com.spire.presentation.packages.spreuh recoveredValue19 = this.spr_u2018_;
      com.spire.presentation.packages.sprlsh recoveredValue20 = ((com.spire.presentation.packages.spreuh)(recoveredValue19)).spr_u25A8__u203B_();
      this.spr_u2547__u2446_((com.spire.presentation.packages.sprgf)(recoveredValue18), (com.spire.presentation.packages.sprlsh)(recoveredValue20));
      com.spire.presentation.packages.sprgf recoveredValue21 = this.spr_u2031_;
      com.spire.presentation.packages.spreuh recoveredValue22 = this.spr_u2018_;
      com.spire.presentation.packages.sprlsh recoveredValue23 = ((com.spire.presentation.packages.spreuh)(recoveredValue22)).spr_u2578__u203C_();
      this.spr_u2547__u2446_((com.spire.presentation.packages.sprgf)(recoveredValue21), (com.spire.presentation.packages.sprlsh)(recoveredValue23));
      com.spire.presentation.packages.sprgf recoveredValue24 = this.spr_u2031_;
      int recoveredValue25 = ((com.spire.presentation.packages.sprgf)(recoveredValue24)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue26 = new byte[recoveredValue25];
      byte[] recoveredValue27 = recoveredValue26;
      com.spire.presentation.packages.sprgf recoveredValue28 = this.spr_u2031_;
      int recoveredValue29 = ((com.spire.presentation.packages.sprgf)(recoveredValue28)).spr_u257E_((byte[])(recoveredValue27), (int)(0));
      return (byte[])(recoveredValue27);
   }

   private void spr_u2547__u2446_(com.spire.presentation.packages.sprgf arg0, com.spire.presentation.packages.sprlsh arg1) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprlsh)(arg1)).spr_u2018_();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue1.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue2));
      return;
   }

   private void spr_u2584__u2444_(com.spire.presentation.packages.sprgf arg0, byte[] arg1) {
      int recoveredValue0 = arg1.length;
      int recoveredValue1 = (recoveredValue0 * 8);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (recoveredValue2 >> 8);
      int recoveredValue4 = (recoveredValue3 & 255);
      byte recoveredValue5 = (byte)(recoveredValue4);
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue5));
      int recoveredValue6 = (recoveredValue2 & 255);
      byte recoveredValue7 = (byte)(recoveredValue6);
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue7));
      int recoveredValue8 = arg1.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue8));
      return;
   }

   private boolean spr_u2242__u2446_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      com.spire.presentation.packages.sprqxk recoveredValue0 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
      java.math.BigInteger recoveredValue1 = ((com.spire.presentation.packages.sprqxk)(recoveredValue0)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprck.spr_u2031_;
      int recoveredValue4 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue3));
      if (recoveredValue4 < 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue5 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(recoveredValue2));
         if (recoveredValue5 < 0) {
            java.math.BigInteger recoveredValue6 = com.spire.presentation.packages.sprck.spr_u2031_;
            int recoveredValue7 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue6));
            if (recoveredValue7 < 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue8 = ((java.math.BigInteger)(arg1)).compareTo((java.math.BigInteger)(recoveredValue2));
               if (recoveredValue8 < 0) {
                  byte[] recoveredValue9 = this.spr_u2554__u2444_();
                  byte[] recoveredValue10 = recoveredValue9;
                  java.math.BigInteger recoveredValue11 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u2541__uFE3B_((java.math.BigInteger)(recoveredValue2), (byte[])(recoveredValue10));
                  java.math.BigInteger recoveredValue12 = recoveredValue11;
                  java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(arg0)).add((java.math.BigInteger)(arg1));
                  java.math.BigInteger recoveredValue14 = ((java.math.BigInteger)(recoveredValue13)).mod((java.math.BigInteger)(recoveredValue2));
                  java.math.BigInteger recoveredValue15 = recoveredValue14;
                  java.math.BigInteger recoveredValue16 = com.spire.presentation.packages.sprck.spr_u2020_;
                  boolean recoveredValue17 = ((java.math.BigInteger)(recoveredValue14)).equals((java.lang.Object)(recoveredValue16));
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprmuk recoveredValue18 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprnzk recoveredValue19 = (com.spire.presentation.packages.sprnzk)(recoveredValue18);
                     com.spire.presentation.packages.spreuh recoveredValue20 = ((com.spire.presentation.packages.sprnzk)(recoveredValue19)).spr_u322C__u20DD_();
                     com.spire.presentation.packages.spreuh recoveredValue21 = recoveredValue20;
                     com.spire.presentation.packages.sprqxk recoveredValue22 = ((com.spire.presentation.packages.sprhpk)(this)).spr_u201C_;
                     com.spire.presentation.packages.spreuh recoveredValue23 = ((com.spire.presentation.packages.sprqxk)(recoveredValue22)).spr_u2584__u2020_();
                     com.spire.presentation.packages.spreuh recoveredValue24 = com.spire.presentation.packages.sprmvh.spr_u2159__u233B_((com.spire.presentation.packages.spreuh)(recoveredValue23), (java.math.BigInteger)(arg1), (com.spire.presentation.packages.spreuh)(recoveredValue21), (java.math.BigInteger)(recoveredValue15));
                     com.spire.presentation.packages.spreuh recoveredValue25 = ((com.spire.presentation.packages.spreuh)(recoveredValue24)).spr_u253D__u203C_();
                     com.spire.presentation.packages.spreuh recoveredValue26 = recoveredValue25;
                     boolean recoveredValue27 = ((com.spire.presentation.packages.spreuh)(recoveredValue25)).spr_uFE3C__u203C_();
                     if ((recoveredValue27 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprlsh recoveredValue28 = ((com.spire.presentation.packages.spreuh)(recoveredValue26)).spr_u25A8__u203B_();
                        java.math.BigInteger recoveredValue29 = ((com.spire.presentation.packages.sprlsh)(recoveredValue28)).spr_u2158__u203C_();
                        java.math.BigInteger recoveredValue30 = ((java.math.BigInteger)(recoveredValue12)).add((java.math.BigInteger)(recoveredValue29));
                        java.math.BigInteger recoveredValue31 = ((java.math.BigInteger)(recoveredValue30)).mod((java.math.BigInteger)(recoveredValue2));
                        boolean recoveredValue32 = ((java.math.BigInteger)(recoveredValue31)).equals((java.lang.Object)(arg0));
                        return recoveredValue32;
                     } else {
                        return ((0 & 1) != 0);
                     }
                  } else {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }
}
