package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprab;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.spreed;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprhkc;
import com.spire.presentation.packages.sprhqb;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprisb;
import com.spire.presentation.packages.sprji;
import com.spire.presentation.packages.sprjkc;
import com.spire.presentation.packages.sprjpfa;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprmke;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sproie;
import com.spire.presentation.packages.sprooc;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprsme;
import com.spire.presentation.packages.sprste;
import com.spire.presentation.packages.sprtiha;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.spruxd;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwb;
import com.spire.presentation.packages.sprxb;
import com.spire.presentation.packages.sprxue;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;

public class sprflc implements ECPrivateKey, sprab, sprwb, sprxb {
   public static final long spr_u00B6_ = 7245981689601667138L;
   private String spr_u201C_ = "ECGOST3410";
   private boolean spr_u2018_;
   private transient sprooc spr_u2020_ = new sprooc();
   private transient BigInteger spr_u2026_;
   private transient sprsme spr_u203C_;
   private transient ECParameterSpec spr_u201D_;
   private transient sprmra spr_u2031_;

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2020_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u201D_, this.spr_u2018_);
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2020_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   public sprflc(ECPrivateKeySpec ecprivatekeyspec) {
      this.spr_u2026_ = ecprivatekeyspec.getS();
      this.spr_u201D_ = ecprivatekeyspec.getParams();
   }

   public sprflc(sprhqb sprhqb) {
      this.spr_u2026_ = sprhqb.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      if (sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u201D_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         this.spr_u201D_ = null;
      }
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0010\u0012\u001cR\n\u0019\t\u001d\u000b\u001d\r\u0013\u000b"));
      stringbuffer.append(sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("qE\u0014VFoBg@c\u0014MQ\u007f")).append(s);
      stringbuffer.append(sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\Y\\Y\\Y\\Y\\Y\\Y\\*FY")).append(this.spr_u2026_.toString(16)).append(s);
      return stringbuffer.toString();
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprflc)) {
         return false;
      }

      sprflc sprflc = (sprflc)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprflc.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprflc.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2020_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u201D_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u201D_, this.spr_u2018_) : sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u201D_;
   }

   public sprflc(ECPrivateKey ecprivatekey) {
      this.spr_u2026_ = ecprivatekey.getS();
      this.spr_u201C_ = ecprivatekey.getAlgorithm();
      this.spr_u201D_ = ecprivatekey.getParams();
   }

   public sprflc(sprmke sprmke) throws IOException {
      this.spr_u21A1__u2030_/* $VF was: spr↡‰ */(sprmke);
   }

   public sprflc(String s, spreed spreed, sprhkc sprhkc, ECParameterSpec ecparameterspec) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u201C_ = s;
      this.spr_u2026_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprflc sprflc;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprflc = this;
         this.spr_u201D_ = new ECParameterSpec(
            ellipticcurve,
            new ECPoint(
               sprqid.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprqid.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            ),
            sprqid.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqid.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         sprflc = this;
         this.spr_u201D_ = ecparameterspec;
      }

      sprflc.spr_u203C_ = sprhkc.spr_u258F__u2022_/* $VF was: spr▏• */();
      this.spr_u2031_ = this.spr_u2525__u2022_/* $VF was: spr┥• */(sprhkc);
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprflc(String s, spreed spreed) {
      this.spr_u201C_ = s;
      this.spr_u2026_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u201D_ = null;
   }

   public sprflc(sprflc sprflc) {
      this.spr_u2026_ = sprflc.spr_u2026_;
      this.spr_u201D_ = sprflc.spr_u201D_;
      this.spr_u2018_ = sprflc.spr_u2018_;
      this.spr_u2020_ = sprflc.spr_u2020_;
      this.spr_u2031_ = sprflc.spr_u2031_;
      this.spr_u203C_ = sprflc.spr_u203C_;
   }

   public sprflc() {
   }

   @Override
   public byte[] getEncoded() {
      com.spire.presentation.packages.sprsme recoveredValue0 = ((com.spire.presentation.packages.sprflc)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         byte[] recoveredValue1 = new byte[32];
         byte[] recoveredValue2 = recoveredValue1;
         java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprflc)(this)).getS();
         this.spr_u253F__u2030_((byte[])(recoveredValue1), (int)(0), (java.math.BigInteger)(recoveredValue3));
         try {
            com.spire.presentation.packages.sprmke recoveredValue11 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2031_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprflc)(this)).spr_u203C_))))), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue2)))));
            com.spire.presentation.packages.sprmke recoveredValue12 = recoveredValue11;
            java.lang.String recoveredValue13 = "DER";
            byte[] recoveredValue14 = ((com.spire.presentation.packages.sprmke)(recoveredValue11)).spr_u2339__u201C_((java.lang.String)(recoveredValue13));
            return (byte[])(recoveredValue14);
         } catch (java.io.IOException recoveredValue15) {
            return (byte[])(null);
         }
      }
      java.security.spec.ECParameterSpec recoveredValue16 = ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_;
      boolean recoveredValue17 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprmjb);
      if ((recoveredValue17 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue18 = ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_;
         if (recoveredValue18 != null) {
            java.security.spec.ECParameterSpec recoveredValue19 = ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_;
            java.security.spec.EllipticCurve recoveredValue20 = ((java.security.spec.ECParameterSpec)(recoveredValue19)).getCurve();
            com.spire.presentation.packages.sprpib recoveredValue21 = com.spire.presentation.packages.sprijc.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue20));
            com.spire.presentation.packages.sprpib recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprfpd recoveredValue37 = new com.spire.presentation.packages.sprfpd((com.spire.presentation.packages.sprpib)(recoveredValue22), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprijc.spr_u2520__u2022_((com.spire.presentation.packages.sprpib)(recoveredValue22), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprflc)(this)).spr_u201D_))).getGenerator())), (boolean)((((com.spire.presentation.packages.sprflc)(this)).spr_u2018_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprflc)(this)).spr_u201D_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprflc)(this)).spr_u201D_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprflc)(this)).spr_u201D_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprfpd recoveredValue38 = recoveredValue37;
            com.spire.presentation.packages.spruxd recoveredValue40 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprfpd)(recoveredValue38));
            com.spire.presentation.packages.spruxd recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprmra recoveredValue42 = ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_;
            com.spire.presentation.packages.sproie recoveredValue54;
            joinrecoveredValue44: {
      if (recoveredValue42 == null) {
               com.spire.presentation.packages.sproie recoveredValue46 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue41));
               com.spire.presentation.packages.sproie recoveredValue47 = recoveredValue46;
               recoveredValue54 = (com.spire.presentation.packages.sproie)(recoveredValue47);
               break joinrecoveredValue44;
            } else {
               com.spire.presentation.packages.sproie recoveredValue51 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprflc)(this)).spr_u2031_)), (com.spire.presentation.packages.spra)(recoveredValue41));
               com.spire.presentation.packages.sproie recoveredValue52 = recoveredValue51;
               recoveredValue54 = (com.spire.presentation.packages.sproie)(recoveredValue52);
               break joinrecoveredValue44;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue61 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2031_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue41)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sproie)(recoveredValue54)).spr_u201C_())));
               com.spire.presentation.packages.sprmke recoveredValue62 = recoveredValue61;
               java.lang.String recoveredValue63 = "DER";
               byte[] recoveredValue64 = ((com.spire.presentation.packages.sprmke)(recoveredValue61)).spr_u2339__u201C_((java.lang.String)(recoveredValue63));
               return (byte[])(recoveredValue64);
            } catch (java.io.IOException recoveredValue65) {
               return (byte[])(null);
            }
         } else {
            com.spire.presentation.packages.spruxd recoveredValue68 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprvva)((com.spire.presentation.packages.sprume.spr_u201D_)));
            com.spire.presentation.packages.spruxd recoveredValue69 = recoveredValue68;
            com.spire.presentation.packages.sprmra recoveredValue70 = ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_;
            com.spire.presentation.packages.sproie recoveredValue82;
            joinrecoveredValue72: {
      if (recoveredValue70 == null) {
               com.spire.presentation.packages.sproie recoveredValue74 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue69));
               com.spire.presentation.packages.sproie recoveredValue75 = recoveredValue74;
               recoveredValue82 = (com.spire.presentation.packages.sproie)(recoveredValue75);
               break joinrecoveredValue72;
            } else {
               com.spire.presentation.packages.sproie recoveredValue79 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprflc)(this)).spr_u2031_)), (com.spire.presentation.packages.spra)(recoveredValue69));
               com.spire.presentation.packages.sproie recoveredValue80 = recoveredValue79;
               recoveredValue82 = (com.spire.presentation.packages.sproie)(recoveredValue80);
               break joinrecoveredValue72;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue89 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2031_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue69)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sproie)(recoveredValue82)).spr_u201C_())));
               com.spire.presentation.packages.sprmke recoveredValue90 = recoveredValue89;
               java.lang.String recoveredValue91 = "DER";
               byte[] recoveredValue92 = ((com.spire.presentation.packages.sprmke)(recoveredValue89)).spr_u2339__u201C_((java.lang.String)(recoveredValue91));
               return (byte[])(recoveredValue92);
            } catch (java.io.IOException recoveredValue93) {
               return (byte[])(null);
            }
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue94 = ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_;
         com.spire.presentation.packages.sprmjb recoveredValue95 = (com.spire.presentation.packages.sprmjb)((java.lang.Object)(recoveredValue94));
         java.lang.String recoveredValue96 = ((com.spire.presentation.packages.sprmjb)(recoveredValue95)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprtzd recoveredValue97 = com.spire.presentation.packages.sprjkc.spr_u2522__u2022_((java.lang.String)(recoveredValue96));
         com.spire.presentation.packages.sprtzd recoveredValue98 = recoveredValue97;
         if (recoveredValue97 != null) {
            com.spire.presentation.packages.spruxd recoveredValue100 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprtzd)(recoveredValue98));
            com.spire.presentation.packages.spruxd recoveredValue101 = recoveredValue100;
            com.spire.presentation.packages.sprmra recoveredValue102 = ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_;
            com.spire.presentation.packages.sproie recoveredValue114;
            joinrecoveredValue104: {
      if (recoveredValue102 == null) {
               com.spire.presentation.packages.sproie recoveredValue106 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue101));
               com.spire.presentation.packages.sproie recoveredValue107 = recoveredValue106;
               recoveredValue114 = (com.spire.presentation.packages.sproie)(recoveredValue107);
               break joinrecoveredValue104;
            } else {
               com.spire.presentation.packages.sproie recoveredValue111 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprflc)(this)).spr_u2031_)), (com.spire.presentation.packages.spra)(recoveredValue101));
               com.spire.presentation.packages.sproie recoveredValue112 = recoveredValue111;
               recoveredValue114 = (com.spire.presentation.packages.sproie)(recoveredValue112);
               break joinrecoveredValue104;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue121 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2031_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue101)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sproie)(recoveredValue114)).spr_u201C_())));
               com.spire.presentation.packages.sprmke recoveredValue122 = recoveredValue121;
               java.lang.String recoveredValue123 = "DER";
               byte[] recoveredValue124 = ((com.spire.presentation.packages.sprmke)(recoveredValue121)).spr_u2339__u201C_((java.lang.String)(recoveredValue123));
               return (byte[])(recoveredValue124);
            } catch (java.io.IOException recoveredValue125) {
               return (byte[])(null);
            }
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue130 = new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmjb)(((com.spire.presentation.packages.sprmjb)((java.lang.Object)((((com.spire.presentation.packages.sprflc)(this)).spr_u201D_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprtzd recoveredValue131 = recoveredValue130;
            com.spire.presentation.packages.spruxd recoveredValue133 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprtzd)(recoveredValue131));
            com.spire.presentation.packages.spruxd recoveredValue134 = recoveredValue133;
            com.spire.presentation.packages.sprmra recoveredValue135 = ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_;
            com.spire.presentation.packages.sproie recoveredValue147;
            joinrecoveredValue137: {
      if (recoveredValue135 == null) {
               com.spire.presentation.packages.sproie recoveredValue139 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue134));
               com.spire.presentation.packages.sproie recoveredValue140 = recoveredValue139;
               recoveredValue147 = (com.spire.presentation.packages.sproie)(recoveredValue140);
               break joinrecoveredValue137;
            } else {
               com.spire.presentation.packages.sproie recoveredValue144 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprflc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprflc)(this)).spr_u2031_)), (com.spire.presentation.packages.spra)(recoveredValue134));
               com.spire.presentation.packages.sproie recoveredValue145 = recoveredValue144;
               recoveredValue147 = (com.spire.presentation.packages.sproie)(recoveredValue145);
               break joinrecoveredValue137;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue154 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2031_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue134)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sproie)(recoveredValue147)).spr_u201C_())));
               com.spire.presentation.packages.sprmke recoveredValue155 = recoveredValue154;
               java.lang.String recoveredValue156 = "DER";
               byte[] recoveredValue157 = ((com.spire.presentation.packages.sprmke)(recoveredValue154)).spr_u2339__u201C_((java.lang.String)(recoveredValue156));
               return (byte[])(recoveredValue157);
            } catch (java.io.IOException recoveredValue158) {
               return (byte[])(null);
            }
         }
      }
   }

   @Override
   public String getFormat() {
      return sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("dMwU\u0017>");
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2018_ = !sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")7?61).</*9=").equalsIgnoreCase(s);
   }

   public sprflc(String s, spreed spreed, sprhkc sprhkc, sprlpb sprlpb) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u201C_ = s;
      this.spr_u2026_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprflc sprflc;
      if (sprlpb == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprflc = this;
         this.spr_u201D_ = new ECParameterSpec(
            ellipticcurve,
            new ECPoint(
               sprqid.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprqid.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            ),
            sprqid.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqid.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         EllipticCurve ellipticcurve1 = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprflc = this;
         this.spr_u201D_ = new ECParameterSpec(
            ellipticcurve1,
            new ECPoint(
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            ),
            sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprlpb.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      }

      sprflc.spr_u203C_ = sprhkc.spr_u258F__u2022_/* $VF was: spr▏• */();
      this.spr_u2031_ = this.spr_u2525__u2022_/* $VF was: spr┥• */(sprhkc);
   }

   @Override
   public BigInteger getS() {
      return this.spr_u2026_;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u201C_;
   }

   private /* synthetic */ sprmra spr_u2525__u2022_(sprhkc arg0) {
        try {
            sprdce sprdce2 = sprdce.spr_u2531__u201C_((Object)sprvva.spr_u25D1__u2019_((byte[])arg0.getEncoded()));
            return sprdce2.spr_u2153__u21A0_();
        }
        catch (IOException iOException) {
            return null;
        }
    }

   private void spr_u21A1__u2030_(com.spire.presentation.packages.sprmke arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprije recoveredValue0 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u25D1__u21C7_();
      com.spire.presentation.packages.spra recoveredValue1 = ((com.spire.presentation.packages.sprije)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprvva recoveredValue2 = ((com.spire.presentation.packages.spra)(recoveredValue1)).spr_u201C_();
      com.spire.presentation.packages.sprvva recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = (recoveredValue2 instanceof com.spire.presentation.packages.sprbne);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprije recoveredValue5 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u25D1__u21C7_();
         com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprije)(recoveredValue5)).spr_u25D1_();
         com.spire.presentation.packages.spruxd recoveredValue7 = com.spire.presentation.packages.spruxd.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
         com.spire.presentation.packages.spruxd recoveredValue8 = recoveredValue7;
         boolean recoveredValue9 = ((com.spire.presentation.packages.spruxd)(recoveredValue7)).spr_u258C__u21AE_();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            boolean recoveredValue10 = ((com.spire.presentation.packages.spruxd)(recoveredValue8)).spr_u2544__u21AE_();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprvva recoveredValue11 = ((com.spire.presentation.packages.spruxd)(recoveredValue8)).spr_u25D1_();
               com.spire.presentation.packages.sprfpd recoveredValue12 = com.spire.presentation.packages.sprfpd.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
               com.spire.presentation.packages.sprfpd recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprpib recoveredValue14 = ((com.spire.presentation.packages.sprfpd)(recoveredValue12)).spr_u00AC__u203C_();
               byte[] recoveredValue15 = ((com.spire.presentation.packages.sprfpd)(recoveredValue13)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue16 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue14), (byte[])(recoveredValue15));
               java.security.spec.EllipticCurve recoveredValue17 = recoveredValue16;
               java.security.spec.ECParameterSpec recoveredValue30 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue17), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue13)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue13)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue13)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue13)).spr_u2507__u2046_()))).intValue())));
               ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue30;
               com.spire.presentation.packages.spra recoveredValue31 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.spra recoveredValue32 = recoveredValue31;
               boolean recoveredValue33 = (recoveredValue31 instanceof com.spire.presentation.packages.sprooe);
               if ((recoveredValue33 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sproie recoveredValue34 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue32));
                  com.spire.presentation.packages.sproie recoveredValue35 = recoveredValue34;
                  java.math.BigInteger recoveredValue36 = ((com.spire.presentation.packages.sproie)(recoveredValue35)).spr_u2447_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue36;
                  com.spire.presentation.packages.sprmra recoveredValue37 = ((com.spire.presentation.packages.sproie)(recoveredValue34)).spr_u2157_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue37;
                  return;
               } else {
                  com.spire.presentation.packages.sprooe recoveredValue38 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue32));
                  com.spire.presentation.packages.sprooe recoveredValue39 = recoveredValue38;
                  java.math.BigInteger recoveredValue40 = ((com.spire.presentation.packages.sprooe)(recoveredValue39)).spr_u2540_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue40;
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = null;
               com.spire.presentation.packages.spra recoveredValue41 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.spra recoveredValue42 = recoveredValue41;
               boolean recoveredValue43 = (recoveredValue41 instanceof com.spire.presentation.packages.sprooe);
               if ((recoveredValue43 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sproie recoveredValue44 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue42));
                  com.spire.presentation.packages.sproie recoveredValue45 = recoveredValue44;
                  java.math.BigInteger recoveredValue46 = ((com.spire.presentation.packages.sproie)(recoveredValue45)).spr_u2447_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue46;
                  com.spire.presentation.packages.sprmra recoveredValue47 = ((com.spire.presentation.packages.sproie)(recoveredValue44)).spr_u2157_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue47;
                  return;
               } else {
                  com.spire.presentation.packages.sprooe recoveredValue48 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue42));
                  com.spire.presentation.packages.sprooe recoveredValue49 = recoveredValue48;
                  java.math.BigInteger recoveredValue50 = ((com.spire.presentation.packages.sprooe)(recoveredValue49)).spr_u2540_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue50;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprvva recoveredValue51 = ((com.spire.presentation.packages.spruxd)(recoveredValue8)).spr_u25D1_();
            com.spire.presentation.packages.sprtzd recoveredValue52 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue51));
            com.spire.presentation.packages.sprtzd recoveredValue53 = recoveredValue52;
            com.spire.presentation.packages.sprfpd recoveredValue54 = com.spire.presentation.packages.sprjkc.spr_u2531__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue52));
            com.spire.presentation.packages.sprfpd recoveredValue55 = recoveredValue54;
            if (recoveredValue54 != null) {
               com.spire.presentation.packages.sprpib recoveredValue56 = ((com.spire.presentation.packages.sprfpd)(recoveredValue55)).spr_u00AC__u203C_();
               byte[] recoveredValue57 = ((com.spire.presentation.packages.sprfpd)(recoveredValue55)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue58 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue56), (byte[])(recoveredValue57));
               java.security.spec.EllipticCurve recoveredValue59 = recoveredValue58;
               com.spire.presentation.packages.sprmjb recoveredValue72 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprjkc.spr_u2530__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue53)))), (java.security.spec.EllipticCurve)(recoveredValue59), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue55)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue55)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue55)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue55)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue72;
               com.spire.presentation.packages.spra recoveredValue73 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.spra recoveredValue74 = recoveredValue73;
               boolean recoveredValue75 = (recoveredValue73 instanceof com.spire.presentation.packages.sprooe);
               if ((recoveredValue75 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sproie recoveredValue76 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue74));
                  com.spire.presentation.packages.sproie recoveredValue77 = recoveredValue76;
                  java.math.BigInteger recoveredValue78 = ((com.spire.presentation.packages.sproie)(recoveredValue77)).spr_u2447_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue78;
                  com.spire.presentation.packages.sprmra recoveredValue79 = ((com.spire.presentation.packages.sproie)(recoveredValue76)).spr_u2157_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue79;
                  return;
               } else {
                  com.spire.presentation.packages.sprooe recoveredValue80 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue74));
                  com.spire.presentation.packages.sprooe recoveredValue81 = recoveredValue80;
                  java.math.BigInteger recoveredValue82 = ((com.spire.presentation.packages.sprooe)(recoveredValue81)).spr_u2540_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue82;
                  return;
               }
            } else {
               com.spire.presentation.packages.sprqid recoveredValue83 = com.spire.presentation.packages.sprste.spr_u2046__u06E9_((com.spire.presentation.packages.sprtzd)(recoveredValue53));
               com.spire.presentation.packages.sprqid recoveredValue84 = recoveredValue83;
               com.spire.presentation.packages.sprpib recoveredValue85 = ((com.spire.presentation.packages.sprqid)(recoveredValue83)).spr_u00AC__u203C_();
               byte[] recoveredValue86 = ((com.spire.presentation.packages.sprqid)(recoveredValue84)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue87 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue85), (byte[])(recoveredValue86));
               java.security.spec.EllipticCurve recoveredValue88 = recoveredValue87;
               com.spire.presentation.packages.sprmjb recoveredValue101 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)(recoveredValue53)))), (java.security.spec.EllipticCurve)(recoveredValue88), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue84)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue84)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue84)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue84)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue101;
               com.spire.presentation.packages.spra recoveredValue102 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.spra recoveredValue103 = recoveredValue102;
               boolean recoveredValue104 = (recoveredValue102 instanceof com.spire.presentation.packages.sprooe);
               if ((recoveredValue104 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sproie recoveredValue105 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue103));
                  com.spire.presentation.packages.sproie recoveredValue106 = recoveredValue105;
                  java.math.BigInteger recoveredValue107 = ((com.spire.presentation.packages.sproie)(recoveredValue106)).spr_u2447_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue107;
                  com.spire.presentation.packages.sprmra recoveredValue108 = ((com.spire.presentation.packages.sproie)(recoveredValue105)).spr_u2157_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue108;
                  return;
               } else {
                  com.spire.presentation.packages.sprooe recoveredValue109 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue103));
                  com.spire.presentation.packages.sprooe recoveredValue110 = recoveredValue109;
                  java.math.BigInteger recoveredValue111 = ((com.spire.presentation.packages.sprooe)(recoveredValue110)).spr_u2540_();
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue111;
                  return;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprbne recoveredValue112 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         int recoveredValue113 = ((com.spire.presentation.packages.sprbne)(recoveredValue112)).spr_u2339_();
         if (recoveredValue113 == 2) {
            com.spire.presentation.packages.sprije recoveredValue114 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u25D1__u21C7_();
            com.spire.presentation.packages.spra recoveredValue115 = ((com.spire.presentation.packages.sprije)(recoveredValue114)).spr_u25D1_();
            com.spire.presentation.packages.sprsme recoveredValue116 = com.spire.presentation.packages.sprsme.spr_u2531__u201C_((java.lang.Object)(recoveredValue115));
            ((com.spire.presentation.packages.sprflc)(this)).spr_u203C_ = recoveredValue116;
            com.spire.presentation.packages.sprsme recoveredValue117 = ((com.spire.presentation.packages.sprflc)(this)).spr_u203C_;
            com.spire.presentation.packages.sprtzd recoveredValue118 = ((com.spire.presentation.packages.sprsme)(recoveredValue117)).spr_u25D1__u222B_();
            java.lang.String recoveredValue119 = com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)(recoveredValue118));
            com.spire.presentation.packages.sprlsb recoveredValue120 = com.spire.presentation.packages.sprisb.spr_u2550__u2031_((java.lang.String)(recoveredValue119));
            com.spire.presentation.packages.sprlsb recoveredValue121 = recoveredValue120;
            com.spire.presentation.packages.sprpib recoveredValue122 = ((com.spire.presentation.packages.sprlsb)(recoveredValue120)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue123 = recoveredValue122;
            byte[] recoveredValue124 = ((com.spire.presentation.packages.sprlsb)(recoveredValue121)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue125 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue122), (byte[])(recoveredValue124));
            java.security.spec.EllipticCurve recoveredValue126 = recoveredValue125;
            com.spire.presentation.packages.sprmjb recoveredValue141 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprsme)((((com.spire.presentation.packages.sprflc)(this)).spr_u203C_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue126), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue121)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue121)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue121)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue121)).spr_u2507__u2046_())));
            ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue141;
            com.spire.presentation.packages.spra recoveredValue142 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue143 = recoveredValue142;
            com.spire.presentation.packages.sprxue recoveredValue144 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue142));
            byte[] recoveredValue145 = ((com.spire.presentation.packages.sprxue)(recoveredValue144)).spr_u222D__u21C6_();
            byte[] recoveredValue146 = recoveredValue145;
            int recoveredValue147 = recoveredValue145.length;
            byte[] recoveredValue148 = new byte[recoveredValue147];
            byte[] recoveredValue149 = recoveredValue148;
            int recoveredValue150 = 0;
            int recoveredValue151 = (int)(recoveredValue150);
            int recoveredValue152 = (int)(0);
            looprecoveredValue153: while (true) {
               int recoveredValue154 = recoveredValue146.length;
               if (recoveredValue152 == recoveredValue154) {
                  java.math.BigInteger recoveredValue156 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue149));
                  ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue156;
                  return;
               } else {
                  int recoveredValue157 = recoveredValue146.length;
                  int recoveredValue158 = (recoveredValue157 - 1);
                  int recoveredValue159 = (recoveredValue158 - recoveredValue151);
                  byte recoveredValue160 = recoveredValue146[recoveredValue159];
                  int recoveredValue161 = recoveredValue151 + (1);
                  recoveredValue149[recoveredValue151] = recoveredValue160;
                  int recoveredValue162 = (int)(recoveredValue161);
                  int recoveredValue163 = (int)(recoveredValue161);
                  recoveredValue151 = recoveredValue162;
                  recoveredValue152 = recoveredValue163;
                  continue looprecoveredValue153;
               }
            }
         } else {
            com.spire.presentation.packages.sprbne recoveredValue164 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
            int recoveredValue165 = ((com.spire.presentation.packages.sprbne)(recoveredValue164)).spr_u2339_();
            if (recoveredValue165 != 3) {
               com.spire.presentation.packages.sprije recoveredValue166 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u25D1__u21C7_();
               com.spire.presentation.packages.spra recoveredValue167 = ((com.spire.presentation.packages.sprije)(recoveredValue166)).spr_u25D1_();
               com.spire.presentation.packages.spruxd recoveredValue168 = com.spire.presentation.packages.spruxd.spr_u2531__u201C_((java.lang.Object)(recoveredValue167));
               com.spire.presentation.packages.spruxd recoveredValue169 = recoveredValue168;
               boolean recoveredValue170 = ((com.spire.presentation.packages.spruxd)(recoveredValue168)).spr_u258C__u21AE_();
               if ((recoveredValue170 ? 1 : 0) == 0) {
                  boolean recoveredValue171 = ((com.spire.presentation.packages.spruxd)(recoveredValue169)).spr_u2544__u21AE_();
                  if ((recoveredValue171 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprvva recoveredValue172 = ((com.spire.presentation.packages.spruxd)(recoveredValue169)).spr_u25D1_();
                     com.spire.presentation.packages.sprfpd recoveredValue173 = com.spire.presentation.packages.sprfpd.spr_u2531__u201C_((java.lang.Object)(recoveredValue172));
                     com.spire.presentation.packages.sprfpd recoveredValue174 = recoveredValue173;
                     com.spire.presentation.packages.sprpib recoveredValue175 = ((com.spire.presentation.packages.sprfpd)(recoveredValue173)).spr_u00AC__u203C_();
                     byte[] recoveredValue176 = ((com.spire.presentation.packages.sprfpd)(recoveredValue174)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue177 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue175), (byte[])(recoveredValue176));
                     java.security.spec.EllipticCurve recoveredValue178 = recoveredValue177;
                     java.security.spec.ECParameterSpec recoveredValue191 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue178), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue174)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue174)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue174)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue174)).spr_u2507__u2046_()))).intValue())));
                     ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue191;
                     com.spire.presentation.packages.spra recoveredValue192 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.spra recoveredValue193 = recoveredValue192;
                     boolean recoveredValue194 = (recoveredValue192 instanceof com.spire.presentation.packages.sprooe);
                     if ((recoveredValue194 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sproie recoveredValue195 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue193));
                        com.spire.presentation.packages.sproie recoveredValue196 = recoveredValue195;
                        java.math.BigInteger recoveredValue197 = ((com.spire.presentation.packages.sproie)(recoveredValue196)).spr_u2447_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue197;
                        com.spire.presentation.packages.sprmra recoveredValue198 = ((com.spire.presentation.packages.sproie)(recoveredValue195)).spr_u2157_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue198;
                        return;
                     } else {
                        com.spire.presentation.packages.sprooe recoveredValue199 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue193));
                        com.spire.presentation.packages.sprooe recoveredValue200 = recoveredValue199;
                        java.math.BigInteger recoveredValue201 = ((com.spire.presentation.packages.sprooe)(recoveredValue200)).spr_u2540_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue201;
                        return;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = null;
                     com.spire.presentation.packages.spra recoveredValue202 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.spra recoveredValue203 = recoveredValue202;
                     boolean recoveredValue204 = (recoveredValue202 instanceof com.spire.presentation.packages.sprooe);
                     if ((recoveredValue204 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sproie recoveredValue205 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue203));
                        com.spire.presentation.packages.sproie recoveredValue206 = recoveredValue205;
                        java.math.BigInteger recoveredValue207 = ((com.spire.presentation.packages.sproie)(recoveredValue206)).spr_u2447_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue207;
                        com.spire.presentation.packages.sprmra recoveredValue208 = ((com.spire.presentation.packages.sproie)(recoveredValue205)).spr_u2157_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue208;
                        return;
                     } else {
                        com.spire.presentation.packages.sprooe recoveredValue209 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue203));
                        com.spire.presentation.packages.sprooe recoveredValue210 = recoveredValue209;
                        java.math.BigInteger recoveredValue211 = ((com.spire.presentation.packages.sprooe)(recoveredValue210)).spr_u2540_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue211;
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvva recoveredValue212 = ((com.spire.presentation.packages.spruxd)(recoveredValue169)).spr_u25D1_();
                  com.spire.presentation.packages.sprtzd recoveredValue213 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue212));
                  com.spire.presentation.packages.sprtzd recoveredValue214 = recoveredValue213;
                  com.spire.presentation.packages.sprfpd recoveredValue215 = com.spire.presentation.packages.sprjkc.spr_u2531__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue213));
                  com.spire.presentation.packages.sprfpd recoveredValue216 = recoveredValue215;
                  if (recoveredValue215 != null) {
                     com.spire.presentation.packages.sprpib recoveredValue217 = ((com.spire.presentation.packages.sprfpd)(recoveredValue216)).spr_u00AC__u203C_();
                     byte[] recoveredValue218 = ((com.spire.presentation.packages.sprfpd)(recoveredValue216)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue219 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue217), (byte[])(recoveredValue218));
                     java.security.spec.EllipticCurve recoveredValue220 = recoveredValue219;
                     com.spire.presentation.packages.sprmjb recoveredValue233 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprjkc.spr_u2530__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue214)))), (java.security.spec.EllipticCurve)(recoveredValue220), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue216)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue216)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue216)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue216)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue233;
                     com.spire.presentation.packages.spra recoveredValue234 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.spra recoveredValue235 = recoveredValue234;
                     boolean recoveredValue236 = (recoveredValue234 instanceof com.spire.presentation.packages.sprooe);
                     if ((recoveredValue236 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sproie recoveredValue237 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue235));
                        com.spire.presentation.packages.sproie recoveredValue238 = recoveredValue237;
                        java.math.BigInteger recoveredValue239 = ((com.spire.presentation.packages.sproie)(recoveredValue238)).spr_u2447_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue239;
                        com.spire.presentation.packages.sprmra recoveredValue240 = ((com.spire.presentation.packages.sproie)(recoveredValue237)).spr_u2157_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue240;
                        return;
                     } else {
                        com.spire.presentation.packages.sprooe recoveredValue241 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue235));
                        com.spire.presentation.packages.sprooe recoveredValue242 = recoveredValue241;
                        java.math.BigInteger recoveredValue243 = ((com.spire.presentation.packages.sprooe)(recoveredValue242)).spr_u2540_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue243;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprqid recoveredValue244 = com.spire.presentation.packages.sprste.spr_u2046__u06E9_((com.spire.presentation.packages.sprtzd)(recoveredValue214));
                     com.spire.presentation.packages.sprqid recoveredValue245 = recoveredValue244;
                     com.spire.presentation.packages.sprpib recoveredValue246 = ((com.spire.presentation.packages.sprqid)(recoveredValue244)).spr_u00AC__u203C_();
                     byte[] recoveredValue247 = ((com.spire.presentation.packages.sprqid)(recoveredValue245)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue248 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue246), (byte[])(recoveredValue247));
                     java.security.spec.EllipticCurve recoveredValue249 = recoveredValue248;
                     com.spire.presentation.packages.sprmjb recoveredValue262 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)(recoveredValue214)))), (java.security.spec.EllipticCurve)(recoveredValue249), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue245)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue245)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue245)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue245)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue262;
                     com.spire.presentation.packages.spra recoveredValue263 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.spra recoveredValue264 = recoveredValue263;
                     boolean recoveredValue265 = (recoveredValue263 instanceof com.spire.presentation.packages.sprooe);
                     if ((recoveredValue265 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sproie recoveredValue266 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue264));
                        com.spire.presentation.packages.sproie recoveredValue267 = recoveredValue266;
                        java.math.BigInteger recoveredValue268 = ((com.spire.presentation.packages.sproie)(recoveredValue267)).spr_u2447_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue268;
                        com.spire.presentation.packages.sprmra recoveredValue269 = ((com.spire.presentation.packages.sproie)(recoveredValue266)).spr_u2157_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2031_ = recoveredValue269;
                        return;
                     } else {
                        com.spire.presentation.packages.sprooe recoveredValue270 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue264));
                        com.spire.presentation.packages.sprooe recoveredValue271 = recoveredValue270;
                        java.math.BigInteger recoveredValue272 = ((com.spire.presentation.packages.sprooe)(recoveredValue271)).spr_u2540_();
                        ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue272;
                        return;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprije recoveredValue273 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u25D1__u21C7_();
               com.spire.presentation.packages.spra recoveredValue274 = ((com.spire.presentation.packages.sprije)(recoveredValue273)).spr_u25D1_();
               com.spire.presentation.packages.sprsme recoveredValue275 = com.spire.presentation.packages.sprsme.spr_u2531__u201C_((java.lang.Object)(recoveredValue274));
               ((com.spire.presentation.packages.sprflc)(this)).spr_u203C_ = recoveredValue275;
               com.spire.presentation.packages.sprsme recoveredValue276 = ((com.spire.presentation.packages.sprflc)(this)).spr_u203C_;
               com.spire.presentation.packages.sprtzd recoveredValue277 = ((com.spire.presentation.packages.sprsme)(recoveredValue276)).spr_u25D1__u222B_();
               java.lang.String recoveredValue278 = com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)(recoveredValue277));
               com.spire.presentation.packages.sprlsb recoveredValue279 = com.spire.presentation.packages.sprisb.spr_u2550__u2031_((java.lang.String)(recoveredValue278));
               com.spire.presentation.packages.sprlsb recoveredValue280 = recoveredValue279;
               com.spire.presentation.packages.sprpib recoveredValue281 = ((com.spire.presentation.packages.sprlsb)(recoveredValue279)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprpib recoveredValue282 = recoveredValue281;
               byte[] recoveredValue283 = ((com.spire.presentation.packages.sprlsb)(recoveredValue280)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue284 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue281), (byte[])(recoveredValue283));
               java.security.spec.EllipticCurve recoveredValue285 = recoveredValue284;
               com.spire.presentation.packages.sprmjb recoveredValue300 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprsme)((((com.spire.presentation.packages.sprflc)(this)).spr_u203C_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue285), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue280)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue280)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue280)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue280)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprflc)(this)).spr_u201D_ = recoveredValue300;
               com.spire.presentation.packages.spra recoveredValue301 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
               com.spire.presentation.packages.spra recoveredValue302 = recoveredValue301;
               com.spire.presentation.packages.sprxue recoveredValue303 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue301));
               byte[] recoveredValue304 = ((com.spire.presentation.packages.sprxue)(recoveredValue303)).spr_u222D__u21C6_();
               byte[] recoveredValue305 = recoveredValue304;
               int recoveredValue306 = recoveredValue304.length;
               byte[] recoveredValue307 = new byte[recoveredValue306];
               byte[] recoveredValue308 = recoveredValue307;
               int recoveredValue309 = 0;
               int recoveredValue310 = (int)(recoveredValue309);
               int recoveredValue311 = (int)(0);
               looprecoveredValue312: while (true) {
                  int recoveredValue313 = recoveredValue305.length;
                  if (recoveredValue311 == recoveredValue313) {
                     java.math.BigInteger recoveredValue315 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue308));
                     ((com.spire.presentation.packages.sprflc)(this)).spr_u2026_ = recoveredValue315;
                     return;
                  } else {
                     int recoveredValue316 = recoveredValue305.length;
                     int recoveredValue317 = (recoveredValue316 - 1);
                     int recoveredValue318 = (recoveredValue317 - recoveredValue310);
                     byte recoveredValue319 = recoveredValue305[recoveredValue318];
                     int recoveredValue320 = recoveredValue310 + (1);
                     recoveredValue308[recoveredValue310] = recoveredValue319;
                     int recoveredValue321 = (int)(recoveredValue320);
                     int recoveredValue322 = (int)(recoveredValue320);
                     recoveredValue310 = recoveredValue321;
                     recoveredValue311 = recoveredValue322;
                     continue looprecoveredValue312;
                  }
               }
            }
         }
      }
   }

   private void spr_u253F__u2030_(byte[] arg0, int arg1, java.math.BigInteger arg2) {
      byte[] recoveredValue0 = ((java.math.BigInteger)(arg2)).toByteArray();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (recoveredValue2 >= 32) {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            if (recoveredValue5 == 32) {
               return;
            } else {
               int recoveredValue7 = (arg1 + recoveredValue4);
               int recoveredValue8 = recoveredValue1.length;
               int recoveredValue9 = (recoveredValue8 - 1);
               int recoveredValue10 = (recoveredValue9 - recoveredValue4);
               byte recoveredValue11 = recoveredValue1[recoveredValue10];
               int recoveredValue12 = recoveredValue4 + (1);
               arg0[recoveredValue7] = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue4 = recoveredValue13;
               recoveredValue5 = recoveredValue14;
               continue looprecoveredValue6;
            }
         }
      } else {
         byte[] recoveredValue15 = new byte[32];
         byte[] recoveredValue16 = recoveredValue15;
         int recoveredValue17 = recoveredValue16.length;
         int recoveredValue18 = recoveredValue1.length;
         int recoveredValue19 = (recoveredValue17 - recoveredValue18);
         int recoveredValue20 = recoveredValue1.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue16), (int)(recoveredValue19), (int)(recoveredValue20));
         byte[] recoveredValue21 = recoveredValue16;
         int recoveredValue22 = 0;
         int recoveredValue23 = (int)(recoveredValue22);
         int recoveredValue24 = (int)(0);
         looprecoveredValue25: while (true) {
            if (recoveredValue24 == 32) {
               return;
            } else {
               int recoveredValue26 = (arg1 + recoveredValue23);
               int recoveredValue27 = recoveredValue21.length;
               int recoveredValue28 = (recoveredValue27 - 1);
               int recoveredValue29 = (recoveredValue28 - recoveredValue23);
               byte recoveredValue30 = recoveredValue21[recoveredValue29];
               int recoveredValue31 = recoveredValue23 + (1);
               arg0[recoveredValue26] = recoveredValue30;
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue23 = recoveredValue32;
               recoveredValue24 = recoveredValue33;
               continue looprecoveredValue25;
            }
         }
      }
   }
}
