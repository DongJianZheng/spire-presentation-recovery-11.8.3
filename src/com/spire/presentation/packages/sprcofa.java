package com.spire.presentation.packages;

public final class sprcofa extends sprxnfa {
   @Override
   public int spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(byte[] abyte, int i) throws sprrofa {
      int j = i + 2;
      this.spr_u201D_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      if (this.spr_u201D_ >= 1 && this.spr_u201D_ <= 8) {
         i = j + 2;
         this.spr_u2031_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, j);
         if (this.spr_u2031_ < 1) {
            throw new sprrofa(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eJ9W9\u00189]*\\\"V,\u0018\u001cu\r{'Q;Z$Y9\\z\u000e\u0006]?Y#]*\\.Je"));
         }

         int k = i + 2;
         this.spr_u2026_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
         if (this.spr_u2026_ < 1) {
            throw new sprrofa(sprjyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HJ\u007fW\u007f\u0018\u007f]l\\dVj\u0018ZuK{aQ}ZbY\u007f\\<\u000e@]yYe]l\\hJ#"));
         }

         i = k + 2;
         this.spr_u203C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
         return 8;
      } else {
         throw new sprrofa(sprjyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HJ\u007fW\u007f\u0018\u007f]l\\dVj\u0018ZuK{aQ}ZbY\u007f\\<\u000e@]yYe]l\\hJ#"));
      }
   }
}
