package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprab;
import com.spire.presentation.packages.sprbde;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprdmb;
import com.spire.presentation.packages.spreed;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprhqb;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprji;
import com.spire.presentation.packages.sprjkc;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprmke;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprooc;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprrvy;
import com.spire.presentation.packages.sprste;
import com.spire.presentation.packages.sprtk;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.spruxd;
import com.spire.presentation.packages.sprveda;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwb;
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

public class sprmrb implements ECPrivateKey, sprab, sprwb, sprxb {
   private boolean spr_u2018_;
   private sprmra spr_u2020_;
   private String spr_u2026_ = "EC";
   private BigInteger spr_u203C_;
   private ECParameterSpec spr_u201D_;
   private sprooc spr_u2031_ = new sprooc();

   @Override
   public String getFormat() {
      return sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("BYQA1*");
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2031_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   public sprmrb(String s, spreed spreed) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u201D_ = null;
   }

   public sprmrb(ECPrivateKey ecprivatekey) {
      this.spr_u203C_ = ecprivatekey.getS();
      this.spr_u2026_ = ecprivatekey.getAlgorithm();
      this.spr_u201D_ = ecprivatekey.getParams();
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2026_;
   }

   public sprmrb(String s, spreed spreed, sprdmb sprdmb, ECParameterSpec ecparameterspec) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2026_ = s;
      this.spr_u203C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprmrb sprmrb;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprmrb = this;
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
         sprmrb = this;
         this.spr_u201D_ = ecparameterspec;
      }

      sprmrb.spr_u2020_ = this.spr_u2121__u2030_/* $VF was: spr℡‰ */(sprdmb);
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u201D_;
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2031_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u201D_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u201D_, this.spr_u2018_) : sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2018_ = !sprveda.spr_u2156__u201C_/* $VF was: spr⅖“ */("r.d/j0u%t3b$").equalsIgnoreCase(s);
   }

   public sprmrb(String s, sprmrb sprmrb) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = sprmrb.spr_u203C_;
      this.spr_u201D_ = sprmrb.spr_u201D_;
      this.spr_u2018_ = sprmrb.spr_u2018_;
      this.spr_u2031_ = sprmrb.spr_u2031_;
      this.spr_u2020_ = sprmrb.spr_u2020_;
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u201D_, this.spr_u2018_);
   }

   @Override
   public BigInteger getS() {
      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("~{|w<awbs`sf}`"));
      stringbuffer.append(sprveda.spr_u2156__u201C_/* $VF was: spr⅖“ */("b#\u00070U\tQ\u0001S\u0005\u0007+B\u0019")).append(s);
      stringbuffer.append(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("2222222222222A(2")).append(this.spr_u203C_.toString(16)).append(s);
      return stringbuffer.toString();
   }

   public sprmrb(String s, sprhqb sprhqb) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = sprhqb.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      if (sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u201D_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         this.spr_u201D_ = null;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public byte[] getEncoded() {
      java.security.spec.ECParameterSpec recoveredValue0 = ((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprmjb);
      com.spire.presentation.packages.spruxd recoveredValue52;
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue3 = ((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_;
         if (recoveredValue3 != null) {
            java.security.spec.ECParameterSpec recoveredValue4 = ((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_;
            java.security.spec.EllipticCurve recoveredValue5 = ((java.security.spec.ECParameterSpec)(recoveredValue4)).getCurve();
            com.spire.presentation.packages.sprpib recoveredValue6 = com.spire.presentation.packages.sprijc.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue5));
            com.spire.presentation.packages.sprpib recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprfpd recoveredValue22 = new com.spire.presentation.packages.sprfpd((com.spire.presentation.packages.sprpib)(recoveredValue7), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprijc.spr_u2520__u2022_((com.spire.presentation.packages.sprpib)(recoveredValue7), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_))).getGenerator())), (boolean)((((com.spire.presentation.packages.sprmrb)(this)).spr_u2018_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_))).getCurve()))).getSeed())));
            com.spire.presentation.packages.sprfpd recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.spruxd recoveredValue25 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprfpd)(recoveredValue23));
            com.spire.presentation.packages.spruxd recoveredValue26 = recoveredValue25;
            recoveredValue52 = (com.spire.presentation.packages.spruxd)(recoveredValue26);
            break joinrecoveredValue2;
         } else {
            com.spire.presentation.packages.spruxd recoveredValue30 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprvva)((com.spire.presentation.packages.sprume.spr_u201D_)));
            com.spire.presentation.packages.spruxd recoveredValue31 = recoveredValue30;
            recoveredValue52 = (com.spire.presentation.packages.spruxd)(recoveredValue31);
            break joinrecoveredValue2;
         }
      } else {
         java.security.spec.ECParameterSpec recoveredValue33 = ((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_;
         com.spire.presentation.packages.sprmjb recoveredValue34 = (com.spire.presentation.packages.sprmjb)((java.lang.Object)(recoveredValue33));
         java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprmjb)(recoveredValue34)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprtzd recoveredValue36 = com.spire.presentation.packages.sprjkc.spr_u2522__u2022_((java.lang.String)(recoveredValue35));
         com.spire.presentation.packages.sprtzd recoveredValue37 = recoveredValue36;
         com.spire.presentation.packages.sprtzd recoveredValue47;
         joinrecoveredValue38: {
   if (recoveredValue36 != null) {
            recoveredValue47 = (com.spire.presentation.packages.sprtzd)(recoveredValue37);
            break joinrecoveredValue38;
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue44 = new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmjb)(((com.spire.presentation.packages.sprmjb)((java.lang.Object)((((com.spire.presentation.packages.sprmrb)(this)).spr_u201D_)))))).spr_u232D__uFEFF__u2014_())));
            com.spire.presentation.packages.sprtzd recoveredValue45 = recoveredValue44;
            recoveredValue47 = (com.spire.presentation.packages.sprtzd)(recoveredValue45);
            break joinrecoveredValue38;
         }
         }
         com.spire.presentation.packages.spruxd recoveredValue49 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprtzd)(recoveredValue47));
         com.spire.presentation.packages.spruxd recoveredValue50 = recoveredValue49;
         recoveredValue52 = (com.spire.presentation.packages.spruxd)(recoveredValue50);
         break joinrecoveredValue2;
      }
      }
      com.spire.presentation.packages.sprmra recoveredValue53 = ((com.spire.presentation.packages.sprmrb)(this)).spr_u2020_;
      com.spire.presentation.packages.sprbde recoveredValue65;
      joinrecoveredValue55: {
if (recoveredValue53 == null) {
         com.spire.presentation.packages.sprbde recoveredValue57 = new com.spire.presentation.packages.sprbde((java.math.BigInteger)((((com.spire.presentation.packages.sprmrb)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue52));
         com.spire.presentation.packages.sprbde recoveredValue58 = recoveredValue57;
         recoveredValue65 = (com.spire.presentation.packages.sprbde)(recoveredValue58);
         break joinrecoveredValue55;
      } else {
         com.spire.presentation.packages.sprbde recoveredValue62 = new com.spire.presentation.packages.sprbde((java.math.BigInteger)((((com.spire.presentation.packages.sprmrb)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprmrb)(this)).spr_u2020_)), (com.spire.presentation.packages.spra)(recoveredValue52));
         com.spire.presentation.packages.sprbde recoveredValue63 = recoveredValue62;
         recoveredValue65 = (com.spire.presentation.packages.sprbde)(recoveredValue63);
         break joinrecoveredValue55;
      }
      }
      try {
         java.lang.String recoveredValue66 = ((com.spire.presentation.packages.sprmrb)(this)).spr_u2026_;
         java.lang.String recoveredValue67 = "ECGOST3410";
         boolean recoveredValue68 = ((java.lang.String)(recoveredValue66)).equals((java.lang.Object)(recoveredValue67));
         com.spire.presentation.packages.sprmke recoveredValue87;
         com.spire.presentation.packages.sprmke recoveredValue88;
         joinrecoveredValue70: {
   if ((recoveredValue68 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprmke recoveredValue76 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue52)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprbde)(recoveredValue65)).spr_u201C_())));
            com.spire.presentation.packages.sprmke recoveredValue77 = recoveredValue76;
            recoveredValue87 = (com.spire.presentation.packages.sprmke)(recoveredValue77);
   recoveredValue88 = (com.spire.presentation.packages.sprmke)(recoveredValue76);
            break joinrecoveredValue70;
         } else {
            com.spire.presentation.packages.sprmke recoveredValue84 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprji.spr_u2031_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue52)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprbde)(recoveredValue65)).spr_u201C_())));
            com.spire.presentation.packages.sprmke recoveredValue85 = recoveredValue84;
            recoveredValue87 = (com.spire.presentation.packages.sprmke)(recoveredValue85);
   recoveredValue88 = (com.spire.presentation.packages.sprmke)(recoveredValue84);
            break joinrecoveredValue70;
         }
         }
         java.lang.String recoveredValue89 = "DER";
         byte[] recoveredValue90 = ((com.spire.presentation.packages.sprmke)(recoveredValue88)).spr_u2339__u201C_((java.lang.String)(recoveredValue89));
         return (byte[])(recoveredValue90);
      } catch (java.io.IOException recoveredValue91) {
         return (byte[])(null);
      }
   }

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u203C_;
   }

   public sprmrb(String s, ECPrivateKeySpec ecprivatekeyspec) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = ecprivatekeyspec.getS();
      this.spr_u201D_ = ecprivatekeyspec.getParams();
   }

   public sprmrb(String s, spreed spreed, sprdmb sprdmb, sprlpb sprlpb) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2026_ = s;
      this.spr_u203C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprmrb sprmrb;
      if (sprlpb == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprmrb = this;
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
         sprmrb = this;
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

      sprmrb.spr_u2020_ = this.spr_u2121__u2030_/* $VF was: spr℡‰ */(sprdmb);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2031_.spr_u2109_/* $VF was: spr℉ */();
   }

   public sprmrb() {
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprmrb(sprmke sprmke) throws IOException {
      this.spr_u21A1__u2030_/* $VF was: spr↡‰ */(sprmke);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprmrb)) {
         return false;
      }

      sprmrb sprmrb = (sprmrb)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprmrb.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprmrb.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   private /* synthetic */ sprmra spr_u2121__u2030_(sprdmb arg0) {
        try {
            sprdce sprdce2 = sprdce.spr_u2531__u201C_((Object)sprvva.spr_u25D1__u2019_((byte[])arg0.getEncoded()));
            return sprdce2.spr_u2153__u21A0_();
        }
        catch (IOException iOException) {
            return null;
        }
    }

   private void spr_u21A1__u2030_(com.spire.presentation.packages.sprmke arg0) throws java.io.IOException {
      com.spire.presentation.packages.spruxd recoveredValue4 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprvva)(((com.spire.presentation.packages.sprvva)((((com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprmke)(arg0)).spr_u25D1__u21C7_()))).spr_u25D1_())))));
      com.spire.presentation.packages.spruxd recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((com.spire.presentation.packages.spruxd)(recoveredValue4)).spr_u258C__u21AE_();
      if ((recoveredValue6 ? 1 : 0) == 0) {
         boolean recoveredValue7 = ((com.spire.presentation.packages.spruxd)(recoveredValue5)).spr_u2544__u21AE_();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvva recoveredValue8 = ((com.spire.presentation.packages.spruxd)(recoveredValue5)).spr_u25D1_();
            com.spire.presentation.packages.sprfpd recoveredValue9 = com.spire.presentation.packages.sprfpd.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprfpd recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprpib recoveredValue11 = ((com.spire.presentation.packages.sprfpd)(recoveredValue9)).spr_u00AC__u203C_();
            byte[] recoveredValue12 = ((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue13 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue11), (byte[])(recoveredValue12));
            java.security.spec.EllipticCurve recoveredValue14 = recoveredValue13;
            java.security.spec.ECParameterSpec recoveredValue27 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue14), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue10)).spr_u2507__u2046_()))).intValue())));
            this.spr_u201D_ = recoveredValue27;
            com.spire.presentation.packages.spra recoveredValue28 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue29 = recoveredValue28;
            boolean recoveredValue30 = (recoveredValue28 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue30 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprbde recoveredValue33 = new com.spire.presentation.packages.sprbde((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)(recoveredValue29))));
               com.spire.presentation.packages.sprbde recoveredValue34 = recoveredValue33;
               java.math.BigInteger recoveredValue35 = ((com.spire.presentation.packages.sprbde)(recoveredValue34)).spr_u2447_();
               this.spr_u203C_ = recoveredValue35;
               com.spire.presentation.packages.sprmra recoveredValue36 = ((com.spire.presentation.packages.sprbde)(recoveredValue33)).spr_u2157_();
               this.spr_u2020_ = recoveredValue36;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue37 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue29));
               com.spire.presentation.packages.sprooe recoveredValue38 = recoveredValue37;
               java.math.BigInteger recoveredValue39 = ((com.spire.presentation.packages.sprooe)(recoveredValue38)).spr_u2540_();
               this.spr_u203C_ = recoveredValue39;
               return;
            }
         } else {
            this.spr_u201D_ = null;
            com.spire.presentation.packages.spra recoveredValue40 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue41 = recoveredValue40;
            boolean recoveredValue42 = (recoveredValue40 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue42 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprbde recoveredValue45 = new com.spire.presentation.packages.sprbde((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)(recoveredValue41))));
               com.spire.presentation.packages.sprbde recoveredValue46 = recoveredValue45;
               java.math.BigInteger recoveredValue47 = ((com.spire.presentation.packages.sprbde)(recoveredValue46)).spr_u2447_();
               this.spr_u203C_ = recoveredValue47;
               com.spire.presentation.packages.sprmra recoveredValue48 = ((com.spire.presentation.packages.sprbde)(recoveredValue45)).spr_u2157_();
               this.spr_u2020_ = recoveredValue48;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue49 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue41));
               com.spire.presentation.packages.sprooe recoveredValue50 = recoveredValue49;
               java.math.BigInteger recoveredValue51 = ((com.spire.presentation.packages.sprooe)(recoveredValue50)).spr_u2540_();
               this.spr_u203C_ = recoveredValue51;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprvva recoveredValue52 = ((com.spire.presentation.packages.spruxd)(recoveredValue5)).spr_u25D1_();
         com.spire.presentation.packages.sprtzd recoveredValue53 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue52));
         com.spire.presentation.packages.sprtzd recoveredValue54 = recoveredValue53;
         com.spire.presentation.packages.sprfpd recoveredValue55 = com.spire.presentation.packages.sprjkc.spr_u2531__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue53));
         com.spire.presentation.packages.sprfpd recoveredValue56 = recoveredValue55;
         if (recoveredValue55 != null) {
            com.spire.presentation.packages.sprpib recoveredValue57 = ((com.spire.presentation.packages.sprfpd)(recoveredValue56)).spr_u00AC__u203C_();
            byte[] recoveredValue58 = ((com.spire.presentation.packages.sprfpd)(recoveredValue56)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue59 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue57), (byte[])(recoveredValue58));
            java.security.spec.EllipticCurve recoveredValue60 = recoveredValue59;
            com.spire.presentation.packages.sprmjb recoveredValue73 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprjkc.spr_u2530__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue54)))), (java.security.spec.EllipticCurve)(recoveredValue60), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue56)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue56)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue56)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue56)).spr_u2507__u2046_())));
            this.spr_u201D_ = recoveredValue73;
            com.spire.presentation.packages.spra recoveredValue74 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue75 = recoveredValue74;
            boolean recoveredValue76 = (recoveredValue74 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue76 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprbde recoveredValue79 = new com.spire.presentation.packages.sprbde((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)(recoveredValue75))));
               com.spire.presentation.packages.sprbde recoveredValue80 = recoveredValue79;
               java.math.BigInteger recoveredValue81 = ((com.spire.presentation.packages.sprbde)(recoveredValue80)).spr_u2447_();
               this.spr_u203C_ = recoveredValue81;
               com.spire.presentation.packages.sprmra recoveredValue82 = ((com.spire.presentation.packages.sprbde)(recoveredValue79)).spr_u2157_();
               this.spr_u2020_ = recoveredValue82;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue83 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue75));
               com.spire.presentation.packages.sprooe recoveredValue84 = recoveredValue83;
               java.math.BigInteger recoveredValue85 = ((com.spire.presentation.packages.sprooe)(recoveredValue84)).spr_u2540_();
               this.spr_u203C_ = recoveredValue85;
               return;
            }
         } else {
            com.spire.presentation.packages.sprqid recoveredValue86 = com.spire.presentation.packages.sprste.spr_u2046__u06E9_((com.spire.presentation.packages.sprtzd)(recoveredValue54));
            com.spire.presentation.packages.sprqid recoveredValue87 = recoveredValue86;
            com.spire.presentation.packages.sprpib recoveredValue88 = ((com.spire.presentation.packages.sprqid)(recoveredValue86)).spr_u00AC__u203C_();
            byte[] recoveredValue89 = ((com.spire.presentation.packages.sprqid)(recoveredValue87)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue90 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue88), (byte[])(recoveredValue89));
            java.security.spec.EllipticCurve recoveredValue91 = recoveredValue90;
            com.spire.presentation.packages.sprmjb recoveredValue104 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)(recoveredValue54)))), (java.security.spec.EllipticCurve)(recoveredValue91), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue87)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue87)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue87)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue87)).spr_u2507__u2046_())));
            this.spr_u201D_ = recoveredValue104;
            com.spire.presentation.packages.spra recoveredValue105 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue106 = recoveredValue105;
            boolean recoveredValue107 = (recoveredValue105 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue107 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprbde recoveredValue110 = new com.spire.presentation.packages.sprbde((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)(recoveredValue106))));
               com.spire.presentation.packages.sprbde recoveredValue111 = recoveredValue110;
               java.math.BigInteger recoveredValue112 = ((com.spire.presentation.packages.sprbde)(recoveredValue111)).spr_u2447_();
               this.spr_u203C_ = recoveredValue112;
               com.spire.presentation.packages.sprmra recoveredValue113 = ((com.spire.presentation.packages.sprbde)(recoveredValue110)).spr_u2157_();
               this.spr_u2020_ = recoveredValue113;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue114 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue106));
               com.spire.presentation.packages.sprooe recoveredValue115 = recoveredValue114;
               java.math.BigInteger recoveredValue116 = ((com.spire.presentation.packages.sprooe)(recoveredValue115)).spr_u2540_();
               this.spr_u203C_ = recoveredValue116;
               return;
            }
         }
      }
   }
}
