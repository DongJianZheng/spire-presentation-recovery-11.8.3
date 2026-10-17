package com.spire.presentation.packages;


import com.spire.presentation.packages.spraem;
import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprfzl;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.sprjas;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprpgp;
import com.spire.presentation.packages.sprpim;
import com.spire.presentation.packages.sprqvg;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprxgf;
import java.util.HashSet;
import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class spronj extends X509CRLEntry {
   private volatile boolean spr_u2026_;
   private sprnbm spr_u203C_;
   private sprpim spr_u201D_;
   private volatile int spr_u2031_;

   @Override
   public Date getRevocationDate() {
      return this.spr_u201D_.spr_u2504__u2030_/* $VF was: spr┄‰ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprrdm sprrdm;
      if ((sprrdm = this.spr_u2550__u222D_/* $VF was: spr═∭ */(new sprlem(s))) != null) {
         try {
            return sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("F]`@sQjJm\u0005fK`JgLmB9\u0005")).append(exception.toString()).toString()
            );
         }
      } else {
         return null;
      }
   }

   public spronj(sprpim sprpim) {
      this.spr_u201D_ = sprpim;
      this.spr_u203C_ = null;
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      return (set = this.getCriticalExtensionOIDs()) != null && !set.isEmpty();
   }

   @Override
   public X500Principal getCertificateIssuer() {
      if (this.spr_u203C_ == null) {
         return null;
      }

      try {
         return new X500Principal(this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      if (!this.spr_u2026_) {
         this.spr_u2031_ = super.hashCode();
         this.spr_u2026_ = true;
      }

      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof spronj) {
         spronj spronj = (spronj)object;
         return this.spr_u2026_ && spronj.spr_u2026_ && this.spr_u2031_ != spronj.spr_u2031_ ? false : this.spr_u201D_.equals(spronj.spr_u201D_);
      } else {
         return super.equals(this);
      }
   }

   @Override
   public BigInteger getSerialNumber() {
      return this.spr_u201D_.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   public spronj(sprpim sprpim, boolean i, sprnbm sprnbm) {
      this.spr_u201D_ = sprpim;
      this.spr_u203C_ = this.spr_u2122__u233C_/* $VF was: spr™⌼ */((boolean)i, sprnbm);
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0012g\u0012g\u00122A\"@\u0004W5F.T.Q&F\"\bg")).append(this.getSerialNumber()).append(s);
      stringbuffer.append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005#\u0005#\u0005#\u0005q@uJ`DwLlKGDw@9\u0005")).append(this.getRevocationDate()).append(s);
      stringbuffer.append(sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012g\u0012g\u0012g\u0012$W5F.T.Q&F\"{4A2W5\bg")).append(this.getCertificateIssuer()).append(s);
      sprhgm sprhgm = this.spr_u201D_.spr_u25A1__u201D_/* $VF was: spr□” */();
      Enumeration enumeration;
      if (sprhgm != null && (enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
         stringbuffer.append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0005#FqIFKwWz`{QfKpLlKp\u001f")).append(s);

         while (enumeration.hasMoreElements()) {
            sprlem sprlem = (sprlem)enumeration.nextElement();
            sprrdm sprrdm;
            if ((sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte = sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprrzm sprrzm = new sprrzm(abyte);
               stringbuffer.append(
                     sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012g\u0012g\u0012g\u0012g\u0012g\u0012g\u0012g\u0012g\u0012g\u0012g\u0012g\u0012$@.F.Q&^o")
                  )
                  .append(sprrdm.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0005"));

               try {
                  if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u222E_)) {
                     stringbuffer.append(sprfzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprqvg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u201C_)) {
                     stringbuffer.append(sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\"@3[![$S3Wg[4A2W5\bg"))
                        .append(spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  } else {
                     stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005uDoPf\u0005>\u0005"))
                        .append(spregm.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("gD&^2Wg\u000fg"))
                     .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f)\u000f)\u000f"))
                     .append(s);
               }
            } else {
               stringbuffer.append(s);
            }
         }
      }

      return stringbuffer.toString();
   }

   @Override
   public boolean hasExtensions() {
      return this.spr_u201D_.spr_u25A1__u201D_/* $VF was: spr□” */() != null;
   }

   @Override
   public byte[] getEncoded() throws CRLException {
      try {
         return this.spr_u201D_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   private /* synthetic */ Set spr_u253D__u201C_(boolean arg0) {
        sprhgm sprhgm2 = this.spr_u201D_.spr_u25A1__u201D_();
        if (sprhgm2 != null) {
            HashSet<String> hashSet = new HashSet<String>();
            Enumeration enumeration = sprhgm2.spr_u201C__u21C7_();
            while (enumeration.hasMoreElements()) {
                sprlem sprlem2 = (sprlem)enumeration.nextElement();
                sprrdm sprrdm2 = sprhgm2.spr_u2550__u222D_(sprlem2);
                if (arg0 != sprrdm2.spr_u2013__u21C7_()) continue;
                hashSet.add(sprlem2.spr_u2539__u2018_());
            }
            return hashSet;
        }
        return null;
    }

   private com.spire.presentation.packages.sprrdm spr_u2550__u222D_(com.spire.presentation.packages.sprlem arg0) {
      com.spire.presentation.packages.sprpim recoveredValue0 = this.spr_u201D_;
      com.spire.presentation.packages.sprhgm recoveredValue1 = ((com.spire.presentation.packages.sprpim)(recoveredValue0)).spr_u25A1__u201D_();
      com.spire.presentation.packages.sprhgm recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (com.spire.presentation.packages.sprrdm)(null);
      } else {
         com.spire.presentation.packages.sprrdm recoveredValue3 = ((com.spire.presentation.packages.sprhgm)(recoveredValue2)).spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(arg0));
         return (com.spire.presentation.packages.sprrdm)(recoveredValue3);
      }
   }

   private com.spire.presentation.packages.sprnbm spr_u2122__u233C_(boolean arg0, com.spire.presentation.packages.sprnbm arg1) {
      if (!((arg0 ? 1 : 0) != 0)) {
         return (com.spire.presentation.packages.sprnbm)(null);
      }
      com.spire.presentation.packages.sprlem recoveredValue0 = com.spire.presentation.packages.sprrdm.spr_u201C_;
      com.spire.presentation.packages.sprrdm recoveredValue1 = this.spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(recoveredValue0));
      com.spire.presentation.packages.sprrdm recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 != null)) {
         return (com.spire.presentation.packages.sprnbm)(arg1);
      }
      try {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprrdm)(recoveredValue2)).spr_u251E__u21AE_();
         com.spire.presentation.packages.spraem recoveredValue4 = com.spire.presentation.packages.spraem.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprigm[] recoveredValue5 = ((com.spire.presentation.packages.spraem)(recoveredValue4)).spr_u2542__u2019_();
         com.spire.presentation.packages.sprigm[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = recoveredValue6.length;
            if (recoveredValue9 >= recoveredValue11) {
               return (com.spire.presentation.packages.sprnbm)(null);
            } else {
               com.spire.presentation.packages.sprigm recoveredValue12 = recoveredValue6[recoveredValue8];
               int recoveredValue13 = ((com.spire.presentation.packages.sprigm)(recoveredValue12)).spr_u2502__uFEFF__u2014_();
               if (!(recoveredValue13 != 4)) {
                  com.spire.presentation.packages.sprigm recoveredValue14 = recoveredValue6[recoveredValue8];
                  com.spire.presentation.packages.sprco recoveredValue15 = ((com.spire.presentation.packages.sprigm)(recoveredValue14)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sprnbm recoveredValue16 = com.spire.presentation.packages.sprnbm.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
                  return (com.spire.presentation.packages.sprnbm)(recoveredValue16);
               }
               int recoveredValue17 = recoveredValue8 + (1);
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(recoveredValue17);
               recoveredValue8 = recoveredValue18;
               recoveredValue9 = recoveredValue19;
               continue looprecoveredValue10;
            }
         }
      } catch (java.lang.Exception recoveredValue20) {
         return (com.spire.presentation.packages.sprnbm)(null);
      }
   }
}
