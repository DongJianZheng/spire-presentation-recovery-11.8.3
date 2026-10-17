package com.spire.presentation.packages;

@sprtea
public class sprjro {
   private String spr_u2026_;
   private sprpqo spr_u203C_;
   private sprewo spr_u201D_;
   private sprmap spr_u2031_ = new sprmap();

   @sprtea
   public String spr_u2542__u2524_/* $VF was: spr╂┤ */(int i) {
      String s;
      if ((s = this.spr_u253E__u2019_/* $VF was: spr┾’ */(i)) == null) {
         throw new IllegalStateException(
            sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "W\u0011t\u0001`\u0007q\u0011aTdTk\u0015h\u0011%\u0007q\u0006l\u001abTq\u001cd\u0000%\u001dvTk\u001bqTu\u0006`\u0007`\u001aqTl\u001a%\u0000m\u0011%\u0012j\u001aqZ"
            )
         );
      } else {
         return s;
      }
   }

   @sprtea
   public String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      String s;
      if ((s = this.spr_u2031_.spr_u2527__u251C_/* $VF was: spr┧├ */(i)) == null) {
         s = this.spr_u203C_.spr_u2527__u251C_/* $VF was: spr┧├ */(i);
      }

      if (s == null) {
         s = this.spr_u201D_.spr_u2527__u251C_/* $VF was: spr┧├ */(i);
      }

      return s;
   }

   @sprtea
   public void spr_u2595__u251C_(int arg0, int arg1, int arg2, java.lang.String arg3) {
      if (arg0 != 5) {
         com.spire.presentation.packages.sprevo recoveredValue0 = this.spr_u2519__u2524_((int)(arg1));
         com.spire.presentation.packages.sprevo recoveredValue1 = recoveredValue0;
         if (recoveredValue0 != null) {
            ((com.spire.presentation.packages.sprevo)(recoveredValue1)).spr_u251F__u2524_((int)(arg0), (int)(arg2), (java.lang.String)(arg3));
            return;
         } else {
            return;
         }
      } else {
         this.spr_u2026_ = arg3;
         return;
      }
   }

   @sprtea
   public String[] spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      String[] astring;
      if ((astring = this.spr_u2031_.spr_u00A7__u2503_/* $VF was: spr§┃ */(i)).length == 0) {
         astring = this.spr_u203C_.spr_u00A7__u2503_/* $VF was: spr§┃ */(i);
      }

      if (astring.length == 0) {
         astring = this.spr_u201D_.spr_u00A7__u2503_/* $VF was: spr§┃ */(i);
      }

      return astring;
   }

   public sprjro() {
      this.spr_u203C_ = new sprpqo();
      this.spr_u201D_ = new sprewo();
      this.spr_u2026_ = "";
   }

   public String spr_u2541__u251C_/* $VF was: spr╁├ */() {
      return this.spr_u2026_;
   }

   private com.spire.presentation.packages.sprevo spr_u2519__u2524_(int arg0) {
      switch (arg0) {
         case 0: {
         com.spire.presentation.packages.sprjro recoveredValue0 = (com.spire.presentation.packages.sprjro)(this);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprjro recoveredValue2 = (com.spire.presentation.packages.sprjro)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               com.spire.presentation.packages.sprewo recoveredValue3 = ((com.spire.presentation.packages.sprjro)(recoveredValue0)).spr_u201D_;
               return (com.spire.presentation.packages.sprevo)(recoveredValue3);
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprpqo recoveredValue4 = ((com.spire.presentation.packages.sprjro)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprevo)(recoveredValue4);
         }
         case 2: default: {
         return (com.spire.presentation.packages.sprevo)(null);
         }
         case 3: {
         com.spire.presentation.packages.sprmap recoveredValue5 = ((com.spire.presentation.packages.sprjro)(this)).spr_u2031_;
         return (com.spire.presentation.packages.sprevo)(recoveredValue5);
         }
      }
   }
}
