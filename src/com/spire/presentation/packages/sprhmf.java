package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

public final class sprhmf implements sprnl, sprjn {
   private final long spr_u2026_;
   private final sprvjf spr_u203C_;
   private final byte[] spr_u201D_;
   private final List<sprbsf> spr_u2031_;

   public List<sprbsf> spr_u2578__u222F_/* $VF was: spr╸∯ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u21C7_/* $VF was: spr⇇ */();
   }

   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u257D__u2046_/* $VF was: spr╽⁆ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u201D_);
   }

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i = this.spr_u203C_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      int j = this.spr_u203C_.spr_u21AE__u2242_/* $VF was: spr↮≂ */().spr_u253E__u2013_/* $VF was: spr┾– */().spr_u251A__u222F_/* $VF was: spr┚∯ */();
      int k = (int)Math.ceil(this.spr_u203C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 8.0);
      int l = i;
      int i1;
      int j1 = (i1 = (this.spr_u203C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / this.spr_u203C_.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */() + j) * i) * this.spr_u203C_.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */();
      byte[] abyte3 = new byte[k + l + j1];
      boolean flag = true;
      byte[] abyte = abyte3;
      int k1 = 0;
      byte[] abyte1 = sprvof.spr_u3028__u222E_/* $VF was: spr〨∮ */(this.spr_u2026_, k);
      sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, abyte1, k1);
      k1 += k;
      sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u201D_, k1);
      k1 += l;

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); k1 += i1) {
         byte[] abyte2 = ((sprbsf)iterator.next()).spr_u21C7_/* $VF was: spr⇇ */();
         iterator1 = iterator;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, abyte2, k1);
      }

      return abyte;
   }


   public sprhmf(com.spire.presentation.packages.sprmtf arg0, com.spire.presentation.packages.sprgkf arg1) {
      this((com.spire.presentation.packages.sprmtf)(arg0));
      return;
   }

   private sprhmf(com.spire.presentation.packages.sprmtf arg0) {
      super();
      com.spire.presentation.packages.sprvjf recoveredValue0 = com.spire.presentation.packages.sprmtf.spr_u215C__u222E_((com.spire.presentation.packages.sprmtf)(arg0));
      this.spr_u203C_ = recoveredValue0;
      com.spire.presentation.packages.sprvjf recoveredValue1 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
      if (!(recoveredValue1 != null)) {
         java.lang.NullPointerException recoveredValue5 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprlsy.spr_u2156__u201C_((java.lang.String)(("Y\u0019[\u0019D\u000b\tE\u0014XG\rE\u0014"))))));
         throw recoveredValue5;
      }
      com.spire.presentation.packages.sprvjf recoveredValue6 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprvjf)(recoveredValue6)).spr_u3027__u222E_();
      int recoveredValue8 = recoveredValue7;
      byte[] recoveredValue9 = com.spire.presentation.packages.sprmtf.spr_u2020__u222F_((com.spire.presentation.packages.sprmtf)(arg0));
      byte[] recoveredValue10 = recoveredValue9;
      if (recoveredValue9 == null) {
         long recoveredValue11 = com.spire.presentation.packages.sprmtf.spr_u3181__u222E_((com.spire.presentation.packages.sprmtf)(arg0));
         this.spr_u2026_ = recoveredValue11;
         byte[] recoveredValue12 = com.spire.presentation.packages.sprmtf.spr_u244A__u222F_((com.spire.presentation.packages.sprmtf)(arg0));
         byte[] recoveredValue13 = recoveredValue12;
         if (recoveredValue12 == null) {
            byte[] recoveredValue14 = new byte[recoveredValue8];
            this.spr_u201D_ = recoveredValue14;
            java.util.List recoveredValue15 = com.spire.presentation.packages.sprmtf.spr_u2516__u222F_((com.spire.presentation.packages.sprmtf)(arg0));
            java.util.List recoveredValue16 = recoveredValue15;
            if (!(recoveredValue15 == null)) {
               this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprbsf>)(recoveredValue16);
               return;
            }
            java.util.ArrayList recoveredValue18 = new java.util.ArrayList();
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprbsf>)(recoveredValue18);
            return;
         } else {
            int recoveredValue19 = recoveredValue13.length;
            if (!(recoveredValue19 == recoveredValue8)) {
               java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgraa.spr_u2156__u201C_((java.lang.String)(("r]{Q![g\u0014sUoPnY!ZdQeG!@n\u0014cQ!QpA`X!@n\u0014r]{Q![g\u0014e]fQr@"))))));
               throw recoveredValue23;
            }
            this.spr_u201D_ = recoveredValue13;
            java.util.List recoveredValue24 = com.spire.presentation.packages.sprmtf.spr_u2516__u222F_((com.spire.presentation.packages.sprmtf)(arg0));
            java.util.List recoveredValue25 = recoveredValue24;
            if (!(recoveredValue24 == null)) {
               this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprbsf>)(recoveredValue25);
               return;
            }
            java.util.ArrayList recoveredValue27 = new java.util.ArrayList();
            this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprbsf>)(recoveredValue27);
            return;
         }
      } else {
         com.spire.presentation.packages.sprvjf recoveredValue28 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
         com.spire.presentation.packages.spraof recoveredValue29 = ((com.spire.presentation.packages.sprvjf)(recoveredValue28)).spr_u21AE__u2242_();
         com.spire.presentation.packages.sprirf recoveredValue30 = ((com.spire.presentation.packages.spraof)(recoveredValue29)).spr_u253E__u2013_();
         int recoveredValue31 = ((com.spire.presentation.packages.sprirf)(recoveredValue30)).spr_u251A__u222F_();
         int recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprvjf recoveredValue33 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
         int recoveredValue34 = ((com.spire.presentation.packages.sprvjf)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
         double recoveredValue35 = (double)(recoveredValue34);
         double recoveredValue36 = (recoveredValue35 / 8.0D);
         double recoveredValue37 = java.lang.Math.ceil((double)(recoveredValue36));
         int recoveredValue38 = (int)(recoveredValue37);
         int recoveredValue39 = recoveredValue38;
         int recoveredValue40 = recoveredValue8;
         com.spire.presentation.packages.sprvjf recoveredValue41 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
         int recoveredValue42 = ((com.spire.presentation.packages.sprvjf)(recoveredValue41)).spr_u2525__uFEFF__u2014_();
         com.spire.presentation.packages.sprvjf recoveredValue43 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
         int recoveredValue44 = ((com.spire.presentation.packages.sprvjf)(recoveredValue43)).spr_u322E__u20DE__uFEFF__u2014_();
         int recoveredValue45 = (recoveredValue42 / recoveredValue44);
         int recoveredValue46 = (recoveredValue45 + recoveredValue32);
         int recoveredValue47 = (recoveredValue46 * recoveredValue8);
         int recoveredValue48 = recoveredValue47;
         com.spire.presentation.packages.sprvjf recoveredValue49 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
         int recoveredValue50 = ((com.spire.presentation.packages.sprvjf)(recoveredValue49)).spr_u322E__u20DE__uFEFF__u2014_();
         int recoveredValue51 = (recoveredValue47 * recoveredValue50);
         int recoveredValue52 = recoveredValue51;
         int recoveredValue53 = (recoveredValue39 + recoveredValue40);
         int recoveredValue54 = (recoveredValue53 + recoveredValue52);
         int recoveredValue55 = recoveredValue54;
         int recoveredValue56 = recoveredValue10.length;
         if (!(recoveredValue56 == recoveredValue55)) {
            java.lang.IllegalArgumentException recoveredValue60 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgraa.spr_u2156__u201C_((java.lang.String)(("r]fZ`@tFd\u0014iUr\u0014vFnZf\u0014r]{Q"))))));
            throw recoveredValue60;
         }
         int recoveredValue61 = 0;
         long recoveredValue62 = com.spire.presentation.packages.sprvof.spr_u2584__u222F_((byte[])(recoveredValue10), (int)(recoveredValue61), (int)(recoveredValue39));
         this.spr_u2026_ = recoveredValue62;
         com.spire.presentation.packages.sprvjf recoveredValue63 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_;
         int recoveredValue64 = ((com.spire.presentation.packages.sprvjf)(recoveredValue63)).spr_u2525__uFEFF__u2014_();
         long recoveredValue65 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u2026_;
         boolean recoveredValue66 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue64), (long)(recoveredValue65));
         if (!((recoveredValue66 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue70 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlsy.spr_u2156__u201C_((java.lang.String)(("\u0011G\u001cL\u0000\t\u0017\\\f\t\u0017OXK\u0017\\\u0016M\u000b"))))));
            throw recoveredValue70;
         }
         int recoveredValue71 = (recoveredValue61 + recoveredValue39);
         int recoveredValue72 = recoveredValue71;
         byte[] recoveredValue73 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue10), (int)(recoveredValue72), (int)(recoveredValue40));
         this.spr_u201D_ = recoveredValue73;
         int recoveredValue74 = (recoveredValue72 + recoveredValue40);
         int recoveredValue75 = recoveredValue74;
         java.util.ArrayList recoveredValue77 = new java.util.ArrayList();
         this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.sprbsf>)(recoveredValue77);
         int recoveredValue78 = (int)(recoveredValue75);
         int recoveredValue79 = (int)(recoveredValue75);
         looprecoveredValue80: while (true) {
            int recoveredValue81 = recoveredValue10.length;
            if (recoveredValue79 >= recoveredValue81) {
               return;
            } else {
               com.spire.presentation.packages.sprwqf recoveredValue85 = new com.spire.presentation.packages.sprwqf((com.spire.presentation.packages.sprlpf)((((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprhmf)(this)).spr_u203C_))).spr_u2519__u222F_())));
               byte[] recoveredValue86 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue10), (int)(recoveredValue78), (int)(recoveredValue48));
               com.spire.presentation.packages.sprwqf recoveredValue87 = ((com.spire.presentation.packages.sprwqf)(recoveredValue85)).spr_u3027__u222F_((byte[])(recoveredValue86));
               com.spire.presentation.packages.sprbsf recoveredValue88 = ((com.spire.presentation.packages.sprwqf)(recoveredValue87)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprbsf recoveredValue89 = recoveredValue88;
               java.util.List recoveredValue90 = ((com.spire.presentation.packages.sprhmf)(this)).spr_u2031_;
               boolean recoveredValue91 = ((java.util.List)(recoveredValue90)).add((java.lang.Object)(recoveredValue89));
               int recoveredValue92 = (recoveredValue78 + recoveredValue48);
               int recoveredValue93 = recoveredValue92;
               int recoveredValue94 = (int)(recoveredValue93);
               int recoveredValue95 = (int)(recoveredValue93);
               recoveredValue78 = recoveredValue94;
               recoveredValue79 = recoveredValue95;
               continue looprecoveredValue80;
            }
         }
      }
   }
}
