package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprdqc;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprgge;
import com.spire.presentation.packages.sprhee;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjk;
import com.spire.presentation.packages.sprkkb;
import com.spire.presentation.packages.sprktb;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprlsb;
import com.spire.presentation.packages.sprlzz;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprpon;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprrge;
import com.spire.presentation.packages.sprrlb;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruxd;
import com.spire.presentation.packages.sprvb;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwmd;
import com.spire.presentation.packages.sprxb;
import com.spire.presentation.packages.sprxie;
import com.spire.presentation.packages.sprxue;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;

public class sprccd implements ECPublicKey, sprvb, sprxb {
   private boolean spr_u2018_;
   private transient sprrlb spr_u2020_;
   private transient sprhee spr_u2026_;
   private transient ECParameterSpec spr_u203C_;
   public static final long spr_u201D_ = 7026240464295649314L;
   private String spr_u2031_ = "DSTU4145";

   public sprccd(ECPublicKeySpec ecpublickeyspec) {
      this.spr_u203C_ = ecpublickeyspec.getParams();
      this.spr_u2020_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u203C_, ecpublickeyspec.getW(), false);
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2018_ = !sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("uJcKmTrAsWe@").equalsIgnoreCase(s);
   }

   public sprccd(ECPublicKey ecpublickey) {
      this.spr_u2031_ = ecpublickey.getAlgorithm();
      this.spr_u203C_ = ecpublickey.getParams();
      this.spr_u2020_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u203C_, ecpublickey.getW(), false);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprccd)) {
         return false;
      }

      sprccd sprccd = (sprccd)object;
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().spr_u322C__u20DD__u203C_/* $VF was: spr㈬⃝‼ */(sprccd.spr_u2020__u2030_/* $VF was: spr†‰ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprccd.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprccd(sprkkb sprkkb) {
      this.spr_u2020_ = sprkkb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u203C_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         if (this.spr_u2020_.spr_u00AC__u203C_/* $VF was: spr¬‼ */() == null) {
            this.spr_u2020_ = sprbrb.spr_u00A9_
               .spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()
               .spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2595__u203B_/* $VF was: spr▕※ */(
                  this.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               );
         }

         this.spr_u203C_ = null;
      }
   }

   @Override
   public sprrlb spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_ == null ? this.spr_u2020_.spr_u2511__u203C_/* $VF was: spr┑‼ */() : this.spr_u2020_;
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("LmNa\u000ewEtAvApOv"));
      stringbuffer.append(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("OJ*Y\u007fkf`i)Als")).append(s);
      stringbuffer.append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0000$\u0000$\u0000$\u0000$\u0000$\u0000\\\u001a$"))
         .append(this.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      stringbuffer.append(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("*)*)*)*)*)*)S3*"))
         .append(this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   @Override
   public String getFormat() {
      return sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u000e1\u0010=");
   }

   public byte[] spr_u2528__u2030_/* $VF was: spr┨‰ */() {
      return null != this.spr_u2026_ ? this.spr_u2026_.spr_u250D__u21C6_/* $VF was: spr┍⇆ */() : sprhee.spr_u2516__u21C7_/* $VF was: spr┖⇇ */();
   }

   public sprccd(sprccd sprccd) {
      this.spr_u2020_ = sprccd.spr_u2020_;
      this.spr_u203C_ = sprccd.spr_u203C_;
      this.spr_u2018_ = sprccd.spr_u2018_;
      this.spr_u2026_ = sprccd.spr_u2026_;
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u203C_;
   }

   public sprccd(String s, sprwmd sprwmd) {
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u203C_ = null;
   }

   @Override
   public byte[] getEncoded() {
      sprkra sprkra;
      sprccd sprccd;
      if (this.spr_u2026_ != null) {
         sprccd = this;
         sprkra = this.spr_u2026_;
      } else if (this.spr_u203C_ instanceof sprmjb) {
         sprkra = new sprhee(new sprtzd(((sprmjb)this.spr_u203C_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
         sprccd = this;
      } else {
         sprccd = this;
         sprpib sprpib = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u203C_.getCurve());
         sprfpd sprfpd = new sprfpd(
            sprpib,
            sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(sprpib, this.spr_u203C_.getGenerator(), this.spr_u2018_),
            this.spr_u203C_.getOrder(),
            BigInteger.valueOf(this.spr_u203C_.getCofactor()),
            this.spr_u203C_.getCurve().getSeed()
         );
         sprkra = new spruxd(sprfpd);
      }

      byte[] abyte = sprrge.spr_u215E__u21C7_/* $VF was: spr⅞⇇ */(sprccd.spr_u2020_);

      sprdce sprdce;
      try {
         sprdce = new sprdce(new sprije(sprjk.spr_u2031_, sprkra), new sprlqe(abyte));
      } catch (IOException ioexception) {
         return null;
      }

      return sprdqc.spr_u2243__u2046_/* $VF was: spr≃⁆ */(sprdce);
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u2018_);
   }

   @Override
   public int hashCode() {
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprrlb spr_u2020__u2030_/* $VF was: spr†‰ */() {
      return this.spr_u2020_;
   }

   @Override
   public ECPoint getW() {
      return new ECPoint(this.spr_u2020_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2020_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u203C_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u203C_, this.spr_u2018_) : sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   public sprccd(String s, sprwmd sprwmd, ECParameterSpec ecparameterspec) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u203C_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve, sprqid);
      } else {
         this.spr_u203C_ = ecparameterspec;
      }
   }

   public sprccd(String s, sprwmd sprwmd, sprlpb sprlpb) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u2031_ = s;
      this.spr_u2020_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprlpb == null) {
         EllipticCurve ellipticcurve1 = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u203C_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve1, sprqid);
      } else {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u203C_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprlpb);
      }
   }

   public sprccd(sprdce sprdce) {
      this.spr_u2500__u2030_/* $VF was: spr─‰ */(sprdce);
   }

   private /* synthetic */ ECParameterSpec spr_u2547__u2030_(EllipticCurve arg0, sprqid arg1) {
        return new ECParameterSpec(arg0, new ECPoint(arg1.spr_u2584__u2020_().spr_u25A8__u203B_().spr_u2158__u203C_(), arg1.spr_u2584__u2020_().spr_u2578__u203C_().spr_u2158__u203C_()), arg1.spr_u2444__u00AC_(), arg1.spr_u2507__u2046_().intValue());
    }

   private void spr_u2500__u2030_(com.spire.presentation.packages.sprdce arg0) {
      com.spire.presentation.packages.sprmra recoveredValue0 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2153__u21A0_();
      com.spire.presentation.packages.sprmra recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "DSTU4145";
      ((com.spire.presentation.packages.sprccd)(this)).spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprxue recoveredValue14;
      tryExitrecoveredValue3: {
try {
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprmra)(recoveredValue1)).spr_u00A7__u00AC_();
         com.spire.presentation.packages.sprvva recoveredValue5 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue4));
         com.spire.presentation.packages.sprxue recoveredValue6 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprxue recoveredValue7 = recoveredValue6;
         recoveredValue14 = (com.spire.presentation.packages.sprxue)(recoveredValue7);
         break tryExitrecoveredValue3;
      } catch (java.io.IOException recoveredValue9) {
         java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpon.spr_u2156__u201C_((java.lang.String)(("o{xfx)xlif|lx`dn*y\u007fkf`i)als"))))));
         throw recoveredValue13;
      }
      }
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprxue)(recoveredValue14)).spr_u222D__u21C6_();
      byte[] recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprije recoveredValue17 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprtzd recoveredValue18 = ((com.spire.presentation.packages.sprije)(recoveredValue17)).spr_u250F_();
      com.spire.presentation.packages.sprtzd recoveredValue19 = com.spire.presentation.packages.sprjk.spr_u201D_;
      boolean recoveredValue20 = ((com.spire.presentation.packages.sprtzd)(recoveredValue18)).equals((java.lang.Object)(recoveredValue19));
      if ((recoveredValue20 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprije recoveredValue21 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
         com.spire.presentation.packages.spra recoveredValue22 = ((com.spire.presentation.packages.sprije)(recoveredValue21)).spr_u25D1_();
         com.spire.presentation.packages.sprbne recoveredValue23 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue22));
         com.spire.presentation.packages.sprhee recoveredValue24 = com.spire.presentation.packages.sprhee.spr_u2531__u201C_((java.lang.Object)(recoveredValue23));
         ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_ = recoveredValue24;
         java.lang.Object recoveredValue25 = null;
         com.spire.presentation.packages.sprhee recoveredValue26 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
         boolean recoveredValue27 = ((com.spire.presentation.packages.sprhee)(recoveredValue26)).spr_u258C__u21AE_();
         if ((recoveredValue27 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprhee recoveredValue28 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
            com.spire.presentation.packages.sprpke recoveredValue29 = ((com.spire.presentation.packages.sprhee)(recoveredValue28)).spr_u2447__u21C6_();
            com.spire.presentation.packages.sprpke recoveredValue30 = recoveredValue29;
            byte[] recoveredValue31 = ((com.spire.presentation.packages.sprpke)(recoveredValue29)).spr_u2512__u00AC_();
            byte[] recoveredValue32 = recoveredValue31;
            com.spire.presentation.packages.sprije recoveredValue33 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
            com.spire.presentation.packages.sprtzd recoveredValue34 = ((com.spire.presentation.packages.sprije)(recoveredValue33)).spr_u250F_();
            com.spire.presentation.packages.sprtzd recoveredValue35 = com.spire.presentation.packages.sprjk.spr_u201D_;
            boolean recoveredValue36 = ((com.spire.presentation.packages.sprtzd)(recoveredValue34)).equals((java.lang.Object)(recoveredValue35));
            if ((recoveredValue36 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprgge recoveredValue37 = ((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2580__u2020_();
               com.spire.presentation.packages.sprgge recoveredValue38 = recoveredValue37;
               com.spire.presentation.packages.sprktb recoveredValue47 = new com.spire.presentation.packages.sprktb((int)((((com.spire.presentation.packages.sprgge)(recoveredValue38)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue38)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue38)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue38)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue32)))));
               com.spire.presentation.packages.sprktb recoveredValue48 = recoveredValue47;
               byte[] recoveredValue49 = ((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2584__u2020_();
               byte[] recoveredValue50 = recoveredValue49;
               com.spire.presentation.packages.sprije recoveredValue51 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue52 = ((com.spire.presentation.packages.sprije)(recoveredValue51)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue53 = com.spire.presentation.packages.sprjk.spr_u201D_;
               boolean recoveredValue54 = ((com.spire.presentation.packages.sprtzd)(recoveredValue52)).equals((java.lang.Object)(recoveredValue53));
               if ((recoveredValue54 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprlpb recoveredValue58 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue48), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue48), (byte[])(recoveredValue50)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue59 = recoveredValue58;
                  com.spire.presentation.packages.sprpib recoveredValue60 = ((com.spire.presentation.packages.sprlpb)(recoveredValue58)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue61 = recoveredValue60;
                  byte[] recoveredValue62 = ((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue63 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue60), (byte[])(recoveredValue62));
                  java.security.spec.EllipticCurve recoveredValue64 = recoveredValue63;
                  com.spire.presentation.packages.sprrlb recoveredValue65 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue61), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue65;
                  com.spire.presentation.packages.sprhee recoveredValue66 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue67 = ((com.spire.presentation.packages.sprhee)(recoveredValue66)).spr_u258C__u21AE_();
                  if (!((recoveredValue67 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue82 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue64), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue82;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue95 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue64), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue59)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue95;
                  return;
               } else {
                  this.spr_u25A4__u2031_((byte[])(recoveredValue50));
                  com.spire.presentation.packages.sprlpb recoveredValue99 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue48), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue48), (byte[])(recoveredValue50)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue100 = recoveredValue99;
                  com.spire.presentation.packages.sprpib recoveredValue101 = ((com.spire.presentation.packages.sprlpb)(recoveredValue99)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue102 = recoveredValue101;
                  byte[] recoveredValue103 = ((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue104 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue101), (byte[])(recoveredValue103));
                  java.security.spec.EllipticCurve recoveredValue105 = recoveredValue104;
                  com.spire.presentation.packages.sprrlb recoveredValue106 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue102), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue106;
                  com.spire.presentation.packages.sprhee recoveredValue107 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue108 = ((com.spire.presentation.packages.sprhee)(recoveredValue107)).spr_u258C__u21AE_();
                  if (!((recoveredValue108 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue123 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue105), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue123;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue136 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue105), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue100)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue136;
                  return;
               }
            } else {
               this.spr_u25A4__u2031_((byte[])(recoveredValue32));
               com.spire.presentation.packages.sprgge recoveredValue137 = ((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2580__u2020_();
               com.spire.presentation.packages.sprgge recoveredValue138 = recoveredValue137;
               com.spire.presentation.packages.sprktb recoveredValue147 = new com.spire.presentation.packages.sprktb((int)((((com.spire.presentation.packages.sprgge)(recoveredValue138)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue138)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue138)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue138)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue32)))));
               com.spire.presentation.packages.sprktb recoveredValue148 = recoveredValue147;
               byte[] recoveredValue149 = ((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2584__u2020_();
               byte[] recoveredValue150 = recoveredValue149;
               com.spire.presentation.packages.sprije recoveredValue151 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue152 = ((com.spire.presentation.packages.sprije)(recoveredValue151)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue153 = com.spire.presentation.packages.sprjk.spr_u201D_;
               boolean recoveredValue154 = ((com.spire.presentation.packages.sprtzd)(recoveredValue152)).equals((java.lang.Object)(recoveredValue153));
               if ((recoveredValue154 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprlpb recoveredValue158 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue148), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue148), (byte[])(recoveredValue150)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue159 = recoveredValue158;
                  com.spire.presentation.packages.sprpib recoveredValue160 = ((com.spire.presentation.packages.sprlpb)(recoveredValue158)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue161 = recoveredValue160;
                  byte[] recoveredValue162 = ((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue163 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue160), (byte[])(recoveredValue162));
                  java.security.spec.EllipticCurve recoveredValue164 = recoveredValue163;
                  com.spire.presentation.packages.sprrlb recoveredValue165 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue161), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue165;
                  com.spire.presentation.packages.sprhee recoveredValue166 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue167 = ((com.spire.presentation.packages.sprhee)(recoveredValue166)).spr_u258C__u21AE_();
                  if (!((recoveredValue167 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue182 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue164), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue182;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue195 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue164), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue159)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue195;
                  return;
               } else {
                  this.spr_u25A4__u2031_((byte[])(recoveredValue150));
                  com.spire.presentation.packages.sprlpb recoveredValue199 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue148), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue148), (byte[])(recoveredValue150)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue30)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue200 = recoveredValue199;
                  com.spire.presentation.packages.sprpib recoveredValue201 = ((com.spire.presentation.packages.sprlpb)(recoveredValue199)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue202 = recoveredValue201;
                  byte[] recoveredValue203 = ((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue204 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue201), (byte[])(recoveredValue203));
                  java.security.spec.EllipticCurve recoveredValue205 = recoveredValue204;
                  com.spire.presentation.packages.sprrlb recoveredValue206 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue202), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue206;
                  com.spire.presentation.packages.sprhee recoveredValue207 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue208 = ((com.spire.presentation.packages.sprhee)(recoveredValue207)).spr_u258C__u21AE_();
                  if (!((recoveredValue208 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue223 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue205), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue223;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue236 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue205), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue200)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue236;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprhee recoveredValue237 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
            com.spire.presentation.packages.sprtzd recoveredValue238 = ((com.spire.presentation.packages.sprhee)(recoveredValue237)).spr_u2544__u21C6_();
            com.spire.presentation.packages.sprtzd recoveredValue239 = recoveredValue238;
            com.spire.presentation.packages.sprqid recoveredValue240 = com.spire.presentation.packages.sprxie.spr_u2046__u06E9_((com.spire.presentation.packages.sprtzd)(recoveredValue238));
            com.spire.presentation.packages.sprqid recoveredValue241 = recoveredValue240;
            com.spire.presentation.packages.sprlsb recoveredValue249 = new com.spire.presentation.packages.sprlsb((java.lang.String)((((com.spire.presentation.packages.sprtzd)(recoveredValue239)).spr_u2539__u2018_())), (com.spire.presentation.packages.sprpib)((((com.spire.presentation.packages.sprqid)(recoveredValue241)).spr_u00AC__u203C_())), (com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue241)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue241)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue241)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprqid)(recoveredValue241)).spr_u222E__u2031_())));
            com.spire.presentation.packages.sprlsb recoveredValue250 = recoveredValue249;
            com.spire.presentation.packages.sprpib recoveredValue251 = ((com.spire.presentation.packages.sprlpb)(recoveredValue249)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue252 = recoveredValue251;
            byte[] recoveredValue253 = ((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue254 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue251), (byte[])(recoveredValue253));
            java.security.spec.EllipticCurve recoveredValue255 = recoveredValue254;
            com.spire.presentation.packages.sprrlb recoveredValue256 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue252), (byte[])(recoveredValue16));
            ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue256;
            com.spire.presentation.packages.sprhee recoveredValue257 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
            boolean recoveredValue258 = ((com.spire.presentation.packages.sprhee)(recoveredValue257)).spr_u258C__u21AE_();
            if (!((recoveredValue258 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprmjb recoveredValue273 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue255), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue273;
               return;
            }
            java.security.spec.ECParameterSpec recoveredValue286 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue255), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue250)).spr_u2507__u2046_()))).intValue())));
            ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue286;
            return;
         }
      } else {
         this.spr_u25A4__u2031_((byte[])(recoveredValue16));
         com.spire.presentation.packages.sprije recoveredValue287 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
         com.spire.presentation.packages.spra recoveredValue288 = ((com.spire.presentation.packages.sprije)(recoveredValue287)).spr_u25D1_();
         com.spire.presentation.packages.sprbne recoveredValue289 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue288));
         com.spire.presentation.packages.sprhee recoveredValue290 = com.spire.presentation.packages.sprhee.spr_u2531__u201C_((java.lang.Object)(recoveredValue289));
         ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_ = recoveredValue290;
         java.lang.Object recoveredValue291 = null;
         com.spire.presentation.packages.sprhee recoveredValue292 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
         boolean recoveredValue293 = ((com.spire.presentation.packages.sprhee)(recoveredValue292)).spr_u258C__u21AE_();
         if ((recoveredValue293 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprhee recoveredValue294 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
            com.spire.presentation.packages.sprpke recoveredValue295 = ((com.spire.presentation.packages.sprhee)(recoveredValue294)).spr_u2447__u21C6_();
            com.spire.presentation.packages.sprpke recoveredValue296 = recoveredValue295;
            byte[] recoveredValue297 = ((com.spire.presentation.packages.sprpke)(recoveredValue295)).spr_u2512__u00AC_();
            byte[] recoveredValue298 = recoveredValue297;
            com.spire.presentation.packages.sprije recoveredValue299 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
            com.spire.presentation.packages.sprtzd recoveredValue300 = ((com.spire.presentation.packages.sprije)(recoveredValue299)).spr_u250F_();
            com.spire.presentation.packages.sprtzd recoveredValue301 = com.spire.presentation.packages.sprjk.spr_u201D_;
            boolean recoveredValue302 = ((com.spire.presentation.packages.sprtzd)(recoveredValue300)).equals((java.lang.Object)(recoveredValue301));
            if ((recoveredValue302 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprgge recoveredValue303 = ((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2580__u2020_();
               com.spire.presentation.packages.sprgge recoveredValue304 = recoveredValue303;
               com.spire.presentation.packages.sprktb recoveredValue313 = new com.spire.presentation.packages.sprktb((int)((((com.spire.presentation.packages.sprgge)(recoveredValue304)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue304)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue304)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue304)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue298)))));
               com.spire.presentation.packages.sprktb recoveredValue314 = recoveredValue313;
               byte[] recoveredValue315 = ((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2584__u2020_();
               byte[] recoveredValue316 = recoveredValue315;
               com.spire.presentation.packages.sprije recoveredValue317 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue318 = ((com.spire.presentation.packages.sprije)(recoveredValue317)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue319 = com.spire.presentation.packages.sprjk.spr_u201D_;
               boolean recoveredValue320 = ((com.spire.presentation.packages.sprtzd)(recoveredValue318)).equals((java.lang.Object)(recoveredValue319));
               if ((recoveredValue320 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprlpb recoveredValue324 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue314), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue314), (byte[])(recoveredValue316)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue325 = recoveredValue324;
                  com.spire.presentation.packages.sprpib recoveredValue326 = ((com.spire.presentation.packages.sprlpb)(recoveredValue324)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue327 = recoveredValue326;
                  byte[] recoveredValue328 = ((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue329 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue326), (byte[])(recoveredValue328));
                  java.security.spec.EllipticCurve recoveredValue330 = recoveredValue329;
                  com.spire.presentation.packages.sprrlb recoveredValue331 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue327), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue331;
                  com.spire.presentation.packages.sprhee recoveredValue332 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue333 = ((com.spire.presentation.packages.sprhee)(recoveredValue332)).spr_u258C__u21AE_();
                  if (!((recoveredValue333 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue348 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue330), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue348;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue361 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue330), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue325)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue361;
                  return;
               } else {
                  this.spr_u25A4__u2031_((byte[])(recoveredValue316));
                  com.spire.presentation.packages.sprlpb recoveredValue365 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue314), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue314), (byte[])(recoveredValue316)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue366 = recoveredValue365;
                  com.spire.presentation.packages.sprpib recoveredValue367 = ((com.spire.presentation.packages.sprlpb)(recoveredValue365)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue368 = recoveredValue367;
                  byte[] recoveredValue369 = ((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue370 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue367), (byte[])(recoveredValue369));
                  java.security.spec.EllipticCurve recoveredValue371 = recoveredValue370;
                  com.spire.presentation.packages.sprrlb recoveredValue372 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue368), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue372;
                  com.spire.presentation.packages.sprhee recoveredValue373 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue374 = ((com.spire.presentation.packages.sprhee)(recoveredValue373)).spr_u258C__u21AE_();
                  if (!((recoveredValue374 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue389 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue371), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue389;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue402 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue371), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue366)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue402;
                  return;
               }
            } else {
               this.spr_u25A4__u2031_((byte[])(recoveredValue298));
               com.spire.presentation.packages.sprgge recoveredValue403 = ((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2580__u2020_();
               com.spire.presentation.packages.sprgge recoveredValue404 = recoveredValue403;
               com.spire.presentation.packages.sprktb recoveredValue413 = new com.spire.presentation.packages.sprktb((int)((((com.spire.presentation.packages.sprgge)(recoveredValue404)).spr_u21AE__u2042_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue404)).spr_u244A__u2030_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue404)).spr_uFE3B__u2031_())), (int)((((com.spire.presentation.packages.sprgge)(recoveredValue404)).spr_u2585__u2030_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2026__u00A9_())), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue298)))));
               com.spire.presentation.packages.sprktb recoveredValue414 = recoveredValue413;
               byte[] recoveredValue415 = ((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2584__u2020_();
               byte[] recoveredValue416 = recoveredValue415;
               com.spire.presentation.packages.sprije recoveredValue417 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue418 = ((com.spire.presentation.packages.sprije)(recoveredValue417)).spr_u250F_();
               com.spire.presentation.packages.sprtzd recoveredValue419 = com.spire.presentation.packages.sprjk.spr_u201D_;
               boolean recoveredValue420 = ((com.spire.presentation.packages.sprtzd)(recoveredValue418)).equals((java.lang.Object)(recoveredValue419));
               if ((recoveredValue420 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprlpb recoveredValue424 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue414), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue414), (byte[])(recoveredValue416)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue425 = recoveredValue424;
                  com.spire.presentation.packages.sprpib recoveredValue426 = ((com.spire.presentation.packages.sprlpb)(recoveredValue424)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue427 = recoveredValue426;
                  byte[] recoveredValue428 = ((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue429 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue426), (byte[])(recoveredValue428));
                  java.security.spec.EllipticCurve recoveredValue430 = recoveredValue429;
                  com.spire.presentation.packages.sprrlb recoveredValue431 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue427), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue431;
                  com.spire.presentation.packages.sprhee recoveredValue432 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue433 = ((com.spire.presentation.packages.sprhee)(recoveredValue432)).spr_u258C__u21AE_();
                  if (!((recoveredValue433 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue448 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue430), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue448;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue461 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue430), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue425)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue461;
                  return;
               } else {
                  this.spr_u25A4__u2031_((byte[])(recoveredValue416));
                  com.spire.presentation.packages.sprlpb recoveredValue465 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue414), (com.spire.presentation.packages.sprrlb)((com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue414), (byte[])(recoveredValue416)))), (java.math.BigInteger)((((com.spire.presentation.packages.sprpke)(recoveredValue296)).spr_u2444__u00AC_())));
                  com.spire.presentation.packages.sprlpb recoveredValue466 = recoveredValue465;
                  com.spire.presentation.packages.sprpib recoveredValue467 = ((com.spire.presentation.packages.sprlpb)(recoveredValue465)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue468 = recoveredValue467;
                  byte[] recoveredValue469 = ((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue470 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue467), (byte[])(recoveredValue469));
                  java.security.spec.EllipticCurve recoveredValue471 = recoveredValue470;
                  com.spire.presentation.packages.sprrlb recoveredValue472 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue468), (byte[])(recoveredValue16));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue472;
                  com.spire.presentation.packages.sprhee recoveredValue473 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
                  boolean recoveredValue474 = ((com.spire.presentation.packages.sprhee)(recoveredValue473)).spr_u258C__u21AE_();
                  if (!((recoveredValue474 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprmjb recoveredValue489 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue471), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue489;
                     return;
                  }
                  java.security.spec.ECParameterSpec recoveredValue502 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue471), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue466)).spr_u2507__u2046_()))).intValue())));
                  ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue502;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprhee recoveredValue503 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
            com.spire.presentation.packages.sprtzd recoveredValue504 = ((com.spire.presentation.packages.sprhee)(recoveredValue503)).spr_u2544__u21C6_();
            com.spire.presentation.packages.sprtzd recoveredValue505 = recoveredValue504;
            com.spire.presentation.packages.sprqid recoveredValue506 = com.spire.presentation.packages.sprxie.spr_u2046__u06E9_((com.spire.presentation.packages.sprtzd)(recoveredValue504));
            com.spire.presentation.packages.sprqid recoveredValue507 = recoveredValue506;
            com.spire.presentation.packages.sprlsb recoveredValue515 = new com.spire.presentation.packages.sprlsb((java.lang.String)((((com.spire.presentation.packages.sprtzd)(recoveredValue505)).spr_u2539__u2018_())), (com.spire.presentation.packages.sprpib)((((com.spire.presentation.packages.sprqid)(recoveredValue507)).spr_u00AC__u203C_())), (com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprqid)(recoveredValue507)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue507)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprqid)(recoveredValue507)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprqid)(recoveredValue507)).spr_u222E__u2031_())));
            com.spire.presentation.packages.sprlsb recoveredValue516 = recoveredValue515;
            com.spire.presentation.packages.sprpib recoveredValue517 = ((com.spire.presentation.packages.sprlpb)(recoveredValue515)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue518 = recoveredValue517;
            byte[] recoveredValue519 = ((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue520 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue517), (byte[])(recoveredValue519));
            java.security.spec.EllipticCurve recoveredValue521 = recoveredValue520;
            com.spire.presentation.packages.sprrlb recoveredValue522 = com.spire.presentation.packages.sprrge.spr_u2013__u21C6_((com.spire.presentation.packages.sprpib)(recoveredValue518), (byte[])(recoveredValue16));
            ((com.spire.presentation.packages.sprccd)(this)).spr_u2020_ = recoveredValue522;
            com.spire.presentation.packages.sprhee recoveredValue523 = ((com.spire.presentation.packages.sprccd)(this)).spr_u2026_;
            boolean recoveredValue524 = ((com.spire.presentation.packages.sprhee)(recoveredValue523)).spr_u258C__u21AE_();
            if (!((recoveredValue524 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprmjb recoveredValue539 = new com.spire.presentation.packages.sprmjb((java.lang.String)((((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprhee)((((com.spire.presentation.packages.sprccd)(this)).spr_u2026_))).spr_u2544__u21C6_()))).spr_u2539__u2018_())), (java.security.spec.EllipticCurve)(recoveredValue521), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2507__u2046_())));
               ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue539;
               return;
            }
            java.security.spec.ECParameterSpec recoveredValue552 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue521), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprlpb)(recoveredValue516)).spr_u2507__u2046_()))).intValue())));
            ((com.spire.presentation.packages.sprccd)(this)).spr_u203C_ = recoveredValue552;
            return;
         }
      }
   }

   private void spr_u25A4__u2031_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         int recoveredValue5 = (recoveredValue4 / 2);
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            byte recoveredValue6 = arg0[recoveredValue1];
            byte recoveredValue7 = recoveredValue6;
            int recoveredValue8 = arg0.length;
            int recoveredValue9 = (recoveredValue8 - 1);
            int recoveredValue10 = (recoveredValue9 - recoveredValue1);
            byte recoveredValue11 = arg0[recoveredValue10];
            arg0[recoveredValue1] = recoveredValue11;
            int recoveredValue12 = arg0.length;
            int recoveredValue13 = (recoveredValue12 - 1);
            int recoveredValue14 = (recoveredValue13 - recoveredValue1);
            int recoveredValue15 = recoveredValue1 + (1);
            arg0[recoveredValue14] = recoveredValue7;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue15);
            recoveredValue1 = recoveredValue16;
            recoveredValue2 = recoveredValue17;
            continue looprecoveredValue3;
         }
      }
   }
}
