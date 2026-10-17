package com.spire.presentation.packages;


import com.spire.presentation.packages.spraem;
import com.spire.presentation.packages.sprccm;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprffm;
import com.spire.presentation.packages.sprge;
import com.spire.presentation.packages.sprgkaa;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprhk;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.sprjn;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprnfm;
import com.spire.presentation.packages.sprpim;
import com.spire.presentation.packages.sprrcm;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprssa;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtfm;
import com.spire.presentation.packages.sprunl;
import com.spire.presentation.packages.sprwzl;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxsl;
import com.spire.presentation.packages.sprznl;
import com.spire.presentation.packages.sprzxl;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;

public class sprpxl implements sprjn, Serializable {
   private static final long spr_u2020_ = 20170722001L;
   private transient spraem spr_u2026_;
   private transient sprhgm spr_u203C_;
   private transient sprffm spr_u201D_;
   private transient boolean spr_u2031_;

   public Date spr_u21C6__u21A0_/* $VF was: spr⇆↠ */() {
      return this.spr_u201D_.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public sprffm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u201D_;
   }

   public Collection spr_u06E9__u21AE_/* $VF was: spr۩↮ */() {
      sprpim[] asprpim = this.spr_u201D_.spr_u06E9__u21AE_/* $VF was: spr۩↮ */();
      ArrayList arraylist = new ArrayList(asprpim.length);
      spraem spraem = this.spr_u2026_;

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u201D_.spr_u2524__u21AE_/* $VF was: spr┤↮ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         sprpim sprpim = (sprpim)enumeration.nextElement();
         sprxsl sprxsl = new sprxsl(sprpim, this.spr_u2031_, spraem);
         arraylist.add(sprxsl);
         spraem = sprxsl.spr_u222C__u21AE_/* $VF was: spr∬↮ */();
      }

