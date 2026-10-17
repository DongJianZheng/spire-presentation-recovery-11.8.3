package com.spire.presentation.packages;

public class sprmsx extends sprvzs {
   private static final sprusca spr_u2022_;
   private boolean spr_u00AE_;
   private sprgvs spr_u00A9_;
   private boolean spr_u2019_;
   private sprmyt spr_u00B6_;
   private sprqqx spr_u201C_;
   private sprwnu spr_u2018_;
   private sprxvw spr_u2020_;
   public static final boolean spr_u2026_ = true;
   private sprgox spr_u203C_;
   public static final boolean spr_u201D_ = true;
   private sprtqs spr_u2031_;

   public sprmsx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2019_ = true;
      this.spr_u00AE_ = true;
   }

   public sprwnu spr_u2587__u2582_/* $VF was: spr▇▂ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprrox(this);
      this.spr_u203C_ = new sprnpx(this);
      this.spr_u2031_ = new sprdtx(this);
      this.spr_u00A9_ = new spryux(this);
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("p", s1, "http://schemas.openxmlformats.org/presentationml/2006/main");
      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/drawingml/2006/main") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "a", null, "http://schemas.openxmlformats.org/drawingml/2006/main");
      }

      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "r", null, "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      }

      if (!this.spr_u2019_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("showMasterSp", this.spr_u2019_ ? "1" : "0");
      }

      if (!this.spr_u00AE_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("showMasterPhAnim", this.spr_u00AE_ ? "1" : "0");
      }

      this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cSld");
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "clrMapOvr");
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u3180__u2583_/* $VF was: sprㆀ▃ */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2018_ = new sprwnu();
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "cSld";
      astring[1] = "clrMapOvr";
      astring[2] = "extLst";
      astring[3] = "showMasterSp";
      astring[4] = "showMasterPhAnim";
      spr_u2022_ = new sprusca(astring);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label69:
         while (true) {
            int j = i;

            label67:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label69;
               }

               sprmsx sprmsx;
               switch (spr_u2022_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprmsx = this;
                        break;
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2020_ = new sprxvw(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     this.spr_u00B6_ = new sprmyt(sprlnga);
                     j = i;
                     continue;
                  default:
                     byte b0;
                     j = b0 = 1;
                     continue;
               }

               while (true) {
                  try {
                     if (true) {
                        sprmsx.spr_u2018_ = new sprwnu(sprlnga);
                        break;
                     }
                  } catch (Exception exception2) {
                     j = i;
                     exception2.printStackTrace();
                     continue label67;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public boolean spr_u253E__u2581_/* $VF was: spr┾▁ */() {
      return this.spr_u00AE_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2031_;
   }

   public sprqqx spr_u322E__u20DE__u2582_/* $VF was: spr㈮⃞▂ */() {
      return this.spr_u201C_;
   }

   public sprgox spr_u2103__u2582_/* $VF was: spr℃▂ */() {
      return this.spr_u203C_;
   }

   public sprmsx() {
   }

   public boolean spr_u222B__u2584_/* $VF was: spr∫▄ */() {
      return this.spr_u2019_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u00A9_;
   }

   public sprxvw spr_u224B__u2583_/* $VF was: spr≋▃ */() {
      return this.spr_u2020_;
   }

   public void spr_u251E__u2582_/* $VF was: spr┞▂ */(boolean i) {
      this.spr_u2019_ = (boolean)i;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block5: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2022_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 3: {
                           this.spr_u2019_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 4: {
                           this.spr_u00AE_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprxvw spr_u25A8__u2583_(com.spire.presentation.packages.sprmsx arg0) {
      com.spire.presentation.packages.sprxvw recoveredValue0 = arg0.spr_u257B__u2583_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprncu spr_u2153__u2582_(com.spire.presentation.packages.sprmsx arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u215F__u2583_(com.spire.presentation.packages.sprmsx arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static void spr_u251A__u2583_(com.spire.presentation.packages.sprmsx arg0, com.spire.presentation.packages.sprxvw arg1) {
      arg0.spr_u252A__u2582_((com.spire.presentation.packages.sprxvw)(arg1));
      return;
   }

   private void spr_u252A__u2582_(com.spire.presentation.packages.sprxvw arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprmyt recoveredValue0 = (com.spire.presentation.packages.sprmyt)(arg0);
      this.spr_u00B6_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprxvw spr_u257B__u2583_() {
      com.spire.presentation.packages.sprxvw recoveredValue0 = ((com.spire.presentation.packages.sprmsx)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprrkp.spr_u2156__u201C_((java.lang.String)(("LWo@#Vm\\#\u0005`UqtbILOq\u0007#\\o\\n\\mM#ZbW#[f\u0019b]g\\g\u0017"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprxvw recoveredValue6 = new com.spire.presentation.packages.sprxvw();
      ((com.spire.presentation.packages.sprmsx)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprxvw recoveredValue7 = ((com.spire.presentation.packages.sprmsx)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprxvw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprmyt recoveredValue0 = ((com.spire.presentation.packages.sprmsx)(this)).spr_u00B6_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprcwda.spr_u2156__u201C_((java.lang.String)(("gWD@\bVF\\\b\u0005MA\\u[M\u0016\u0019MUMTMW\\\u0019KXF\u0019J\\\bXL]M]\u0006"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmyt recoveredValue6 = new com.spire.presentation.packages.sprmyt();
      ((com.spire.presentation.packages.sprmsx)(this)).spr_u00B6_ = recoveredValue6;
      com.spire.presentation.packages.sprmyt recoveredValue7 = ((com.spire.presentation.packages.sprmsx)(this)).spr_u00B6_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
