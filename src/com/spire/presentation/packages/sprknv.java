package com.spire.presentation.packages;

public class sprknv extends sprvzs {
   private sprhpw spr_u2030_;
   private double spr_uFE3C_;
   private double spr_u2023_;
   private sprcbx spr_u2013_;
   private sprhpw spr_uFEFF__u2014_;
   private sprglv spr_u00AC_;
   private sprart spr_uFE3B_;
   private sprzzv spr_u203B_;
   private sprkrt spr_u00A7_;
   private int spr_u2046_;
   private sprcbx spr_u2122_;
   private sprkrt spr_u2021_;
   private sprwmv spr_u2022_;
   private sprart spr_u00AE_;
   public static final double spr_u00A9_ = 0.0;
   private double spr_u2019_;
   public static final double spr_u00B6_ = 0.0;
   private sprwmv spr_u201C_;
   private sprglv spr_u2018_;
   private static final sprusca spr_u2020_;
   private sprtqs spr_u2026_;
   private sprgvs spr_u203C_;
   public static final int spr_u201D_ = spryrs.spr_u251E__u2512_/* $VF was: spr┞┒ */("warmMatte");
   public static final double spr_u2031_ = 0.0;

   public sprhpw spr_u222D__u257C_/* $VF was: spr∭╼ */() {
      return this.spr_uFEFF__u2014_;
   }

