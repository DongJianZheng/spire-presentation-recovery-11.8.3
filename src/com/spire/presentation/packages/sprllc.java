package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprab;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprdrda;
import com.spire.presentation.packages.spreed;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprhqb;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjkc;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprmke;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprohc;
import com.spire.presentation.packages.sproie;
import com.spire.presentation.packages.sprooc;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprtdm;
import com.spire.presentation.packages.sprtk;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.spruxd;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwb;
import com.spire.presentation.packages.sprwc;
import com.spire.presentation.packages.sprxb;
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

public class sprllc implements ECPrivateKey, sprab, sprwb, sprxb {
   private transient sprmra spr_u00B6_;
   private transient BigInteger spr_u201C_;
   private transient sprwc spr_u2018_;
   private String spr_u2020_ = "EC";
   private transient sprooc spr_u2026_ = new sprooc();
   private transient ECParameterSpec spr_u203C_;
   private boolean spr_u201D_;
   public static final long spr_u2031_ = 994553197664784084L;

   public sprllc(String s, ECPrivateKeySpec ecprivatekeyspec, sprwc sprwc) {
      this.spr_u2020_ = s;
      this.spr_u201C_ = ecprivatekeyspec.getS();
      this.spr_u203C_ = ecprivatekeyspec.getParams();
      this.spr_u2018_ = sprwc;
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2026_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u201C_;
   }

   public sprllc(String s, spreed spreed, sprwc sprwc) {
      this.spr_u2020_ = s;
      this.spr_u201C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u203C_ = null;
      this.spr_u2018_ = sprwc;
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u203C_;
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public BigInteger getS() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u201D_ = !sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("<]*\\$C;V:@,W").equalsIgnoreCase(s);
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2026_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprtdm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0007X\u000b\u0018\u001dS\u001eW\u001cW\u001aY\u001c"));
      stringbuffer.append(sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */(",PIC\u001bz\u001fr\u001dvIX\fj")).append(s);
      stringbuffer.append(sprtdm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016N\u0016N\u0016N\u0016N\u0016N\u0016N\u0016=\fN")).append(this.spr_u201C_.toString(16)).append(s);
      return stringbuffer.toString();
   }

   public sprllc() {
   }

   public sprllc(String s, sprmke sprmke, sprwc sprwc) throws IOException {
      this.spr_u2020_ = s;
      this.spr_u2018_ = sprwc;
      this.spr_u21A1__u2030_/* $VF was: spr↡‰ */(sprmke);
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2026_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2020_;
   }

   public sprllc(String s, sprhqb sprhqb, sprwc sprwc) {
      this.spr_u2020_ = s;
      this.spr_u201C_ = sprhqb.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprllc sprllc;
      if (sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         sprllc = this;
         this.spr_u203C_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         sprllc = this;
         this.spr_u203C_ = null;
      }

      sprllc.spr_u2018_ = sprwc;
   }

   @Override
   public String getFormat() {
      return sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("9X*@J+");
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprllc(String s, spreed spreed, sprohc sprohc, sprlpb sprlpb, sprwc sprwc) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2020_ = s;
      this.spr_u201C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u2018_ = sprwc;
      sprllc sprllc;
      if (sprlpb == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprllc = this;
         this.spr_u203C_ = new ECParameterSpec(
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
         sprllc = this;
         this.spr_u203C_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve1, sprlpb);
      }

      sprllc.spr_u00B6_ = this.spr_u252D__u2022_/* $VF was: spr┭• */(sprohc);
   }

   public sprllc(String s, sprllc sprllc) {
      this.spr_u2020_ = s;
      this.spr_u201C_ = sprllc.spr_u201C_;
      this.spr_u203C_ = sprllc.spr_u203C_;
      this.spr_u201D_ = sprllc.spr_u201D_;
      this.spr_u2026_ = sprllc.spr_u2026_;
      this.spr_u00B6_ = sprllc.spr_u00B6_;
      this.spr_u2018_ = sprllc.spr_u2018_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprllc)) {
         return false;
      }

