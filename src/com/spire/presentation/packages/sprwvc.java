package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprab;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprccd;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.spreed;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprhqb;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjk;
import com.spire.presentation.packages.sprjkc;
import com.spire.presentation.packages.sprldz;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprmke;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sproie;
import com.spire.presentation.packages.sprooc;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprsno;
import com.spire.presentation.packages.sprtk;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.spruxd;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwb;
import com.spire.presentation.packages.sprxb;
import com.spire.presentation.packages.sprxie;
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

public class sprwvc implements ECPrivateKey, sprab, sprwb, sprxb {
   private transient BigInteger spr_u201C_;
   private boolean spr_u2018_;
   private String spr_u2020_ = "DSTU4145";
   public static final long spr_u2026_ = 7245981689601667138L;
   private transient ECParameterSpec spr_u203C_;
   private transient sprooc spr_u201D_ = new sprooc();
   private transient sprmra spr_u2031_;

   @Override
   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public String getFormat() {
      return sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("zyia\t\n");
   }

   @Override
   public int hashCode() {
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u203C_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u2018_) : sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   public sprwvc(sprwvc sprwvc) {
      this.spr_u201C_ = sprwvc.spr_u201C_;
      this.spr_u203C_ = sprwvc.spr_u203C_;
      this.spr_u2018_ = sprwvc.spr_u2018_;
      this.spr_u201D_ = sprwvc.spr_u201D_;
      this.spr_u2031_ = sprwvc.spr_u2031_;
   }

   public sprwvc() {
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2018_ = !sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0001\u0010\u0000\u001e\u001f\u0001\n\u0000\u001c\u0016\u000b").equalsIgnoreCase(s);
   }

   public sprwvc(String s, spreed spreed, sprccd sprccd, sprlpb sprlpb) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2020_ = s;
      this.spr_u201C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprwvc sprwvc;
      if (sprlpb == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprwvc = this;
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
         sprwvc = this;
         this.spr_u203C_ = new ECParameterSpec(
            ellipticcurve1,
            new ECPoint(
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
               sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
            ),
            sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprlpb.spr_u2507__u2046_/* $VF was: spr┇⁆ */().intValue()
         );
      }

