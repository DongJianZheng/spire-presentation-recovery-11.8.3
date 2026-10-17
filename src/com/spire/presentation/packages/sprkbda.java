package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprkbda extends spryuca implements sprtaa {
   private final sprgtja spr_u203C_;
   private final sprnfe spr_u201D_;
   private final sprgtja spr_u2031_ = new sprgtja();

   public sprkbda(sprnfe sprnfe) {
      this.spr_u203C_ = new sprgtja();
      this.spr_u201D_ = sprnfe;

      try {
         sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(
               sprnfe.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u251C__u21C6_/* $VF was: spr├⇆ */().spr_u252B__u21C7_/* $VF was: spr┫⇇ */().spr_u2557__u2031_/* $VF was: spr╗‱ */()
            )
            .spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u203C_);
         sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(
               sprnfe.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u251C__u21C6_/* $VF was: spr├⇆ */().spr_u2517__u21C7_/* $VF was: spr┗⇇ */().spr_u2557__u2031_/* $VF was: spr╗‱ */()
            )
            .spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2031_);
      } catch (Exception exception) {
         throw new sprwdda(sprywz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V*I%S-[d[%K%\u001f7K6J'K1M!\u001f-Qd\\!M0V\"V'^0Ze"), exception);
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

   public sprkbda(byte[] abyte) {
      this(new sprpdja(abyte, false));
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new sprlcia(ioexception.getMessage());
      }
   }

   @Override
   public sprzvca spr_u2022_/* $VF was: spr• */() {
      return new sprzvca(this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2022_/* $VF was: spr• */());
   }

   @Override
   public sprude spr_u2513__u2159_/* $VF was: spr┓⅙ */() {
      return sprude.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u25A1__u201D_/* $VF was: spr□” */());
   }

   @Override
   public sprgtja spr_u2020_/* $VF was: spr† */() {
      return this.spr_u2031_;
   }

   @Override
   public sproxca[] spr_u00B6_/* $VF was: spr¶ */(String s) {
      sprbne sprbne = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2042_/* $VF was: spr⁂ */();
      sprvz sprvz = sprkeda.spr_u2587__u2158_/* $VF was: spr▇⅘ */();

      int i;
      for (int l = i = 0; l != sprbne.spr_u2339_/* $VF was: spr⌹ */(); l = ++i) {
         sproxca sproxcax;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sproxcax = new sproxca(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i))).spr_u232B__u2013_/* $VF was: spr⌫– */(), s)) {
            sprvz.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sproxcax);
         }
      }

      if (sprvz.size() < 1) {
         return null;
      }

      sproxca[] asproxca1 = new sproxca[sprvz.size()];
      boolean flag = true;
      sproxca[] asproxca = asproxca1;

      int j;
      for (int k = j = 0; k < sprvz.size(); k = j) {
         int i1 = j;
         sproxca sproxca = (sproxca)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(j);
         j++;
         asproxca[i1] = sproxca;
      }

      return asproxca;
   }

   public sprkbda(spreen spreen) {
      this(spr_u2536__u2159_/* $VF was: spr┶⅙ */(spreen));
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u201D_/* $VF was: spr” */().spr_u2540_/* $VF was: spr╀ */().intValue() + 1;
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_.spr_u2535__u21C7_/* $VF was: spr┵⇇ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   @Override
   public boolean[] spr_u203B_/* $VF was: spr※ */() {
      sprmra sprmra;
      if ((sprmra = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u203B_/* $VF was: spr※ */()) != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprmra.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
         boolean flag = true;
         boolean[] aboolean = aboolean1;

         int i;
         for (int j = i = 0; j != aboolean.length; j = ++i) {
            aboolean[i] = (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i / 8], 6) & 128 >> i % 8) != 0;
         }

         return aboolean;
      } else {
         return null;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      sprkbda sprkbda;
      return (sprkbda = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprkbda.class)) == null ? false : this.spr_u201D_.equals(sprkbda.spr_u201D_);
   }

   @Override
   public void spr_u2122_/* $VF was: spr™ */() {
      this.spr_u2529__u2018_/* $VF was: spr┩‘ */(sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   @Override
   public void spr_u257C__u2018_/* $VF was: spr╼‘ */(sprhgb sprhgb) {
      if (!this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */().equals(this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2046_/* $VF was: spr⁆ */())) {
         throw new spriwca(
            sprywz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017V#Q%K1M!\u001f%S#P6V0W)\u001f-Qd\\!M0V\"V'^0ZdV*Y+\u001f*P0\u001f7^)Zd^7\u001f+J0Z6\u001f'Z6K-Y-\\%K!")
         );
      }

      sprta sprta;
      (sprta = spreada.spr_u06E9__u2444_/* $VF was: spr۩⑄ */(this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()))
         .spr_u2510_/* $VF was: spr┐ */(false, sprhgb);

      try {
         byte[] abyte = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2018_/* $VF was: spr‘ */();
         sprta.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      } catch (Exception exception) {
         throw new sprnvca(
            sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "$C\u0002^\u0011O\bT\u000f\u001b\u0004U\u0002T\u0005R\u000f\\AX\u0004I\u0015R\u0007R\u0002Z\u0015^AR\u000f]\u000e\u001b\u000eY\u000b^\u0002O"
            ),
            exception
         );
      }

      if (!sprta.spr_u2505_/* $VF was: spr┅ */(this.spr_u2046_/* $VF was: spr⁆ */())) {
         throw new sprjyca(sprywz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o1](V'\u001f/Z=\u001f4M!L!Q0Z \u001f*P0\u001f\"P6\u001f'Z6K-Y-\\%K!\u001f7V#Q%K1M!"));
      }
   }

   @Override
   public void spr_u2529__u2018_/* $VF was: spr┩‘ */(sprgtja sprgtja) {
      if (sprgtja.spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(this.spr_u00A9_/* $VF was: spr© */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()) > 0) {
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0004I\u0015R\u0007R\u0002Z\u0015^A^\u0019K\bI\u0004_AT\u000f\u001b");
         aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_/* $VF was: spr© */());
         throw new sprvcda(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject));
      }

      if (sprgtja.spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(this.spr_u2020_/* $VF was: spr† */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()) < 0) {
         Object[] aobject1 = new Object[2];
         boolean flag1 = true;
         aobject1[0] = sprywz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\!M0V\"V'^0ZdQ+KdI%S-[dJ*K-Sd");
         aobject1[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_/* $VF was: spr† */());
         throw new sprcwca(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject1));
      }
   }

   @Override
   public boolean spr_u2512__u2019_/* $VF was: spr┒’ */(sprgtja sprgtja) {
      return sprgtja.spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(this.spr_u2020_/* $VF was: spr† */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()) >= 0
         && sprgtja.spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(this.spr_u00A9_/* $VF was: spr© */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()) <= 0;
   }

   @Override
   public sproxca[] spr_u2042_/* $VF was: spr⁂ */() {
      sprbne sprbne;
      sproxca[] asproxca1 = new sproxca[(sprbne = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2042_/* $VF was: spr⁂ */()).spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sproxca[] asproxca = asproxca1;

      int i;
      for (int j = i = 0; j != sprbne.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sproxca sproxca = new sproxca(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asproxca[k] = sproxca;
      }

      return asproxca;
   }

   @Override
   public boolean spr_u2511__u2018_/* $VF was: spr┑‘ */() {
      return this.spr_u2512__u2019_/* $VF was: spr┒’ */(sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   @Override
   public sprgtja spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u203C_;
   }

   @Override
   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprqeda spr_u00AE_/* $VF was: spr® */() {
      return new sprqeda((sprbne)this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u00AE_/* $VF was: spr® */().spr_u201C_/* $VF was: spr“ */());
   }

   private static com.spire.presentation.packages.sprnfe spr_u2536__u2159_(com.spire.presentation.packages.spreen arg0) {
      try {
         com.spire.presentation.packages.sprgle recoveredValue2 = new com.spire.presentation.packages.sprgle((java.io.InputStream)((((com.spire.presentation.packages.spreen)(arg0)).spr_u2541__u2502_())));
         com.spire.presentation.packages.sprvva recoveredValue3 = ((com.spire.presentation.packages.sprgle)(recoveredValue2)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprnfe recoveredValue4 = com.spire.presentation.packages.sprnfe.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         return (com.spire.presentation.packages.sprnfe)(recoveredValue4);
      } catch (java.lang.Exception recoveredValue5) {
         com.spire.presentation.packages.sprlcia recoveredValue9 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprrqr.spr_u2156__u201C_((java.lang.String)(("\u0004C\u0002^\u0011O\bT\u000f\u001b\u0005^\u0002T\u0005R\u000f\\AX\u0004I\u0015R\u0007R\u0002Z\u0015^AH\u0015I\u0014X\u0015N\u0013^"))))), (java.lang.Throwable)(recoveredValue5));
         throw recoveredValue9;
      }
   }
}
