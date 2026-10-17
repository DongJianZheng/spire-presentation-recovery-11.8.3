package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabg;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgzf;
import com.spire.presentation.packages.sprkcp;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnil;
import com.spire.presentation.packages.sprocl;
import com.spire.presentation.packages.sprohl;
import com.spire.presentation.packages.sprsuf;
import com.spire.presentation.packages.sprwr;
import com.spire.presentation.packages.sprxgf;
import java.util.HashMap;
import java.util.Map;

public class sprieg {
   private static Map<String, sprlem> spr_u201D_ = new HashMap<>();
   private static Map<sprlem, String> spr_u2031_ = new HashMap<>();

   public static sprgf spr_u2121__u224B_/* $VF was: spr℡≋ */(sprsuf sprsuf) {
      return spr_u2578__u224B_/* $VF was: spr╸≋ */(sprsuf.spr_u2543__u224B_/* $VF was: spr╃≋ */(), sprsuf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */());
   }

   public static sprgf spr_u251E__u224B_/* $VF was: spr┞≋ */(sprgzf sprgzf) {
      return spr_u2578__u224B_/* $VF was: spr╸≋ */(sprgzf.spr_u2543__u224B_/* $VF was: spr╃≋ */(), sprgzf.spr_u21AE__u2042_/* $VF was: spr↮⁂ */());
   }

   static {
      spr_u201D_.put("SHA-256", sprwr.spr_u233B_);
      spr_u201D_.put("SHA-512", sprwr.spr_u2013_);
      spr_u201D_.put("SHAKE128", sprwr.spr_u2026_);
      spr_u201D_.put("SHAKE256", sprwr.spr_uFE34_);
      spr_u2031_.put(sprwr.spr_u233B_, "SHA-256");
      spr_u2031_.put(sprwr.spr_u2013_, "SHA-512");
      spr_u2031_.put(sprwr.spr_u2026_, "SHAKE128");
      spr_u2031_.put(sprwr.spr_uFE34_, "SHAKE256");
   }

   private static /* synthetic */ sprgf spr_u2578__u224B_(sprlem arg0, int arg1) {
        sprlem sprlem2 = arg0;
        sprgf sprgf2 = sprieg.spr_u2157__u224B_(sprlem2);
        if (sprlem2.spr_u2327__u222E_((sprxgf)sprwr.spr_u203C_)) {
            return new sprabg(sprgf2, arg1);
        }
        if (arg1 == 24) {
            return new sprabg(sprgf2, arg1);
        }
        return sprgf2;
    }

   private static com.spire.presentation.packages.sprgf spr_u2157__u224B_(com.spire.presentation.packages.sprlem arg0) {
      com.spire.presentation.packages.sprlem recoveredValue0 = com.spire.presentation.packages.sprwr.spr_u233B_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprlem)(arg0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprohl recoveredValue3 = new com.spire.presentation.packages.sprohl();
         return (com.spire.presentation.packages.sprgf)(recoveredValue3);
      }
      com.spire.presentation.packages.sprlem recoveredValue4 = com.spire.presentation.packages.sprwr.spr_u2013_;
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprlem)(arg0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprocl recoveredValue7 = new com.spire.presentation.packages.sprocl();
         return (com.spire.presentation.packages.sprgf)(recoveredValue7);
      }
      com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprwr.spr_u2026_;
      boolean recoveredValue9 = ((com.spire.presentation.packages.sprlem)(arg0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue8));
      if (!((recoveredValue9 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprnil recoveredValue11 = new com.spire.presentation.packages.sprnil((int)(128));
         return (com.spire.presentation.packages.sprgf)(recoveredValue11);
      }
      com.spire.presentation.packages.sprlem recoveredValue12 = com.spire.presentation.packages.sprwr.spr_uFE34_;
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprlem)(arg0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue12));
      if (!((recoveredValue13 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprnil recoveredValue15 = new com.spire.presentation.packages.sprnil((int)(256));
         return (com.spire.presentation.packages.sprgf)(recoveredValue15);
      }
      com.spire.presentation.packages.sprlem recoveredValue16 = com.spire.presentation.packages.sprwr.spr_u203C_;
      boolean recoveredValue17 = ((com.spire.presentation.packages.sprlem)(arg0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue16));
      if (!((recoveredValue17 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprnil recoveredValue19 = new com.spire.presentation.packages.sprnil((int)(256));
         return (com.spire.presentation.packages.sprgf)(recoveredValue19);
      }
      java.lang.IllegalArgumentException recoveredValue28 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkcp.spr_u2156__u201C_((java.lang.String)(("\u0012\u0004\u0015\u000f\u0004\u0005\u0000\u0004\u000e\u0010\u0002\u000eG\u000e\u000e\r\u0002\u0019\u0013J(##PG"))))))))).append((java.lang.Object)(arg0))))).toString())));
      throw recoveredValue28;
   }
}
