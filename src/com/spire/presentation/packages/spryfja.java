package com.spire.presentation.packages;

import java.awt.Font;
import java.io.ByteArrayInputStream;
import java.io.IOException;

public final class spryfja extends sprtjja {
   @Override
   public void dispose() {
      super.spr_u2031_ = null;
   }

   public void spr_u25A7__u232C__uFEFF__u2014_/* $VF was: spr▧⌬﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprquha(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("70\r$\u0004q\u000e7A!\u0000#\u0000<\u0004%\u0004#A8\u0012q\b?\u0002>\u0013#\u00042\u0015"));
      }

      this.spr_u2023__u232D__uFEFF__u2014_/* $VF was: spr‣⌭﻿— */(abyte, abyte.length);
   }

   public void spr_u2155__u232D__uFEFF__u2014_/* $VF was: spr⅕⌭﻿— */(String s) throws spreeja {
      sprgfja sprgfja = new sprgfja(s, 3, 1);

      try {
         Font font = Font.createFont(0, sprgfja.spr_u2541__u2502_/* $VF was: spr╁│ */());
         this.spr_u215A__u232D__uFEFF__u2014_/* $VF was: spr⅚⌭﻿— */(font);
      } catch (Exception exception) {
         throw new spreeja(exception.getMessage());
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public void spr_u2023__u232D__uFEFF__u2014_/* $VF was: spr‣⌭﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprquha(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(F<OiE/\n9K;K$O=O;\n YiC'I&X;O*^"));
      }

      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte, 0, i);
      Font font = null;

      try {
         font = Font.createFont(0, bytearrayinputstream);
         this.spr_u215A__u232D__uFEFF__u2014_/* $VF was: spr⅚⌭﻿— */(font);
      } catch (Exception exception) {
         throw new spreeja(
            sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004\u000f0\u0003=\u0004q\u0015>A2\u00134\u0000%\u0004q\u000b0\u00170O0\u0016%O\u0017\u000e?\u0015\u007f5\u00034\u00145\b1\u0014>\u0017.\u001f5"
            ),
            exception
         );
      }

      ByteArrayInputStream bytearrayinputstream1 = bytearrayinputstream;

      try {
         bytearrayinputstream1.close();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public void spr_u222B__u232E__uFEFF__u2014_/* $VF was: spr∫⌮﻿— */(spreen spreen) {
      if (spreen == null) {
         throw new sprquha(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(F<OiE/\n9K;K$O=O;\n YiC'I&X;O*^"));
      }

      Font font = null;

      try {
         font = Font.createFont(0, spreen.spr_u2541__u2502_/* $VF was: spr╁│ */());
         this.spr_u215A__u232D__uFEFF__u2014_/* $VF was: spr⅚⌭﻿— */(font);
      } catch (Exception exception) {
         throw new spreeja();
      }
   }

   public void spr_u06E9__u232D__uFEFF__u2014_/* $VF was: spr۩⌭﻿— */(sprrgja sprrgja, int i) {
      if (sprrgja == null) {
         throw new sprquha(sprmip.spr_u2156__u201C_/* $VF was: spr⅖“ */("70\r$\u0004q\u000e7A!\u0000#\u0000<\u0004%\u0004#A8\u0012q\b?\u0002>\u0013#\u00042\u0015"));
      }

      this.spr_u2023__u232D__uFEFF__u2014_/* $VF was: spr‣⌭﻿— */((byte[])sprrgja.spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */(), i);
   }

   public void spr_u2158__u232C__uFEFF__u2014_/* $VF was: spr⅘⌬﻿— */(sprrgja sprrgja) {
      if (sprrgja == null) {
         throw new sprquha(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(F<OiE/\n9K;K$O=O;\n YiC'I&X;O*^"));
      }

      this.spr_u25A7__u232C__uFEFF__u2014_/* $VF was: spr▧⌬﻿— */((byte[])sprrgja.spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */());
   }
}