      return arraylist;
   }

   public boolean spr_u2510__u2500_/* $VF was: spr┐─ */(sprhk sprhk) throws sprunl {
      sprtfm sprtfmx;
      sprtfm sprtfmx__local49_14 = sprtfmx = this.spr_u201D_.spr_u257E__u21AE_/* $VF was: spr╾↮ */();
      sprccm sprccm = com.spire.presentation.packages.sprccm.spr_u2122__u222C_/* $VF was: spr™∬ */(sprtfmx__local49_14.spr_u25A1__u201D_/* $VF was: spr□” */());
      sprnfm sprnfm = com.spire.presentation.packages.sprnfm.spr_u2122__u222C_/* $VF was: spr™∬ */(sprtfmx__local49_14.spr_u25A1__u201D_/* $VF was: spr□” */());

      sprge sprge;
      try {
         OutputStream outputstream = (sprge = sprhk.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprccm.spr_u201C_/* $VF was: spr“ */())))
            .spr_u233C_/* $VF was: spr⌼ */();
         sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtfmx__local49_14.spr_u201C_/* $VF was: spr“ */());
         sprrvm sprrvm = new sprrvm();
         int i = 1;
         if (sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0) instanceof sprktm) {
            i++;
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
         }

         int j;
         for (int k = j = i; k != sprszm.spr_u2339_/* $VF was: spr⌹ */() - 1; k = j) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(j++));
         }

         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprzxl.spr_u2529__u2476_/* $VF was: spr┩⑶ */(0, sprtfmx__local49_14.spr_u25A1__u201D_/* $VF was: spr□” */()));
         new sprcen(sprrvm).spr_u2512__u222D_/* $VF was: spr┒∭ */(outputstream, "DER");
         outputstream.close();
      } catch (Exception exception) {
         throw new sprunl(
            new StringBuilder().insert(0, sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("54!8,?`./z0(/9%)3z33'4!.5(%``")).append(exception.getMessage()).toString(),
            exception
         );
      }

      return sprge.spr_u2519_/* $VF was: spr┙ */(sprnfm.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public boolean spr_u233C__u2327_/* $VF was: spr⌼⌧ */(sprhk sprhk) throws sprunl {
      sprtfm sprtfm;
      if (!sprzxl.spr_u222D__u233C_/* $VF was: spr∭⌼ */((sprtfm = this.spr_u201D_.spr_u257E__u21AE_/* $VF was: spr╾↮ */()).spr_u2046_/* $VF was: spr⁆ */(), this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */())) {
         throw new sprunl(sprgkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\&H!N;Z=JoF!Y.C&Ko\u0002oN#H ]&['BoF+J![&I&J=\u000f\"F<B.[,G"));
      }

      sprge sprge;
      try {
         OutputStream outputstream = (sprge = sprhk.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprtfm.spr_u2046_/* $VF was: spr⁆ */())).spr_u233C_/* $VF was: spr⌼ */();
         sprtfm.spr_u2512__u222D_/* $VF was: spr┒∭ */(outputstream, "DER");
         outputstream.close();
      } catch (Exception exception) {
         throw new sprunl(
            new StringBuilder().insert(0, sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("54!8,?`./z0(/9%)3z33'4!.5(%``")).append(exception.getMessage()).toString(),
            exception
         );
      }

      return sprge.spr_u2519_/* $VF was: spr┙ */(this.spr_u201D_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2022_/* $VF was: spr• */());
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprpxl(sprffm sprffm) {
      this.spr_u251F__u2476_/* $VF was: spr┟⑶ */(sprffm);
   }

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem) : null;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprpxl)) {
         return false;
      }

      sprpxl sprpxl = (sprpxl)object;
      return this.spr_u201D_.equals(sprpxl.spr_u201D_);
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u203C_ != null;
   }

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprzxl.spr_u258B__u222E_/* $VF was: spr▋∮ */(this.spr_u203C_);
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprzxl.spr_u250A__u2476_/* $VF was: spr┊⑶ */(this.spr_u203C_);
   }

   public sprpxl(InputStream inputstream) throws IOException {
      this(spr_u2518__u21AE_/* $VF was: spr┘↮ */(inputstream));
   }

   public sprhgm spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u203C_;
   }

   public Date spr_u250B__u21A0_/* $VF was: spr┋↠ */() {
      sprrcm sprrcm;
      return (sprrcm = this.spr_u201D_.spr_u250B__u21A0_/* $VF was: spr┋↠ */()) != null ? sprrcm.spr_u2557__u2031_/* $VF was: spr╗‱ */() : null;
   }

   public sprpxl(byte[] abyte) throws IOException {
      this(spr_u2518__u21AE_/* $VF was: spr┘↮ */(new ByteArrayInputStream(abyte)));
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprzxl.spr_u258E__u2476_/* $VF was: spr▎⑶ */(this.spr_u203C_);
   }

   public sprxsl spr_u215B__u21AE_/* $VF was: spr⅛↮ */(BigInteger biginteger) {
      spraem spraem = this.spr_u2026_;
      Enumeration enumeration = this.spr_u201D_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();

      while (enumeration.hasMoreElements()) {
         sprpim sprpim;
         if ((sprpim = (sprpim)enumeration.nextElement()).spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(biginteger)) {
            return new sprxsl(sprpim, this.spr_u2031_, spraem);
         }

         sprrdm sprrdm;
         if (this.spr_u2031_ && sprpim.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprrdm = sprpim.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u201C_)) != null) {
            spraem = spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
         }
      }

      return null;
   }

   private static /* synthetic */ sprffm spr_u2518__u21AE_(InputStream arg0) throws IOException {
        try {
            sprxgf sprxgf2 = new sprrzm(arg0, true).spr_u2500__uFEFF__u2014_();
            if (sprxgf2 == null) {
                throw new IOException(sprgkaa.spr_u2156__u201C_((String)"!@oL A;J![oI Z!K"));
            }
            return sprffm.spr_u2531__u201C_((Object)sprxgf2);
        }
        catch (ClassCastException classCastException) {
            throw new sprznl(new StringBuilder().insert(0, sprssa.spr_u2156__u201C_((String)"7!6&527%>`>!.!``")).append(classCastException.getMessage()).toString(), (Throwable)classCastException);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new sprznl(new StringBuilder().insert(0, sprgkaa.spr_u2156__u201C_((String)"\"N#I ]\"J+\u000f+N;Nu\u000f")).append(illegalArgumentException.getMessage()).toString(), (Throwable)illegalArgumentException);
        }
    }

   private void spr_u251F__u2476_(com.spire.presentation.packages.sprffm arg0) {
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprtfm recoveredValue0 = ((com.spire.presentation.packages.sprffm)(arg0)).spr_u257E__u21AE_();
      com.spire.presentation.packages.sprhgm recoveredValue1 = ((com.spire.presentation.packages.sprtfm)(recoveredValue0)).spr_u25A1__u201D_();
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprhgm recoveredValue2 = this.spr_u203C_;
      boolean recoveredValue3 = com.spire.presentation.packages.sprpxl.spr_u2501__u2500_((com.spire.presentation.packages.sprhgm)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      com.spire.presentation.packages.spraem recoveredValue8 = new com.spire.presentation.packages.spraem((com.spire.presentation.packages.sprigm)((new com.spire.presentation.packages.sprigm((com.spire.presentation.packages.sprnbm)((((com.spire.presentation.packages.sprffm)(arg0)).spr_u2022_()))))));
      this.spr_u2026_ = recoveredValue8;
      return;
   }

   private static boolean spr_u2501__u2500_(com.spire.presentation.packages.sprhgm arg0) {
      if (arg0 != null) {
         com.spire.presentation.packages.sprlem recoveredValue0 = com.spire.presentation.packages.sprrdm.spr_uFE3B_;
         com.spire.presentation.packages.sprrdm recoveredValue1 = ((com.spire.presentation.packages.sprhgm)(arg0)).spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(recoveredValue0));
         com.spire.presentation.packages.sprrdm recoveredValue2 = recoveredValue1;
         if (recoveredValue1 == null) {
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprrdm)(recoveredValue2)).spr_u251E__u21AE_();
            com.spire.presentation.packages.sprwzl recoveredValue4 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprwzl)(recoveredValue4)).spr_u258A__u21AE_();
            if ((recoveredValue5 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
