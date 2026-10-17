package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcje;
import com.spire.presentation.packages.sprege;
import com.spire.presentation.packages.sprfje;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprppba;
import com.spire.presentation.packages.sprszd;
import com.spire.presentation.packages.sprtie;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruhe;
import com.spire.presentation.packages.sprune;
import com.spire.presentation.packages.sprwke;
import com.spire.presentation.packages.spryee;
import java.util.HashSet;
import com.spire.presentation.SaveToImageOption;
import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class spruqb extends X509CRLEntry {
   private int spr_u2026_;
   private boolean spr_u203C_;
   private spruhe spr_u201D_;
   private sprege spr_u2031_;

   @Override
   public X500Principal getCertificateIssuer() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      try {
         return new X500Principal(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      if (!this.spr_u203C_) {
         this.spr_u2026_ = super.hashCode();
         this.spr_u203C_ = true;
      }

      return this.spr_u2026_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof spruqb) {
         spruqb spruqb = (spruqb)object;
         return this.spr_u2031_.equals(spruqb.spr_u2031_);
      } else {
         return super.equals(this);
      }
   }

   @Override
   public Date getRevocationDate() {
      return this.spr_u2031_.spr_u2504__u2030_/* $VF was: spr┄‰ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public spruqb(sprege sprege, boolean i, spruhe spruhe) {
      this.spr_u2031_ = sprege;
      this.spr_u201D_ = this.spr_u2584__u2030_/* $VF was: spr▄‰ */((boolean)i, spruhe);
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
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */(",}.qng%d!f!`/f"));
      stringbuffer.append(SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(")G)G)G|\u0014l\u0015J\u0002{\u0013`\u0001`\u0004h\u0013l])"))
         .append(this.getSerialNumber())
         .append(s);
      stringbuffer.append(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("4`4`4`42q6{#u4}/z\u0004u4qz4")).append(this.getRevocationDate()).append(s);
      stringbuffer.append(SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("G)G)G)Gj\u0002{\u0013`\u0001`\u0004h\u0013l.z\u0014|\u0002{])"))
         .append(this.getCertificateIssuer())
         .append(s);
      sprszd sprszd = this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */();
      Enumeration enumeration;
      if (sprszd != null && (enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
         stringbuffer.append(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("`4`w2x\u0005z4f9Q8`%z3}/z3.")).append(s);

         while (enumeration.hasMoreElements()) {
            sprtzd sprtzd = (sprtzd)enumeration.nextElement();
            sprtie sprtie;
            if ((sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte = sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprgle sprgle = new sprgle(abyte);
               stringbuffer.append(SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("G)G)G)G)G)G)G)G)G)G)G)Gj\u0015`\u0013`\u0004h\u000b!"))
                  .append(sprtie.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("i4"));

               try {
                  if (sprtzd.equals(sprfje.spr_uFEFF__u2014_)) {
                     stringbuffer.append(sprwke.spr_u2531__u201C_/* $VF was: spr┱“ */(sprune.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))).append(s);
                  } else if (sprtzd.equals(sprfje.spr_u2030_)) {
                     stringbuffer.append(SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("$l\u0015}\u000eo\u000ej\u0006}\u0002)\u000ez\u0014|\u0002{])"))
                        .append(spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  } else {
                     stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("46u,a%4}4"))
                        .append(sprcje.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0011h\u000b|\u0002)Z)"))
                     .append(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */(">j>j>"))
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
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   public spruqb(sprege sprege) {
      this.spr_u2031_ = sprege;
      this.spr_u201D_ = null;
   }

   @Override
   public BigInteger getSerialNumber() {
      return this.spr_u2031_.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public boolean hasExtensions() {
      return this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */() != null;
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprtie sprtie;
      if ((sprtie = this.spr_u2530__u201D_/* $VF was: spr┰” */(new sprtzd(s))) != null) {
         try {
            return sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new RuntimeException(
               new StringBuilder()
                  .insert(0, SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0015{\b{Gl\tj\bm\u000eg\u0000)"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      return (set = this.getCriticalExtensionOIDs()) != null && !set.isEmpty();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 1;
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   private /* synthetic */ Set spr_u253D__u201C_(boolean arg0) {
        sprszd sprszd2 = this.spr_u2031_.spr_u25A1__u201D_();
        if (sprszd2 != null) {
            HashSet<String> hashSet = new HashSet<String>();
            Enumeration enumeration = sprszd2.spr_u201C__u21C7_();
            while (enumeration.hasMoreElements()) {
                sprtzd sprtzd2 = (sprtzd)enumeration.nextElement();
                sprtie sprtie2 = sprszd2.spr_u2530__u201D_(sprtzd2);
                if (arg0 != sprtie2.spr_u2013__u21C7_()) continue;
                hashSet.add(sprtzd2.spr_u2539__u2018_());
            }
            return hashSet;
        }
        return null;
    }

   private com.spire.presentation.packages.sprtie spr_u2530__u201D_(com.spire.presentation.packages.sprtzd arg0) {
      com.spire.presentation.packages.sprege recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprszd recoveredValue1 = ((com.spire.presentation.packages.sprege)(recoveredValue0)).spr_u25A1__u201D_();
      com.spire.presentation.packages.sprszd recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (com.spire.presentation.packages.sprtie)(null);
      } else {
         com.spire.presentation.packages.sprtie recoveredValue3 = ((com.spire.presentation.packages.sprszd)(recoveredValue2)).spr_u2530__u201D_((com.spire.presentation.packages.sprtzd)(arg0));
         return (com.spire.presentation.packages.sprtie)(recoveredValue3);
      }
   }

   private com.spire.presentation.packages.spruhe spr_u2584__u2030_(boolean arg0, com.spire.presentation.packages.spruhe arg1) {
      if (!((arg0 ? 1 : 0) != 0)) {
         return (com.spire.presentation.packages.spruhe)(null);
      }
      com.spire.presentation.packages.sprtzd recoveredValue0 = com.spire.presentation.packages.sprtie.spr_u203B_;
      com.spire.presentation.packages.sprtie recoveredValue1 = this.spr_u2530__u201D_((com.spire.presentation.packages.sprtzd)(recoveredValue0));
      com.spire.presentation.packages.sprtie recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 != null)) {
         return (com.spire.presentation.packages.spruhe)(arg1);
      }
      try {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprtie)(recoveredValue2)).spr_u251E__u21AE_();
         com.spire.presentation.packages.spryee recoveredValue4 = com.spire.presentation.packages.spryee.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprmee[] recoveredValue5 = ((com.spire.presentation.packages.spryee)(recoveredValue4)).spr_u2542__u2019_();
         com.spire.presentation.packages.sprmee[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = recoveredValue6.length;
            if (recoveredValue9 >= recoveredValue11) {
               return (com.spire.presentation.packages.spruhe)(null);
            } else {
               com.spire.presentation.packages.sprmee recoveredValue12 = recoveredValue6[recoveredValue8];
               int recoveredValue13 = ((com.spire.presentation.packages.sprmee)(recoveredValue12)).spr_u2502__uFEFF__u2014_();
               if (!(recoveredValue13 != 4)) {
                  com.spire.presentation.packages.sprmee recoveredValue14 = recoveredValue6[recoveredValue8];
                  com.spire.presentation.packages.spra recoveredValue15 = ((com.spire.presentation.packages.sprmee)(recoveredValue14)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.spruhe recoveredValue16 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
                  return (com.spire.presentation.packages.spruhe)(recoveredValue16);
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
         return (com.spire.presentation.packages.spruhe)(null);
      }
   }
}
