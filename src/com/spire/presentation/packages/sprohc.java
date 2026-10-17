package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprdqc;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprhud;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprizd;
import com.spire.presentation.packages.sprjkc;
import com.spire.presentation.packages.sprkkb;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprpcka;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprrlb;
import com.spire.presentation.packages.sprsyo;
import com.spire.presentation.packages.sprtk;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.spruxd;
import com.spire.presentation.packages.sprvb;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwc;
import com.spire.presentation.packages.sprwmd;
import com.spire.presentation.packages.sprxb;
import com.spire.presentation.packages.sprxue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;

public class sprohc implements ECPublicKey, sprvb, sprxb {
   private transient sprwc spr_u2018_;
   private transient sprrlb spr_u2020_;
   private boolean spr_u2026_;
   private transient ECParameterSpec spr_u203C_;
   private String spr_u201D_ = "EC";
   public static final long spr_u2031_ = 2422789860422731812L;

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u203C_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u2026_) : this.spr_u2018_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public byte[] getEncoded() {
      java.security.spec.ECParameterSpec recoveredValue0 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprmjb);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue2 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
         if (recoveredValue2 != null) {
            java.security.spec.ECParameterSpec recoveredValue3 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
            java.security.spec.EllipticCurve recoveredValue4 = ((java.security.spec.ECParameterSpec)(recoveredValue3)).getCurve();
            com.spire.presentation.packages.sprpib recoveredValue5 = com.spire.presentation.packages.sprijc.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue4));
            com.spire.presentation.packages.sprpib recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprfpd recoveredValue21 = new com.spire.presentation.packages.sprfpd((com.spire.presentation.packages.sprpib)(recoveredValue6), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprijc.spr_u2520__u2022_((com.spire.presentation.packages.sprpib)(recoveredValue6), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprohc)(this)).spr_u203C_))).getGenerator())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprohc)(this)).spr_u203C_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprohc)(this)).spr_u203C_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprohc)(this)).spr_u203C_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprfpd recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.spruxd recoveredValue24 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprfpd)(recoveredValue22));
            com.spire.presentation.packages.spruxd recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprrlb recoveredValue26 = ((com.spire.presentation.packages.sprohc)(this)).spr_u2020__u2030_();
            com.spire.presentation.packages.sprpib recoveredValue27 = ((com.spire.presentation.packages.sprrlb)(recoveredValue26)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue28 = recoveredValue27;
            java.security.spec.ECParameterSpec recoveredValue29 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
            if (recoveredValue29 != null) {
               com.spire.presentation.packages.sprhud recoveredValue39 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue28)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2578__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue40 = ((com.spire.presentation.packages.sprhud)(recoveredValue39)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue41 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue40));
               com.spire.presentation.packages.sprxue recoveredValue42 = recoveredValue41;
               com.spire.presentation.packages.sprdce recoveredValue48 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue25)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue42)).spr_u222D__u21C6_())));
               byte[] recoveredValue49 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue48));
               return (byte[])(recoveredValue49);
            } else {
               com.spire.presentation.packages.sprhud recoveredValue58 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue28)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2018__u2030_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u253C__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue59 = ((com.spire.presentation.packages.sprhud)(recoveredValue58)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue60 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue59));
               com.spire.presentation.packages.sprxue recoveredValue61 = recoveredValue60;
               com.spire.presentation.packages.sprdce recoveredValue67 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue25)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue61)).spr_u222D__u21C6_())));
               byte[] recoveredValue68 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue67));
               return (byte[])(recoveredValue68);
            }
         } else {
            com.spire.presentation.packages.spruxd recoveredValue71 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprvva)((com.spire.presentation.packages.sprume.spr_u201D_)));
            com.spire.presentation.packages.spruxd recoveredValue72 = recoveredValue71;
            com.spire.presentation.packages.sprrlb recoveredValue73 = ((com.spire.presentation.packages.sprohc)(this)).spr_u2020__u2030_();
            com.spire.presentation.packages.sprpib recoveredValue74 = ((com.spire.presentation.packages.sprrlb)(recoveredValue73)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue75 = recoveredValue74;
            java.security.spec.ECParameterSpec recoveredValue76 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
            if (recoveredValue76 != null) {
               com.spire.presentation.packages.sprhud recoveredValue86 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue75)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2578__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue87 = ((com.spire.presentation.packages.sprhud)(recoveredValue86)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue88 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue87));
               com.spire.presentation.packages.sprxue recoveredValue89 = recoveredValue88;
               com.spire.presentation.packages.sprdce recoveredValue95 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue72)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue89)).spr_u222D__u21C6_())));
               byte[] recoveredValue96 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue95));
               return (byte[])(recoveredValue96);
            } else {
               com.spire.presentation.packages.sprhud recoveredValue105 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue75)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2018__u2030_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u253C__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue106 = ((com.spire.presentation.packages.sprhud)(recoveredValue105)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue107 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue106));
               com.spire.presentation.packages.sprxue recoveredValue108 = recoveredValue107;
               com.spire.presentation.packages.sprdce recoveredValue114 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue72)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue108)).spr_u222D__u21C6_())));
               byte[] recoveredValue115 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue114));
               return (byte[])(recoveredValue115);
            }
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue116 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
         com.spire.presentation.packages.sprmjb recoveredValue117 = (com.spire.presentation.packages.sprmjb)((java.lang.Object)(recoveredValue116));
         java.lang.String recoveredValue118 = ((com.spire.presentation.packages.sprmjb)(recoveredValue117)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprtzd recoveredValue119 = com.spire.presentation.packages.sprjkc.spr_u2522__u2022_((java.lang.String)(recoveredValue118));
         com.spire.presentation.packages.sprtzd recoveredValue120 = recoveredValue119;
         if (recoveredValue119 != null) {
            com.spire.presentation.packages.spruxd recoveredValue122 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprtzd)(recoveredValue120));
            com.spire.presentation.packages.spruxd recoveredValue123 = recoveredValue122;
            com.spire.presentation.packages.sprrlb recoveredValue124 = ((com.spire.presentation.packages.sprohc)(this)).spr_u2020__u2030_();
            com.spire.presentation.packages.sprpib recoveredValue125 = ((com.spire.presentation.packages.sprrlb)(recoveredValue124)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue126 = recoveredValue125;
            java.security.spec.ECParameterSpec recoveredValue127 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
            if (recoveredValue127 != null) {
               com.spire.presentation.packages.sprhud recoveredValue137 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue126)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2578__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue138 = ((com.spire.presentation.packages.sprhud)(recoveredValue137)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue139 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue138));
               com.spire.presentation.packages.sprxue recoveredValue140 = recoveredValue139;
               com.spire.presentation.packages.sprdce recoveredValue146 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue123)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue140)).spr_u222D__u21C6_())));
               byte[] recoveredValue147 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue146));
               return (byte[])(recoveredValue147);
            } else {
               com.spire.presentation.packages.sprhud recoveredValue156 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue126)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2018__u2030_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u253C__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue157 = ((com.spire.presentation.packages.sprhud)(recoveredValue156)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue158 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue157));
               com.spire.presentation.packages.sprxue recoveredValue159 = recoveredValue158;
               com.spire.presentation.packages.sprdce recoveredValue165 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue123)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue159)).spr_u222D__u21C6_())));
               byte[] recoveredValue166 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue165));
               return (byte[])(recoveredValue166);
            }
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue171 = new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmjb)(((com.spire.presentation.packages.sprmjb)((java.lang.Object)((((com.spire.presentation.packages.sprohc)(this)).spr_u203C_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprtzd recoveredValue172 = recoveredValue171;
            com.spire.presentation.packages.spruxd recoveredValue174 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprtzd)(recoveredValue172));
            com.spire.presentation.packages.spruxd recoveredValue175 = recoveredValue174;
            com.spire.presentation.packages.sprrlb recoveredValue176 = ((com.spire.presentation.packages.sprohc)(this)).spr_u2020__u2030_();
            com.spire.presentation.packages.sprpib recoveredValue177 = ((com.spire.presentation.packages.sprrlb)(recoveredValue176)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue178 = recoveredValue177;
            java.security.spec.ECParameterSpec recoveredValue179 = ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_;
            if (recoveredValue179 != null) {
               com.spire.presentation.packages.sprhud recoveredValue189 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue178)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2578__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue190 = ((com.spire.presentation.packages.sprhud)(recoveredValue189)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue191 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue190));
               com.spire.presentation.packages.sprxue recoveredValue192 = recoveredValue191;
               com.spire.presentation.packages.sprdce recoveredValue198 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue175)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue192)).spr_u222D__u21C6_())));
               byte[] recoveredValue199 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue198));
               return (byte[])(recoveredValue199);
            } else {
               com.spire.presentation.packages.sprhud recoveredValue208 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprpib)(recoveredValue178)).spr_u2545__u203C_((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u2018__u2030_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprohc)(this)).spr_u322C__u20DD_()))).spr_u253C__u203C_()))).spr_u2158__u203C_())), (boolean)((((com.spire.presentation.packages.sprohc)(this)).spr_u2026_))))));
               com.spire.presentation.packages.sprvva recoveredValue209 = ((com.spire.presentation.packages.sprhud)(recoveredValue208)).spr_u201C_();
               com.spire.presentation.packages.sprxue recoveredValue210 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue209));
               com.spire.presentation.packages.sprxue recoveredValue211 = recoveredValue210;
               com.spire.presentation.packages.sprdce recoveredValue217 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue175)))), (byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue211)).spr_u222D__u21C6_())));
               byte[] recoveredValue218 = com.spire.presentation.packages.sprdqc.spr_u2243__u2046_((com.spire.presentation.packages.sprdce)(recoveredValue217));
               return (byte[])(recoveredValue218);
            }
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprohc)) {
         return false;
      }

      sprohc sprohc = (sprohc)object;
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().spr_u322C__u20DD__u203C_/* $VF was: spr㈬⃝‼ */(sprohc.spr_u2020__u2030_/* $VF was: spr†‰ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprohc.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprohc(String s, sprwmd sprwmd, sprwc sprwc) {
      this.spr_u201D_ = s;
      this.spr_u2020_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u203C_ = null;
      this.spr_u2018_ = sprwc;
   }

   public sprohc(String s, ECPublicKeySpec ecpublickeyspec, sprwc sprwc) {
      this.spr_u201D_ = s;
      this.spr_u203C_ = ecpublickeyspec.getParams();
      this.spr_u2020_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u203C_, ecpublickeyspec.getW(), false);
      this.spr_u2018_ = sprwc;
   }

   public sprohc(ECPublicKey ecpublickey, sprwc sprwc) {
      this.spr_u201D_ = ecpublickey.getAlgorithm();
      this.spr_u203C_ = ecpublickey.getParams();
      this.spr_u2020_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u203C_, ecpublickey.getW(), false);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("A.C\"\u00034H7L5L3B5"));
      stringbuffer.append(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("d~\u0001mT_MTB\u001djXX")).append(s);
      stringbuffer.append(sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\rg\rg\rg\rg\rg\r\u001f\u0017g"))
         .append(this.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      stringbuffer.append(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001dx\u0007\u0001"))
         .append(this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   public sprohc(String s, sprwmd sprwmd, ECParameterSpec ecparameterspec, sprwc sprwc) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u201D_ = s;
      this.spr_u2020_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      sprohc sprohc;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprohc = this;
         this.spr_u203C_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve, sprqid);
      } else {
         sprohc = this;
         this.spr_u203C_ = ecparameterspec;
      }

      sprohc.spr_u2018_ = sprwc;
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u2026_);
   }

   public sprohc(String s, sprohc sprohc) {
      this.spr_u201D_ = s;
      this.spr_u2020_ = sprohc.spr_u2020_;
      this.spr_u203C_ = sprohc.spr_u203C_;
      this.spr_u2026_ = sprohc.spr_u2026_;
      this.spr_u2018_ = sprohc.spr_u2018_;
   }

   @Override
   public String getFormat() {
      return sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0003r\u001d~");
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u201D_;
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u203C_;
   }

   public sprrlb spr_u2020__u2030_/* $VF was: spr†‰ */() {
      return this.spr_u2020_;
   }

   @Override
   public ECPoint getW() {
      return new ECPoint(this.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }

   public sprohc(String s, sprwmd sprwmd, sprlpb sprlpb, sprwc sprwc) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u201D_ = s;
      sprohc sprohc;
      if (sprlpb == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprohc = this;
         this.spr_u203C_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve, sprqid);
      } else {
         EllipticCurve ellipticcurve1 = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprohc = this;
         this.spr_u203C_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve1, sprlpb);
      }

      sprohc.spr_u2020_ = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u203C_.getCurve())
         .spr_u2595__u203B_/* $VF was: spr▕※ */(
            sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
            sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
         );
      this.spr_u2018_ = sprwc;
   }

   @Override
   public sprrlb spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_ == null ? this.spr_u2020_.spr_u2511__u203C_/* $VF was: spr┑‼ */() : this.spr_u2020_;
   }

   public sprohc(String s, sprkkb sprkkb, sprwc sprwc) {
      this.spr_u201D_ = s;
      this.spr_u2020_ = sprkkb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      sprohc sprohc;
      if (sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve;
         EllipticCurve ellipticcurve1 = ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sprohc = this;
         this.spr_u2020_ = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(ellipticcurve)
            .spr_u2595__u203B_/* $VF was: spr▕※ */(
               sprkkb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprkkb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            );
         this.spr_u203C_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve1, sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         if (this.spr_u2020_.spr_u00AC__u203C_/* $VF was: spr¬‼ */() == null) {
            this.spr_u2020_ = sprwc.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()
               .spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2545__u203C_/* $VF was: spr╅‼ */(
                  this.spr_u2020_.spr_u2018__u2030_/* $VF was: spr‘‰ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2020_.spr_u253C__u203C_/* $VF was: spr┼‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), false
               );
         }

         sprohc = this;
         this.spr_u203C_ = null;
      }

      sprohc.spr_u2018_ = sprwc;
   }

   public sprohc(String s, sprdce sprdce, sprwc sprwc) {
      this.spr_u201D_ = s;
      this.spr_u2018_ = sprwc;
      this.spr_u2500__u2030_/* $VF was: spr─‰ */(sprdce);
   }

   @Override
   public int hashCode() {
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2026_ = !sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("ho~npqodnrxe").equalsIgnoreCase(s);
   }

   private /* synthetic */ ECParameterSpec spr_u2547__u2030_(EllipticCurve arg0, sprqid arg1) {
        return new ECParameterSpec(arg0, new ECPoint(arg1.spr_u2584__u2020_().spr_u25A8__u203B_().spr_u2158__u203C_(), arg1.spr_u2584__u2020_().spr_u2578__u203C_().spr_u2158__u203C_()), arg1.spr_u2444__u00AC_(), arg1.spr_u2507__u2046_().intValue());
    }

   private void spr_u2500__u2030_(com.spire.presentation.packages.sprdce arg0) {
      com.spire.presentation.packages.spruxd recoveredValue4 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprvva)(((com.spire.presentation.packages.sprvva)((java.lang.Object)((((com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_()))).spr_u25D1_()))))));
      com.spire.presentation.packages.spruxd recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((com.spire.presentation.packages.spruxd)(recoveredValue4)).spr_u258C__u21AE_();
      if ((recoveredValue6 ? 1 : 0) == 0) {
         boolean recoveredValue7 = ((com.spire.presentation.packages.spruxd)(recoveredValue5)).spr_u2544__u21AE_();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvva recoveredValue8 = ((com.spire.presentation.packages.spruxd)(recoveredValue5)).spr_u25D1_();
            com.spire.presentation.packages.sprfpd recoveredValue9 = com.spire.presentation.packages.sprfpd.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprfpd recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprpib recoveredValue11 = ((com.spire.presentation.packages.sprfpd)(recoveredValue9)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue12 = recoveredValue11;
            byte[] recoveredValue13 = ((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue14 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue11), (byte[])(recoveredValue13));
            java.security.spec.EllipticCurve recoveredValue15 = recoveredValue14;
            java.security.spec.ECParameterSpec recoveredValue28 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue15), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2507__u2046_()))).intValue())));
            ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_ = recoveredValue28;
            com.spire.presentation.packages.sprmra recoveredValue29 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2153__u21A0_();
            com.spire.presentation.packages.sprmra recoveredValue30 = recoveredValue29;
            byte[] recoveredValue31 = ((com.spire.presentation.packages.sprmra)(recoveredValue29)).spr_u00A7__u00AC_();
            byte[] recoveredValue32 = recoveredValue31;
            com.spire.presentation.packages.sprlqe recoveredValue34 = new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue32));
            com.spire.presentation.packages.sprlqe recoveredValue35 = recoveredValue34;
            byte recoveredValue36 = recoveredValue32[0];
            if (recoveredValue36 != 4) {
               com.spire.presentation.packages.sprhud recoveredValue38 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue12), (com.spire.presentation.packages.sprxue)(recoveredValue35));
               com.spire.presentation.packages.sprhud recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprrlb recoveredValue40 = ((com.spire.presentation.packages.sprhud)(recoveredValue39)).spr_u25A8__u21A0_();
               ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue40;
               return;
            } else {
               byte recoveredValue41 = recoveredValue32[1];
               int recoveredValue42 = recoveredValue32.length;
               int recoveredValue43 = (recoveredValue42 - 2);
               if (recoveredValue41 != recoveredValue43) {
                  com.spire.presentation.packages.sprhud recoveredValue45 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue12), (com.spire.presentation.packages.sprxue)(recoveredValue35));
                  com.spire.presentation.packages.sprhud recoveredValue46 = recoveredValue45;
                  com.spire.presentation.packages.sprrlb recoveredValue47 = ((com.spire.presentation.packages.sprhud)(recoveredValue46)).spr_u25A8__u21A0_();
                  ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue47;
                  return;
               } else {
                  byte recoveredValue48 = recoveredValue32[2];
                  if (recoveredValue48 == 2) {
                     com.spire.presentation.packages.sprizd recoveredValue50 = new com.spire.presentation.packages.sprizd();
                     int recoveredValue51 = ((com.spire.presentation.packages.sprizd)(recoveredValue50)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue12));
                     int recoveredValue52 = recoveredValue51;
                     int recoveredValue53 = recoveredValue32.length;
                     int recoveredValue54 = (recoveredValue53 - 3);
                     if (recoveredValue51 < recoveredValue54) {
                        com.spire.presentation.packages.sprhud recoveredValue56 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue12), (com.spire.presentation.packages.sprxue)(recoveredValue35));
                        com.spire.presentation.packages.sprhud recoveredValue57 = recoveredValue56;
                        com.spire.presentation.packages.sprrlb recoveredValue58 = ((com.spire.presentation.packages.sprhud)(recoveredValue57)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue58;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxue recoveredValue69;
                        tryExitrecoveredValue59: {
                  try {
                           com.spire.presentation.packages.sprvva recoveredValue60 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue32));
                           com.spire.presentation.packages.sprxue recoveredValue61 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue60));
                           com.spire.presentation.packages.sprxue recoveredValue62 = recoveredValue61;
                           recoveredValue69 = (com.spire.presentation.packages.sprxue)(recoveredValue62);
                           break tryExitrecoveredValue59;
                        } catch (java.io.IOException recoveredValue64) {
                           java.lang.IllegalArgumentException recoveredValue68 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpcka.spr_u2156__u201C_((java.lang.String)(("DOSRS\u001dSXBRWXSTOZ\u0001MT_MTB\u001dJXX"))))));
                           throw recoveredValue68;
                        }
                        }
                        com.spire.presentation.packages.sprhud recoveredValue71 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue12), (com.spire.presentation.packages.sprxue)(recoveredValue69));
                        com.spire.presentation.packages.sprhud recoveredValue72 = recoveredValue71;
                        com.spire.presentation.packages.sprrlb recoveredValue73 = ((com.spire.presentation.packages.sprhud)(recoveredValue72)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue73;
                        return;
                     }
                  } else {
                     byte recoveredValue74 = recoveredValue32[2];
                     if (recoveredValue74 != 3) {
                        com.spire.presentation.packages.sprhud recoveredValue76 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue12), (com.spire.presentation.packages.sprxue)(recoveredValue35));
                        com.spire.presentation.packages.sprhud recoveredValue77 = recoveredValue76;
                        com.spire.presentation.packages.sprrlb recoveredValue78 = ((com.spire.presentation.packages.sprhud)(recoveredValue77)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue78;
                        return;
                     } else {
                        com.spire.presentation.packages.sprizd recoveredValue80 = new com.spire.presentation.packages.sprizd();
                        int recoveredValue81 = ((com.spire.presentation.packages.sprizd)(recoveredValue80)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue12));
                        int recoveredValue82 = recoveredValue81;
                        int recoveredValue83 = recoveredValue32.length;
                        int recoveredValue84 = (recoveredValue83 - 3);
                        if (recoveredValue81 < recoveredValue84) {
                           com.spire.presentation.packages.sprhud recoveredValue86 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue12), (com.spire.presentation.packages.sprxue)(recoveredValue35));
                           com.spire.presentation.packages.sprhud recoveredValue87 = recoveredValue86;
                           com.spire.presentation.packages.sprrlb recoveredValue88 = ((com.spire.presentation.packages.sprhud)(recoveredValue87)).spr_u25A8__u21A0_();
                           ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue88;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxue recoveredValue99;
                           tryExitrecoveredValue89: {
                     try {
                              com.spire.presentation.packages.sprvva recoveredValue90 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue32));
                              com.spire.presentation.packages.sprxue recoveredValue91 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue90));
                              com.spire.presentation.packages.sprxue recoveredValue92 = recoveredValue91;
                              recoveredValue99 = (com.spire.presentation.packages.sprxue)(recoveredValue92);
                              break tryExitrecoveredValue89;
                           } catch (java.io.IOException recoveredValue94) {
                              java.lang.IllegalArgumentException recoveredValue98 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpcka.spr_u2156__u201C_((java.lang.String)(("DOSRS\u001dSXBRWXSTOZ\u0001MT_MTB\u001dJXX"))))));
                              throw recoveredValue98;
                           }
                           }
                           com.spire.presentation.packages.sprhud recoveredValue101 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue12), (com.spire.presentation.packages.sprxue)(recoveredValue99));
                           com.spire.presentation.packages.sprhud recoveredValue102 = recoveredValue101;
                           com.spire.presentation.packages.sprrlb recoveredValue103 = ((com.spire.presentation.packages.sprhud)(recoveredValue102)).spr_u25A8__u21A0_();
                           ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue103;
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_ = null;
            com.spire.presentation.packages.sprwc recoveredValue104 = ((com.spire.presentation.packages.sprohc)(this)).spr_u2018_;
            com.spire.presentation.packages.sprlpb recoveredValue105 = ((com.spire.presentation.packages.sprwc)(recoveredValue104)).spr_u2515__uFEFF__u2014_();
            com.spire.presentation.packages.sprpib recoveredValue106 = ((com.spire.presentation.packages.sprlpb)(recoveredValue105)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue107 = recoveredValue106;
            com.spire.presentation.packages.sprmra recoveredValue108 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2153__u21A0_();
            com.spire.presentation.packages.sprmra recoveredValue109 = recoveredValue108;
            byte[] recoveredValue110 = ((com.spire.presentation.packages.sprmra)(recoveredValue108)).spr_u00A7__u00AC_();
            byte[] recoveredValue111 = recoveredValue110;
            com.spire.presentation.packages.sprlqe recoveredValue113 = new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue111));
            com.spire.presentation.packages.sprlqe recoveredValue114 = recoveredValue113;
            byte recoveredValue115 = recoveredValue111[0];
            if (recoveredValue115 != 4) {
               com.spire.presentation.packages.sprhud recoveredValue117 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue107), (com.spire.presentation.packages.sprxue)(recoveredValue114));
               com.spire.presentation.packages.sprhud recoveredValue118 = recoveredValue117;
               com.spire.presentation.packages.sprrlb recoveredValue119 = ((com.spire.presentation.packages.sprhud)(recoveredValue118)).spr_u25A8__u21A0_();
               ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue119;
               return;
            } else {
               byte recoveredValue120 = recoveredValue111[1];
               int recoveredValue121 = recoveredValue111.length;
               int recoveredValue122 = (recoveredValue121 - 2);
               if (recoveredValue120 != recoveredValue122) {
                  com.spire.presentation.packages.sprhud recoveredValue124 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue107), (com.spire.presentation.packages.sprxue)(recoveredValue114));
                  com.spire.presentation.packages.sprhud recoveredValue125 = recoveredValue124;
                  com.spire.presentation.packages.sprrlb recoveredValue126 = ((com.spire.presentation.packages.sprhud)(recoveredValue125)).spr_u25A8__u21A0_();
                  ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue126;
                  return;
               } else {
                  byte recoveredValue127 = recoveredValue111[2];
                  if (recoveredValue127 == 2) {
                     com.spire.presentation.packages.sprizd recoveredValue129 = new com.spire.presentation.packages.sprizd();
                     int recoveredValue130 = ((com.spire.presentation.packages.sprizd)(recoveredValue129)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue107));
                     int recoveredValue131 = recoveredValue130;
                     int recoveredValue132 = recoveredValue111.length;
                     int recoveredValue133 = (recoveredValue132 - 3);
                     if (recoveredValue130 < recoveredValue133) {
                        com.spire.presentation.packages.sprhud recoveredValue135 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue107), (com.spire.presentation.packages.sprxue)(recoveredValue114));
                        com.spire.presentation.packages.sprhud recoveredValue136 = recoveredValue135;
                        com.spire.presentation.packages.sprrlb recoveredValue137 = ((com.spire.presentation.packages.sprhud)(recoveredValue136)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue137;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxue recoveredValue148;
                        tryExitrecoveredValue138: {
                  try {
                           com.spire.presentation.packages.sprvva recoveredValue139 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue111));
                           com.spire.presentation.packages.sprxue recoveredValue140 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue139));
                           com.spire.presentation.packages.sprxue recoveredValue141 = recoveredValue140;
                           recoveredValue148 = (com.spire.presentation.packages.sprxue)(recoveredValue141);
                           break tryExitrecoveredValue138;
                        } catch (java.io.IOException recoveredValue143) {
                           java.lang.IllegalArgumentException recoveredValue147 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpcka.spr_u2156__u201C_((java.lang.String)(("DOSRS\u001dSXBRWXSTOZ\u0001MT_MTB\u001dJXX"))))));
                           throw recoveredValue147;
                        }
                        }
                        com.spire.presentation.packages.sprhud recoveredValue150 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue107), (com.spire.presentation.packages.sprxue)(recoveredValue148));
                        com.spire.presentation.packages.sprhud recoveredValue151 = recoveredValue150;
                        com.spire.presentation.packages.sprrlb recoveredValue152 = ((com.spire.presentation.packages.sprhud)(recoveredValue151)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue152;
                        return;
                     }
                  } else {
                     byte recoveredValue153 = recoveredValue111[2];
                     if (recoveredValue153 != 3) {
                        com.spire.presentation.packages.sprhud recoveredValue155 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue107), (com.spire.presentation.packages.sprxue)(recoveredValue114));
                        com.spire.presentation.packages.sprhud recoveredValue156 = recoveredValue155;
                        com.spire.presentation.packages.sprrlb recoveredValue157 = ((com.spire.presentation.packages.sprhud)(recoveredValue156)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue157;
                        return;
                     } else {
                        com.spire.presentation.packages.sprizd recoveredValue159 = new com.spire.presentation.packages.sprizd();
                        int recoveredValue160 = ((com.spire.presentation.packages.sprizd)(recoveredValue159)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue107));
                        int recoveredValue161 = recoveredValue160;
                        int recoveredValue162 = recoveredValue111.length;
                        int recoveredValue163 = (recoveredValue162 - 3);
                        if (recoveredValue160 < recoveredValue163) {
                           com.spire.presentation.packages.sprhud recoveredValue165 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue107), (com.spire.presentation.packages.sprxue)(recoveredValue114));
                           com.spire.presentation.packages.sprhud recoveredValue166 = recoveredValue165;
                           com.spire.presentation.packages.sprrlb recoveredValue167 = ((com.spire.presentation.packages.sprhud)(recoveredValue166)).spr_u25A8__u21A0_();
                           ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue167;
                           return;
                        } else {
                           com.spire.presentation.packages.sprxue recoveredValue178;
                           tryExitrecoveredValue168: {
                     try {
                              com.spire.presentation.packages.sprvva recoveredValue169 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue111));
                              com.spire.presentation.packages.sprxue recoveredValue170 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue169));
                              com.spire.presentation.packages.sprxue recoveredValue171 = recoveredValue170;
                              recoveredValue178 = (com.spire.presentation.packages.sprxue)(recoveredValue171);
                              break tryExitrecoveredValue168;
                           } catch (java.io.IOException recoveredValue173) {
                              java.lang.IllegalArgumentException recoveredValue177 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpcka.spr_u2156__u201C_((java.lang.String)(("DOSRS\u001dSXBRWXSTOZ\u0001MT_MTB\u001dJXX"))))));
                              throw recoveredValue177;
                           }
                           }
                           com.spire.presentation.packages.sprhud recoveredValue180 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue107), (com.spire.presentation.packages.sprxue)(recoveredValue178));
                           com.spire.presentation.packages.sprhud recoveredValue181 = recoveredValue180;
                           com.spire.presentation.packages.sprrlb recoveredValue182 = ((com.spire.presentation.packages.sprhud)(recoveredValue181)).spr_u25A8__u21A0_();
                           ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue182;
                           return;
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprvva recoveredValue183 = ((com.spire.presentation.packages.spruxd)(recoveredValue5)).spr_u25D1_();
         com.spire.presentation.packages.sprtzd recoveredValue184 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue183));
         com.spire.presentation.packages.sprtzd recoveredValue185 = recoveredValue184;
         com.spire.presentation.packages.sprfpd recoveredValue186 = com.spire.presentation.packages.sprjkc.spr_u2531__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue184));
         com.spire.presentation.packages.sprfpd recoveredValue187 = recoveredValue186;
         com.spire.presentation.packages.sprpib recoveredValue188 = ((com.spire.presentation.packages.sprfpd)(recoveredValue186)).spr_u00AC__u203C_();
         com.spire.presentation.packages.sprpib recoveredValue189 = recoveredValue188;
         byte[] recoveredValue190 = ((com.spire.presentation.packages.sprfpd)(recoveredValue187)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue191 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue188), (byte[])(recoveredValue190));
         java.security.spec.EllipticCurve recoveredValue192 = recoveredValue191;
         com.spire.presentation.packages.sprmjb recoveredValue205 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprjkc.spr_u2530__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue185)))), (java.security.spec.EllipticCurve)(recoveredValue192), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue187)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue187)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue187)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue187)).spr_u2507__u2046_())));
         ((com.spire.presentation.packages.sprohc)(this)).spr_u203C_ = recoveredValue205;
         com.spire.presentation.packages.sprmra recoveredValue206 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2153__u21A0_();
         com.spire.presentation.packages.sprmra recoveredValue207 = recoveredValue206;
         byte[] recoveredValue208 = ((com.spire.presentation.packages.sprmra)(recoveredValue206)).spr_u00A7__u00AC_();
         byte[] recoveredValue209 = recoveredValue208;
         com.spire.presentation.packages.sprlqe recoveredValue211 = new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue209));
         com.spire.presentation.packages.sprlqe recoveredValue212 = recoveredValue211;
         byte recoveredValue213 = recoveredValue209[0];
         if (recoveredValue213 != 4) {
            com.spire.presentation.packages.sprhud recoveredValue215 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue189), (com.spire.presentation.packages.sprxue)(recoveredValue212));
            com.spire.presentation.packages.sprhud recoveredValue216 = recoveredValue215;
            com.spire.presentation.packages.sprrlb recoveredValue217 = ((com.spire.presentation.packages.sprhud)(recoveredValue216)).spr_u25A8__u21A0_();
            ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue217;
            return;
         } else {
            byte recoveredValue218 = recoveredValue209[1];
            int recoveredValue219 = recoveredValue209.length;
            int recoveredValue220 = (recoveredValue219 - 2);
            if (recoveredValue218 != recoveredValue220) {
               com.spire.presentation.packages.sprhud recoveredValue222 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue189), (com.spire.presentation.packages.sprxue)(recoveredValue212));
               com.spire.presentation.packages.sprhud recoveredValue223 = recoveredValue222;
               com.spire.presentation.packages.sprrlb recoveredValue224 = ((com.spire.presentation.packages.sprhud)(recoveredValue223)).spr_u25A8__u21A0_();
               ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue224;
               return;
            } else {
               byte recoveredValue225 = recoveredValue209[2];
               if (recoveredValue225 == 2) {
                  com.spire.presentation.packages.sprizd recoveredValue227 = new com.spire.presentation.packages.sprizd();
                  int recoveredValue228 = ((com.spire.presentation.packages.sprizd)(recoveredValue227)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue189));
                  int recoveredValue229 = recoveredValue228;
                  int recoveredValue230 = recoveredValue209.length;
                  int recoveredValue231 = (recoveredValue230 - 3);
                  if (recoveredValue228 < recoveredValue231) {
                     com.spire.presentation.packages.sprhud recoveredValue233 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue189), (com.spire.presentation.packages.sprxue)(recoveredValue212));
                     com.spire.presentation.packages.sprhud recoveredValue234 = recoveredValue233;
                     com.spire.presentation.packages.sprrlb recoveredValue235 = ((com.spire.presentation.packages.sprhud)(recoveredValue234)).spr_u25A8__u21A0_();
                     ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue235;
                     return;
                  } else {
                     com.spire.presentation.packages.sprxue recoveredValue246;
                     tryExitrecoveredValue236: {
               try {
                        com.spire.presentation.packages.sprvva recoveredValue237 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue209));
                        com.spire.presentation.packages.sprxue recoveredValue238 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue237));
                        com.spire.presentation.packages.sprxue recoveredValue239 = recoveredValue238;
                        recoveredValue246 = (com.spire.presentation.packages.sprxue)(recoveredValue239);
                        break tryExitrecoveredValue236;
                     } catch (java.io.IOException recoveredValue241) {
                        java.lang.IllegalArgumentException recoveredValue245 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpcka.spr_u2156__u201C_((java.lang.String)(("DOSRS\u001dSXBRWXSTOZ\u0001MT_MTB\u001dJXX"))))));
                        throw recoveredValue245;
                     }
                     }
                     com.spire.presentation.packages.sprhud recoveredValue248 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue189), (com.spire.presentation.packages.sprxue)(recoveredValue246));
                     com.spire.presentation.packages.sprhud recoveredValue249 = recoveredValue248;
                     com.spire.presentation.packages.sprrlb recoveredValue250 = ((com.spire.presentation.packages.sprhud)(recoveredValue249)).spr_u25A8__u21A0_();
                     ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue250;
                     return;
                  }
               } else {
                  byte recoveredValue251 = recoveredValue209[2];
                  if (recoveredValue251 != 3) {
                     com.spire.presentation.packages.sprhud recoveredValue253 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue189), (com.spire.presentation.packages.sprxue)(recoveredValue212));
                     com.spire.presentation.packages.sprhud recoveredValue254 = recoveredValue253;
                     com.spire.presentation.packages.sprrlb recoveredValue255 = ((com.spire.presentation.packages.sprhud)(recoveredValue254)).spr_u25A8__u21A0_();
                     ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue255;
                     return;
                  } else {
                     com.spire.presentation.packages.sprizd recoveredValue257 = new com.spire.presentation.packages.sprizd();
                     int recoveredValue258 = ((com.spire.presentation.packages.sprizd)(recoveredValue257)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue189));
                     int recoveredValue259 = recoveredValue258;
                     int recoveredValue260 = recoveredValue209.length;
                     int recoveredValue261 = (recoveredValue260 - 3);
                     if (recoveredValue258 < recoveredValue261) {
                        com.spire.presentation.packages.sprhud recoveredValue263 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue189), (com.spire.presentation.packages.sprxue)(recoveredValue212));
                        com.spire.presentation.packages.sprhud recoveredValue264 = recoveredValue263;
                        com.spire.presentation.packages.sprrlb recoveredValue265 = ((com.spire.presentation.packages.sprhud)(recoveredValue264)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue265;
                        return;
                     } else {
                        com.spire.presentation.packages.sprxue recoveredValue276;
                        tryExitrecoveredValue266: {
                  try {
                           com.spire.presentation.packages.sprvva recoveredValue267 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue209));
                           com.spire.presentation.packages.sprxue recoveredValue268 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue267));
                           com.spire.presentation.packages.sprxue recoveredValue269 = recoveredValue268;
                           recoveredValue276 = (com.spire.presentation.packages.sprxue)(recoveredValue269);
                           break tryExitrecoveredValue266;
                        } catch (java.io.IOException recoveredValue271) {
                           java.lang.IllegalArgumentException recoveredValue275 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpcka.spr_u2156__u201C_((java.lang.String)(("DOSRS\u001dSXBRWXSTOZ\u0001MT_MTB\u001dJXX"))))));
                           throw recoveredValue275;
                        }
                        }
                        com.spire.presentation.packages.sprhud recoveredValue278 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue189), (com.spire.presentation.packages.sprxue)(recoveredValue276));
                        com.spire.presentation.packages.sprhud recoveredValue279 = recoveredValue278;
                        com.spire.presentation.packages.sprrlb recoveredValue280 = ((com.spire.presentation.packages.sprhud)(recoveredValue279)).spr_u25A8__u21A0_();
                        ((com.spire.presentation.packages.sprohc)(this)).spr_u2020_ = recoveredValue280;
                        return;
                     }
                  }
               }
            }
         }
      }
   }
}
