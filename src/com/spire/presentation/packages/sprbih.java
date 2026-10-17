package com.spire.presentation.packages;

public class sprbih extends sprqqe implements sprlm {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   private final int spr_u201D_;
   private final sprco spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u201D_, this.spr_u2031_);
   }

   public static com.spire.presentation.packages.sprbih spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbih);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbih)(null);
         } else {
            com.spire.presentation.packages.sprbih recoveredValue3 = new com.spire.presentation.packages.sprbih((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprbih)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbih recoveredValue4 = (com.spire.presentation.packages.sprbih)(arg0);
         return (com.spire.presentation.packages.sprbih)(recoveredValue4);
      }
   }

   public static sprbih spr_u257F__u232D_/* $VF was: spr╿⌭ */(sproqg sproqg) {
      return new sprbih(1, sproqg);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u201D_;
   }

   public static sprbih spr_u2440__u232D_/* $VF was: spr⑀⌭ */(sprywg sprywg) {
      return new sprbih(0, sprywg);
   }

   

   public sprco spr_u2538__u232C_/* $VF was: spr┸⌬ */() {
      return this.spr_u2031_;
   }


   public sprbih(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      switch ((int)(arg0)) {
         case 0: case 1: {
         looprecoveredValue0: while (true) {
            if (0 != 0) {
               continue looprecoveredValue0;
            } else {
               this.spr_u2031_ = arg1;
               return;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spraaea.spr_u2156__u201C_((java.lang.String)(("\u0000(\u001f'\u0005/\rf\n.\u0006/\n#I0\b*\u001c#I"))))))))).append((int)(arg0))))).toString())));
         throw recoveredValue9;
         }
      }
   }

   private sprbih(com.spire.presentation.packages.sprnvm arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      com.spire.presentation.packages.sprqqe recoveredValue1 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
      this((int)(recoveredValue0), (com.spire.presentation.packages.sprco)(recoveredValue1));
      return;
   }
}
