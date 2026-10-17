package com.spire.presentation.packages;

public class sprogu extends sprvzs {
   private boolean spr_u2021_;
   private sprgvx spr_u2022_;
   private sprtqs spr_u00AE_;
   public static final String spr_u00A9_ = "";
   private sprnyt spr_u2019_;
   public static int spr_u00B6_ = sprpys.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016u\u0016r"));
   private int spr_u201C_;
   public static final boolean spr_u2018_ = true;
   private String spr_u2020_;
   private sprgvs spr_u2026_;
   private static final sprusca spr_u203C_;
   private String spr_u201D_;
   private sprrxs spr_u2031_;

   static {
      String[] astring = new String[8];
      boolean flag = true;
      astring[0] = "sldAll";
      astring[1] = "sldRg";
      astring[2] = "custShow";
      astring[3] = "extLst";
      astring[4] = "showSpeakerNotes";
      astring[5] = "pubBrowser";
      astring[6] = "title";
      astring[7] = "r:id";
      spr_u203C_ = new sprusca(astring);
   }

   public String spr_u2156__u00B6_/* $VF was: spr⅖¶ */() {
      return this.spr_u2020_;
   }

   public void spr_u2158__u2555_/* $VF was: spr⅘╕ */(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!this.spr_u2021_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("showSpeakerNotes", this.spr_u2021_ ? "1" : "0");
      }

