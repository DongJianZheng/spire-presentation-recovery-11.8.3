package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprcpc extends X509CRLEntry {
   private int spr_u2026_;
   private spruhe spr_u203C_;
   private boolean spr_u201D_;
   private sprege spr_u2031_;

   // $VF: synthetic method
   private sprtie spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd arg0) {
      sprszd var2;
      return (var2 = this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */()) != null ? var2.spr_u2530__u201D_/* $VF was: spr┰” */(arg0) : null;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0011.\u001dn\u000b%\b!\n!\f/\n"));
      stringbuffer.append(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ososos: *!\f6='&5&0.'*io")).append(this.getSerialNumber()).append(s);
      stringbuffer.append(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("X`X`X`X2\u001d6\u0017#\u00194\u0011/\u0016\u0004\u00194\u001dzX"))
         .append(this.getRevocationDate())
         .append(s);
      stringbuffer.append(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("sososos,6='&5&0.'*\u001a< :6=io")).append(this.getCertificateIssuer()).append(s);
      sprszd sprszd = this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */();
      Enumeration enumeration;
      if (sprszd != null && (enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
         stringbuffer.append(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("`X`\u001b2\u0014\u0005\u00164\n9=8\f%\u00163\u0011/\u00163B")).append(s);

         while (enumeration.hasMoreElements()) {
            sprtzd sprtzd = (sprtzd)enumeration.nextElement();
            sprtie sprtie;
            if ((sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte = sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprgle sprgle = new sprgle(abyte);
               stringbuffer.append(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("sososososososososososos,!&'&0.?g"))
                  .append(sprtie.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("iX"));

               try {
                  if (sprtzd.equals(sprfje.spr_uFEFF__u2014_)) {
                     stringbuffer.append(sprwke.spr_u2531__u201C_/* $VF was: spr┱“ */(sprune.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))).append(s);
                  } else if (sprtzd.equals(sprfje.spr_u2030_)) {
                     stringbuffer.append(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010*!;:):,2;6o:< :6=io"))
                        .append(spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  } else {
                     stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("X6\u0019,\r%X}X"))
                        .append(sprcje.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o%.?:6ono")).append(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("RjRjR")).append(s);
               }
            } else {
               stringbuffer.append(s);
            }
         }
      }

      return stringbuffer.toString();
   }

   @Override
   public int hashCode() {
      if (!this.spr_u201D_) {
         this.spr_u2026_ = super.hashCode();
         this.spr_u201D_ = true;
      }

      return this.spr_u2026_;
   }

   public sprcpc(sprege sprege) {
      this.spr_u2031_ = sprege;
      this.spr_u203C_ = null;
   }

   @Override
   public byte[] getEncoded() throws CRLException {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   @Override
   public Date getRevocationDate() {
      return this.spr_u2031_.spr_u2504__u2030_/* $VF was: spr┄‰ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   // $VF: synthetic method
   private spruhe spr_u2584__u2030_/* $VF was: spr▄‰ */(boolean arg0, spruhe arg1) {
      if (!arg0) {
         return null;
      }

      sprtie var3;
      if ((var3 = this.spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u203B_)) == null) {
         return arg1;
      }

      try {
         sprmee[] var4 = spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(var3.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */();

         int var5;
         for (int var10000 = var5 = 0; var10000 < var4.length; var10000 = ++var5) {
            if (var4[var5].spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 4) {
               return spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(var4[var5].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
            }
         }

         return null;
      } catch (Exception var6) {
         return null;
      }
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public BigInteger getSerialNumber() {
      return this.spr_u2031_.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprtie sprtie;
      if ((sprtie = this.spr_u2530__u201D_/* $VF was: spr┰” */(new sprtzd(s))) != null) {
         try {
            return sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new RuntimeException(
               new StringBuilder().insert(0, sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("*!=<=s*=,<+:!4o")).append(exception.toString()).toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean hasExtensions() {
      return this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */() != null;
   }

   public sprcpc(sprege sprege, boolean i, spruhe spruhe) {
      this.spr_u2031_ = sprege;
      this.spr_u203C_ = this.spr_u2584__u2030_/* $VF was: spr▄‰ */((boolean)i, spruhe);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprcpc) {
         sprcpc sprcpc = (sprcpc)object;
         return this.spr_u2031_.equals(sprcpc.spr_u2031_);
      } else {
         return super.equals(this);
      }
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

   // $VF: synthetic method
   private Set spr_u253D__u201C_/* $VF was: spr┽“ */(boolean arg0) {
      sprszd var2;
      if ((var2 = this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Set var3 = new HashSet();
         Enumeration var4 = var2.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

         while (var4.hasMoreElements()) {
            sprtzd var5 = (sprtzd)var4.nextElement();
            sprtie var6 = var2.spr_u2530__u201D_/* $VF was: spr┰” */(var5);
            if (arg0 == var6.spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
               var3.add(var5.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      return (set = this.getCriticalExtensionOIDs()) != null && !set.isEmpty();
   }
}
