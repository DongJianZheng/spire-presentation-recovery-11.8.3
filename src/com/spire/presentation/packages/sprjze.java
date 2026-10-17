package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

@sprtea
public class sprjze {
   public sprsdm spr_u201D_;
   public sprqxe spr_u2031_;

   public sprjze(sprsdm sprsdm) throws sprahf, IOException {
      this.spr_u201D_ = sprsdm;
      if (sprsdm.spr_u250A__u2021_/* $VF was: spr┊‡ */() != null) {
         this.spr_u2031_ = new sprqxe(sprsdm.spr_u250A__u2021_/* $VF was: spr┊‡ */());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 4 << 3 ^ 3;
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

   public String spr_u21A1__u2021_/* $VF was: spr↡‡ */() {
      if (this.spr_u201D_.spr_u2591__u201D_/* $VF was: spr░” */().spr_u21A1__u2021_/* $VF was: spr↡‡ */() == null) {
         return null;
      }

      StringBuffer stringbuffer = new StringBuffer();
      spruqm spruqm = this.spr_u201D_.spr_u2591__u201D_/* $VF was: spr░” */().spr_u21A1__u2021_/* $VF was: spr↡‡ */();

      int i;
      for (int j = i = 0; j != spruqm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         stringbuffer.append(spruqm.spr_u2554__u2500_/* $VF was: spr╔─ */(i++).spr_u2327_/* $VF was: spr⌧ */());
      }

      return stringbuffer.toString();
   }

   public sprjze(byte[] abyte) throws sprahf, IOException {
      this(new ByteArrayInputStream(abyte));
   }

   public byte[] spr_u2339__u201C_/* $VF was: spr⌹“ */(String s) throws IOException {
      if ("DL".equals(s)) {
         if (this.spr_u2031_ == null) {
            return new sprfdn(this.spr_u201D_.spr_u2591__u201D_/* $VF was: spr░” */()).spr_u2339__u201C_/* $VF was: spr⌹“ */(s);
         }

         sprco[] asprco = new sprco[2];
         boolean flag = true;
         asprco[0] = this.spr_u201D_.spr_u2591__u201D_/* $VF was: spr░” */();
         asprco[1] = this.spr_u2031_.spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */();
         return new sprfdn(asprco).spr_u2339__u201C_/* $VF was: spr⌹“ */(s);
      } else {
         return this.spr_u201D_.spr_u2339__u201C_/* $VF was: spr⌹“ */(s);
      }
   }

   public sprqnm spr_u222D__u2021_/* $VF was: spr∭‡ */() {
      return this.spr_u201D_.spr_u2591__u201D_/* $VF was: spr░” */().spr_u222D__u2021_/* $VF was: spr∭‡ */() != null
         ? new sprqnm(this.spr_u201D_.spr_u2591__u201D_/* $VF was: spr░” */().spr_u222D__u2021_/* $VF was: spr∭‡ */())
         : null;
   }

   public int spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u201D_.spr_u2591__u201D_/* $VF was: spr░” */().spr_u2591__u201D_/* $VF was: spr░” */().intValue();
   }

   public sprjze(sprfdn sprfdn) throws sprahf, IOException {
      try {
         this.spr_u201D_ = sprsdm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprfdn);
         this.spr_u2031_ = new sprqxe(sprlvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprfdn.spr_u2026__u222B_/* $VF was: spr…∫ */(1)));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprahf(
            new StringBuilder()
               .insert(0, sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\"@%C1A&HcX*A&_7M.\\c^&_3C-_&\u0016c"))
               .append(illegalargumentexception)
               .toString(),
            illegalargumentexception
         );
      } catch (ClassCastException classcastexception) {
         throw new sprahf(
            new StringBuilder().insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("MnLiO}MjD/TfMjS{AbP/RjS\u007fOaSj\u001a/")).append(classcastexception).toString(),
            classcastexception
         );
      }
   }

   public sprjze(InputStream inputstream) throws sprahf, IOException {
      this(spr_u2534__u201D_/* $VF was: spr┴” */(inputstream));
   }

   public sprqxe spr_u250A__u2021_/* $VF was: spr┊‡ */() {
      return this.spr_u2031_;
   }

   public void spr_uFE3B__u222E_/* $VF was: spr︻∮ */(sprfbf sprfbf) throws sprahf {
      sprqxe sprqxe;
      if ((sprqxe = this.spr_u250A__u2021_/* $VF was: spr┊‡ */()) != null) {
         spridf spridf = sprqxe.spr_u222C__u201D_/* $VF was: spr∬” */();
         if (sprfbf.spr_u2587__u2013_/* $VF was: spr▇– */() != null && !sprfbf.spr_u2587__u2013_/* $VF was: spr▇– */().equals(spridf.spr_u2587__u2013_/* $VF was: spr▇– */())) {
            throw new sprsff(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^&_3C-_&\f C-X\"E-_c[1C-KcB,B IcZ\"@6Im"));
         }

         if (this.spr_u2591__u201D_/* $VF was: spr░” */() != 0 && this.spr_u2591__u201D_/* $VF was: spr░” */() != 1) {
            throw new sprsff(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("{IbE/S{AbP/T`KjN/F`UaD/Ia\u0000iAfLjD/RjQzE|T!"));
         }

         if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(sprfbf.spr_u2518__u201D_/* $VF was: spr┘” */(), spridf.spr_u2518__u201D_/* $VF was: spr┘” */())) {
            throw new sprsff(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^&_3C-_&\f%C1\f'E%J&^&B7\f.I0_\"K&\f*A3^*B7\f'E$I0Xm"));
         }

         if (!spridf.spr_u2580__u201D_/* $VF was: spr▀” */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprfbf.spr_u2580__u201D_/* $VF was: spr▀” */())) {
            throw new sprsff(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("}E|P`N|E/F`R/DfFiE}EaT/MjS|AhE/IbP}IaT/AcG`RfTgM!"));
         }

         spruem spruemx = sprqxe.spr_u00B6__u2021_/* $VF was: spr¶‡ */().spr_u250F__u2501_/* $VF was: spr┏━ */(sprdl.spr_u2446_);
         spruem spruemx__local145_17 = sprqxe.spr_u00B6__u2021_/* $VF was: spr¶‡ */().spr_u250F__u2501_/* $VF was: spr┏━ */(sprdl.spr_u2590_);
         if (spruemx__local145_17 == null && spruemx__local145_17 == null) {
            throw new sprsff(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-Cc_*K-E-KcO&^7E%E M7IcM7X1E!Y7Ic\\1I0I-Xm"));
         }

         if (spruemx__local145_17 != null && spruemx__local145_17 != null) {
         }

         if (sprfbf.spr_uFE3B__u201D_/* $VF was: spr︻” */() != null && !sprfbf.spr_uFE3B__u201D_/* $VF was: spr︻” */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(spridf.spr_u2527__u2021_/* $VF was: spr┧‡ */())) {
            throw new sprsff(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("[sN\u0000\u007fOcIlY/W}OaG/F`R/RjQzE|T!"));
         }
      } else if (this.spr_u2591__u201D_/* $VF was: spr░” */() == 0 || this.spr_u2591__u201D_/* $VF was: spr░” */() == 1) {
         throw new sprsff(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-CcX*A&\f0X\"A3\f7C(I-\f%C6B'\f\"B'\f,B&\f&T3I X&Hm"));
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   private static com.spire.presentation.packages.sprsdm spr_u2534__u201D_(java.io.InputStream arg0) throws java.io.IOException, com.spire.presentation.packages.sprahf {
      try {
         com.spire.presentation.packages.sprrzm recoveredValue1 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0));
         com.spire.presentation.packages.sprxgf recoveredValue2 = ((com.spire.presentation.packages.sprrzm)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprsdm recoveredValue3 = com.spire.presentation.packages.sprsdm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         return (com.spire.presentation.packages.sprsdm)(recoveredValue3);
      } catch (java.lang.IllegalArgumentException recoveredValue4) {
         com.spire.presentation.packages.sprahf recoveredValue13 = new com.spire.presentation.packages.sprahf((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtar.spr_u2156__u201C_((java.lang.String)(("MnLiO}MjD/TfMjS{AbP/RjS\u007fOaSj\u001a/"))))))))).append((java.lang.Object)(recoveredValue4))))).toString())), (java.lang.Throwable)(recoveredValue4));
         throw recoveredValue13;
      } catch (java.lang.ClassCastException recoveredValue14) {
         com.spire.presentation.packages.sprahf recoveredValue23 = new com.spire.presentation.packages.sprahf((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprouaa.spr_u2156__u201C_((java.lang.String)(("A\"@%C1A&HcX*A&_7M.\\c^&_3C-_&\u0016c"))))))))).append((java.lang.Object)(recoveredValue14))))).toString())), (java.lang.Throwable)(recoveredValue14));
         throw recoveredValue23;
      }
   }
}
