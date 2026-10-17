package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class spripk extends sprdfk {
   public static final sprddm spr_u2019_ = new sprddm(sprwr.spr_u201C_, sprpen.spr_u2031_);
   private final int spr_u00B6_;
   public static final sprddm spr_u201C_ = new sprddm(sprdl.spr_u2526_, sprpen.spr_u2031_);
   public static final sprddm spr_u2018_ = new sprddm(sprdl.spr_u2585_, sprpen.spr_u2031_);
   private static final Map spr_u2020_ = new HashMap();
   public static final sprddm spr_u2026_ = new sprddm(sprwr.spr_u222C_, sprpen.spr_u2031_);
   private final int spr_u203C_;
   public static final sprddm spr_u201D_ = new sprddm(sprdl.spr_u2247_, sprpen.spr_u2031_);
   private final sprddm spr_u2031_;

   static {
      spr_u2020_.put(sprdl.spr_u2526_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(20));
      spr_u2020_.put(sprdl.spr_u2247_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u2020_.put(sprdl.spr_u2585_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2020_.put(sprdl.spr_u250C__uFEFF__u2014_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(28));
      spr_u2020_.put(sprdl.spr_u2503_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(48));
      spr_u2020_.put(sprwr.spr_u203B_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(28));
      spr_u2020_.put(sprwr.spr_u222C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u2020_.put(sprwr.spr_uFEFF__u2014_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(48));
      spr_u2020_.put(sprwr.spr_u201C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2020_.put(sprqo.spr_u2031_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u2020_.put(sprdt.spr_u00AC_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u2020_.put(sprdt.spr_u2022_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2020_.put(sprrq.spr_u21A0_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
   }

   public static int spr_u258D__u2327_/* $VF was: spr▍⌧ */(sprlem sprlem) {
      if (!spr_u2020_.containsKey(sprlem)) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("1G\u007f[>D+\b,A%M\u007fN0Z\u007fI3O0Z6\\7Ee\b")).append(sprlem).toString()
         );
      } else {
         return (Integer)spr_u2020_.get(sprlem);
      }
   }

   public int spr_u233E__u21C7_/* $VF was: spr⌾⇇ */() {
      return this.spr_u00B6_;
   }

   public int spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u203C_;
   }

   public sprddm spr_u258E__u2444_/* $VF was: spr▎⑄ */() {
      return this.spr_u2031_;
   }


   public spripk(com.spire.presentation.packages.sprvpk arg0, com.spire.presentation.packages.sprwfk arg1) {
      this((com.spire.presentation.packages.sprvpk)(arg0));
      return;
   }

   private spripk(com.spire.presentation.packages.sprvpk arg0) {
      com.spire.presentation.packages.sprlem recoveredValue0 = com.spire.presentation.packages.sprdl.spr_u244A__uFEFF__u2014_;
      super((com.spire.presentation.packages.sprlem)(recoveredValue0));
      int recoveredValue1 = com.spire.presentation.packages.sprvpk.spr_u2534__u2446_((com.spire.presentation.packages.sprvpk)(arg0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprddm recoveredValue2 = com.spire.presentation.packages.sprvpk.spr_u2534__u2444_((com.spire.presentation.packages.sprvpk)(arg0));
      this.spr_u2031_ = recoveredValue2;
      int recoveredValue3 = com.spire.presentation.packages.sprvpk.spr_u246B__u2446_((com.spire.presentation.packages.sprvpk)(arg0));
      if (recoveredValue3 >= 0) {
         int recoveredValue4 = com.spire.presentation.packages.sprvpk.spr_u246B__u2446_((com.spire.presentation.packages.sprvpk)(arg0));
         this.spr_u00B6_ = recoveredValue4;
         return;
      } else {
         com.spire.presentation.packages.sprddm recoveredValue5 = ((com.spire.presentation.packages.spripk)(this)).spr_u2031_;
         com.spire.presentation.packages.sprlem recoveredValue6 = ((com.spire.presentation.packages.sprddm)(recoveredValue5)).spr_u250F_();
         int recoveredValue7 = com.spire.presentation.packages.spripk.spr_u258D__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue6));
         this.spr_u00B6_ = recoveredValue7;
         return;
      }
   }
}
