package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprnql {
   private final List spr_u201D_;
   private final List spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 2 ^ 3;
      int k1 = 4 << 4 ^ 3 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 2;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public sprnpl spr_u2023_/* $VF was: spr‣ */() {
      spridn spridnx = this.spr_u201D_ == null ? null : spreul.spr_u2013__u21A0_/* $VF was: spr–↠ */(this.spr_u201D_);
      spridn spridnx__local42_14 = this.spr_u2031_ == null ? null : spreul.spr_u2013__u21A0_/* $VF was: spr–↠ */(this.spr_u2031_);
      return new sprnpl(new sprpnm(spridnx__local42_14, spridnx__local42_14));
   }

      public sprnql(com.spire.presentation.packages.sprug arg0) throws com.spire.presentation.packages.sprlyl {
      this((com.spire.presentation.packages.sprug)(arg0), (com.spire.presentation.packages.sprug)(null));
      return;
   }


      public sprnql(com.spire.presentation.packages.sprug arg0, com.spire.presentation.packages.sprug arg1) throws com.spire.presentation.packages.sprlyl {
      super();
      if (arg0 == null) {
         this.spr_u201D_ = null;
         if (!(arg1 == null)) {
            java.util.List recoveredValue0 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg1));
            this.spr_u2031_ = recoveredValue0;
            return;
         }
         this.spr_u2031_ = null;
         return;
      } else {
         java.util.List recoveredValue1 = com.spire.presentation.packages.spreul.spr_u25CD__u246B_((com.spire.presentation.packages.sprug)(arg0));
         this.spr_u201D_ = recoveredValue1;
         if (!(arg1 == null)) {
            java.util.List recoveredValue2 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg1));
            this.spr_u2031_ = recoveredValue2;
            return;
         }
         this.spr_u2031_ = null;
         return;
      }
   }


      public sprnql(com.spire.presentation.packages.sprtpl arg0) {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList((int)(1));
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2031_ = null;
      java.util.List recoveredValue2 = ((com.spire.presentation.packages.sprnql)(this)).spr_u201D_;
      com.spire.presentation.packages.sprndm recoveredValue3 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2509__u201D_();
      boolean recoveredValue4 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue3));
      return;
   }

}
