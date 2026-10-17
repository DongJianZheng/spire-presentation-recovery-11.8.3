package com.spire.presentation.packages;

public final class spriufa extends sprxnfa {
   @Override
   public int spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(byte[] abyte, int i) throws sprrofa {
      int j = i + 4;
      this.spr_u201D_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      if (this.spr_u201D_ >= 1 && this.spr_u201D_ <= 8) {
         i = j + 4;
         this.spr_u2031_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j);
         if (this.spr_u2031_ < 1) {
            throw new sprrofa(
               sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(">+\t6\ty\t<\u001a=\u00127\u001cy,\u0014=\u001a\u00170\u000b;\u00148\t=Hk6<\u000f8\u0013<\u001a=\u001e+U")
            );
         }

         int k = i + 4;
         this.spr_u2026_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         if (this.spr_u2026_ < 1) {
            throw new sprrofa(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012|%a%.%k6j>`0.\u0000C\u0011M;g'l8o%jd<\u001ak#o?k6j2|y"));
         }

         i = k + 4;
         this.spr_u203C_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k);
         return 16;
      } else {
         throw new sprrofa(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012|%a%.%k6j>`0.\u0000C\u0011M;g'l8o%jd<\u001ak#o?k6j2|y"));
      }
   }
}
