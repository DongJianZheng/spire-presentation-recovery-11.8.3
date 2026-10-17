package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprhmm;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.spruqm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprzofa;
import java.util.Enumeration;
public class sprzum extends sprqqe {
   private final sprhmm spr_u203C_;
   private sprktm spr_u201D_;
   private spruqm spr_u2031_;

   public sprktm spr_u224C__u222B_/* $VF was: spr≌∫ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local15_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local15_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      this.spr_u2326__u2501_/* $VF was: spr⌦━ */(sprrvmx__local15_14, this.spr_u201D_);
      this.spr_u2326__u2501_/* $VF was: spr⌦━ */(sprrvmx__local15_14, this.spr_u2031_);
      return new sprcen(sprrvmx__local15_14);
   }

   public sprhmm spr_u246B__u2021_/* $VF was: spr⑫‡ */() {
      return this.spr_u203C_;
   }

   

   

   public spruqm spr_u244A__u222B_/* $VF was: spr⑊∫ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprzum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzum)(null);
         } else {
            com.spire.presentation.packages.sprzum recoveredValue3 = new com.spire.presentation.packages.sprzum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzum recoveredValue4 = (com.spire.presentation.packages.sprzum)(arg0);
         return (com.spire.presentation.packages.sprzum)(recoveredValue4);
      }
   }

   private /* synthetic */ void spr_u2326__u2501_(sprrvm arg0, sprco arg1) {
        if (arg1 != null) {
            arg0.spr_u2153__u2502_(arg1);
        }
    }


   public sprzum(com.spire.presentation.packages.sprhmm arg0) {
      this((com.spire.presentation.packages.sprhmm)(arg0), (com.spire.presentation.packages.sprktm)(null), (com.spire.presentation.packages.spruqm)(null));
      return;
   }

   public sprzum(com.spire.presentation.packages.sprhmm arg0, com.spire.presentation.packages.sprktm arg1, com.spire.presentation.packages.spruqm arg2) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzofa.spr_u2156__u201C_((java.lang.String)(("Ua\u0019x!e\u0013e\u0007b;\u007f\u0014~U1\u0011p\u001c\u007f\u001deRs\u00171\u001cd\u001e}"))))));
         throw recoveredValue3;
      }
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprzum(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprhmm recoveredValue3 = com.spire.presentation.packages.sprhmm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            java.lang.Object recoveredValue7 = recoveredValue6;
            boolean recoveredValue8 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue8 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spruqm recoveredValue9 = com.spire.presentation.packages.spruqm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
               this.spr_u2031_ = recoveredValue9;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprktm recoveredValue10 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
               this.spr_u201D_ = recoveredValue10;
               continue looprecoveredValue4;
            }
         }
      }
   }
}
