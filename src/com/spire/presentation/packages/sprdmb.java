package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprcxm;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprdqc;
import com.spire.presentation.packages.sprfpd;
import com.spire.presentation.packages.sprhsh;
import com.spire.presentation.packages.sprhud;
import com.spire.presentation.packages.sprijc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprisb;
import com.spire.presentation.packages.sprizd;
import com.spire.presentation.packages.sprji;
import com.spire.presentation.packages.sprjkc;
import com.spire.presentation.packages.sprkkb;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprlsb;
import com.spire.presentation.packages.sprmjb;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprrlb;
import com.spire.presentation.packages.sprsme;
import com.spire.presentation.packages.sprste;
import com.spire.presentation.packages.sprtk;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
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

public class sprdmb implements ECPublicKey, sprvb, sprxb {
   private ECParameterSpec spr_u2020_;
   private sprsme spr_u2026_;
   private String spr_u203C_ = "EC";
   private boolean spr_u201D_;
   private sprrlb spr_u2031_;

   public sprrlb spr_u2020__u2030_/* $VF was: spr†‰ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprdmb)) {
         return false;
      }

      sprdmb sprdmb = (sprdmb)object;
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().spr_u322C__u20DD__u203C_/* $VF was: spr㈬⃝‼ */(sprdmb.spr_u2020__u2030_/* $VF was: spr†‰ */())
         && this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().equals(sprdmb.spr_u21C7__u2031_/* $VF was: spr⇇‱ */());
   }

   public sprdmb(sprdce sprdce) {
      this.spr_u2500__u2030_/* $VF was: spr─‰ */(sprdce);
   }

   public sprdmb(String s, sprkkb sprkkb) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = sprkkb.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */() != null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(
            sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */().spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         this.spr_u2020_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprkkb.spr_u253E__u2013_/* $VF was: spr┾– */());
      } else {
         if (this.spr_u2031_.spr_u00AC__u203C_/* $VF was: spr¬‼ */() == null) {
            this.spr_u2031_ = sprbrb.spr_u00A9_
               .spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */()
               .spr_u00AC__u203C_/* $VF was: spr¬‼ */()
               .spr_u2545__u203C_/* $VF was: spr╅‼ */(
                  this.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), false
               );
         }

         this.spr_u2020_ = null;
      }
   }

   public sprdmb(String s, sprwmd sprwmd) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      this.spr_u2020_ = null;
   }

   public sprdmb(String s, sprwmd sprwmd, ECParameterSpec ecparameterspec) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u203C_ = s;
      this.spr_u2031_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (ecparameterspec == null) {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2020_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve, sprqid);
      } else {
         this.spr_u2020_ = ecparameterspec;
      }
   }

   public sprdmb(String s, ECPublicKeySpec ecpublickeyspec) {
      this.spr_u203C_ = s;
      this.spr_u2020_ = ecpublickeyspec.getParams();
      this.spr_u2031_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u2020_, ecpublickeyspec.getW(), false);
   }

   @Override
   public byte[] getEncoded() {
      sprdce sprdce;
      if (this.spr_u203C_.equals("ECGOST3410")) {
         sprkra sprkra;
         sprdmb sprdmbx;
         if (this.spr_u2026_ != null) {
            sprdmbx = this;
            sprkra = this.spr_u2026_;
         } else if (this.spr_u2020_ instanceof sprmjb) {
            sprkra = new sprsme(sprste.spr_u215B__u2031_/* $VF was: spr⅛‱ */(((sprmjb)this.spr_u2020_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()), sprji.spr_u203B_);
            sprdmbx = this;
         } else {
            sprdmbx = this;
            sprpib sprpibxx = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u2020_.getCurve());
            sprfpd sprfpdx = new sprfpd(
               sprpibxx,
               sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(sprpibxx, this.spr_u2020_.getGenerator(), this.spr_u201D_),
               this.spr_u2020_.getOrder(),
               BigInteger.valueOf(this.spr_u2020_.getCofactor()),
               this.spr_u2020_.getCurve().getSeed()
            );
            sprkra = new spruxd(sprfpdx);
         }

         BigInteger biginteger = sprdmbx.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
         BigInteger biginteger1 = this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
         byte[] abyte1 = new byte[64];
         boolean flag = true;
         byte[] abyte = abyte1;
         this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte1, 0, biginteger);
         this.spr_u253F__u2030_/* $VF was: spr┿‰ */(abyte, 32, biginteger1);

         try {
            sprdce = new sprdce(new sprije(sprji.spr_u2031_, sprkra), new sprlqe(abyte));
         } catch (IOException ioexception) {
            return null;
         }
      } else {
         spruxd spruxd;
         sprdmb sprdmb;
         if (this.spr_u2020_ instanceof sprmjb) {
            sprtzd sprtzd;
            if ((sprtzd = sprjkc.spr_u2522__u2022_/* $VF was: spr┢• */(((sprmjb)this.spr_u2020_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) == null) {
               sprtzd = new sprtzd(((sprmjb)this.spr_u2020_).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
            }

            spruxd = new spruxd(sprtzd);
            sprdmb = this;
         } else if (this.spr_u2020_ == null) {
            spruxd = new spruxd(sprume.spr_u201D_);
            sprdmb = this;
         } else {
            sprdmb = this;
            sprpib sprpibx = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(this.spr_u2020_.getCurve());
            sprfpd sprfpd = new sprfpd(
               sprpibx,
               sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(sprpibx, this.spr_u2020_.getGenerator(), this.spr_u201D_),
               this.spr_u2020_.getOrder(),
               BigInteger.valueOf(this.spr_u2020_.getCofactor()),
               this.spr_u2020_.getCurve().getSeed()
            );
            spruxd = new spruxd(sprfpd);
         }

         sprpib sprpib = sprdmb.spr_u2020__u2030_/* $VF was: spr†‰ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */();
         sprxue sprxue = (sprxue)new sprhud(
               sprpib.spr_u2545__u203C_/* $VF was: spr╅‼ */(
                  this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
                  this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(),
                  this.spr_u201D_
               )
            )
            .spr_u201C_/* $VF was: spr“ */();
         sprdce = new sprdce(new sprije(sprtk.spr_u00A7_, spruxd), sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      }

      return sprdqc.spr_u2243__u2046_/* $VF was: spr≃⁆ */(sprdce);
   }

   @Override
   public void spr_u25A0__uFEFF__u2014_/* $VF was: spr■﻿— */(String s) {
      this.spr_u201D_ = !sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u001d\u0002\u001c\f\u0003\u0013\u0016\u0012\u0000\u0004\u0017").equalsIgnoreCase(s);
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u203C_;
   }

   public sprdmb(String s, sprwmd sprwmd, sprlpb sprlpb) {
      sprqid sprqid = sprwmd.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u203C_ = s;
      this.spr_u2031_ = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      if (sprlpb == null) {
         EllipticCurve ellipticcurve1 = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2020_ = this.spr_u2547__u2030_/* $VF was: spr╇‰ */(ellipticcurve1, sprqid);
      } else {
         EllipticCurve ellipticcurve = sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */());
         this.spr_u2020_ = sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(ellipticcurve, sprlpb);
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2020__u2030_/* $VF was: spr†‰ */().hashCode() ^ this.spr_u21C7__u2031_/* $VF was: spr⇇‱ */().hashCode();
   }

   public sprdmb(ECPublicKey ecpublickey) {
      this.spr_u203C_ = ecpublickey.getAlgorithm();
      this.spr_u2020_ = ecpublickey.getParams();
      this.spr_u2031_ = sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(this.spr_u2020_, ecpublickey.getW(), false);
   }

   @Override
   public ECPoint getW() {
      return new ECPoint(this.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }

   public sprlpb spr_u21C7__u2031_/* $VF was: spr⇇‱ */() {
      return this.spr_u2020_ != null ? sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u2020_, this.spr_u201D_) : sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
   }

   @Override
   public ECParameterSpec getParams() {
      return this.spr_u2020_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("N0L<\f*G)C+C-M+"));
      stringbuffer.append(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0002s\u0011&#?(0a\u0018$*")).append(s);
      stringbuffer.append(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0002y\u0002y\u0002y\u0002y\u0002y\u0002\u0001\u0018y"))
         .append(this.spr_u2031_.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      stringbuffer.append(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("sasasasasasa\n{s"))
         .append(this.spr_u2031_.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().toString(16))
         .append(s);
      return stringbuffer.toString();
   }

   @Override
   public sprlpb spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2020_ == null ? null : sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(this.spr_u2020_, this.spr_u201D_);
   }

   @Override
   public String getFormat() {
      return sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\fl\u0012`");
   }

   @Override
   public sprrlb spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2020_ == null ? this.spr_u2031_.spr_u2511__u203C_/* $VF was: spr┑‼ */() : this.spr_u2031_;
   }

   public sprdmb(String s, sprdmb sprdmb) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = sprdmb.spr_u2031_;
      this.spr_u2020_ = sprdmb.spr_u2020_;
      this.spr_u201D_ = sprdmb.spr_u201D_;
      this.spr_u2026_ = sprdmb.spr_u2026_;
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
      com.spire.presentation.packages.sprije recoveredValue0 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u203B__u21AE_();
      com.spire.presentation.packages.sprtzd recoveredValue1 = ((com.spire.presentation.packages.sprije)(recoveredValue0)).spr_u2517__u21C6_();
      com.spire.presentation.packages.sprtzd recoveredValue2 = com.spire.presentation.packages.sprji.spr_u2031_;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprtzd)(recoveredValue1)).equals((java.lang.Object)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spruxd recoveredValue8 = new com.spire.presentation.packages.spruxd((com.spire.presentation.packages.sprvva)(((com.spire.presentation.packages.sprvva)((java.lang.Object)((((com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprdce)(arg0)).spr_u203B__u21AE_()))).spr_u25D1_()))))));
         com.spire.presentation.packages.spruxd recoveredValue9 = recoveredValue8;
         boolean recoveredValue10 = ((com.spire.presentation.packages.spruxd)(recoveredValue8)).spr_u258C__u21AE_();
         com.spire.presentation.packages.sprpib recoveredValue64;
         joinrecoveredValue11: {
   if ((recoveredValue10 ? 1 : 0) == 0) {
            boolean recoveredValue12 = ((com.spire.presentation.packages.spruxd)(recoveredValue9)).spr_u2544__u21AE_();
            if ((recoveredValue12 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprvva recoveredValue13 = ((com.spire.presentation.packages.spruxd)(recoveredValue9)).spr_u25D1_();
               com.spire.presentation.packages.sprfpd recoveredValue14 = com.spire.presentation.packages.sprfpd.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
               com.spire.presentation.packages.sprfpd recoveredValue15 = recoveredValue14;
               com.spire.presentation.packages.sprpib recoveredValue16 = ((com.spire.presentation.packages.sprfpd)(recoveredValue14)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprpib recoveredValue17 = recoveredValue16;
               byte[] recoveredValue18 = ((com.spire.presentation.packages.sprfpd)(recoveredValue15)).spr_u222E__u2031_();
               java.security.spec.EllipticCurve recoveredValue19 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue16), (byte[])(recoveredValue18));
               java.security.spec.EllipticCurve recoveredValue20 = recoveredValue19;
               java.security.spec.ECParameterSpec recoveredValue33 = new java.security.spec.ECParameterSpec((java.security.spec.EllipticCurve)(recoveredValue20), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue15)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue15)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue15)).spr_u2444__u00AC_())), (int)((((java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue15)).spr_u2507__u2046_()))).intValue())));
               ((com.spire.presentation.packages.sprdmb)(this)).spr_u2020_ = recoveredValue33;
               recoveredValue64 = (com.spire.presentation.packages.sprpib)(recoveredValue17);
               break joinrecoveredValue11;
            } else {
               ((com.spire.presentation.packages.sprdmb)(this)).spr_u2020_ = null;
               com.spire.presentation.packages.sprwc recoveredValue35 = com.spire.presentation.packages.sprbrb.spr_u00A9_;
               com.spire.presentation.packages.sprlpb recoveredValue36 = ((com.spire.presentation.packages.sprwc)(recoveredValue35)).spr_u2515__uFEFF__u2014_();
               com.spire.presentation.packages.sprpib recoveredValue37 = ((com.spire.presentation.packages.sprlpb)(recoveredValue36)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprpib recoveredValue38 = recoveredValue37;
               recoveredValue64 = (com.spire.presentation.packages.sprpib)(recoveredValue38);
               break joinrecoveredValue11;
            }
         } else {
            com.spire.presentation.packages.sprvva recoveredValue40 = ((com.spire.presentation.packages.spruxd)(recoveredValue9)).spr_u25D1_();
            com.spire.presentation.packages.sprtzd recoveredValue41 = (com.spire.presentation.packages.sprtzd)((java.lang.Object)(recoveredValue40));
            com.spire.presentation.packages.sprtzd recoveredValue42 = recoveredValue41;
            com.spire.presentation.packages.sprfpd recoveredValue43 = com.spire.presentation.packages.sprjkc.spr_u2531__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue41));
            com.spire.presentation.packages.sprfpd recoveredValue44 = recoveredValue43;
            com.spire.presentation.packages.sprpib recoveredValue45 = ((com.spire.presentation.packages.sprfpd)(recoveredValue43)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprpib recoveredValue46 = recoveredValue45;
            byte[] recoveredValue47 = ((com.spire.presentation.packages.sprfpd)(recoveredValue44)).spr_u222E__u2031_();
            java.security.spec.EllipticCurve recoveredValue48 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue45), (byte[])(recoveredValue47));
            java.security.spec.EllipticCurve recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.sprmjb recoveredValue62 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprjkc.spr_u2530__u2022_((com.spire.presentation.packages.sprtzd)(recoveredValue42)))), (java.security.spec.EllipticCurve)(recoveredValue49), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue44)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprfpd)(recoveredValue44)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue44)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfpd)(recoveredValue44)).spr_u2507__u2046_())));
            ((com.spire.presentation.packages.sprdmb)(this)).spr_u2020_ = recoveredValue62;
            recoveredValue64 = (com.spire.presentation.packages.sprpib)(recoveredValue46);
            break joinrecoveredValue11;
         }
         }
         com.spire.presentation.packages.sprmra recoveredValue65 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2153__u21A0_();
         com.spire.presentation.packages.sprmra recoveredValue66 = recoveredValue65;
         byte[] recoveredValue67 = ((com.spire.presentation.packages.sprmra)(recoveredValue65)).spr_u00A7__u00AC_();
         byte[] recoveredValue68 = recoveredValue67;
         com.spire.presentation.packages.sprlqe recoveredValue70 = new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue68));
         com.spire.presentation.packages.sprlqe recoveredValue71 = recoveredValue70;
         byte recoveredValue72 = recoveredValue68[0];
         com.spire.presentation.packages.sprxue recoveredValue120;
         joinrecoveredValue73: {
   if (recoveredValue72 != 4) {
            recoveredValue120 = (com.spire.presentation.packages.sprxue)(recoveredValue71);
            break joinrecoveredValue73;
         } else {
            byte recoveredValue75 = recoveredValue68[1];
            int recoveredValue76 = recoveredValue68.length;
            int recoveredValue77 = (recoveredValue76 - 2);
            if (recoveredValue75 != recoveredValue77) {
               recoveredValue120 = (com.spire.presentation.packages.sprxue)(recoveredValue71);
               break joinrecoveredValue73;
            } else {
               byte recoveredValue79 = recoveredValue68[2];
               if (recoveredValue79 == 2) {
                  com.spire.presentation.packages.sprizd recoveredValue81 = new com.spire.presentation.packages.sprizd();
                  int recoveredValue82 = ((com.spire.presentation.packages.sprizd)(recoveredValue81)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue64));
                  int recoveredValue83 = recoveredValue82;
                  int recoveredValue84 = recoveredValue68.length;
                  int recoveredValue85 = (recoveredValue84 - 3);
                  if (recoveredValue82 < recoveredValue85) {
                     recoveredValue120 = (com.spire.presentation.packages.sprxue)(recoveredValue71);
                     break joinrecoveredValue73;
                  } else {
                     com.spire.presentation.packages.sprxue recoveredValue97;
                     tryExitrecoveredValue87: {
               try {
                        com.spire.presentation.packages.sprvva recoveredValue88 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue68));
                        com.spire.presentation.packages.sprxue recoveredValue89 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue88));
                        com.spire.presentation.packages.sprxue recoveredValue90 = recoveredValue89;
                        recoveredValue97 = (com.spire.presentation.packages.sprxue)(recoveredValue90);
                        break tryExitrecoveredValue87;
                     } catch (java.io.IOException recoveredValue92) {
                        java.lang.IllegalArgumentException recoveredValue96 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcxm.spr_u2156__u201C_((java.lang.String)(("<P+M+\u0002+G:M/G+K7EyR,@5K:\u00022G "))))));
                        throw recoveredValue96;
                     }
                     }
                     recoveredValue120 = (com.spire.presentation.packages.sprxue)(recoveredValue97);
                     break joinrecoveredValue73;
                  }
               } else {
                  byte recoveredValue99 = recoveredValue68[2];
                  if (recoveredValue99 != 3) {
                     recoveredValue120 = (com.spire.presentation.packages.sprxue)(recoveredValue71);
                     break joinrecoveredValue73;
                  } else {
                     com.spire.presentation.packages.sprizd recoveredValue102 = new com.spire.presentation.packages.sprizd();
                     int recoveredValue103 = ((com.spire.presentation.packages.sprizd)(recoveredValue102)).spr_u2243__u21C7_((com.spire.presentation.packages.sprpib)(recoveredValue64));
                     int recoveredValue104 = recoveredValue103;
                     int recoveredValue105 = recoveredValue68.length;
                     int recoveredValue106 = (recoveredValue105 - 3);
                     if (recoveredValue103 < recoveredValue106) {
                        recoveredValue120 = (com.spire.presentation.packages.sprxue)(recoveredValue71);
                        break joinrecoveredValue73;
                     } else {
                        com.spire.presentation.packages.sprxue recoveredValue118;
                        tryExitrecoveredValue108: {
                  try {
                           com.spire.presentation.packages.sprvva recoveredValue109 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue68));
                           com.spire.presentation.packages.sprxue recoveredValue110 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue109));
                           com.spire.presentation.packages.sprxue recoveredValue111 = recoveredValue110;
                           recoveredValue118 = (com.spire.presentation.packages.sprxue)(recoveredValue111);
                           break tryExitrecoveredValue108;
                        } catch (java.io.IOException recoveredValue113) {
                           java.lang.IllegalArgumentException recoveredValue117 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcxm.spr_u2156__u201C_((java.lang.String)(("<P+M+\u0002+G:M/G+K7EyR,@5K:\u00022G "))))));
                           throw recoveredValue117;
                        }
                        }
                        recoveredValue120 = (com.spire.presentation.packages.sprxue)(recoveredValue118);
                        break joinrecoveredValue73;
                     }
                  }
               }
            }
         }
         }
         com.spire.presentation.packages.sprhud recoveredValue122 = new com.spire.presentation.packages.sprhud((com.spire.presentation.packages.sprpib)(recoveredValue64), (com.spire.presentation.packages.sprxue)(recoveredValue120));
         com.spire.presentation.packages.sprhud recoveredValue123 = recoveredValue122;
         com.spire.presentation.packages.sprrlb recoveredValue124 = ((com.spire.presentation.packages.sprhud)(recoveredValue123)).spr_u25A8__u21A0_();
         ((com.spire.presentation.packages.sprdmb)(this)).spr_u2031_ = recoveredValue124;
         return;
      } else {
         com.spire.presentation.packages.sprmra recoveredValue125 = ((com.spire.presentation.packages.sprdce)(arg0)).spr_u2153__u21A0_();
         com.spire.presentation.packages.sprmra recoveredValue126 = recoveredValue125;
         java.lang.String recoveredValue127 = "ECGOST3410";
         ((com.spire.presentation.packages.sprdmb)(this)).spr_u203C_ = recoveredValue127;
         com.spire.presentation.packages.sprxue recoveredValue139;
         tryExitrecoveredValue128: {
   try {
            byte[] recoveredValue129 = ((com.spire.presentation.packages.sprmra)(recoveredValue126)).spr_u00A7__u00AC_();
            com.spire.presentation.packages.sprvva recoveredValue130 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue129));
            com.spire.presentation.packages.sprxue recoveredValue131 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue130));
            com.spire.presentation.packages.sprxue recoveredValue132 = recoveredValue131;
            recoveredValue139 = (com.spire.presentation.packages.sprxue)(recoveredValue132);
            break tryExitrecoveredValue128;
         } catch (java.io.IOException recoveredValue134) {
            java.lang.IllegalArgumentException recoveredValue138 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprhsh.spr_u2156__u201C_((java.lang.String)(("63!.!a!$0.%$!(=&s1&#?(0a8$*"))))));
            throw recoveredValue138;
         }
         }
         byte[] recoveredValue140 = ((com.spire.presentation.packages.sprxue)(recoveredValue139)).spr_u222D__u21C6_();
         byte[] recoveredValue141 = recoveredValue140;
         byte[] recoveredValue142 = new byte[32];
         byte[] recoveredValue143 = recoveredValue142;
         byte[] recoveredValue144 = new byte[32];
         byte[] recoveredValue145 = recoveredValue144;
         int recoveredValue146 = 0;
         int recoveredValue147 = (int)(recoveredValue146);
         int recoveredValue148 = (int)(0);
         looprecoveredValue149: while (true) {
            int recoveredValue150 = recoveredValue143.length;
            if (recoveredValue148 == recoveredValue150) {
               int recoveredValue151 = 0;
               int recoveredValue152 = (int)(recoveredValue151);
               int recoveredValue153 = (int)(0);
               looprecoveredValue154: while (true) {
                  int recoveredValue155 = recoveredValue145.length;
                  if (recoveredValue153 == recoveredValue155) {
                     com.spire.presentation.packages.sprsme recoveredValue160 = new com.spire.presentation.packages.sprsme((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)((((com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprdce)(arg0)).spr_u203B__u21AE_()))).spr_u25D1_()))))));
                     ((com.spire.presentation.packages.sprdmb)(this)).spr_u2026_ = recoveredValue160;
                     com.spire.presentation.packages.sprsme recoveredValue161 = ((com.spire.presentation.packages.sprdmb)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtzd recoveredValue162 = ((com.spire.presentation.packages.sprsme)(recoveredValue161)).spr_u25D1__u222B_();
                     java.lang.String recoveredValue163 = com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)(recoveredValue162));
                     com.spire.presentation.packages.sprlsb recoveredValue164 = com.spire.presentation.packages.sprisb.spr_u2550__u2031_((java.lang.String)(recoveredValue163));
                     com.spire.presentation.packages.sprlsb recoveredValue165 = recoveredValue164;
                     com.spire.presentation.packages.sprpib recoveredValue166 = ((com.spire.presentation.packages.sprlsb)(recoveredValue164)).spr_u00AC__u203C_();
                     com.spire.presentation.packages.sprpib recoveredValue167 = recoveredValue166;
                     byte[] recoveredValue168 = ((com.spire.presentation.packages.sprlsb)(recoveredValue165)).spr_u222E__u2031_();
                     java.security.spec.EllipticCurve recoveredValue169 = com.spire.presentation.packages.sprijc.spr_u2508__u2030_((com.spire.presentation.packages.sprpib)(recoveredValue166), (byte[])(recoveredValue168));
                     java.security.spec.EllipticCurve recoveredValue170 = recoveredValue169;
                     java.math.BigInteger recoveredValue172 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue143));
                     java.math.BigInteger recoveredValue174 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue145));
                     com.spire.presentation.packages.sprrlb recoveredValue175 = ((com.spire.presentation.packages.sprpib)(recoveredValue167)).spr_u2545__u203C_((java.math.BigInteger)(recoveredValue172), (java.math.BigInteger)(recoveredValue174), (boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprdmb)(this)).spr_u2031_ = recoveredValue175;
                     com.spire.presentation.packages.sprmjb recoveredValue190 = new com.spire.presentation.packages.sprmjb((java.lang.String)((com.spire.presentation.packages.sprste.spr_u251A__u2031_((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprsme)((((com.spire.presentation.packages.sprdmb)(this)).spr_u2026_))).spr_u25D1__u222B_()))))), (java.security.spec.EllipticCurve)(recoveredValue170), (java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue165)).spr_u2584__u2020_()))).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprrlb)((((com.spire.presentation.packages.sprlsb)(recoveredValue165)).spr_u2584__u2020_()))).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue165)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsb)(recoveredValue165)).spr_u2507__u2046_())));
                     ((com.spire.presentation.packages.sprdmb)(this)).spr_u2020_ = recoveredValue190;
                     return;
                  } else {
                     int recoveredValue191 = (63 - recoveredValue152);
                     byte recoveredValue192 = recoveredValue141[recoveredValue191];
                     int recoveredValue193 = recoveredValue152 + (1);
                     recoveredValue145[recoveredValue152] = recoveredValue192;
                     int recoveredValue194 = (int)(recoveredValue193);
                     int recoveredValue195 = (int)(recoveredValue193);
                     recoveredValue152 = recoveredValue194;
                     recoveredValue153 = recoveredValue195;
                     continue looprecoveredValue154;
                  }
               }
            } else {
               int recoveredValue196 = (31 - recoveredValue147);
               byte recoveredValue197 = recoveredValue141[recoveredValue196];
               int recoveredValue198 = recoveredValue147 + (1);
               recoveredValue143[recoveredValue147] = recoveredValue197;
               int recoveredValue199 = (int)(recoveredValue198);
               int recoveredValue200 = (int)(recoveredValue198);
               recoveredValue147 = recoveredValue199;
               recoveredValue148 = recoveredValue200;
               continue looprecoveredValue149;
            }
         }
      }
   }
}
