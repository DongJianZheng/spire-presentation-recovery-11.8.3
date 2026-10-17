package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class sprppd {
   private sprszd spr_u203C_;
   private sprsee spr_u201D_;
   private static final sprcyd[] spr_u2031_;

   static {
      sprcyd[] asprcyd = new sprcyd[0];
      boolean flag = true;
      spr_u2031_ = asprcyd;
   }

   public sprmee spr_uFEFF__u2014__u21AE_/* $VF was: spr﻿—↮ */() {
      return sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u3181__u21C7_/* $VF was: sprㆁ⇇ */().spr_uFEFF__u2014__u21AE_/* $VF was: spr﻿—↮ */());
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprlzd.spr_u2446__u21AE_/* $VF was: spr⑆↮ */(this.spr_u203C_);
   }

   

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprlzd.spr_u244A__u201D_/* $VF was: spr⑊” */(this.spr_u203C_);
   }

   public int spr_u2546__u21AE_/* $VF was: spr╆↮ */() {
      return this.spr_u201D_.spr_u3181__u21C7_/* $VF was: sprㆁ⇇ */().spr_u201D_/* $VF was: spr” */().spr_u2540_/* $VF was: spr╀ */().intValue() + 1;
   }

   public sprcyd[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      if (this.spr_u201D_.spr_u224C__u21C6_/* $VF was: spr≌⇆ */() == null) {
         return spr_u2031_;
      }

      sprbne sprbne;
      if ((sprbne = this.spr_u201D_.spr_u224C__u21C6_/* $VF was: spr≌⇆ */().spr_u2529__u2031_/* $VF was: spr┩‱ */()) == null) {
         return spr_u2031_;
      }

      sprcyd[] asprcyd1 = new sprcyd[sprbne.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprcyd[] asprcyd = asprcyd1;

      int i;
      for (int j = i = 0; j != asprcyd.length; j = i) {
         int k = i;
         sprcyd sprcyd = new sprcyd(sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprcyd[k] = sprcyd;
      }

      return asprcyd;
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u203C_ != null;
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return !this.spr_u222E__u21C7_/* $VF was: spr∮⇇ */() ? null : this.spr_u201D_.spr_u224C__u21C6_/* $VF was: spr≌⇆ */().spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public boolean spr_u222E__u21C7_/* $VF was: spr∮⇇ */() {
      return this.spr_u201D_.spr_u224C__u21C6_/* $VF was: spr≌⇆ */() != null;
   }

   public sprtie spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd sprtzd) {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd) : null;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      new sprope(bytearrayoutputstream).spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this.spr_u201D_);
      return bytearrayoutputstream.toByteArray();
   }

   

   public boolean spr_u2557__u2042_/* $VF was: spr╗⁂ */(sprja sprja) throws sprbud {
      if (!this.spr_u222E__u21C7_/* $VF was: spr∮⇇ */()) {
         throw new sprbud(
            sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "r\fg\u001d~\bgXg\u00173\u000ev\nz\u001ejX`\u0011t\u0016r\ff\nvX|\u00163\r}\u000bz\u001f}\u001dwX|\u001ay\u001dp\f"
            )
         );
      }

      try {
         sprga sprga = sprja.spr_u2446_/* $VF was: spr⑆ */(this.spr_u201D_.spr_u224C__u21C6_/* $VF was: spr≌⇆ */().spr_u2518__u203B_/* $VF was: spr┘※ */());
         sprga.spr_u233C_/* $VF was: spr⌼ */().write(this.spr_u201D_.spr_u3181__u21C7_/* $VF was: sprㆁ⇇ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         return sprga.spr_u2519_/* $VF was: spr┙ */(this.spr_u2046_/* $VF was: spr⁆ */());
      } catch (Exception exception) {
         throw new sprbud(
            new StringBuilder().insert(0, sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("I;O&\\7E,Bc\\1C I0_*B$\f0E$B\"X6^&\u0016c")).append(exception).toString(),
            exception
         );
      }
   }

   public sprtzd spr_u215C__u21AE_/* $VF was: spr⅜↮ */() {
      return !this.spr_u222E__u21C7_/* $VF was: spr∮⇇ */() ? null : this.spr_u201D_.spr_u224C__u21C6_/* $VF was: spr≌⇆ */().spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */();
   }

   public spruqd[] spr_u254B__u21AE_/* $VF was: spr╋↮ */() {
      sprbne sprbne;
      spruqd[] aspruqd1 = new spruqd[(sprbne = this.spr_u201D_.spr_u3181__u21C7_/* $VF was: sprㆁ⇇ */().spr_u254B__u21AE_/* $VF was: spr╋↮ */()).spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      spruqd[] aspruqd = aspruqd1;

      int i;
      for (int j = i = 0; j != aspruqd.length; j = i) {
         int k = i;
         spruqd spruqd = new spruqd(sprjje.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         aspruqd[k] = spruqd;
      }

      return aspruqd;
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprlzd.spr_u2102__u21AE_/* $VF was: sprℂ↮ */(this.spr_u203C_);
   }


   private sprppd(com.spire.presentation.packages.sprgle arg0) throws java.io.IOException {
      super();
      try {
         com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.sprgle)(arg0)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprsee recoveredValue1 = com.spire.presentation.packages.sprsee.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         this.spr_u201D_ = recoveredValue1;
         com.spire.presentation.packages.sprsee recoveredValue2 = ((com.spire.presentation.packages.sprppd)(this)).spr_u201D_;
         if (!(recoveredValue2 != null)) {
            com.spire.presentation.packages.sprqwd recoveredValue6 = new com.spire.presentation.packages.sprqwd((java.lang.String)((com.spire.presentation.packages.sprhna.spr_u2156__u201C_((java.lang.String)(("~\u0019\u007f\u001e|\n~\u001dwXa\u001db\rv\u000bgB3\u0016|Xa\u001db\rv\u000bgXw\u0019g\u00193\u001e|\r}\u001c"))))));
            throw recoveredValue6;
         }
         com.spire.presentation.packages.sprsee recoveredValue7 = ((com.spire.presentation.packages.sprppd)(this)).spr_u201D_;
         com.spire.presentation.packages.sprrke recoveredValue8 = ((com.spire.presentation.packages.sprsee)(recoveredValue7)).spr_u3181__u21C7_();
         com.spire.presentation.packages.sprszd recoveredValue9 = ((com.spire.presentation.packages.sprrke)(recoveredValue8)).spr_u2540__uFE3B_();
         this.spr_u203C_ = recoveredValue9;
         return;
      } catch (java.lang.IllegalArgumentException recoveredValue10) {
         com.spire.presentation.packages.sprqwd recoveredValue20 = new com.spire.presentation.packages.sprqwd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprouaa.spr_u2156__u201C_((java.lang.String)((".M/J,^.I'\f1I2Y&_7\u0016c"))))))))).append((java.lang.String)((((java.lang.IllegalArgumentException)(recoveredValue10)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue10));
         throw recoveredValue20;
      } catch (java.lang.ClassCastException recoveredValue21) {
         com.spire.presentation.packages.sprqwd recoveredValue31 = new com.spire.presentation.packages.sprqwd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhna.spr_u2156__u201C_((java.lang.String)(("\u0015r\u0014u\u0017a\u0015v\u001c3\nv\tf\u001d`\f)X"))))))))).append((java.lang.String)((((java.lang.ClassCastException)(recoveredValue21)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue21));
         throw recoveredValue31;
      } catch (com.spire.presentation.packages.sprwue recoveredValue32) {
         com.spire.presentation.packages.sprqwd recoveredValue42 = new com.spire.presentation.packages.sprqwd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprouaa.spr_u2156__u201C_((java.lang.String)((".M/J,^.I'\f1I2Y&_7\u0016c"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprwue)(recoveredValue32)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue32));
         throw recoveredValue42;
      }
   }

   public sprppd(com.spire.presentation.packages.sprsee arg0) {
      super();
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprrke recoveredValue0 = ((com.spire.presentation.packages.sprsee)(arg0)).spr_u3181__u21C7_();
      com.spire.presentation.packages.sprszd recoveredValue1 = ((com.spire.presentation.packages.sprrke)(recoveredValue0)).spr_u2540__uFE3B_();
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   public sprppd(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprgle recoveredValue1 = new com.spire.presentation.packages.sprgle((byte[])(arg0));
      this((com.spire.presentation.packages.sprgle)(recoveredValue1));
      return;
   }
}
