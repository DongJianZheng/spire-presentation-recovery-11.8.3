package com.spire.presentation.packages;

public class spreus extends sprvzs {
   private sprgeha spr_u2019_;
   public spraps spr_u00B6_;
   private sprocx spr_u201C_;
   public sprjss spr_u2018_;
   private static final sprusca spr_u2020_;
   private String spr_u2026_;
   public sprpqs spr_u203C_;
   private sprhhx spr_u201D_;
   private sprrvx spr_u2031_;

   public sprhhx spr_u3004__u2557_/* $VF was: spr〄╗ */() {
      return this.spr_u201D_;
   }

   public spreus(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2026_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("uri", this.spr_u2026_);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tbl");
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("dgm", sprnmga, "relIds");
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "oleObj");
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u2589__u253A_/* $VF was: spr▉┺ */(sprnmga);
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprrvx spr_u322E__u20DE__u2557_/* $VF was: spr㈮⃞╗ */() {
      return this.spr_u2031_;
   }

   public spreus() {
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "http://schemas.openxmlformats.org/drawingml/2006/table";
      astring[1] = "http://schemas.openxmlformats.org/drawingml/2006/chart";
      astring[2] = "http://schemas.openxmlformats.org/drawingml/2006/diagram";
      astring[3] = "http://schemas.openxmlformats.org/presentationml/2006/ole";
      astring[4] = "tbl";
      astring[5] = "chart";
      astring[6] = "relIds";
      astring[7] = "oleObj";
      astring[8] = "uri";
      spr_u2020_ = new sprusca(astring);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = "";
   }

