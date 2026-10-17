package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprahe;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprdqc;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprisb;
import com.spire.presentation.packages.sprji;
import com.spire.presentation.packages.sprkkb;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprlsb;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprnkp;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprrlb;
import com.spire.presentation.packages.sprsme;
import com.spire.presentation.packages.sprste;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruxd;
import com.spire.presentation.packages.sprvb;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwmd;
import com.spire.presentation.packages.sprxb;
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

public class sprhkc implements ECPublicKey, sprvb, sprxb {
   private transient ECParameterSpec spr_u2018_;
   private boolean spr_u2020_;
   private transient sprsme spr_u2026_;
   public static final long spr_u203C_ = 7026240464295649314L;
   private String spr_u201D_ = "ECGOST3410";
   private transient sprrlb spr_u2031_;

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("331?q):*>(>.0("));
      stringbuffer.append(sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!/D<\u0011\u000e\b\u0005\u0007L/\t\u001d")).append(s);
      stringbuffer.append(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u007fz\u007fz\u007fz\u007fz\u007fz\u007f\u0002ez"))
         .append(this.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      stringbuffer.append(sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("DLDLDLDLDLDL=VD"))
         .append(this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   public sprsme spr_u258F__u2022_/* $VF was: spr▏• */() {
      return this.spr_u2026_;
   }

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u2018_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u2018_, this.spr_u2020_) : sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   public sprrlb spr_u2020__u2030_/* $VF was: spr†‰ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u2020_ = !sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0014\u001c\u0015\u0012\n\r\u001f\f\t\u001a\u001e").equalsIgnoreCase(s);
   }

   @Override
   public String getFormat() {
      return sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("<BQ\\]");
   }

   public sprhkc(String s, sprwmd sprwmd) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u2018_ = null;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprhkc)) {
         return false;
      }

      sprhkc sprhkc = (sprhkc)object;
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().spr_u322C__u20DD__u203C_/* $VF was: spr㈬⃝‼ */(sprhkc.spr_u2020__u2030_/* $VF was: spr†‰ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprhkc.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprhkc(String s, sprwmd sprwmd, ECParameterSpec ecparameterspec) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u201D_ = s;
      this.spr_u2031_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2018_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve, sprqid);
      } else {
         this.spr_u2018_ = ecparameterspec;
      }
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2018_;
   }

   @Override
   public ECPoint getW() {
      return new ECPoint(this.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }

   @Override
   public byte[] getEncoded() {
      sprkra sprkra;
      sprhkc sprhkc;
      if (this.spr_u2026_ != null) {
         sprhkc = this;
         sprkra = this.spr_u2026_;
      } else if (this.spr_u2018_ instanceof sprmjb) {
         sprkra = new sprsme(sprste.spr_u215B__u2031_/* $VF was: spr⅛‱ */(((sprmjb)this.spr_u2018_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()), sprji.spr_u203B_);
         sprhkc = this;
      } else {
         sprhkc = this;
         sprpib sprpib = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u2018_.getCurve());
         sprfpd sprfpd = new sprfpd(
            sprpib,
            sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(sprpib, this.spr_u2018_.getGenerator(), this.spr_u2020_),
            this.spr_u2018_.getOrder(),
            BigInteger.valueOf(this.spr_u2018_.getCofactor()),
            this.spr_u2018_.getCurve().getSeed()
         );
         sprkra = new spruxd(sprfpd);
      }

      BigInteger biginteger = sprhkc.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      BigInteger biginteger1 = this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      byte[] abyte1 = new byte[64];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte1, 0, biginteger);
      this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte, 32, biginteger1);

      sprdce sprdce;
      try {
         sprdce = new sprdce(new sprije(sprji.spr_u2031_, sprkra), new sprlqe(abyte));
      } catch (IOException ioexception) {
         return null;
      }

      return sprdqc.spr_u2243__u2046_/* $VF was: spr≃⁆ */(sprdce);
   }

   public sprhkc(ECPublicKey ecpublickey) {
      this.spr_u201D_ = ecpublickey.getAlgorithm();
      this.spr_u2018_ = ecpublickey.getParams();
      this.spr_u2031_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u2018_, ecpublickey.getW(), false);
   }

   public sprhkc(String s, sprwmd sprwmd, sprlpb sprlpb) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u201D_ = s;
      this.spr_u2031_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprlpb == null) {
         EllipticCurve ellipticcurve1 = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2018_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve1, sprqid);
      } else {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2018_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprlpb);
      }
   }

   @Override
   public sprrlb spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2018_ == null ? this.spr_u2031_.spr_u2511__u203C_/* $VF was: spr┑‼ */() : this.spr_u2031_;
   }

   public sprhkc(ECPublicKeySpec ecpublickeyspec) {
      this.spr_u2018_ = ecpublickeyspec.getParams();
      this.spr_u2031_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u2018_, ecpublickeyspec.getW(), false);
   }

   public sprhkc(sprdce sprdce) {
      this.spr_u2500__u2030_/* $VF was: spr─‰ */(sprdce);
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprhkc(sprkkb sprkkb) {
      this.spr_u2031_ = sprkkb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u2018_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         if (this.spr_u2031_.spr_u00AC__u203C_/* $VF was: spr¬‼ */() == null) {
            this.spr_u2031_ = sprbrb.spr_u00A9_
               .spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()
               .spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2595__u203B_/* $VF was: spr▕※ */(
                  this.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */()
               );
         }

         this.spr_u2018_ = null;
      }
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2018_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u2018_, this.spr_u2020_);
   }

   public sprhkc(sprhkc sprhkc) {
      this.spr_u2031_ = sprhkc.spr_u2031_;
      this.spr_u2018_ = sprhkc.spr_u2018_;
      this.spr_u2020_ = sprhkc.spr_u2020_;
      this.spr_u2026_ = sprhkc.spr_u2026_;
   }

   private /* synthetic */ ECParameterSpec spr_u2547__u2030_(EllipticCurve arg0, sprqid arg1) {
        return new ECParameterSpec(arg0, new ECPoint(arg1.spr_u2584__u2020_().spr_u25A8__u203B_().spr_u2158__u203C_(), arg1.spr_u2584__u2020_().spr_u2578__u203C_().spr_u2158__u203C_()), arg1.spr_u2444__u00AC_(), arg1.spr_u2507__u2046_().intValue());
    }

   private /* synthetic */ void spr_u253F__u2030_(byte[] arg0, int arg1, BigInteger arg2) {
        int n;
        byte[] byArray = arg2.toByteArray();
        if (byArray.length < 32) {
            byte[] byArray2 = new byte[32];
            System.arraycopy(byArray, 0, byArray2, byArray2.length - byArray.length, byArray.length);
            byArray = byArray2;
        }
        int n2 = n = 0;
        while (n2 != 32) {
            int n3 = arg1 + n;
            byte by = byArray[byArray.length - 1 - n];
            arg0[n3] = by;
            n2 = ++n;
        }
    }

   private void spr_u2500__u2030_(com.spire.presentation.packages.sprdce arg0) {
      com.spire.presentation.packages.sprmra recoveredValue0 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2153__u21A0_();
      com.spire.presentation.packages.sprmra recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "ECGOST3410";
      ((com.spire.presentation.packages.sprhkc)(this)).spr_u201D_ = recoveredValue2;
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
         java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnkp.spr_u2156__u201C_((java.lang.String)(("\u0001\u001e\u0016\u0003\u0016L\u0016\t\u0007\u0003\u0012\t\u0016\u0005\n\u000bD\u001c\u0011\u000e\b\u0005\u0007L\u000f\t\u001d"))))));
         throw recoveredValue13;
      }
      }
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprxue)(recoveredValue14)).spr_u222D__u21C6_();
      byte[] recoveredValue16 = recoveredValue15;
      byte[] recoveredValue17 = new byte[32];
      byte[] recoveredValue18 = recoveredValue17;
      byte[] recoveredValue19 = new byte[32];
      byte[] recoveredValue20 = recoveredValue19;
      int recoveredValue21 = 0;
      int recoveredValue22 = (int)(recoveredValue21);
      int recoveredValue23 = (int)(0);
      looprecoveredValue24: while (true) {
         int recoveredValue25 = recoveredValue18.length;
         if (recoveredValue23 == recoveredValue25) {
            int recoveredValue26 = 0;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(0);
            looprecoveredValue29: while (true) {
               int recoveredValue30 = recoveredValue20.length;
               if (recoveredValue28 == recoveredValue30) {
                  com.spire.presentation.packages.sprije recoveredValue31 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u250F_();
                  com.spire.presentation.packages.spra recoveredValue32 = ((com.spire.presentation.packages.sprije)(recoveredValue31)).spr_u25D1_();
                  com.spire.presentation.packages.sprsme recoveredValue33 = com.spire.presentation.packages.sprsme.spr_u2531__u201C_((java.lang.Object)(recoveredValue32));
                  ((com.spire.presentation.packages.sprhkc)(this)).spr_u2026_ = recoveredValue33;
                  com.spire.presentation.packages.sprsme recoveredValue34 = ((com.spire.presentation.packages.sprhkc)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprtzd recoveredValue35 = ((com.spire.presentation.packages.sprsme)(recoveredValue34)).spr_u25D1__u222B_();
                  java.lang.String recoveredValue36 = com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)(recoveredValue35));
                  com.spire.presentation.packages.sprlsb recoveredValue37 = com.spire.presentation.packages.sprisb.spr_u2550__u2031_((java.lang.String)(recoveredValue36));
                  com.spire.presentation.packages.sprlsb recoveredValue38 = recoveredValue37;
                  com.spire.presentation.packages.sprpib recoveredValue39 = ((com.spire.presentation.packages.sprlsb)(recoveredValue37)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprpib recoveredValue40 = recoveredValue39;
                  byte[] recoveredValue41 = ((com.spire.presentation.packages.sprlsb)(recoveredValue38)).spr_u222E__u2031_();
                  java.security.spec.EllipticCurve recoveredValue42 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue39), (byte[])(recoveredValue41));
                  java.security.spec.EllipticCurve recoveredValue43 = recoveredValue42;
                  java.math.BigInteger recoveredValue45 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue18));
                  java.math.BigInteger recoveredValue47 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue20));
                  com.spire.presentation.packages.sprrlb recoveredValue48 = ((com.spire.presentation.packages.sprpib)(recoveredValue40)).spr_u2595__u203B_((java.math.BigInteger)(recoveredValue45), (java.math.BigInteger)(recoveredValue47));
                  ((com.spire.presentation.packages.sprhkc)(this)).spr_u2031_ = recoveredValue48;
                  com.spire.presentation.packages.sprmjb recoveredValue63 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprsme)((((com.spire.presentation.packages.sprhkc)(this)).spr_u2026_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue43), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue38)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue38)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue38)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue38)).spr_u2507__u2046_())));
                  ((com.spire.presentation.packages.sprhkc)(this)).spr_u2018_ = recoveredValue63;
                  return;
               } else {
                  int recoveredValue64 = (63 - recoveredValue27);
                  byte recoveredValue65 = recoveredValue16[recoveredValue64];
                  int recoveredValue66 = recoveredValue27 + (1);
                  recoveredValue20[recoveredValue27] = recoveredValue65;
                  int recoveredValue67 = (int)(recoveredValue66);
                  int recoveredValue68 = (int)(recoveredValue66);
                  recoveredValue27 = recoveredValue67;
                  recoveredValue28 = recoveredValue68;
                  continue looprecoveredValue29;
               }
            }
         } else {
            int recoveredValue69 = (31 - recoveredValue22);
            byte recoveredValue70 = recoveredValue16[recoveredValue69];
            int recoveredValue71 = recoveredValue22 + (1);
            recoveredValue18[recoveredValue22] = recoveredValue70;
            int recoveredValue72 = (int)(recoveredValue71);
            int recoveredValue73 = (int)(recoveredValue71);
            recoveredValue22 = recoveredValue72;
            recoveredValue23 = recoveredValue73;
            continue looprecoveredValue24;
         }
      }
   }
}
