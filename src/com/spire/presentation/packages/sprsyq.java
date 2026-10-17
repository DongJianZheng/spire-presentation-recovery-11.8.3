package com.spire.presentation.packages;

import java.io.EOFException;

public class sprsyq implements sprjia {
   private sprokq spr_u201D_;
   private spruyq spr_u2031_;

   @Override
   public com.spire.presentation.packages.sprgga spr_u2157__u00A9_(com.spire.presentation.packages.sprjbr arg0) {
      tryExitrecoveredValue0: {
try {
         com.spire.presentation.packages.sprokq[] recoveredValue1 = ((com.spire.presentation.packages.sprjbr)(arg0)).spr_u2534__u252D_();
         com.spire.presentation.packages.sprokq recoveredValue2 = recoveredValue1[0];
         ((com.spire.presentation.packages.sprsyq)(this)).spr_u201D_ = recoveredValue2;
         com.spire.presentation.packages.spruyq recoveredValue4 = new com.spire.presentation.packages.spruyq((com.spire.presentation.packages.sprjbr)(arg0));
         ((com.spire.presentation.packages.sprsyq)(this)).spr_u2031_ = recoveredValue4;
         this.spr_u2046__u252E_();
         
         break tryExitrecoveredValue0;
      } catch (java.io.EOFException recoveredValue6) {
         com.spire.presentation.packages.sprpbr recoveredValue7 = com.spire.presentation.packages.sprpbr.spr_u2102__u2511_();
         com.spire.presentation.packages.sprpdr recoveredValue8 = ((com.spire.presentation.packages.sprpbr)(recoveredValue7)).spr_u2523__u252C_();
         com.spire.presentation.packages.sprpdr recoveredValue9 = com.spire.presentation.packages.sprpdr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue8)) != ((java.lang.Object)(recoveredValue9))) {
            com.spire.presentation.packages.sprtxq recoveredValue12 = new com.spire.presentation.packages.sprtxq((java.lang.String)(("Font parsing exception")), (java.lang.Exception)(recoveredValue6));
            throw recoveredValue12;
         } else {
            com.spire.presentation.packages.spruyq recoveredValue13 = ((com.spire.presentation.packages.sprsyq)(this)).spr_u2031_;
            return (com.spire.presentation.packages.sprgga)(recoveredValue13);
         }
      } catch (com.spire.presentation.packages.sprmmq recoveredValue14) {
         throw recoveredValue14;
      } catch (java.lang.Exception recoveredValue15) {
         com.spire.presentation.packages.sprtxq recoveredValue18 = new com.spire.presentation.packages.sprtxq((java.lang.String)(("Font parsing exception")), (java.lang.Exception)(recoveredValue15));
         throw recoveredValue18;
      }
      }
      com.spire.presentation.packages.spruyq recoveredValue19 = ((com.spire.presentation.packages.sprsyq)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprgga)(recoveredValue19);
   }

   @Override
   public sprgga spr_u25A7__u00AE_/* $VF was: spr▧® */(sprjbr sprjbr, sprinq sprinq) {
      return null;
   }

   private void spr_u2046__u252E_() throws java.lang.Exception {
      com.spire.presentation.packages.sprzbr recoveredValue6 = new com.spire.presentation.packages.sprzbr((com.spire.presentation.packages.sprrbr)((((com.spire.presentation.packages.sprokq)((((com.spire.presentation.packages.sprsyq)(this)).spr_u201D_))).spr_u2514__u252D_())), (long)((((com.spire.presentation.packages.sprrbr)((((com.spire.presentation.packages.sprokq)((((com.spire.presentation.packages.sprsyq)(this)).spr_u201D_))).spr_u2514__u252D_()))).spr_u257B__u00A7_())));
      com.spire.presentation.packages.sprzbr recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprjdr recoveredValue16;
      tryExitrecoveredValue8: {
try {
         com.spire.presentation.packages.sprjdr recoveredValue11 = new com.spire.presentation.packages.sprjdr((com.spire.presentation.packages.sprzbr)(recoveredValue7), (com.spire.presentation.packages.spruyq)((((com.spire.presentation.packages.sprsyq)(this)).spr_u2031_)));
         com.spire.presentation.packages.sprjdr recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.spruyq recoveredValue13 = ((com.spire.presentation.packages.sprjdr)(recoveredValue12)).spr_u25A5__u21C6_();
         ((com.spire.presentation.packages.sprsyq)(this)).spr_u2031_ = recoveredValue13;
         recoveredValue16 = (com.spire.presentation.packages.sprjdr)(recoveredValue12);
         break tryExitrecoveredValue8;
      } catch (java.lang.Throwable recoveredValue15) {
         if (recoveredValue7 == null) {
            throw recoveredValue15;
         } else {
            ((com.spire.presentation.packages.sprzbr)(recoveredValue7)).spr_u215D__u2122_();
            throw recoveredValue15;
         }
      }
      }
      if (!(recoveredValue7 == null)) {
         ((com.spire.presentation.packages.sprzbr)(recoveredValue7)).spr_u215D__u2122_();
         return;
      }
      return;
   }
}
