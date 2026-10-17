package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;

public class sprpak implements sprsp {
   private final sprrr spr_u2018_;
   private int spr_u2020_;
   private sprddm spr_u2026_;
   private final byte[] spr_u203C_;
   private ECPublicKey spr_u201D_;
   private final spryhk spr_u2031_;

   @Override
   public spryhk spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprge spr_u2534_/* $VF was: spr┴ */(int i) throws sprhjg {
      if (this.spr_u2020_ != i) {
         throw new sprhjg(
            new StringBuilder().insert(0, sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("R`J|B2SwW{C{@`\u0005tJ`\u0005sIuJ`LfM\u007f\u001f2")).append(i).toString()
         );
      }

      sprlj sprlj;
      try {
         sprlj = new sprzlg().spr_u2583__u2327_/* $VF was: spr▃⌧ */(this.spr_u2018_).spr_u2535__u2013_/* $VF was: spr┵– */();
      } catch (Exception exception) {
         throw new IllegalStateException(exception.getMessage(), exception);
      }

      sprjj sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u2026_);

      try {
         OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();
         if (this.spr_u203C_ != null) {
            outputstream.write(this.spr_u203C_, 0, this.spr_u203C_.length);
         }

         byte[] abyte = sprjj.spr_u2525_/* $VF was: spr┥ */();
         byte[] abyte1;
         sprpak sprpak;
         if (this.spr_u2031_ != null && this.spr_u2031_.spr_u2022_/* $VF was: spr• */().spr_u00A7__u232E_/* $VF was: spr§⌮ */()) {
            byte[] abyte2 = sprrih.spr_u2242__u2339_/* $VF was: spr≂⌹ */(
               this.spr_u2031_.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u222D__u232E_/* $VF was: spr∭⌮ */(), sprlrg.spr_u21C6_.spr_u2535__u2013_/* $VF was: spr┵– */()
            );
            outputstream.write(abyte2, 0, abyte2.length);
            abyte1 = sprjj.spr_u2525_/* $VF was: spr┥ */();
            sprpak = this;
         } else {
            abyte1 = null;
            sprpak = this;
         }

         Signature signature;
         switch (sprpak.spr_u2020_) {
            case 0:
            case 1:

               signature = this.spr_u2018_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */("SHA256withECDSA");
               break;
            case 2:
               signature = this.spr_u2018_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */("SHA384withECDSA");
               break;
            default:
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprqbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u001d\u000f\u001c\u0003\u0010@"))
                     .append(this.spr_u2020_)
                     .append(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005|Jf\u0005aPbU}Wf@v"))
                     .toString()
               );
         }

