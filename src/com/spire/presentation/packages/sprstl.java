package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprcf;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdye;
import com.spire.presentation.packages.sprdzl;
import com.spire.presentation.packages.sprgem;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmdj;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprndm;
import com.spire.presentation.packages.sprpgm;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprrcm;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprunfa;
import com.spire.presentation.packages.sprvhf;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprznl;
import com.spire.presentation.packages.sprzxl;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import java.io.OutputStream;

public class sprstl {
   private sprgem spr_u201D_;
   private sprpgm spr_u2031_ ;

   public sprstl spr_u2122__u2476_/* $VF was: spr™⑶ */(sprlem sprlem, boolean i, sprtpl sprtpl) {
      sprrdm sprrdm;
      if ((sprrdm = sprtpl.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem)) == null) {
         throw new NullPointerException(
            new StringBuilder()
               .insert(0, sprmdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0018\u0018\u0005\u0002\u0013\u0005\u000f\u0002@"))
               .append(sprlem)
               .append(sprunfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\n[\u0010\u0014\u0014F\u0001G\u0001Z\u0010"))
               .toString()
         );
      }

      this.spr_u201D_.spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem, (boolean)i, sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      return this;
   }

   public static sprdye spr_u2580__u2019_/* $VF was: spr▀’ */(boolean[] aboolean) {
      byte[] abyte1 = new byte[(aboolean.length + 7) / 8];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j != aboolean.length; j = i) {
         int k = i / 8;
         b0 = (byte)(abyte[i / 8] | (aboolean[i] ? 1 << 7 - i % 8 : 0));
         i++;
         abyte[k] = b0;
      }

      return (i = aboolean.length % 8) == 0 ? new sprdye(abyte) : new sprdye(abyte, 8 - i);
   }

   public sprstl spr_u2031__u2500_/* $VF was: spr‱─ */(sprlem sprlem, boolean i, byte[] abyte) throws sprznl {
      this.spr_u201D_ = sprzxl.spr_u2444__u2500_/* $VF was: spr⑄─ */(this.spr_u201D_, new sprrdm(sprlem, (boolean)i, abyte));
      return this;
   }

   public sprstl spr_u2512__u201C_/* $VF was: spr┒“ */(boolean[] aboolean) {
      this.spr_u2031_.spr_u233B__u2501_/* $VF was: spr⌻━ */(spr_u2580__u2019_/* $VF was: spr▀’ */(aboolean));
      return this;
   }

   public sprstl spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem sprlem, boolean i, byte[] abyte) throws sprznl {
      this.spr_u201D_.spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem, (boolean)i, abyte);
      return this;
   }

      public sprstl(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, com.spire.presentation.packages.sprnbm arg4, com.spire.presentation.packages.sprvhm arg5) {
      com.spire.presentation.packages.sprrcm recoveredValue1 = new com.spire.presentation.packages.sprrcm((java.util.Date)(arg2));
      com.spire.presentation.packages.sprrcm recoveredValue3 = new com.spire.presentation.packages.sprrcm((java.util.Date)(arg3));
      this((com.spire.presentation.packages.sprnbm)(arg0), (java.math.BigInteger)(arg1), (com.spire.presentation.packages.sprrcm)(recoveredValue1), (com.spire.presentation.packages.sprrcm)(recoveredValue3), (com.spire.presentation.packages.sprnbm)(arg4), (com.spire.presentation.packages.sprvhm)(arg5));
      return;
   }


      public sprstl(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1, com.spire.presentation.packages.sprrcm arg2, com.spire.presentation.packages.sprrcm arg3, com.spire.presentation.packages.sprnbm arg4, com.spire.presentation.packages.sprvhm arg5) {
      super();
      com.spire.presentation.packages.sprpgm recoveredValue1 = new com.spire.presentation.packages.sprpgm();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprpgm recoveredValue2 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprktm recoveredValue4 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg1));
      ((com.spire.presentation.packages.sprpgm)(recoveredValue2)).spr_u2546__u2501_((com.spire.presentation.packages.sprktm)(recoveredValue4));
      com.spire.presentation.packages.sprpgm recoveredValue5 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprpgm)(recoveredValue5)).spr_u2120__u2476_((com.spire.presentation.packages.sprnbm)(arg0));
      com.spire.presentation.packages.sprpgm recoveredValue6 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprpgm)(recoveredValue6)).spr_u253A__u2500_((com.spire.presentation.packages.sprrcm)(arg2));
      com.spire.presentation.packages.sprpgm recoveredValue7 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprpgm)(recoveredValue7)).spr_u222E__u2501_((com.spire.presentation.packages.sprrcm)(arg3));
      com.spire.presentation.packages.sprpgm recoveredValue8 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprpgm)(recoveredValue8)).spr_u2578__u2476_((com.spire.presentation.packages.sprnbm)(arg4));
      com.spire.presentation.packages.sprpgm recoveredValue9 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprpgm)(recoveredValue9)).spr_u2513__u2501_((com.spire.presentation.packages.sprvhm)(arg5));
      com.spire.presentation.packages.sprgem recoveredValue11 = new com.spire.presentation.packages.sprgem();
      this.spr_u201D_ = recoveredValue11;
      return;
   }


   public boolean spr_u2042__u2500_/* $VF was: spr⁂─ */(sprlem sprlem) {
      return this.spr_u215F__u2476_/* $VF was: spr⅟⑶ */(sprlem) != null;
   }

   public sprstl spr_u25A1__u2476_/* $VF was: spr□⑶ */(sprrdm sprrdm) throws sprznl {
      this.spr_u201D_ = sprzxl.spr_u2444__u2500_/* $VF was: spr⑄─ */(this.spr_u201D_, sprrdm);
      return this;
   }

      public sprstl(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, java.util.Locale arg4, com.spire.presentation.packages.sprnbm arg5, com.spire.presentation.packages.sprvhm arg6) {
      com.spire.presentation.packages.sprrcm recoveredValue1 = new com.spire.presentation.packages.sprrcm((java.util.Date)(arg2), (java.util.Locale)(arg4));
      com.spire.presentation.packages.sprrcm recoveredValue3 = new com.spire.presentation.packages.sprrcm((java.util.Date)(arg3), (java.util.Locale)(arg4));
      this((com.spire.presentation.packages.sprnbm)(arg0), (java.math.BigInteger)(arg1), (com.spire.presentation.packages.sprrcm)(recoveredValue1), (com.spire.presentation.packages.sprrcm)(recoveredValue3), (com.spire.presentation.packages.sprnbm)(arg5), (com.spire.presentation.packages.sprvhm)(arg6));
      return;
   }


      public com.spire.presentation.packages.sprtpl spr_u250B__u2476_(com.spire.presentation.packages.sprcf arg0, boolean arg1, com.spire.presentation.packages.sprcf arg2) {
      com.spire.presentation.packages.sprpgm recoveredValue0 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprpgm)(recoveredValue0)).spr_u257E__u2500_((com.spire.presentation.packages.sprddm)(null));
      tryExitrecoveredValue1: {
try {
         com.spire.presentation.packages.sprgem recoveredValue2 = ((com.spire.presentation.packages.sprstl)(this)).spr_u201D_;
         com.spire.presentation.packages.sprlem recoveredValue3 = com.spire.presentation.packages.sprrdm.spr_u2021_;
         com.spire.presentation.packages.sprddm recoveredValue4 = ((com.spire.presentation.packages.sprcf)(arg2)).spr_u250C_();
         ((com.spire.presentation.packages.sprgem)(recoveredValue2)).spr_u21C6__u222C_((com.spire.presentation.packages.sprlem)(recoveredValue3), (boolean)(arg1), (com.spire.presentation.packages.sprco)(recoveredValue4));
         
         break tryExitrecoveredValue1;
      } catch (java.io.IOException recoveredValue6) {
         java.lang.String recoveredValue7 = "\u000f\u0001\u0002\u000e\u0003\u0014L\u0001\b\u0004L\u0001\u0000\u0014?\t\u000b\u000e\r\u0014\u0019\u0012\t!\u0000\u0007\u0003\u0012\u0005\u0014\u0004\rL\u0005\u0014\u0014\t\u000e\u001f\t\u0003\u000e";
         java.lang.String recoveredValue8 = com.spire.presentation.packages.sprmdj.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
         java.lang.IllegalStateException recoveredValue9 = com.spire.presentation.packages.sprvhf.spr_u2530__u222C_((java.lang.String)(recoveredValue8), (java.lang.Throwable)(recoveredValue6));
         throw recoveredValue9;
      }
      }
      com.spire.presentation.packages.sprpgm recoveredValue10 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprgem recoveredValue11 = ((com.spire.presentation.packages.sprstl)(this)).spr_u201D_;
      com.spire.presentation.packages.sprhgm recoveredValue12 = ((com.spire.presentation.packages.sprgem)(recoveredValue11)).spr_u2023_();
      ((com.spire.presentation.packages.sprpgm)(recoveredValue10)).spr_u253D__u2501_((com.spire.presentation.packages.sprhgm)(recoveredValue12));
      try {
         com.spire.presentation.packages.sprgem recoveredValue13 = ((com.spire.presentation.packages.sprstl)(this)).spr_u201D_;
         com.spire.presentation.packages.sprlem recoveredValue14 = com.spire.presentation.packages.sprrdm.spr_u00B6_;
         com.spire.presentation.packages.sprdye recoveredValue19 = new com.spire.presentation.packages.sprdye((byte[])((com.spire.presentation.packages.sprstl.spr_u2447__u2500_((com.spire.presentation.packages.sprcf)(arg2), (com.spire.presentation.packages.sprqqe)((((com.spire.presentation.packages.sprpgm)((((com.spire.presentation.packages.sprstl)(this)).spr_u2031_))).spr_u2518__u2500_()))))));
         ((com.spire.presentation.packages.sprgem)(recoveredValue13)).spr_u21C6__u222C_((com.spire.presentation.packages.sprlem)(recoveredValue14), (boolean)(arg1), (com.spire.presentation.packages.sprco)(recoveredValue19));
         com.spire.presentation.packages.sprpgm recoveredValue20 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
         com.spire.presentation.packages.sprddm recoveredValue21 = ((com.spire.presentation.packages.sprcf)(arg0)).spr_u250C_();
         ((com.spire.presentation.packages.sprpgm)(recoveredValue20)).spr_u257E__u2500_((com.spire.presentation.packages.sprddm)(recoveredValue21));
         com.spire.presentation.packages.sprpgm recoveredValue22 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
         com.spire.presentation.packages.sprgem recoveredValue23 = ((com.spire.presentation.packages.sprstl)(this)).spr_u201D_;
         com.spire.presentation.packages.sprhgm recoveredValue24 = ((com.spire.presentation.packages.sprgem)(recoveredValue23)).spr_u2023_();
         ((com.spire.presentation.packages.sprpgm)(recoveredValue22)).spr_u253D__u2501_((com.spire.presentation.packages.sprhgm)(recoveredValue24));
         com.spire.presentation.packages.sprpgm recoveredValue25 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
         com.spire.presentation.packages.sprdzl recoveredValue26 = ((com.spire.presentation.packages.sprpgm)(recoveredValue25)).spr_u257F__u21AE_();
         com.spire.presentation.packages.sprdzl recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprtpl recoveredValue32 = new com.spire.presentation.packages.sprtpl((com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprstl.spr_u257C__u2476_((com.spire.presentation.packages.sprdzl)(recoveredValue27), (com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprcf)(arg0)).spr_u250C_())), (byte[])((com.spire.presentation.packages.sprstl.spr_u2447__u2500_((com.spire.presentation.packages.sprcf)(arg0), (com.spire.presentation.packages.sprqqe)(recoveredValue27))))))));
         return (com.spire.presentation.packages.sprtpl)(recoveredValue32);
      } catch (java.io.IOException recoveredValue33) {
         java.lang.String recoveredValue34 = "W\u0005Z\n[\u0010\u0014\u0014F\u000bP\u0011W\u0001\u0014\u0007Q\u0016@\rR\rW\u0005@\u0001\u0014\u0017]\u0003Z\u0005@\u0011F\u0001";
         java.lang.String recoveredValue35 = com.spire.presentation.packages.sprunfa.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
         java.lang.IllegalArgumentException recoveredValue36 = com.spire.presentation.packages.sprvhf.spr_u250C__u222C_((java.lang.String)(recoveredValue35), (java.lang.Throwable)(recoveredValue33));
         throw recoveredValue36;
      }
   }


   public sprstl spr_u244A__u2500_/* $VF was: spr⑊─ */(sprrdm sprrdm) throws sprznl {
      this.spr_u201D_.spr_u244A__u2500_/* $VF was: spr⑊─ */(sprrdm);
      return this;
   }

      public sprstl(com.spire.presentation.packages.sprtpl arg0) {
      super();
      com.spire.presentation.packages.sprpgm recoveredValue1 = new com.spire.presentation.packages.sprpgm();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprpgm recoveredValue2 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprktm recoveredValue5 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprtpl)(arg0)).spr_u00AC_())));
      ((com.spire.presentation.packages.sprpgm)(recoveredValue2)).spr_u2546__u2501_((com.spire.presentation.packages.sprktm)(recoveredValue5));
      com.spire.presentation.packages.sprpgm recoveredValue6 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprnbm recoveredValue7 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2022_();
      ((com.spire.presentation.packages.sprpgm)(recoveredValue6)).spr_u2120__u2476_((com.spire.presentation.packages.sprnbm)(recoveredValue7));
      com.spire.presentation.packages.sprpgm recoveredValue8 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprrcm recoveredValue11 = new com.spire.presentation.packages.sprrcm((java.util.Date)((((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2020_())));
      ((com.spire.presentation.packages.sprpgm)(recoveredValue8)).spr_u253A__u2500_((com.spire.presentation.packages.sprrcm)(recoveredValue11));
      com.spire.presentation.packages.sprpgm recoveredValue12 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprrcm recoveredValue15 = new com.spire.presentation.packages.sprrcm((java.util.Date)((((com.spire.presentation.packages.sprtpl)(arg0)).spr_u00A9_())));
      ((com.spire.presentation.packages.sprpgm)(recoveredValue12)).spr_u222E__u2501_((com.spire.presentation.packages.sprrcm)(recoveredValue15));
      com.spire.presentation.packages.sprpgm recoveredValue16 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprnbm recoveredValue17 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2019__u203B_();
      ((com.spire.presentation.packages.sprpgm)(recoveredValue16)).spr_u2578__u2476_((com.spire.presentation.packages.sprnbm)(recoveredValue17));
      com.spire.presentation.packages.sprpgm recoveredValue18 = ((com.spire.presentation.packages.sprstl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprvhm recoveredValue19 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u2503__u203B_();
      ((com.spire.presentation.packages.sprpgm)(recoveredValue18)).spr_u2513__u2501_((com.spire.presentation.packages.sprvhm)(recoveredValue19));
      com.spire.presentation.packages.sprgem recoveredValue21 = new com.spire.presentation.packages.sprgem();
      this.spr_u201D_ = recoveredValue21;
      com.spire.presentation.packages.sprhgm recoveredValue22 = ((com.spire.presentation.packages.sprtpl)(arg0)).spr_u25A1__u201D_();
      com.spire.presentation.packages.sprhgm recoveredValue23 = recoveredValue22;
      java.util.Enumeration recoveredValue24 = ((com.spire.presentation.packages.sprhgm)(recoveredValue22)).spr_u201C__u21C7_();
      java.util.Enumeration recoveredValue25 = recoveredValue24;
      looprecoveredValue26: while (true) {
         java.util.Enumeration recoveredValue27 = (java.util.Enumeration)(recoveredValue25);
         looprecoveredValue28: while (true) {
            boolean recoveredValue29 = ((java.util.Enumeration)(recoveredValue27)).hasMoreElements();
            if ((recoveredValue29 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue30 = ((java.util.Enumeration)(recoveredValue25)).nextElement();
               com.spire.presentation.packages.sprlem recoveredValue31 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue30));
               com.spire.presentation.packages.sprlem recoveredValue32 = recoveredValue31;
               com.spire.presentation.packages.sprlem recoveredValue33 = com.spire.presentation.packages.sprrdm.spr_u224C_;
               boolean recoveredValue34 = ((com.spire.presentation.packages.sprlem)(recoveredValue33)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue32));
               if ((recoveredValue34 ? 1 : 0) != 0) {
                  continue looprecoveredValue26;
               } else {
                  com.spire.presentation.packages.sprlem recoveredValue35 = com.spire.presentation.packages.sprrdm.spr_u2021_;
                  boolean recoveredValue36 = ((com.spire.presentation.packages.sprlem)(recoveredValue35)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue32));
                  if ((recoveredValue36 ? 1 : 0) != 0) {
                     continue looprecoveredValue26;
                  } else {
                     com.spire.presentation.packages.sprlem recoveredValue37 = com.spire.presentation.packages.sprrdm.spr_u00B6_;
                     boolean recoveredValue38 = ((com.spire.presentation.packages.sprlem)(recoveredValue37)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue32));
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprgem recoveredValue39 = ((com.spire.presentation.packages.sprstl)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprrdm recoveredValue40 = ((com.spire.presentation.packages.sprhgm)(recoveredValue23)).spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(recoveredValue32));
                        ((com.spire.presentation.packages.sprgem)(recoveredValue39)).spr_u244A__u2500_((com.spire.presentation.packages.sprrdm)(recoveredValue40));
                        java.util.Enumeration recoveredValue41 = (java.util.Enumeration)(recoveredValue25);
                        recoveredValue27 = recoveredValue41;
                        continue looprecoveredValue28;
                     } else {
                        java.util.Enumeration recoveredValue42 = (java.util.Enumeration)(recoveredValue25);
                        recoveredValue27 = recoveredValue42;
                        continue looprecoveredValue28;
                     }
                  }
               }
            }
         }
      }
   }


   public sprstl spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem sprlem, boolean i, sprco sprco) throws sprznl {
      try {
         this.spr_u201D_.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem, (boolean)i, sprco);
         return this;
      } catch (IOException ioexception) {
         throw new sprznl(
            new StringBuilder()
               .insert(
                  0,
                  sprmdj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0003\r\u000e\u0002\u000f\u0018@\t\u000e\u000f\u000f\b\u0005L\u0005\u0014\u0014\t\u000e\u001f\t\u0003\u000eV@"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprstl spr_u2103__u2476_/* $VF was: spr℃⑶ */(sprlem sprlem, boolean i, sprco sprco) throws sprznl {
      try {
         this.spr_u201D_ = sprzxl.spr_u2444__u2500_/* $VF was: spr⑄─ */(
            this.spr_u201D_, new sprrdm(sprlem, (boolean)i, sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"))
         );
         return this;
      } catch (IOException ioexception) {
         throw new sprznl(
            new StringBuilder()
               .insert(0, sprunfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007U\nZ\u000b@DQ\nW\u000bP\u0001\u0014\u0001L\u0010Q\nG\r[\n\u000eD"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprstl spr_u2046__u2500_/* $VF was: spr⁆─ */(sprlem sprlem) {
      this.spr_u201D_ = sprzxl.spr_u250D__u2500_/* $VF was: spr┍─ */(this.spr_u201D_, sprlem);
      return this;
   }

   public sprtpl spr_u215A__u2328_/* $VF was: spr⅚⌨ */(sprcf sprcf) {
      this.spr_u2031_.spr_u257E__u2500_/* $VF was: spr╾─ */(sprcf.spr_u250C_/* $VF was: spr┌ */());
      if (!this.spr_u201D_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         this.spr_u2031_.spr_u253D__u2501_/* $VF was: spr┽━ */(this.spr_u201D_.spr_u2023_/* $VF was: spr‣ */());
      }

      try {
         sprdzl sprdzl = this.spr_u2031_.spr_u257F__u21AE_/* $VF was: spr╿↮ */();
         return new sprtpl(spr_u257C__u2476_/* $VF was: spr╼⑶ */(sprdzl, sprcf.spr_u250C_/* $VF was: spr┌ */(), spr_u2447__u2500_/* $VF was: spr⑇─ */(sprcf, sprdzl)));
      } catch (IOException ioexception) {
         throw sprvhf.spr_u250C__u222C_/* $VF was: spr┌∬ */(
            sprmdj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000f\u0001\u0002\u000e\u0003\u0014L\u0010\u001e\u000f\b\u0015\u000f\u0005L\u0003\t\u0012\u0018\t\n\t\u000f\u0001\u0018\u0005L\u0013\u0005\u0007\u0002\u0001\u0018\u0015\u001e\u0005"
            ),
            ioexception
         );
      }
   }

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return this.spr_u215F__u2476_/* $VF was: spr⅟⑶ */(sprlem);
   }

   public sprstl spr_u2595__u201C_/* $VF was: spr▕“ */(boolean[] aboolean) {
      this.spr_u2031_.spr_u258C__u2501_/* $VF was: spr▌━ */(spr_u2580__u2019_/* $VF was: spr▀’ */(aboolean));
      return this;
   }

   private static byte[] spr_u2447__u2500_(sprcf arg0, sprqqe arg1) throws IOException {
      OutputStream var2 = arg0.spr_u233C_();
      arg1.spr_u2512__u222D_(var2, "DER");
      var2.close();
      return arg0.spr_u2046_();
   }

   private /* synthetic */ sprrdm spr_u215F__u2476_(sprlem arg0) {
        return this.spr_u201D_.spr_u2023_().spr_u2550__u222D_(arg0);
    }

   private static /* synthetic */ sprndm spr_u257C__u2476_(sprdzl arg0, sprddm arg1, byte[] arg2) {
        sprrvm sprrvm2;
        sprrvm sprrvm3 = sprrvm2 = new sprrvm();
        sprrvm3.spr_u2153__u2502_((sprco)arg0);
        sprrvm3.spr_u2153__u2502_((sprco)arg1);
        sprrvm sprrvm4 = sprrvm2;
        sprrvm3.spr_u2153__u2502_((sprco)new sprdye(arg2));
        return sprndm.spr_u2531__u201C_((Object)new sprcen(sprrvm2));
    }
}
