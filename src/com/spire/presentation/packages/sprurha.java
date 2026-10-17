package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprurha implements sprww, sproq {
   private sprwvn spr_u203C_;
   public static byte[] spr_u201D_;
   private static final sprusca spr_u2031_;

   

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u201D_ = abyte;
      String[] astring = new String[4];
      boolean flag1 = true;
      astring[0] = "2.5.29.14";
      astring[1] = "2.5.29.15";
      astring[2] = "2.5.29.19";
      astring[3] = "2.5.29.37";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public int size() {
      return this.spr_u203C_.size();
   }

   public sprcyha spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      if (i < 0) {
         throw new spreica("index");
      } else {
         return (sprcyha)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      }
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   

   public void spr_u2523__u222C__uFEFF__u2014_/* $VF was: spr┣∬﻿— */(sprcyha[] asprcyha, int i) {
      if (asprcyha == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         throw new sprawja(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f~vzerg~1r\u007f\u007ftc"));
      }

      if (i >= asprcyha.length) {
         throw new sprawja(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pl]gA\"\u0007?\u0019cKpX{\u0017N\\l^vQ"));
      }

      this.spr_u203C_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprcyha), i);
   }

   public spribia spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new spribia(this.spr_u203C_);
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u203C_.isSynchronized();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         throw new sprawja(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f~vzerg~1r\u007f\u007ftc"));
      }

      if (i >= sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         throw new sprawja(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pl]gA\"\u0007?\u0019cKpX{\u0017N\\l^vQ"));
      }

      this.spr_u203C_.copyTo(sprvvja, i);
   }

   public int spr_u3004__u222C__uFEFF__u2014_/* $VF was: spr〄∬﻿— */(sprcyha sprcyha) {
      if (sprcyha == null) {
         throw new sprkyja("extension");
      } else {
         return this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprcyha);
      }
   }

   public sprcyha spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      if (s == null) {
         throw new sprkyja(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("tx\u007f"));
      }

      if (this.spr_u203C_.size() != 0 && s.length() != 0) {
         Iterator iterator = this.spr_u203C_.iterator();

         while (iterator.hasNext()) {
            sprcyha sprcyha;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprcyha = (sprcyha)iterator.next()).spr_u232B__u2013_/* $VF was: spr⌫– */().spr_u2540_/* $VF was: spr╀ */(), s)) {
               return sprcyha;
            }
         }

         return null;
      } else {
         return null;
      }
   }
   @Override
   public sprtca iterator() {
      return this.spr_u222D__u00AC_();
   }


   public sprurha() {
      super();
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   public sprurha(com.spire.presentation.packages.spraxda arg0) {
      super();
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn((int)((((com.spire.presentation.packages.sprvvda)((((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_()))).size())));
      this.spr_u203C_ = recoveredValue3;
      com.spire.presentation.packages.sprvvda recoveredValue4 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprvvda)(recoveredValue4)).size();
      if (!(recoveredValue5 != 0)) {
         return;
      }
      java.lang.Object[] recoveredValue6 = new java.lang.Object[2];
      java.lang.Object[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprvvda recoveredValue8 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
      java.util.Iterator recoveredValue9 = ((java.lang.Iterable)(recoveredValue8)).iterator();
      java.util.Iterator recoveredValue10 = recoveredValue9;
      java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue9);
      looprecoveredValue12: while (true) {
         boolean recoveredValue13 = ((java.util.Iterator)(recoveredValue11)).hasNext();
         if ((recoveredValue13 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue14 = ((java.util.Iterator)(recoveredValue10)).next();
            com.spire.presentation.packages.sprplda recoveredValue15 = (com.spire.presentation.packages.sprplda)((java.lang.Object)(recoveredValue14));
            boolean recoveredValue16 = ((com.spire.presentation.packages.sprplda)(recoveredValue15)).spr_u257B__u250E_();
            boolean recoveredValue17 = recoveredValue16;
            java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprplda)(recoveredValue15)).spr_u232B__u2013_();
            java.lang.String recoveredValue19 = recoveredValue18;
            java.lang.Object recoveredValue20 = null;
            com.spire.presentation.packages.sprosda recoveredValue21 = ((com.spire.presentation.packages.sprplda)(recoveredValue15)).spr_u2540_();
            com.spire.presentation.packages.sprosda recoveredValue22 = recoveredValue21;
            byte recoveredValue23 = ((com.spire.presentation.packages.sprosda)(recoveredValue21)).spr_u232E__u00AC_();
            java.lang.Byte recoveredValue24 = java.lang.Byte.valueOf((byte)(recoveredValue23));
            int recoveredValue25 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue24), (int)(6));
            byte[] recoveredValue34;
            joinrecoveredValue26: {
      if (recoveredValue25 != 4) {
               recoveredValue34 = (byte[])((byte[])(recoveredValue20));
               break joinrecoveredValue26;
            } else {
               int recoveredValue28 = ((com.spire.presentation.packages.sprosda)(recoveredValue22)).spr_u2593__u00AC_();
               if (recoveredValue28 <= 0) {
                  recoveredValue34 = (byte[])((byte[])(recoveredValue20));
                  break joinrecoveredValue26;
               } else {
                  com.spire.presentation.packages.sprosda recoveredValue30 = ((com.spire.presentation.packages.sprosda)(recoveredValue22)).spr_u232C__u00A9_((int)(0));
                  byte[] recoveredValue31 = ((com.spire.presentation.packages.sprosda)(recoveredValue30)).spr_u00A7__u00AC_();
                  byte[] recoveredValue32 = recoveredValue31;
                  recoveredValue34 = (byte[])(recoveredValue32);
                  break joinrecoveredValue26;
               }
            }
            }
            java.lang.Object recoveredValue35 = null;
            com.spire.presentation.packages.sprusca recoveredValue36 = com.spire.presentation.packages.sprurha.spr_u2031_;
            int recoveredValue37 = ((com.spire.presentation.packages.sprusca)(recoveredValue36)).spr_u2327__u2157_((java.lang.String)(recoveredValue19));
            com.spire.presentation.packages.sprcyha recoveredValue64;
            com.spire.presentation.packages.sprcyha recoveredValue65;
            joinrecoveredValue38: {
      switch ((int)(recoveredValue37)) {
               case 0: {
               com.spire.presentation.packages.sprwuha recoveredValue42 = new com.spire.presentation.packages.sprwuha((com.spire.presentation.packages.sprxaia)((new com.spire.presentation.packages.sprxaia((java.lang.String)(recoveredValue19), (byte[])(recoveredValue34)))), (boolean)(recoveredValue17));
               com.spire.presentation.packages.sprwuha recoveredValue43 = recoveredValue42;
               recoveredValue64 = (com.spire.presentation.packages.sprcyha)(recoveredValue43);
      recoveredValue65 = (com.spire.presentation.packages.sprcyha)(recoveredValue42);
               break joinrecoveredValue38;
               }
               case 1: {
               com.spire.presentation.packages.sprltha recoveredValue48 = new com.spire.presentation.packages.sprltha((com.spire.presentation.packages.sprxaia)((new com.spire.presentation.packages.sprxaia((java.lang.String)(recoveredValue19), (byte[])(recoveredValue34)))), (boolean)(recoveredValue17));
               com.spire.presentation.packages.sprltha recoveredValue49 = recoveredValue48;
               recoveredValue64 = (com.spire.presentation.packages.sprcyha)(recoveredValue49);
      recoveredValue65 = (com.spire.presentation.packages.sprcyha)(recoveredValue48);
               break joinrecoveredValue38;
               }
               case 2: {
               com.spire.presentation.packages.sprtvha recoveredValue54 = new com.spire.presentation.packages.sprtvha((com.spire.presentation.packages.sprxaia)((new com.spire.presentation.packages.sprxaia((java.lang.String)(recoveredValue19), (byte[])(recoveredValue34)))), (boolean)(recoveredValue17));
               com.spire.presentation.packages.sprtvha recoveredValue55 = recoveredValue54;
               recoveredValue64 = (com.spire.presentation.packages.sprcyha)(recoveredValue55);
      recoveredValue65 = (com.spire.presentation.packages.sprcyha)(recoveredValue54);
               break joinrecoveredValue38;
               }
               case 3: {
               com.spire.presentation.packages.sprebia recoveredValue60 = new com.spire.presentation.packages.sprebia((com.spire.presentation.packages.sprxaia)((new com.spire.presentation.packages.sprxaia((java.lang.String)(recoveredValue19), (byte[])(recoveredValue34)))), (boolean)(recoveredValue17));
               com.spire.presentation.packages.sprebia recoveredValue61 = recoveredValue60;
               recoveredValue64 = (com.spire.presentation.packages.sprcyha)(recoveredValue61);
      recoveredValue65 = (com.spire.presentation.packages.sprcyha)(recoveredValue61);
               break joinrecoveredValue38;
               }
               default: {
               recoveredValue64 = (com.spire.presentation.packages.sprcyha)((com.spire.presentation.packages.sprcyha)(recoveredValue35));
      recoveredValue65 = (com.spire.presentation.packages.sprcyha)((com.spire.presentation.packages.sprcyha)(recoveredValue35));
               break joinrecoveredValue38;
               }
            }
            }
            com.spire.presentation.packages.sprcyha recoveredValue79;
            joinrecoveredValue66: {
      if (recoveredValue65 != null) {
               recoveredValue79 = (com.spire.presentation.packages.sprcyha)(recoveredValue64);
               break joinrecoveredValue66;
            } else {
               byte[] recoveredValue68 = recoveredValue34;
               byte[] recoveredValue74;
               joinrecoveredValue69: {
         if (recoveredValue34 != null) {
                  recoveredValue74 = (byte[])(recoveredValue68);
                  break joinrecoveredValue69;
               } else {
                  byte[] recoveredValue71 = com.spire.presentation.packages.sprurha.spr_u201D_;
                  byte[] recoveredValue72 = recoveredValue71;
                  recoveredValue74 = (byte[])(recoveredValue72);
                  break joinrecoveredValue69;
               }
               }
               com.spire.presentation.packages.sprcyha recoveredValue76 = new com.spire.presentation.packages.sprcyha((java.lang.String)(recoveredValue19), (byte[])(recoveredValue74), (boolean)(recoveredValue17));
               com.spire.presentation.packages.sprcyha recoveredValue77 = recoveredValue76;
               recoveredValue79 = (com.spire.presentation.packages.sprcyha)(recoveredValue77);
               break joinrecoveredValue66;
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue80 = ((com.spire.presentation.packages.sprurha)(this)).spr_u203C_;
            int recoveredValue81 = ((com.spire.presentation.packages.sprwvn)(recoveredValue80)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue79));
            java.util.Iterator recoveredValue82 = (java.util.Iterator)(recoveredValue10);
            recoveredValue11 = recoveredValue82;
            continue looprecoveredValue12;
         }
      }
   }
}
