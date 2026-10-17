package com.spire.presentation.packages;

public final class sproxha extends sprvzha {
   public static final String spr_u203C_ = "Signing Time";
   private sprgtja spr_u201D_ = new sprgtja();
   public static final String spr_u2031_ = "1.2.840.113549.1.9.5";

   public sprgtja spr_u2155__u21A1_/* $VF was: spr⅕↡ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u25D0__u2510_/* $VF was: spr◐┐ */() {
      if (this.spr_u201D_.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() <= 1600) {
         throw new sprawja(sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\b\r\u0004\u001b\u0005\u001d"));
      } else if (this.spr_u201D_.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() >= 1950 && this.spr_u201D_.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() < 2050) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = this.spr_u201D_.spr_u21A1__u00A7_/* $VF was: spr↡§ */(sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("LTx`QI}eX@F^"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         astring[1] = sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("^");
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         return new sprosda((byte)23, sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s)).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      } else {
         throw new sprlcia(sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001c=\u00184\u00016\u001d0\u0014Y"));
      }
   }

   public sproxha(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("PCVBQHQ~\\J[D[JaDXH"));
      }

      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.5", "Signing Time"));
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(abyte);
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
   }

   public sproxha(sprgtja sprgtja) {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.5", "Signing Time"));
      sprgtja.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u201D_);
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(this.spr_u25D0__u2510_/* $VF was: spr◐┐ */());
   }

   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) != 23) {
         throw new sprlcia(sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("bjA}\rQyGyM`A\rm^$^q]tBvYaI*"));
      }

      byte[] abyte1 = new sprosda(abyte).spr_u2540_/* $VF was: spr╀ */();
      sprgtja.spr_u2542__u2440__uFEFF__u2014_/* $VF was: spr╂⑀﻿— */(
            sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte1, 0, abyte1.length - 1), sprnjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("LTx`QI}eX@F^"), null
         )
         .spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u201D_);
   }

   public sproxha() {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.5", "Signing Time"));
      sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u201D_);
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(this.spr_u25D0__u2510_/* $VF was: spr◐┐ */());
   }

   @Override
   public void spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia sprxaia) {
      if (sprxaia == null) {
         throw new sprkyja(sproyia.spr_u2156__u201C_/* $VF was: spr⅖“ */("LwCACgB`H`ieYe"));
      }

      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(sprxaia.spr_u2556__u00A9_/* $VF was: spr╖© */());
      this.spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(sprxaia.spr_u232B__u2013_/* $VF was: spr⌫– */());
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(sprxaia.spr_u2556__u00A9_/* $VF was: spr╖© */());
   }
}