   public double spr_u253E__uFE3C_/* $VF was: spr┾︼ */() {
      return this.spr_u2019_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2023_ = this.spr_u2019_ = 0.0;
      this.spr_uFE3C_ = 0.0;
      this.spr_u2046_ = spr_u201D_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprglv spr_u2539__u257C_/* $VF was: spr┹╼ */() {
      return this.spr_u2018_;
   }

   public int spr_u21AE__u257C_/* $VF was: spr↮╼ */() {
      return this.spr_u2046_;
   }

   public sprart spr_u222E__u257C_/* $VF was: spr∮╼ */() {
      return this.spr_uFE3B_;
   }

   public void spr_u2120__u257B_/* $VF was: spr℠╻ */(int i) {
      this.spr_u2046_ = i;
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "bevelT";
      astring[1] = "bevelB";
      astring[2] = "extrusionClr";
      astring[3] = "contourClr";
      astring[4] = "extLst";
      astring[5] = "z";
      astring[6] = "extrusionH";
      astring[7] = "contourW";
      astring[8] = "prstMaterial";
      spr_u2020_ = new sprusca(astring);
   }

   public sprwmv spr_u201D__u257C_/* $VF was: spr”╼ */() {
      return this.spr_u201C_;
   }

   public sprwmv spr_u2551__u257C_/* $VF was: spr║╼ */() {
      return this.spr_u2022_;
   }

   public void spr_u25D1__u2528_/* $VF was: spr◑┨ */(double d0) {
      this.spr_u2019_ = d0;
   }

   public sprglv spr_u2155__u257C_/* $VF was: spr⅕╼ */() {
      return this.spr_u00AC_;
   }

   public double spr_u2587__u257C_/* $VF was: spr▇╼ */() {
      return this.spr_uFE3C_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label55:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label55;
               }

               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2013_ = new sprcbx(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u2122_ = new sprcbx(sprlnga);
                     j = i;
                     break;
                  case 2:
                     this.spr_uFEFF__u2014_ = new sprhpw(sprlnga);
                     j = i;
                     break;
                  case 3:
                     this.spr_u2030_ = new sprhpw(sprlnga);
                     j = i;
                     break;
                  case 4:
                     this.spr_u203B_ = new sprzzv(sprlnga);
                     j = i;
                     break;
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u203B_;
   }

   public void spr_u00AC__u257D_/* $VF was: spr¬╽ */(double d0) {
      this.spr_uFE3C_ = d0;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u203C_;
   }

   public sprkrt spr_u2533__u257C_/* $VF was: spr┳╼ */() {
      return this.spr_u00A7_;
   }

   public double spr_u2556__u257C_/* $VF was: spr╖╼ */() {
      return this.spr_u2023_;
   }

   public sprhpw spr_u3027__u257C_/* $VF was: spr〧╼ */() {
      return this.spr_u2030_;
   }

   public sprkrt spr_u2109__u257B_/* $VF was: spr℉╻ */() {
      return this.spr_u2021_;
   }

   public sprknv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u2518__u257C_/* $VF was: spr┘╼ */(double d0) {
      this.spr_u2023_ = d0;
   }

   public sprknv() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2019_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "z", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2019_ * 12700.0), 14))
         );
      }

      if (this.spr_u2023_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "extrusionH",
            spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2023_ * 12700.0), 14))
         );
      }

      if (this.spr_uFE3C_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "contourW",
            spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_uFE3C_ * 12700.0), 14))
         );
      }

      if (this.spr_u2046_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prstMaterial", spryrs.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u2046_));
      }

      if (this.spr_u2013_ != null) {
         this.spr_u2013_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "bevelT");
      }

      if (this.spr_u2122_ != null) {
         this.spr_u2122_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "bevelB");
      }

      if (this.spr_uFEFF__u2014_ != null) {
         this.spr_uFEFF__u2014_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extrusionClr");
      }

      if (this.spr_u2030_ != null) {
         this.spr_u2030_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "contourClr");
      }

      if (this.spr_u203B_ != null) {
         this.spr_u203B_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprcbx spr_u2030__u257C_/* $VF was: spr‰╼ */() {
      return this.spr_u2013_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprdov(this);
      this.spr_u201C_ = new sprqov(this);
      this.spr_u00AC_ = new spryov(this);
      this.spr_u2022_ = new sprbnv(this);
      this.spr_u00A7_ = new sprplv(this);
      this.spr_u00AE_ = new sprxmv(this);
      this.spr_u2021_ = new sprvqv(this);
      this.spr_uFE3B_ = new sprqgv(this);
      this.spr_u2026_ = new sprijv(this);
      this.spr_u203C_ = new sprghv(this);
   }

   public sprart spr_u2511__u257C_/* $VF was: spr┑╼ */() {
      return this.spr_u00AE_;
   }

   public sprcbx spr_u2594__u257C_/* $VF was: spr▔╼ */() {
      return this.spr_u2122_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2026_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block7: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2020_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 5: {
                           this.spr_u2019_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 6: {
                           this.spr_u2023_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 7: {
                           this.spr_uFE3C_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 8: {
                           this.spr_u2046_ = spryrs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u233B__u257C_(com.spire.presentation.packages.sprknv arg0, com.spire.presentation.packages.sprhpw arg1) {
      arg0.spr_u2555__u257C_((com.spire.presentation.packages.sprhpw)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprcbx spr_u322C__u20DD__u257C_(com.spire.presentation.packages.sprknv arg0) {
      com.spire.presentation.packages.sprcbx recoveredValue0 = arg0.spr_u2102__u257C_();
      return recoveredValue0;
   }

   public static void spr_u21C6__u257C_(com.spire.presentation.packages.sprknv arg0, com.spire.presentation.packages.sprhpw arg1) {
      arg0.spr_u2046__u257C_((com.spire.presentation.packages.sprhpw)(arg1));
      return;
   }

   public static void spr_u3180__u257B_(com.spire.presentation.packages.sprknv arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static void spr_u2023__u257D_(com.spire.presentation.packages.sprknv arg0, com.spire.presentation.packages.sprcbx arg1) {
      arg0.spr_u203B__u257D_((com.spire.presentation.packages.sprcbx)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprhpw spr_u2522__u257C_(com.spire.presentation.packages.sprknv arg0) {
      com.spire.presentation.packages.sprhpw recoveredValue0 = arg0.spr_u215E__u257C_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprcbx spr_u2023__u257C_(com.spire.presentation.packages.sprknv arg0) {
      com.spire.presentation.packages.sprcbx recoveredValue0 = arg0.spr_u2580__u257C_();
      return recoveredValue0;
   }

   public static void spr_u2013__u257C_(com.spire.presentation.packages.sprknv arg0, com.spire.presentation.packages.sprcbx arg1) {
      arg0.spr_u257B__u257C_((com.spire.presentation.packages.sprcbx)(arg1));
      return;
   }

   private void spr_u203B__u257D_(com.spire.presentation.packages.sprcbx arg0) {
      this.spr_u2122_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u244A__u257C_(com.spire.presentation.packages.sprknv arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u257B__u257C_(com.spire.presentation.packages.sprcbx arg0) {
      this.spr_u2013_ = arg0;
      return;
   }

   private void spr_u2555__u257C_(com.spire.presentation.packages.sprhpw arg0) {
      this.spr_uFEFF__u2014_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprhpw spr_u232B__u257C_(com.spire.presentation.packages.sprknv arg0) {
      com.spire.presentation.packages.sprhpw recoveredValue0 = arg0.spr_u2243__u257C_();
      return recoveredValue0;
   }

   private void spr_u2046__u257C_(com.spire.presentation.packages.sprhpw arg0) {
      this.spr_u2030_ = arg0;
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u203B_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprhpw spr_u215E__u257C_() {
      com.spire.presentation.packages.sprhpw recoveredValue0 = ((com.spire.presentation.packages.sprknv)(this)).spr_uFEFF__u2014_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprsly.spr_u2156__u201C_((java.lang.String)(("=\u0019\u001e\u000eR\u0018\u001c\u0012RK\u0017\u000f\u0006\u0005\u0007\u0004\u001b\u0018\u001c4\u001e\u0005LW\u0017\u001b\u0017\u001a\u0017\u0019\u0006W\u0011\u0016\u001cW\u0010\u0012R\u0016\u0016\u0013\u0017\u0013\\"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhpw recoveredValue6 = new com.spire.presentation.packages.sprhpw();
      ((com.spire.presentation.packages.sprknv)(this)).spr_uFEFF__u2014_ = recoveredValue6;
      com.spire.presentation.packages.sprhpw recoveredValue7 = ((com.spire.presentation.packages.sprknv)(this)).spr_uFEFF__u2014_;
      return (com.spire.presentation.packages.sprhpw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprcbx spr_u2580__u257C_() {
      com.spire.presentation.packages.sprcbx recoveredValue0 = ((com.spire.presentation.packages.sprknv)(this)).spr_u2013_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(("x8[/\u00179Y3\u0017jU3A3[\u0002\tvR:R;R8CvT7YvU3\u00177S2R2\u0019"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprcbx recoveredValue6 = new com.spire.presentation.packages.sprcbx();
      ((com.spire.presentation.packages.sprknv)(this)).spr_u2013_ = recoveredValue6;
      com.spire.presentation.packages.sprcbx recoveredValue7 = ((com.spire.presentation.packages.sprknv)(this)).spr_u2013_;
      return (com.spire.presentation.packages.sprcbx)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprknv)(this)).spr_u203B_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprsly.spr_u2156__u201C_((java.lang.String)(("=\u0019\u001e\u000eR\u0018\u001c\u0012RK\u0017\u000f\u0006;\u0001\u0003LW\u0017\u001b\u0017\u001a\u0017\u0019\u0006W\u0011\u0016\u001cW\u0010\u0012R\u0016\u0016\u0013\u0017\u0013\\"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprknv)(this)).spr_u203B_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprknv)(this)).spr_u203B_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprhpw spr_u2243__u257C_() {
      com.spire.presentation.packages.sprhpw recoveredValue0 = ((com.spire.presentation.packages.sprknv)(this)).spr_u2030_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(("x8[/\u00179Y3\u0017jT9Y\"X#E\u0015[$\tvR:R;R8CvT7YvU3\u00177S2R2\u0019"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhpw recoveredValue6 = new com.spire.presentation.packages.sprhpw();
      ((com.spire.presentation.packages.sprknv)(this)).spr_u2030_ = recoveredValue6;
      com.spire.presentation.packages.sprhpw recoveredValue7 = ((com.spire.presentation.packages.sprknv)(this)).spr_u2030_;
      return (com.spire.presentation.packages.sprhpw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprcbx spr_u2102__u257C_() {
      com.spire.presentation.packages.sprcbx recoveredValue0 = ((com.spire.presentation.packages.sprknv)(this)).spr_u2122_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprsly.spr_u2156__u201C_((java.lang.String)(("=\u0019\u001e\u000eR\u0018\u001c\u0012RK\u0010\u0012\u0004\u0012\u001e5LW\u0017\u001b\u0017\u001a\u0017\u0019\u0006W\u0011\u0016\u001cW\u0010\u0012R\u0016\u0016\u0013\u0017\u0013\\"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprcbx recoveredValue6 = new com.spire.presentation.packages.sprcbx();
      ((com.spire.presentation.packages.sprknv)(this)).spr_u2122_ = recoveredValue6;
      com.spire.presentation.packages.sprcbx recoveredValue7 = ((com.spire.presentation.packages.sprknv)(this)).spr_u2122_;
      return (com.spire.presentation.packages.sprcbx)(recoveredValue7);
   }
}