      sprllc sprllc = (sprllc)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprllc.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprllc.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u203C_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u201D_) : this.spr_u2018_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   public sprllc(String s, spreed spreed, sprohc sprohc, ECParameterSpec ecparameterspec, sprwc sprwc) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2020_ = s;
      this.spr_u201C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u2018_ = sprwc;
      sprllc sprllc;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprllc = this;
         this.spr_u203C_ = new ECParameterSpec(
            ellipticcurve,
            new ECPoint(
               sprqid.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprqid.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            ),
            sprqid.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqid.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      } else {
         sprllc = this;
         this.spr_u203C_ = ecparameterspec;
      }

      sprllc.spr_u00B6_ = this.spr_u252D__u2022_/* $VF was: spr┭• */(sprohc);
   }

   @Override
   public byte[] getEncoded() {
      java.security.spec.ECParameterSpec recoveredValue0 = ((com.spire.presentation.packages.sprllc)(this)).spr_u203C_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprmjb);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue2 = ((com.spire.presentation.packages.sprllc)(this)).spr_u203C_;
         if (recoveredValue2 != null) {
            java.security.spec.ECParameterSpec recoveredValue3 = ((com.spire.presentation.packages.sprllc)(this)).spr_u203C_;
            java.security.spec.EllipticCurve recoveredValue4 = ((java.security.spec.ECParameterSpec)(recoveredValue3)).getCurve();
            com.spire.presentation.packages.sprpib recoveredValue5 = com.spire.presentation.packages.sprijc.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue4));
            com.spire.presentation.packages.sprpib recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprfpd recoveredValue21 = new com.spire.presentation.packages.sprfpd((com.spire.presentation.packages.sprpib)(recoveredValue6), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprijc.spr_u2520__u2022_((com.spire.presentation.packages.sprpib)(recoveredValue6), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprllc)(this)).spr_u203C_))).getGenerator())), (boolean)((((com.spire.presentation.packages.sprllc)(this)).spr_u201D_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprllc)(this)).spr_u203C_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprllc)(this)).spr_u203C_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprllc)(this)).spr_u203C_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprfpd recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.spruxd recoveredValue24 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprfpd)(recoveredValue22));
            com.spire.presentation.packages.spruxd recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprmra recoveredValue26 = ((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_;
            com.spire.presentation.packages.sproie recoveredValue38;
            joinrecoveredValue28: {
      if (recoveredValue26 == null) {
               com.spire.presentation.packages.sproie recoveredValue30 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue25));
               com.spire.presentation.packages.sproie recoveredValue31 = recoveredValue30;
               recoveredValue38 = (com.spire.presentation.packages.sproie)(recoveredValue31);
               break joinrecoveredValue28;
            } else {
               com.spire.presentation.packages.sproie recoveredValue35 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_)), (com.spire.presentation.packages.spra)(recoveredValue25));
               com.spire.presentation.packages.sproie recoveredValue36 = recoveredValue35;
               recoveredValue38 = (com.spire.presentation.packages.sproie)(recoveredValue36);
               break joinrecoveredValue28;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue43 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue25)))), (com.spire.presentation.packages.spra)(recoveredValue38));
               com.spire.presentation.packages.sprmke recoveredValue44 = recoveredValue43;
               java.lang.String recoveredValue45 = "DER";
               byte[] recoveredValue46 = ((com.spire.presentation.packages.sprmke)(recoveredValue43)).spr_u2339__u201C_((java.lang.String)(recoveredValue45));
               return (byte[])(recoveredValue46);
            } catch (java.io.IOException recoveredValue47) {
               return (byte[])(null);
            }
         } else {
            com.spire.presentation.packages.spruxd recoveredValue50 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprvva)((com.spire.presentation.packages.sprume.spr_u201D_)));
            com.spire.presentation.packages.spruxd recoveredValue51 = recoveredValue50;
            com.spire.presentation.packages.sprmra recoveredValue52 = ((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_;
            com.spire.presentation.packages.sproie recoveredValue64;
            joinrecoveredValue54: {
      if (recoveredValue52 == null) {
               com.spire.presentation.packages.sproie recoveredValue56 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue51));
               com.spire.presentation.packages.sproie recoveredValue57 = recoveredValue56;
               recoveredValue64 = (com.spire.presentation.packages.sproie)(recoveredValue57);
               break joinrecoveredValue54;
            } else {
               com.spire.presentation.packages.sproie recoveredValue61 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_)), (com.spire.presentation.packages.spra)(recoveredValue51));
               com.spire.presentation.packages.sproie recoveredValue62 = recoveredValue61;
               recoveredValue64 = (com.spire.presentation.packages.sproie)(recoveredValue62);
               break joinrecoveredValue54;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue69 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue51)))), (com.spire.presentation.packages.spra)(recoveredValue64));
               com.spire.presentation.packages.sprmke recoveredValue70 = recoveredValue69;
               java.lang.String recoveredValue71 = "DER";
               byte[] recoveredValue72 = ((com.spire.presentation.packages.sprmke)(recoveredValue69)).spr_u2339__u201C_((java.lang.String)(recoveredValue71));
               return (byte[])(recoveredValue72);
            } catch (java.io.IOException recoveredValue73) {
               return (byte[])(null);
            }
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue74 = ((com.spire.presentation.packages.sprllc)(this)).spr_u203C_;
         com.spire.presentation.packages.sprmjb recoveredValue75 = (com.spire.presentation.packages.sprmjb)((java.lang.Object)(recoveredValue74));
         java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprmjb)(recoveredValue75)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprtzd recoveredValue77 = com.spire.presentation.packages.sprjkc.spr_u2522__u2022_((java.lang.String)(recoveredValue76));
         com.spire.presentation.packages.sprtzd recoveredValue78 = recoveredValue77;
         if (recoveredValue77 != null) {
            com.spire.presentation.packages.spruxd recoveredValue80 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprtzd)(recoveredValue78));
            com.spire.presentation.packages.spruxd recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprmra recoveredValue82 = ((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_;
            com.spire.presentation.packages.sproie recoveredValue94;
            joinrecoveredValue84: {
      if (recoveredValue82 == null) {
               com.spire.presentation.packages.sproie recoveredValue86 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue81));
               com.spire.presentation.packages.sproie recoveredValue87 = recoveredValue86;
               recoveredValue94 = (com.spire.presentation.packages.sproie)(recoveredValue87);
               break joinrecoveredValue84;
            } else {
               com.spire.presentation.packages.sproie recoveredValue91 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_)), (com.spire.presentation.packages.spra)(recoveredValue81));
               com.spire.presentation.packages.sproie recoveredValue92 = recoveredValue91;
               recoveredValue94 = (com.spire.presentation.packages.sproie)(recoveredValue92);
               break joinrecoveredValue84;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue99 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue81)))), (com.spire.presentation.packages.spra)(recoveredValue94));
               com.spire.presentation.packages.sprmke recoveredValue100 = recoveredValue99;
               java.lang.String recoveredValue101 = "DER";
               byte[] recoveredValue102 = ((com.spire.presentation.packages.sprmke)(recoveredValue99)).spr_u2339__u201C_((java.lang.String)(recoveredValue101));
               return (byte[])(recoveredValue102);
            } catch (java.io.IOException recoveredValue103) {
               return (byte[])(null);
            }
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue108 = new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmjb)(((com.spire.presentation.packages.sprmjb)((java.lang.Object)((((com.spire.presentation.packages.sprllc)(this)).spr_u203C_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprtzd recoveredValue109 = recoveredValue108;
            com.spire.presentation.packages.spruxd recoveredValue111 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprtzd)(recoveredValue109));
            com.spire.presentation.packages.spruxd recoveredValue112 = recoveredValue111;
            com.spire.presentation.packages.sprmra recoveredValue113 = ((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_;
            com.spire.presentation.packages.sproie recoveredValue125;
            joinrecoveredValue115: {
      if (recoveredValue113 == null) {
               com.spire.presentation.packages.sproie recoveredValue117 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue112));
               com.spire.presentation.packages.sproie recoveredValue118 = recoveredValue117;
               recoveredValue125 = (com.spire.presentation.packages.sproie)(recoveredValue118);
               break joinrecoveredValue115;
            } else {
               com.spire.presentation.packages.sproie recoveredValue122 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprllc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprllc)(this)).spr_u00B6_)), (com.spire.presentation.packages.spra)(recoveredValue112));
               com.spire.presentation.packages.sproie recoveredValue123 = recoveredValue122;
               recoveredValue125 = (com.spire.presentation.packages.sproie)(recoveredValue123);
               break joinrecoveredValue115;
            }
            }
            try {
               com.spire.presentation.packages.sprmke recoveredValue130 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)(recoveredValue112)))), (com.spire.presentation.packages.spra)(recoveredValue125));
               com.spire.presentation.packages.sprmke recoveredValue131 = recoveredValue130;
               java.lang.String recoveredValue132 = "DER";
               byte[] recoveredValue133 = ((com.spire.presentation.packages.sprmke)(recoveredValue130)).spr_u2339__u201C_((java.lang.String)(recoveredValue132));
               return (byte[])(recoveredValue133);
            } catch (java.io.IOException recoveredValue134) {
               return (byte[])(null);
            }
         }
      }
   }

   public sprllc(ECPrivateKey ecprivatekey, sprwc sprwc) {
      this.spr_u201C_ = ecprivatekey.getS();
      this.spr_u2020_ = ecprivatekey.getAlgorithm();
      this.spr_u203C_ = ecprivatekey.getParams();
      this.spr_u2018_ = sprwc;
   }

   private /* synthetic */ sprmra spr_u252D__u2022_(sprohc arg0) {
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
      com.spire.presentation.packages.spruxd recoveredValue2 = com.spire.presentation.packages.spruxd.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.spruxd recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = ((com.spire.presentation.packages.spruxd)(recoveredValue2)).spr_u258C__u21AE_();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = ((com.spire.presentation.packages.spruxd)(recoveredValue3)).spr_u2544__u21AE_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvva recoveredValue6 = ((com.spire.presentation.packages.spruxd)(recoveredValue3)).spr_u25D1_();
            com.spire.presentation.packages.sprfpd recoveredValue7 = com.spire.presentation.packages.sprfpd.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprfpd recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprpib recoveredValue9 = ((com.spire.presentation.packages.sprfpd)(recoveredValue7)).spr_u00AC__u203C_();
            byte[] recoveredValue10 = ((com.spire.presentation.packages.sprfpd)(recoveredValue8)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue11 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue9), (byte[])(recoveredValue10));
            java.security.spec.EllipticCurve recoveredValue12 = recoveredValue11;
            java.security.spec.ECParameterSpec recoveredValue25 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue12), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue8)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue8)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue8)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue8)).spr_u2507__u2046_()))).intValue())));
            this.spr_u203C_ = recoveredValue25;
            com.spire.presentation.packages.spra recoveredValue26 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue27 = recoveredValue26;
            boolean recoveredValue28 = (recoveredValue26 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue28 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproie recoveredValue29 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.sproie recoveredValue30 = recoveredValue29;
               java.math.BigInteger recoveredValue31 = ((com.spire.presentation.packages.sproie)(recoveredValue30)).spr_u2447_();
               this.spr_u201C_ = recoveredValue31;
               com.spire.presentation.packages.sprmra recoveredValue32 = ((com.spire.presentation.packages.sproie)(recoveredValue29)).spr_u2157_();
               this.spr_u00B6_ = recoveredValue32;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue33 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.sprooe recoveredValue34 = recoveredValue33;
               java.math.BigInteger recoveredValue35 = ((com.spire.presentation.packages.sprooe)(recoveredValue34)).spr_u2540_();
               this.spr_u201C_ = recoveredValue35;
               return;
            }
         } else {
            this.spr_u203C_ = null;
            com.spire.presentation.packages.spra recoveredValue36 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue37 = recoveredValue36;
            boolean recoveredValue38 = (recoveredValue36 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue38 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproie recoveredValue39 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue37));
               com.spire.presentation.packages.sproie recoveredValue40 = recoveredValue39;
               java.math.BigInteger recoveredValue41 = ((com.spire.presentation.packages.sproie)(recoveredValue40)).spr_u2447_();
               this.spr_u201C_ = recoveredValue41;
               com.spire.presentation.packages.sprmra recoveredValue42 = ((com.spire.presentation.packages.sproie)(recoveredValue39)).spr_u2157_();
               this.spr_u00B6_ = recoveredValue42;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue43 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue37));
               com.spire.presentation.packages.sprooe recoveredValue44 = recoveredValue43;
               java.math.BigInteger recoveredValue45 = ((com.spire.presentation.packages.sprooe)(recoveredValue44)).spr_u2540_();
               this.spr_u201C_ = recoveredValue45;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprvva recoveredValue46 = ((com.spire.presentation.packages.spruxd)(recoveredValue3)).spr_u25D1_();
         com.spire.presentation.packages.sprtzd recoveredValue47 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue46));
         com.spire.presentation.packages.sprtzd recoveredValue48 = recoveredValue47;
         com.spire.presentation.packages.sprfpd recoveredValue49 = com.spire.presentation.packages.sprjkc.spr_u2531__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue47));
         com.spire.presentation.packages.sprfpd recoveredValue50 = recoveredValue49;
         com.spire.presentation.packages.sprpib recoveredValue51 = ((com.spire.presentation.packages.sprfpd)(recoveredValue49)).spr_u00AC__u203C_();
         byte[] recoveredValue52 = ((com.spire.presentation.packages.sprfpd)(recoveredValue50)).spr_u222E__u2031_();
         java.security.spec.EllipticCurve recoveredValue53 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue51), (byte[])(recoveredValue52));
         java.security.spec.EllipticCurve recoveredValue54 = recoveredValue53;
         com.spire.presentation.packages.sprmjb recoveredValue67 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprjkc.spr_u2530__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue48)))), (java.security.spec.EllipticCurve)(recoveredValue54), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue50)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue50)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue50)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue50)).spr_u2507__u2046_())));
         this.spr_u203C_ = recoveredValue67;
         com.spire.presentation.packages.spra recoveredValue68 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
         com.spire.presentation.packages.spra recoveredValue69 = recoveredValue68;
         boolean recoveredValue70 = (recoveredValue68 instanceof com.spire.presentation.packages.sprooe);
         if ((recoveredValue70 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sproie recoveredValue71 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue69));
            com.spire.presentation.packages.sproie recoveredValue72 = recoveredValue71;
            java.math.BigInteger recoveredValue73 = ((com.spire.presentation.packages.sproie)(recoveredValue72)).spr_u2447_();
            this.spr_u201C_ = recoveredValue73;
            com.spire.presentation.packages.sprmra recoveredValue74 = ((com.spire.presentation.packages.sproie)(recoveredValue71)).spr_u2157_();
            this.spr_u00B6_ = recoveredValue74;
            return;
         } else {
            com.spire.presentation.packages.sprooe recoveredValue75 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue69));
            com.spire.presentation.packages.sprooe recoveredValue76 = recoveredValue75;
            java.math.BigInteger recoveredValue77 = ((com.spire.presentation.packages.sprooe)(recoveredValue76)).spr_u2540_();
            this.spr_u201C_ = recoveredValue77;
            return;
         }
      }
   }
}
