package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class sprgfb {
   private spruhe spr_u2026_;
   private List spr_u203C_ = new ArrayList();
   private boolean spr_u201D_ = false;
   private sprdce spr_u2031_;

   public sprgfb spr_u201D__u203B_/* $VF was: spr”※ */(sprtzd sprtzd, spra spra) {
      this.spr_u203C_.add(new sprade(sprtzd, new sprcwe(spra)));
      return this;
   }

   public sprgfb spr_u252D__u203B_/* $VF was: spr┭※ */(sprtzd sprtzd, spra[] aspra) {
      this.spr_u203C_.add(new sprade(sprtzd, new sprcwe(aspra)));
      return this;
   }

   public sprgfb spr_u2542__u2042_/* $VF was: spr╂⁂ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
      return this;
   }

   public sprgfb(spruhe spruhe, sprdce sprdce) {
      this.spr_u2026_ = spruhe;
      this.spr_u2031_ = sprdce;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public com.spire.presentation.packages.sprlza spr_u25CD__u2042_(com.spire.presentation.packages.sprqa arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprgfb)(this)).spr_u203C_;
      boolean recoveredValue1 = ((java.util.List)(recoveredValue0)).isEmpty();
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprlre recoveredValue3 = new com.spire.presentation.packages.sprlre();
         com.spire.presentation.packages.sprlre recoveredValue4 = recoveredValue3;
         java.util.List recoveredValue5 = ((com.spire.presentation.packages.sprgfb)(this)).spr_u203C_;
         java.util.Iterator recoveredValue6 = ((java.util.List)(recoveredValue5)).iterator();
         java.util.Iterator recoveredValue7 = recoveredValue6;
         java.util.Iterator recoveredValue8 = (java.util.Iterator)(recoveredValue6);
         looprecoveredValue9: while (true) {
            boolean recoveredValue10 = ((java.util.Iterator)(recoveredValue8)).hasNext();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spryge recoveredValue16 = new com.spire.presentation.packages.spryge((com.spire.presentation.packages.spruhe)((((com.spire.presentation.packages.sprgfb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprdce)((((com.spire.presentation.packages.sprgfb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprere)((new com.spire.presentation.packages.sprcwe((com.spire.presentation.packages.sprlre)(recoveredValue4)))));
               com.spire.presentation.packages.spryge recoveredValue17 = recoveredValue16;
               try {
                  java.io.OutputStream recoveredValue18 = ((com.spire.presentation.packages.sprqa)(arg0)).spr_u233C_();
                  java.io.OutputStream recoveredValue19 = recoveredValue18;
                  java.lang.String recoveredValue20 = "DER";
                  byte[] recoveredValue21 = ((com.spire.presentation.packages.spryge)(recoveredValue17)).spr_u2339__u201C_((java.lang.String)(recoveredValue20));
                  ((java.io.OutputStream)(recoveredValue18)).write((byte[])(recoveredValue21));
                  ((java.io.OutputStream)(recoveredValue18)).close();
                  com.spire.presentation.packages.sprlza recoveredValue29 = new com.spire.presentation.packages.sprlza((com.spire.presentation.packages.sprwjb)((new com.spire.presentation.packages.sprwjb((com.spire.presentation.packages.spryge)(recoveredValue17), (com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprqa)(arg0)).spr_u250C_())), (com.spire.presentation.packages.sprmra)((new com.spire.presentation.packages.sprmra((byte[])((((com.spire.presentation.packages.sprqa)(arg0)).spr_u2046_())))))))));
                  return (com.spire.presentation.packages.sprlza)(recoveredValue29);
               } catch (java.io.IOException recoveredValue30) {
                  java.lang.IllegalStateException recoveredValue34 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhrc.spr_u2156__u201C_((java.lang.String)(("o4b;c!,%~:h o0,6i'x<j<o4x<c;,'i$y0\u007f!,&e2b4x ~0"))))));
                  throw recoveredValue34;
               }
            } else {
               java.lang.Object recoveredValue35 = ((java.util.Iterator)(recoveredValue7)).next();
               com.spire.presentation.packages.sprade recoveredValue36 = com.spire.presentation.packages.sprade.spr_u2531__u201C_((java.lang.Object)(recoveredValue35));
               ((com.spire.presentation.packages.sprlre)(recoveredValue4)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue36));
               java.util.Iterator recoveredValue37 = (java.util.Iterator)(recoveredValue7);
               recoveredValue8 = recoveredValue37;
               continue looprecoveredValue9;
            }
         }
      } else {
         boolean recoveredValue38 = ((com.spire.presentation.packages.sprgfb)(this)).spr_u201D_;
         if ((recoveredValue38 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spryge recoveredValue44 = new com.spire.presentation.packages.spryge((com.spire.presentation.packages.spruhe)((((com.spire.presentation.packages.sprgfb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprdce)((((com.spire.presentation.packages.sprgfb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprere)((new com.spire.presentation.packages.sprcwe())));
            com.spire.presentation.packages.spryge recoveredValue45 = recoveredValue44;
            try {
               java.io.OutputStream recoveredValue46 = ((com.spire.presentation.packages.sprqa)(arg0)).spr_u233C_();
               java.io.OutputStream recoveredValue47 = recoveredValue46;
               java.lang.String recoveredValue48 = "DER";
               byte[] recoveredValue49 = ((com.spire.presentation.packages.spryge)(recoveredValue45)).spr_u2339__u201C_((java.lang.String)(recoveredValue48));
               ((java.io.OutputStream)(recoveredValue46)).write((byte[])(recoveredValue49));
               ((java.io.OutputStream)(recoveredValue46)).close();
               com.spire.presentation.packages.sprlza recoveredValue57 = new com.spire.presentation.packages.sprlza((com.spire.presentation.packages.sprwjb)((new com.spire.presentation.packages.sprwjb((com.spire.presentation.packages.spryge)(recoveredValue45), (com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprqa)(arg0)).spr_u250C_())), (com.spire.presentation.packages.sprmra)((new com.spire.presentation.packages.sprmra((byte[])((((com.spire.presentation.packages.sprqa)(arg0)).spr_u2046_())))))))));
               return (com.spire.presentation.packages.sprlza)(recoveredValue57);
            } catch (java.io.IOException recoveredValue58) {
               java.lang.IllegalStateException recoveredValue62 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhrc.spr_u2156__u201C_((java.lang.String)(("o4b;c!,%~:h o0,6i'x<j<o4x<c;,'i$y0\u007f!,&e2b4x ~0"))))));
               throw recoveredValue62;
            }
         } else {
            com.spire.presentation.packages.spryge recoveredValue66 = new com.spire.presentation.packages.spryge((com.spire.presentation.packages.spruhe)((((com.spire.presentation.packages.sprgfb)(this)).spr_u2026_)), (com.spire.presentation.packages.sprdce)((((com.spire.presentation.packages.sprgfb)(this)).spr_u2031_)), (com.spire.presentation.packages.sprere)(null));
            com.spire.presentation.packages.spryge recoveredValue67 = recoveredValue66;
            try {
               java.io.OutputStream recoveredValue68 = ((com.spire.presentation.packages.sprqa)(arg0)).spr_u233C_();
               java.io.OutputStream recoveredValue69 = recoveredValue68;
               java.lang.String recoveredValue70 = "DER";
               byte[] recoveredValue71 = ((com.spire.presentation.packages.spryge)(recoveredValue67)).spr_u2339__u201C_((java.lang.String)(recoveredValue70));
               ((java.io.OutputStream)(recoveredValue68)).write((byte[])(recoveredValue71));
               ((java.io.OutputStream)(recoveredValue68)).close();
               com.spire.presentation.packages.sprlza recoveredValue79 = new com.spire.presentation.packages.sprlza((com.spire.presentation.packages.sprwjb)((new com.spire.presentation.packages.sprwjb((com.spire.presentation.packages.spryge)(recoveredValue67), (com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprqa)(arg0)).spr_u250C_())), (com.spire.presentation.packages.sprmra)((new com.spire.presentation.packages.sprmra((byte[])((((com.spire.presentation.packages.sprqa)(arg0)).spr_u2046_())))))))));
               return (com.spire.presentation.packages.sprlza)(recoveredValue79);
            } catch (java.io.IOException recoveredValue80) {
               java.lang.IllegalStateException recoveredValue84 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhrc.spr_u2156__u201C_((java.lang.String)(("o4b;c!,%~:h o0,6i'x<j<o4x<c;,'i$y0\u007f!,&e2b4x ~0"))))));
               throw recoveredValue84;
            }
         }
      }
   }
}