      sprwvc.spr_u2031_ = this.spr_u21C7__u2022_/* $VF was: spr⇇• */(sprccd);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("F[DW\u0004AOBK@KFE@"));
      stringbuffer.append(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\fs\u001f!&%.'*s\u000466")).append(s);
      stringbuffer.append(sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0012\n\u0012\n\u0012\n\u0012\n\u0012\n\u0012\na\u0010\u0012"))
         .append(this.spr_u201C_.toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprwvc)) {
         return false;
      }

      sprwvc sprwvc = (sprwvc)object;
      return this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(sprwvc.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprwvc.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u201D_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public BigInteger getS() {
      return this.spr_u201C_;
   }

   public sprwvc(ECPrivateKey ecprivatekey) {
      this.spr_u201C_ = ecprivatekey.getS();
      this.spr_u2020_ = ecprivatekey.getAlgorithm();
      this.spr_u203C_ = ecprivatekey.getParams();
   }

   public sprwvc(ECPrivateKeySpec ecprivatekeyspec) {
      this.spr_u201C_ = ecprivatekeyspec.getS();
      this.spr_u203C_ = ecprivatekeyspec.getParams();
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u2018_);
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u201D_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2020_;
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u203C_;
   }

   public sprwvc(sprhqb sprhqb) {
      this.spr_u201C_ = sprhqb.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      if (sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u203C_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprhqb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         this.spr_u203C_ = null;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public byte[] getEncoded() {
      java.security.spec.ECParameterSpec recoveredValue0 = ((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprmjb);
      com.spire.presentation.packages.spruxd recoveredValue52;
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         java.security.spec.ECParameterSpec recoveredValue3 = ((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_;
         if (recoveredValue3 != null) {
            java.security.spec.ECParameterSpec recoveredValue4 = ((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_;
            java.security.spec.EllipticCurve recoveredValue5 = ((java.security.spec.ECParameterSpec)(recoveredValue4)).getCurve();
            com.spire.presentation.packages.sprpib recoveredValue6 = com.spire.presentation.packages.sprijc.spr_u25A1__u2031_((java.security.spec.EllipticCurve)(recoveredValue5));
            com.spire.presentation.packages.sprpib recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprfpd recoveredValue22 = new com.spire.presentation.packages.sprfpd((com.spire.presentation.packages.sprpib)(recoveredValue7), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprijc.spr_u2520__u2022_((com.spire.presentation.packages.sprpib)(recoveredValue7), (java.security.spec.ECPoint)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_))).getGenerator())), (boolean)((((com.spire.presentation.packages.sprwvc)(this)).spr_u2018_))))), (java.math.BigInteger)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_))).getOrder())), (java.math.BigInteger)((java.math.BigInteger.valueOf((long)(((long)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_))).getCofactor()))))))), (byte[])((((java.security.spec.EllipticCurve)((((java.security.spec.ECParameterSpec)((((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_))).getCurve()))).getSeed())));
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
         java.security.spec.ECParameterSpec recoveredValue33 = ((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_;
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
            com.spire.presentation.packages.sprtzd recoveredValue44 = new com.spire.presentation.packages.sprtzd((java.lang.String)((((com.spire.presentation.packages.sprmjb)(((com.spire.presentation.packages.sprmjb)((java.lang.Object)((((com.spire.presentation.packages.sprwvc)(this)).spr_u203C_)))))).spr_u232D__uFEFF__u2014_())));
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
      com.spire.presentation.packages.sprmra recoveredValue53 = ((com.spire.presentation.packages.sprwvc)(this)).spr_u2031_;
      com.spire.presentation.packages.sproie recoveredValue65;
      joinrecoveredValue55: {
if (recoveredValue53 == null) {
         com.spire.presentation.packages.sproie recoveredValue57 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprwvc)(this)).getS())), (com.spire.presentation.packages.spra)(recoveredValue52));
         com.spire.presentation.packages.sproie recoveredValue58 = recoveredValue57;
         recoveredValue65 = (com.spire.presentation.packages.sproie)(recoveredValue58);
         break joinrecoveredValue55;
      } else {
         com.spire.presentation.packages.sproie recoveredValue62 = new com.spire.presentation.packages.sproie((java.math.BigInteger)((((com.spire.presentation.packages.sprwvc)(this)).getS())), (com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprwvc)(this)).spr_u2031_)), (com.spire.presentation.packages.spra)(recoveredValue52));
         com.spire.presentation.packages.sproie recoveredValue63 = recoveredValue62;
         recoveredValue65 = (com.spire.presentation.packages.sproie)(recoveredValue63);
         break joinrecoveredValue55;
      }
      }
      try {
         java.lang.String recoveredValue66 = ((com.spire.presentation.packages.sprwvc)(this)).spr_u2020_;
         java.lang.String recoveredValue67 = "DSTU4145";
         boolean recoveredValue68 = ((java.lang.String)(recoveredValue66)).equals((java.lang.Object)(recoveredValue67));
         com.spire.presentation.packages.sprmke recoveredValue87;
         com.spire.presentation.packages.sprmke recoveredValue88;
         joinrecoveredValue70: {
   if ((recoveredValue68 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprmke recoveredValue76 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprtk.spr_u00A7_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue52)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sproie)(recoveredValue65)).spr_u201C_())));
            com.spire.presentation.packages.sprmke recoveredValue77 = recoveredValue76;
            recoveredValue87 = (com.spire.presentation.packages.sprmke)(recoveredValue77);
   recoveredValue88 = (com.spire.presentation.packages.sprmke)(recoveredValue76);
            break joinrecoveredValue70;
         } else {
            com.spire.presentation.packages.sprmke recoveredValue84 = new com.spire.presentation.packages.sprmke((com.spire.presentation.packages.sprije)((new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprjk.spr_u2031_)), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.spruxd)(recoveredValue52)).spr_u201C_()))))), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sproie)(recoveredValue65)).spr_u201C_())));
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

   public sprwvc(sprmke sprmke) throws IOException {
      this.spr_u21A1__u2030_/* $VF was: spr↡‰ */(sprmke);
   }

   public sprwvc(String s, spreed spreed, sprccd sprccd, ECParameterSpec ecparameterspec) {
      sprqid sprqid = spreed.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2020_ = s;
      this.spr_u201C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      sprwvc sprwvc;
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         sprwvc = this;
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
         sprwvc = this;
         this.spr_u203C_ = ecparameterspec;
      }

      sprwvc.spr_u2031_ = this.spr_u21C7__u2022_/* $VF was: spr⇇• */(sprccd);
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u201D_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   public sprwvc(String s, spreed spreed) {
      this.spr_u2020_ = s;
      this.spr_u201C_ = spreed.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      this.spr_u203C_ = null;
   }

   private /* synthetic */ sprmra spr_u21C7__u2022_(sprccd arg0) {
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
            this.spr_u203C_ = recoveredValue27;
            com.spire.presentation.packages.spra recoveredValue28 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue29 = recoveredValue28;
            boolean recoveredValue30 = (recoveredValue28 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue30 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproie recoveredValue31 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue29));
               com.spire.presentation.packages.sproie recoveredValue32 = recoveredValue31;
               java.math.BigInteger recoveredValue33 = ((com.spire.presentation.packages.sproie)(recoveredValue32)).spr_u2447_();
               this.spr_u201C_ = recoveredValue33;
               com.spire.presentation.packages.sprmra recoveredValue34 = ((com.spire.presentation.packages.sproie)(recoveredValue31)).spr_u2157_();
               this.spr_u2031_ = recoveredValue34;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue35 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue29));
               com.spire.presentation.packages.sprooe recoveredValue36 = recoveredValue35;
               java.math.BigInteger recoveredValue37 = ((com.spire.presentation.packages.sprooe)(recoveredValue36)).spr_u2540_();
               this.spr_u201C_ = recoveredValue37;
               return;
            }
         } else {
            this.spr_u203C_ = null;
            com.spire.presentation.packages.spra recoveredValue38 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue39 = recoveredValue38;
            boolean recoveredValue40 = (recoveredValue38 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue40 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproie recoveredValue41 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue39));
               com.spire.presentation.packages.sproie recoveredValue42 = recoveredValue41;
               java.math.BigInteger recoveredValue43 = ((com.spire.presentation.packages.sproie)(recoveredValue42)).spr_u2447_();
               this.spr_u201C_ = recoveredValue43;
               com.spire.presentation.packages.sprmra recoveredValue44 = ((com.spire.presentation.packages.sproie)(recoveredValue41)).spr_u2157_();
               this.spr_u2031_ = recoveredValue44;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue45 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue39));
               com.spire.presentation.packages.sprooe recoveredValue46 = recoveredValue45;
               java.math.BigInteger recoveredValue47 = ((com.spire.presentation.packages.sprooe)(recoveredValue46)).spr_u2540_();
               this.spr_u201C_ = recoveredValue47;
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprvva recoveredValue48 = ((com.spire.presentation.packages.spruxd)(recoveredValue5)).spr_u25D1_();
         com.spire.presentation.packages.sprtzd recoveredValue49 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue48));
         com.spire.presentation.packages.sprtzd recoveredValue50 = recoveredValue49;
         com.spire.presentation.packages.sprfpd recoveredValue51 = com.spire.presentation.packages.sprjkc.spr_u2531__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue49));
         com.spire.presentation.packages.sprfpd recoveredValue52 = recoveredValue51;
         if (recoveredValue51 != null) {
            com.spire.presentation.packages.sprpib recoveredValue53 = ((com.spire.presentation.packages.sprfpd)(recoveredValue52)).spr_u00AC__u203C_();
            byte[] recoveredValue54 = ((com.spire.presentation.packages.sprfpd)(recoveredValue52)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue55 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue53), (byte[])(recoveredValue54));
            java.security.spec.EllipticCurve recoveredValue56 = recoveredValue55;
            com.spire.presentation.packages.sprmjb recoveredValue69 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprjkc.spr_u2530__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue50)))), (java.security.spec.EllipticCurve)(recoveredValue56), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue52)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue52)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue52)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue52)).spr_u2507__u2046_())));
            this.spr_u203C_ = recoveredValue69;
            com.spire.presentation.packages.spra recoveredValue70 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue71 = recoveredValue70;
            boolean recoveredValue72 = (recoveredValue70 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue72 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproie recoveredValue73 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue71));
               com.spire.presentation.packages.sproie recoveredValue74 = recoveredValue73;
               java.math.BigInteger recoveredValue75 = ((com.spire.presentation.packages.sproie)(recoveredValue74)).spr_u2447_();
               this.spr_u201C_ = recoveredValue75;
               com.spire.presentation.packages.sprmra recoveredValue76 = ((com.spire.presentation.packages.sproie)(recoveredValue73)).spr_u2157_();
               this.spr_u2031_ = recoveredValue76;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue77 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue71));
               com.spire.presentation.packages.sprooe recoveredValue78 = recoveredValue77;
               java.math.BigInteger recoveredValue79 = ((com.spire.presentation.packages.sprooe)(recoveredValue78)).spr_u2540_();
               this.spr_u201C_ = recoveredValue79;
               return;
            }
         } else {
            com.spire.presentation.packages.sprqid recoveredValue80 = com.spire.presentation.packages.sprxie.spr_u2046__u06E9_((com.spire.presentation.packages.sprtzd)(recoveredValue50));
            com.spire.presentation.packages.sprqid recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprpib recoveredValue82 = ((com.spire.presentation.packages.sprqid)(recoveredValue80)).spr_u00AC__u203C_();
            byte[] recoveredValue83 = ((com.spire.presentation.packages.sprqid)(recoveredValue81)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue84 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue82), (byte[])(recoveredValue83));
            java.security.spec.EllipticCurve recoveredValue85 = recoveredValue84;
            com.spire.presentation.packages.sprmjb recoveredValue98 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)(recoveredValue50)).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue85), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue81)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue81)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue81)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue81)).spr_u2507__u2046_())));
            this.spr_u203C_ = recoveredValue98;
            com.spire.presentation.packages.spra recoveredValue99 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2518__u21C7_();
            com.spire.presentation.packages.spra recoveredValue100 = recoveredValue99;
            boolean recoveredValue101 = (recoveredValue99 instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue101 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproie recoveredValue102 = com.spire.presentation.packages.sproie.spr_u2531__u201C_((java.lang.Object)(recoveredValue100));
               com.spire.presentation.packages.sproie recoveredValue103 = recoveredValue102;
               java.math.BigInteger recoveredValue104 = ((com.spire.presentation.packages.sproie)(recoveredValue103)).spr_u2447_();
               this.spr_u201C_ = recoveredValue104;
               com.spire.presentation.packages.sprmra recoveredValue105 = ((com.spire.presentation.packages.sproie)(recoveredValue102)).spr_u2157_();
               this.spr_u2031_ = recoveredValue105;
               return;
            } else {
               com.spire.presentation.packages.sprooe recoveredValue106 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue100));
               com.spire.presentation.packages.sprooe recoveredValue107 = recoveredValue106;
               java.math.BigInteger recoveredValue108 = ((com.spire.presentation.packages.sprooe)(recoveredValue107)).spr_u2540_();
               this.spr_u201C_ = recoveredValue108;
               return;
            }
         }
      }
   }
}