         return new sprybk(this, outputstream, sprjj, signature, abyte1, abyte);
      } catch (Exception exception1) {
         throw new IllegalStateException(exception1.getMessage(), exception1);
      }
   }

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return this.spr_u2031_ != null;
   }

   public static java.security.interfaces.ECPublicKey spr_u258B__u2440_(com.spire.presentation.packages.sprpak arg0) {
      java.security.interfaces.ECPublicKey recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }


   private sprpak(com.spire.presentation.packages.sprxwj arg0, com.spire.presentation.packages.sprrr arg1) {
      super();
      this.spr_u2031_ = null;
      this.spr_u203C_ = null;
      this.spr_u2018_ = arg1;
      com.spire.presentation.packages.sprctg recoveredValue0 = ((com.spire.presentation.packages.sprxwj)(arg0)).spr_u2509__u201D_();
      this.spr_u258A__u2440_((com.spire.presentation.packages.sprctg)(recoveredValue0), (com.spire.presentation.packages.sprrr)(arg1));
      return;
   }

   public sprpak(com.spire.presentation.packages.sprxwj arg0, com.spire.presentation.packages.sprrr arg1, com.spire.presentation.packages.sprybk arg2) {
      this((com.spire.presentation.packages.sprxwj)(arg0), (com.spire.presentation.packages.sprrr)(arg1));
      return;
   }

   private sprpak(com.spire.presentation.packages.spryhk arg0, com.spire.presentation.packages.sprrr arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2018_ = arg1;
      tryExitrecoveredValue0: {
try {
         byte[] recoveredValue1 = ((com.spire.presentation.packages.spryhk)(arg0)).spr_u2018_();
         this.spr_u203C_ = recoveredValue1;
         
         break tryExitrecoveredValue0;
      } catch (java.io.IOException recoveredValue3) {
         java.lang.IllegalStateException recoveredValue13 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqbz.spr_u2156__u201C_((java.lang.String)(("\u0015\u001b\u0001\u0017\f\u0010@\u0001\u000fU\u0005\r\u0014\u0007\u0001\u0016\u0014U\u0010\u0014\u0012\u0010\u000e\u0001@\u0011\u0001\u0001\u0001O@"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue3)).getMessage())))))).toString())));
         throw recoveredValue13;
      }
      }
      com.spire.presentation.packages.sprhjh recoveredValue14 = ((com.spire.presentation.packages.spryhk)(arg0)).spr_u2509__u201D_();
      com.spire.presentation.packages.sprdfh recoveredValue15 = ((com.spire.presentation.packages.sprhjh)(recoveredValue14)).spr_u222D__u232E_();
      com.spire.presentation.packages.sprdfh recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprzeh recoveredValue17 = ((com.spire.presentation.packages.sprdfh)(recoveredValue15)).spr_u2159__u232D_();
      com.spire.presentation.packages.sprzeh recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprco recoveredValue19 = ((com.spire.presentation.packages.sprzeh)(recoveredValue17)).spr_u2502__u232D_();
      boolean recoveredValue20 = ((java.lang.Object)(recoveredValue19) instanceof com.spire.presentation.packages.sprctg);
      if (!((recoveredValue20 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprco recoveredValue21 = ((com.spire.presentation.packages.sprzeh)(recoveredValue18)).spr_u2502__u232D_();
         com.spire.presentation.packages.sprctg recoveredValue22 = com.spire.presentation.packages.sprctg.spr_u2531__u201C_((java.lang.Object)(recoveredValue21));
         com.spire.presentation.packages.sprctg recoveredValue23 = recoveredValue22;
         this.spr_u258A__u2440_((com.spire.presentation.packages.sprctg)(recoveredValue23), (com.spire.presentation.packages.sprrr)(arg1));
         return;
      }
      java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqry.spr_u2156__u201C_((java.lang.String)(("|Jf\u0005bPpI{F2SwW{C{FsQ{J|\u0005y@k"))))));
      throw recoveredValue27;
   }

   public sprpak(com.spire.presentation.packages.spryhk arg0, com.spire.presentation.packages.sprrr arg1, com.spire.presentation.packages.sprybk arg2) {
      this((com.spire.presentation.packages.spryhk)(arg0), (com.spire.presentation.packages.sprrr)(arg1));
      return;
   }

   private void spr_u258A__u2440_(com.spire.presentation.packages.sprctg arg0, com.spire.presentation.packages.sprrr arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprctg)(arg0)).spr_u2530__u232C_();
      ((com.spire.presentation.packages.sprpak)(this)).spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprctg)(arg0)).spr_u2530__u232C_();
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprpak recoveredValue2 = (com.spire.presentation.packages.sprpak)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprpak recoveredValue4 = (com.spire.presentation.packages.sprpak)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprddm recoveredValue7 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u233B_)));
               ((com.spire.presentation.packages.sprpak)(recoveredValue2)).spr_u2026_ = recoveredValue7;
               com.spire.presentation.packages.sprfzj recoveredValue9 = new com.spire.presentation.packages.sprfzj((com.spire.presentation.packages.sprctg)(arg0), (com.spire.presentation.packages.sprrr)(arg1));
               java.security.PublicKey recoveredValue10 = ((com.spire.presentation.packages.sprfzj)(recoveredValue9)).spr_u2447_();
               java.security.interfaces.ECPublicKey recoveredValue11 = (java.security.interfaces.ECPublicKey)((java.lang.Object)(recoveredValue10));
               ((com.spire.presentation.packages.sprpak)(recoveredValue2)).spr_u201D_ = recoveredValue11;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprddm recoveredValue14 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u233B_)));
         ((com.spire.presentation.packages.sprpak)(this)).spr_u2026_ = recoveredValue14;
         com.spire.presentation.packages.sprfzj recoveredValue16 = new com.spire.presentation.packages.sprfzj((com.spire.presentation.packages.sprctg)(arg0), (com.spire.presentation.packages.sprrr)(arg1));
         java.security.PublicKey recoveredValue17 = ((com.spire.presentation.packages.sprfzj)(recoveredValue16)).spr_u2447_();
         java.security.interfaces.ECPublicKey recoveredValue18 = (java.security.interfaces.ECPublicKey)((java.lang.Object)(recoveredValue17));
         ((com.spire.presentation.packages.sprpak)(this)).spr_u201D_ = recoveredValue18;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprddm recoveredValue21 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u00B6_)));
         ((com.spire.presentation.packages.sprpak)(this)).spr_u2026_ = recoveredValue21;
         com.spire.presentation.packages.sprfzj recoveredValue23 = new com.spire.presentation.packages.sprfzj((com.spire.presentation.packages.sprctg)(arg0), (com.spire.presentation.packages.sprrr)(arg1));
         java.security.PublicKey recoveredValue24 = ((com.spire.presentation.packages.sprfzj)(recoveredValue23)).spr_u2447_();
         java.security.interfaces.ECPublicKey recoveredValue25 = (java.security.interfaces.ECPublicKey)((java.lang.Object)(recoveredValue24));
         ((com.spire.presentation.packages.sprpak)(this)).spr_u201D_ = recoveredValue25;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue29 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqbz.spr_u2156__u201C_((java.lang.String)(("\u0000\u000e\u001e\u000e\u001a\u0017\u001b@\u001e\u0005\f@\u0001\u0019\u0005\u0005"))))));
         throw recoveredValue29;
         }
      }
   }
}
