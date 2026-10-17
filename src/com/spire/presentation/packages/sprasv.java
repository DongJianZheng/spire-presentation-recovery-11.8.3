package com.spire.presentation.packages;

public class sprasv extends sprvzs {
   private sprbyv spr_u2019_;
   private sprzzv spr_u00B6_;
   private boolean spr_u201C_;
   private static final sprusca spr_u2018_;
   private sprsyv spr_u2020_;
   public static final boolean spr_u2026_ = true;
   private sprgvs spr_u203C_;
   private sprtqs spr_u201D_;
   private sprfbw spr_u2031_;

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u00B6_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label63:
         while (true) {
            int j = i;

            label61:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label63;
               }

               sprasv sprasv;
               switch (spr_u2018_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprasv = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     this.spr_u00B6_ = new sprzzv(sprlnga);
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
                        sprasv.spr_u2019_ = new sprbyv(sprlnga);
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label61;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprsyv spr_u252C__u257E_/* $VF was: spr┬╾ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprbyv spr_u233C__u257E_/* $VF was: spr⌼╾ */() {
      return this.spr_u2019_;
   }

   public sprfbw spr_u2444__u257E_/* $VF was: spr⑄╾ */() {
      return this.spr_u2031_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u201D_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u215E__u257D_/* $VF was: spr⅞╽ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201C_ = true;
   }

   public void spr_u215B__u257D_/* $VF was: spr⅛╽ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public sprasv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2020_ = new sprvxv(this);
      this.spr_u2031_ = new sprjcw(this);
      this.spr_u201D_ = new sprnrv(this);
      this.spr_u203C_ = new sprabw(this);
   }

   public sprasv() {
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "picLocks";
      astring[1] = "extLst";
      astring[2] = "preferRelativeResize";
      spr_u2018_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!this.spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("preferRelativeResize", this.spr_u201C_ ? "1" : "0");
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "picLocks");
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block4: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2018_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u201C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u253A__u257E_(com.spire.presentation.packages.sprasv arg0, com.spire.presentation.packages.sprbyv arg1) {
      arg0.spr_u250E__u257D_((com.spire.presentation.packages.sprbyv)(arg1));
      return;
   }

   public static void spr_u2531__u257D_(com.spire.presentation.packages.sprasv arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprbyv spr_u3028__u257D_(com.spire.presentation.packages.sprasv arg0) {
      com.spire.presentation.packages.sprbyv recoveredValue0 = arg0.spr_u2585__u257D_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprncu spr_u251E__u257D_(com.spire.presentation.packages.sprasv arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u250E__u257D_(com.spire.presentation.packages.sprbyv arg0) {
      this.spr_u2019_ = arg0;
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u00B6_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprasv)(this)).spr_u00B6_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprmye.spr_u2156__u201C_((java.lang.String)(("\u001f!<6p >*ps57$\u0003#;no5#5\"5!$o3.>o2*p.4+5+~"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprasv)(this)).spr_u00B6_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprasv)(this)).spr_u00B6_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprbyv spr_u2585__u257D_() {
      com.spire.presentation.packages.sprbyv recoveredValue0 = ((com.spire.presentation.packages.sprasv)(this)).spr_u2019_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0012z1m}{3q}(-}>X2w6gc48x8y8z)4>u34?q}u9p8ps"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprbyv recoveredValue6 = new com.spire.presentation.packages.sprbyv();
      ((com.spire.presentation.packages.sprasv)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.packages.sprbyv recoveredValue7 = ((com.spire.presentation.packages.sprasv)(this)).spr_u2019_;
      return (com.spire.presentation.packages.sprbyv)(recoveredValue7);
   }
}
