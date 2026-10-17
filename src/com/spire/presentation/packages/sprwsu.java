package com.spire.presentation.packages;

public class sprwsu extends sprvzs {
   private boolean spr_u2021_;
   private static final sprusca spr_u2022_;
   private sprhvv spr_u00AE_;
   private sprpmu spr_u00A9_;
   private sprdou spr_u2019_;
   public static final float spr_u00B6_ = 0.0F;
   public static final boolean spr_u201C_ = false;
   private boolean spr_u2018_;
   private float spr_u2020_;
   private sprtuv spr_u2026_;
   private sprgsu spr_u203C_;
   public static final boolean spr_u201D_ = false;
   private sprblu spr_u2031_;

   public sprwsu() {
   }

   public void spr_u250A__u2578_/* $VF was: spr┊╸ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u257F__u2578_/* $VF was: spr╿╸ */(float f) {
      this.spr_u2020_ = f;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2019_ = new sprqnu(this);
      this.spr_u00A9_ = new sprzsu(this);
      this.spr_u2031_ = new sproku(this);
      this.spr_u203C_ = new spreou(this);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label51:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label51;
               }

               switch (spr_u2022_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2026_ = new sprtuv(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u00AE_ = new sprhvv(sprlnga);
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

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2020_ != 0.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "rot", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2020_ * 60000.0F), 14))
         );
      }

      if (this.spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("flipH", this.spr_u2018_ ? "1" : "0");
      }

      if (this.spr_u2021_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("flipV", this.spr_u2021_ ? "1" : "0");
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "off");
      }

      if (this.spr_u00AE_ != null) {
         this.spr_u00AE_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "ext");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprdou spr_u257B__u254B_/* $VF was: spr╻╋ */() {
      return this.spr_u2019_;
   }

   public sprgsu spr_u215F__u2578_/* $VF was: spr⅟╸ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2020_ = 0.0F;
      this.spr_u2018_ = false;
      this.spr_u2021_ = false;
   }

   public boolean spr_u2590__u2578_/* $VF was: spr▐╸ */() {
      return this.spr_u2018_;
   }

   public sprwsu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprtuv spr_u322D__u20DF__u254B_/* $VF was: spr㈭⃟╋ */() {
      return this.spr_u2026_;
   }

   public sprblu spr_u2529__u254B_/* $VF was: spr┩╋ */() {
      return this.spr_u2031_;
   }

   public sprpmu spr_u2588__u254B_/* $VF was: spr█╋ */() {
      return this.spr_u00A9_;
   }

   public float spr_u2022__u2578_/* $VF was: spr•╸ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "off";
      astring[1] = "ext";
      astring[2] = "rot";
      astring[3] = "flipH";
      astring[4] = "flipV";
      spr_u2022_ = new sprusca(astring);
   }

   public boolean spr_u2534__u2578_/* $VF was: spr┴╸ */() {
      return this.spr_u2021_;
   }

   public void spr_u2159__u254B_/* $VF was: spr⅙╋ */(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprhvv spr_u2593__u2578_/* $VF was: spr▓╸ */() {
      return this.spr_u00AE_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block6: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2022_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u2020_ = (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 60000.0f;
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 3: {
                           this.spr_u2018_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 4: {
                           this.spr_u2021_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprhvv spr_u253A__u2578_(com.spire.presentation.packages.sprwsu arg0) {
      com.spire.presentation.packages.sprhvv recoveredValue0 = arg0.spr_u2554__u2550_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprtuv spr_u215F__u254B_(com.spire.presentation.packages.sprwsu arg0) {
      com.spire.presentation.packages.sprtuv recoveredValue0 = arg0.spr_u3028__u2578_();
      return recoveredValue0;
   }

   public static void spr_u215D__u254B_(com.spire.presentation.packages.sprwsu arg0, com.spire.presentation.packages.sprtuv arg1) {
      arg0.spr_u2156__u2578_((com.spire.presentation.packages.sprtuv)(arg1));
      return;
   }

   private void spr_u2520__u2578_(com.spire.presentation.packages.sprhvv arg0) {
      this.spr_u00AE_ = arg0;
      return;
   }

   private void spr_u2156__u2578_(com.spire.presentation.packages.sprtuv arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   public static void spr_u250D__u2578_(com.spire.presentation.packages.sprwsu arg0, com.spire.presentation.packages.sprhvv arg1) {
      arg0.spr_u2520__u2578_((com.spire.presentation.packages.sprhvv)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprhvv spr_u2554__u2550_() {
      com.spire.presentation.packages.sprhvv recoveredValue0 = ((com.spire.presentation.packages.sprwsu)(this)).spr_u00AE_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sproai.spr_u2156__u201C_((java.lang.String)(("52\u0016%Z3\u00149Z`\u001f$\u000ebZ9\u00169\u00179\u0014(Z?\u001b2Z>\u001f|\u001b8\u001e9\u001er"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhvv recoveredValue6 = new com.spire.presentation.packages.sprhvv();
      ((com.spire.presentation.packages.sprwsu)(this)).spr_u00AE_ = recoveredValue6;
      com.spire.presentation.packages.sprhvv recoveredValue7 = ((com.spire.presentation.packages.sprwsu)(this)).spr_u00AE_;
      return (com.spire.presentation.packages.sprhvv)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprtuv spr_u3028__u2578_() {
      com.spire.presentation.packages.sprtuv recoveredValue0 = ((com.spire.presentation.packages.sprwsu)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprbly.spr_u2156__u201C_((java.lang.String)(("\u001b:8-t;:1th;22jt18191: t75:t61t50010z"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprtuv recoveredValue6 = new com.spire.presentation.packages.sprtuv();
      ((com.spire.presentation.packages.sprwsu)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprtuv recoveredValue7 = ((com.spire.presentation.packages.sprwsu)(this)).spr_u2026_;
      return (com.spire.presentation.packages.sprtuv)(recoveredValue7);
   }
}