      if (this.spr_u201C_ != spr_u00B6_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("pubBrowser", sprpys.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u201C_));
      }

      if (!"".equals(this.spr_u2020_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("title", this.spr_u2020_);
      }

      sprogu sprogu;
      label42: {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("r:id", this.spr_u201D_);
         if (this.spr_u2022_ != null) {
            switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2022_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 0:

                  this.spr_u2022_.<sprzau>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2022_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprogu = this;
                  break label42;
               case 1:
                  this.spr_u2022_.<sprbau>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2022_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprogu = this;
                  break label42;
               case 2:
                  this.spr_u2022_.<sprxbu>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, this.spr_u2022_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprogu = this;
                  break label42;
            }
         }

         sprogu = this;
      }

      if (sprogu.spr_u2019_ != null) {
         this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2541__u2507_/* $VF was: spr╁┇ */(String s) {
      this.spr_u2020_ = s;
   }

   public int spr_u2501__u2550_/* $VF was: spr━═ */() {
      return this.spr_u201C_;
   }

   public sprogu() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2021_ = true;
      this.spr_u201C_ = spr_u00B6_;
      this.spr_u2020_ = "";
   }

   public void spr_u2589__u2551_/* $VF was: spr▉║ */(sprgvx sprgvx) {
      this.spr_u2022_ = sprgvx;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2026_;
   }

   public sprrxs spr_u2446__u2551_/* $VF was: spr⑆║ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public void spr_u2578__u2550_/* $VF was: spr╸═ */(int i) {
      this.spr_u201C_ = i;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label60:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label60;
               }

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2022_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("sldAll", new sprzau(sprlnga));
                     j = i;
                     break;
                  case 1:
                     try {
                        this.spr_u2022_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("sldRg", new sprbau(sprlnga));
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 2:
                     this.spr_u2022_ = sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("custShow", new sprxbu(sprlnga));
                     j = i;
                     break;
                  case 3:
                     this.spr_u2019_ = new sprnyt(sprlnga);
                     j = i;
                     break;
                  default:
                     sprlnga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprogu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u00AE_;
   }

   public sprnyt spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2019_;
   }

   public String spr_u2510__u2555_/* $VF was: spr┐╕ */() {
      return this.spr_u201D_;
   }

   public void spr_u251F__u254B_/* $VF was: spr┟╋ */(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   public boolean spr_u2514__u2550_/* $VF was: spr└═ */() {
      return this.spr_u2021_;
   }

   public sprgvx spr_u25A2__u2551_/* $VF was: spr▢║ */() {
      return this.spr_u2022_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprkyt(this);
      this.spr_u00AE_ = new sprqeu(this);
      this.spr_u2026_ = new sprgvs() {
         @Override
         public void spr_u252E__u2556_/* $VF was: spr┮╖ */(sprncu sprncu) {
            sprogu.this.spr_u252D__u2556_/* $VF was: spr┭╖ */(sprncu);
         }
      };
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
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 4: {
                           this.spr_u2021_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 5: {
                           this.spr_u201C_ = sprpys.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 6: {
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 7: {
                           this.spr_u201D_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprgvx spr_u252A__u254B_(com.spire.presentation.packages.sprogu arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u25A4__u2551_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   public static void spr_u2102__u2550_(com.spire.presentation.packages.sprogu arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u2019__u254B_(com.spire.presentation.packages.sprogu arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprnyt recoveredValue0 = (com.spire.presentation.packages.sprnyt)(arg0);
      this.spr_u2019_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() throws java.lang.Exception {
      com.spire.presentation.packages.sprnyt recoveredValue0 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2019_;
      if (!(recoveredValue0 == null)) {
         java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprftfa.spr_u2156__u201C_((java.lang.String)(("\u0011f2q~g0m~4;p*D-|`(;d;e;f*(=i0(<m~i:l;lp"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprnyt recoveredValue6 = new com.spire.presentation.packages.sprnyt();
      ((com.spire.presentation.packages.sprogu)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.packages.sprnyt recoveredValue7 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2019_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprgvx spr_u25A4__u2551_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_;
      if (!(recoveredValue0 == null)) {
         try {
            java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprafba.spr_u2156__u201C_((java.lang.String)(("%\u0001?\u0015\f/\u0004#,/\u00132#.\u000f/\u0003#@'\f4\u0005'\u0004?@/\u0013f\t(\t2\t'\f/\u001a#\u0004h"))))));
            throw recoveredValue4;
         } catch (java.lang.Exception recoveredValue5) {
            ((java.lang.Exception)(recoveredValue5)).printStackTrace();
            com.spire.presentation.packages.sprusca recoveredValue6 = com.spire.presentation.packages.sprogu.spr_u203C_;
            int recoveredValue7 = ((com.spire.presentation.packages.sprusca)(recoveredValue6)).spr_u2327__u2157_((java.lang.String)(arg0));
            switch (recoveredValue7) {
               case 0: {
               com.spire.presentation.packages.sprogu recoveredValue8 = (com.spire.presentation.packages.sprogu)(this);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprogu recoveredValue10 = (com.spire.presentation.packages.sprogu)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     java.lang.String recoveredValue11 = "sldAll";
                     com.spire.presentation.packages.sprzau recoveredValue13 = new com.spire.presentation.packages.sprzau();
                     com.spire.presentation.packages.sprgvx recoveredValue14 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue11), (com.spire.presentation.packages.sprvzs)(recoveredValue13));
                     ((com.spire.presentation.packages.sprogu)(recoveredValue8)).spr_u2022_ = recoveredValue14;
                     com.spire.presentation.packages.sprgvx recoveredValue15 = ((com.spire.presentation.packages.sprogu)(recoveredValue8)).spr_u2022_;
                     return (com.spire.presentation.packages.sprgvx)(recoveredValue15);
                  }
               }
               }
               case 1: {
               java.lang.String recoveredValue16 = "sldRg";
               com.spire.presentation.packages.sprbau recoveredValue18 = new com.spire.presentation.packages.sprbau();
               com.spire.presentation.packages.sprgvx recoveredValue19 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue16), (com.spire.presentation.packages.sprvzs)(recoveredValue18));
               ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_ = recoveredValue19;
               com.spire.presentation.packages.sprgvx recoveredValue20 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue20);
               }
               case 2: {
               java.lang.String recoveredValue21 = "custShow";
               com.spire.presentation.packages.sprxbu recoveredValue23 = new com.spire.presentation.packages.sprxbu();
               com.spire.presentation.packages.sprgvx recoveredValue24 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue21), (com.spire.presentation.packages.sprvzs)(recoveredValue23));
               ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_ = recoveredValue24;
               com.spire.presentation.packages.sprgvx recoveredValue25 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue25);
               }
               default: {
               try {
                  java.lang.Exception recoveredValue34 = new java.lang.Exception((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprftfa.spr_u2156__u201C_((java.lang.String)(("\tz1f9(;d;e;f*2~"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue34;
               } catch (java.lang.Exception recoveredValue35) {
                  ((java.lang.Exception)(recoveredValue35)).printStackTrace();
                  com.spire.presentation.packages.sprgvx recoveredValue36 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_;
                  return (com.spire.presentation.packages.sprgvx)(recoveredValue36);
               }
               }
            }
         }
      }
      com.spire.presentation.packages.sprusca recoveredValue37 = com.spire.presentation.packages.sprogu.spr_u203C_;
      int recoveredValue38 = ((com.spire.presentation.packages.sprusca)(recoveredValue37)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue38) {
         case 0: {
         com.spire.presentation.packages.sprogu recoveredValue39 = (com.spire.presentation.packages.sprogu)(this);
         looprecoveredValue40: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprogu recoveredValue41 = (com.spire.presentation.packages.sprogu)(recoveredValue39);
               recoveredValue39 = recoveredValue41;
               continue looprecoveredValue40;
            } else {
               java.lang.String recoveredValue42 = "sldAll";
               com.spire.presentation.packages.sprzau recoveredValue44 = new com.spire.presentation.packages.sprzau();
               com.spire.presentation.packages.sprgvx recoveredValue45 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue42), (com.spire.presentation.packages.sprvzs)(recoveredValue44));
               ((com.spire.presentation.packages.sprogu)(recoveredValue39)).spr_u2022_ = recoveredValue45;
               com.spire.presentation.packages.sprgvx recoveredValue46 = ((com.spire.presentation.packages.sprogu)(recoveredValue39)).spr_u2022_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue46);
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue47 = "sldRg";
         com.spire.presentation.packages.sprbau recoveredValue49 = new com.spire.presentation.packages.sprbau();
         com.spire.presentation.packages.sprgvx recoveredValue50 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue47), (com.spire.presentation.packages.sprvzs)(recoveredValue49));
         ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_ = recoveredValue50;
         com.spire.presentation.packages.sprgvx recoveredValue51 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue51);
         }
         case 2: {
         java.lang.String recoveredValue52 = "custShow";
         com.spire.presentation.packages.sprxbu recoveredValue54 = new com.spire.presentation.packages.sprxbu();
         com.spire.presentation.packages.sprgvx recoveredValue55 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue52), (com.spire.presentation.packages.sprvzs)(recoveredValue54));
         ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_ = recoveredValue55;
         com.spire.presentation.packages.sprgvx recoveredValue56 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue56);
         }
         default: {
         try {
            java.lang.Exception recoveredValue65 = new java.lang.Exception((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprftfa.spr_u2156__u201C_((java.lang.String)(("\tz1f9(;d;e;f*2~"))))))))).append((java.lang.String)(arg0))))).toString())));
            throw recoveredValue65;
         } catch (java.lang.Exception recoveredValue66) {
            ((java.lang.Exception)(recoveredValue66)).printStackTrace();
            com.spire.presentation.packages.sprgvx recoveredValue67 = ((com.spire.presentation.packages.sprogu)(this)).spr_u2022_;
            return (com.spire.presentation.packages.sprgvx)(recoveredValue67);
         }
         }
      }
   }
}