   public void spr_u2578__u2556_/* $VF was: spr╸╖ */(sprgeha sprgeha) {
      this.spr_u2019_ = sprgeha;
      this.spr_u201D_ = null;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2026_)) {
            case 0:
            case 1:
            case 2:
            case 3:

               int i = 0;

               label61:
               while (true) {
                  int j = i;

                  while (
                     (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                        && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
                  ) {
                     i = 0;
                     if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                        continue label61;
                     }

                     switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                        case 4:

                           this.spr_u201D_ = new sprhhx(sprlnga);
                           j = i;
                           break;
                        case 5:
                           continue label61;
                        case 6:
                           this.spr_u201C_ = new sprocx(sprlnga);
                           j = i;
                           break;
                        case 7:
                           this.spr_u2031_ = new sprrvx(sprlnga);
                           j = i;
                           break;
                        default:
                           throw new Exception(
                              new StringBuilder()
                                 .insert(0, sprznj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xvfvboc8hthuhvy8/"))
                                 .append(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
                                 .append(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */(">"))
                                 .toString()
                           );
                     }
                  }

                  return;
               }
            default:
               sprywq sprywq = new sprywq();
               this.spr_u2019_ = sprywq.spr_u25A6__u253A_/* $VF was: spr▦┺ */();
               this.spr_u2019_.spr_u252A__u253B_/* $VF was: spr┪┻ */(sprlnga.spr_u2447__u2030__uFEFF__u2014_/* $VF was: spr⑇‰﻿— */());
         }
      }
   }

   public void spr_u3004__u2516_/* $VF was: spr〄┖ */(String s) {
      this.spr_u2026_ = s;
   }

   public sprocx spr_u2158__u2557_/* $VF was: spr⅘╗ */() {
      return this.spr_u201C_;
   }

   public sprgeha spr_u250D__u2556_/* $VF was: spr┍╖ */() {
      return this.spr_u2019_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprqqs(this);
      this.spr_u203C_ = new sprjvs(this);
      this.spr_u00B6_ = new sprwvs(this);
   }

   public String spr_u250A__u21C7_/* $VF was: spr┊⇇ */() {
      return this.spr_u2026_;
   }


       private void spr_u322E__u20DE__u2556_(sprlnga reader) throws Exception {
           sprlnga sprlnga2 = reader;
           sprlnga sprlnga3 = sprlnga2;
           String a = sprlnga2.spr_u25A0__u250E_();
           block3: while (true) {
               if (!sprlnga3.spr_u252D__u2542_()) {
                   reader.spr_u2042__u2542_();
                   return;
               }
               if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                   sprlnga3 = reader;
                   continue;
               }
               sprlnga sprlnga4 = reader;
               switch (spr_u2020_.spr_u2327__u2157_(sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)sprlnga4.spr_u2525__u2018_(sprlnga4.spr_u258D__u250F_()), (String)a) ? reader.spr_u25A7__u253B_() : reader.spr_u232D__uFEFF__u2014_())) {
                   case 8: {
                       this.spr_u2026_ = reader.spr_u2540_();
                       sprlnga3 = reader;
                       continue block3;
                   }
               }
               break;
           }
           throw new Exception(new StringBuilder().insert(0, sprznj.spr_u2156__u201C_((String)"Xvfvboc8llyjdzxlh8/")).append(reader.spr_u232D__uFEFF__u2014_()).append(sprkfb.spr_u2156__u201C_((String)">")).toString());
       }

   public static com.spire.presentation.packages.sprrvx spr_u25D0__u2557_(com.spire.presentation.packages.spreus arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprrvx recoveredValue0 = arg0.spr_u253A__u2556_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprhhx spr_u250A__u2556_(com.spire.presentation.packages.spreus arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprhhx recoveredValue0 = arg0.spr_u2554__u2557_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprocx spr_u253C__u2556_(com.spire.presentation.packages.spreus arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprocx recoveredValue0 = arg0.spr_u2590__u2556_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprrvx spr_u253A__u2556_() throws java.lang.Exception {
      com.spire.presentation.packages.sprrvx recoveredValue0 = ((com.spire.presentation.packages.spreus)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprznj.spr_u2156__u201C_((java.lang.String)(("\\xhaqnyy}i81{ey\u007fl38hthuhvy8nyc8o}-yi|h|#"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprrvx recoveredValue6 = new com.spire.presentation.packages.sprrvx();
      ((com.spire.presentation.packages.spreus)(this)).spr_u2031_ = recoveredValue6;
      ((com.spire.presentation.packages.spreus)(this)).spr_u201D_ = null;
      ((com.spire.presentation.packages.spreus)(this)).spr_u201C_ = null;
      ((com.spire.presentation.packages.spreus)(this)).spr_u2019_ = null;
      com.spire.presentation.packages.sprrvx recoveredValue7 = ((com.spire.presentation.packages.spreus)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprrvx)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprhhx spr_u2554__u2557_() throws java.lang.Exception {
      com.spire.presentation.packages.sprhhx recoveredValue0 = ((com.spire.presentation.packages.spreus)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprkfb.spr_u2156__u201C_((java.lang.String)(("Uiapx\u007fphtx1 e}spt\"1y}y|y\u007fh1\u007fpr1~t<pxuyu2"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhhx recoveredValue6 = new com.spire.presentation.packages.sprhhx();
      ((com.spire.presentation.packages.spreus)(this)).spr_u201D_ = recoveredValue6;
      ((com.spire.presentation.packages.spreus)(this)).spr_u2019_ = null;
      ((com.spire.presentation.packages.spreus)(this)).spr_u201C_ = null;
      ((com.spire.presentation.packages.spreus)(this)).spr_u2031_ = null;
      com.spire.presentation.packages.sprhhx recoveredValue7 = ((com.spire.presentation.packages.spreus)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprhhx)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprocx spr_u2590__u2556_() throws java.lang.Exception {
      com.spire.presentation.packages.sprocx recoveredValue0 = ((com.spire.presentation.packages.spreus)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprznj.spr_u2156__u201C_((java.lang.String)(("\\xhaqnyy}i81{ey\u007fl38hthuhvy8nyc8o}-yi|h|#"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprocx recoveredValue6 = new com.spire.presentation.packages.sprocx();
      ((com.spire.presentation.packages.spreus)(this)).spr_u201C_ = recoveredValue6;
      ((com.spire.presentation.packages.spreus)(this)).spr_u201D_ = null;
      ((com.spire.presentation.packages.spreus)(this)).spr_u2031_ = null;
      ((com.spire.presentation.packages.spreus)(this)).spr_u2019_ = null;
      com.spire.presentation.packages.sprocx recoveredValue7 = ((com.spire.presentation.packages.spreus)(this)).spr_u201C_;
      return (com.spire.presentation.packages.sprocx)(recoveredValue7);
   }
}
