package com.spire.presentation.packages;

import java.io.PrintStream;
import java.util.Enumeration;
import java.util.Vector;

public abstract class sprhpe implements sprom {
   public static void spr_u2030__u222C_/* $VF was: spr‰∬ */(sprom sprom, PrintStream printstream) {
      sprmm sprmm;
      if ((sprmm = sprom.spr_u253D_/* $VF was: spr┽ */()).spr_u2533__uFEFF__u2014_/* $VF was: spr┳﻿— */() != null) {
         sprmm.spr_u2533__uFEFF__u2014_/* $VF was: spr┳﻿— */().printStackTrace(printstream);
      }

      printstream.println(sprmm);
   }

   public boolean spr_u2589__u222C_/* $VF was: spr▉∬ */(byte[][] abyte, byte[][] abyte1) {
      if (abyte == null && abyte1 == null) {
         return true;
      }

      if (abyte != null && abyte1 != null) {
         if (abyte.length != abyte1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j < abyte.length; j = ++i) {
            if (!this.spr_u2520__u201D_/* $VF was: spr┠” */(abyte[i], abyte1[i])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void spr_u251D__u222C_/* $VF was: spr┝∬ */(String s) {
      throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, s));
   }

   public static void spr_uFE3C__u222D_(com.spire.presentation.packages.sprom[] arg0, java.io.PrintStream arg1) {
      java.util.Vector recoveredValue1 = new java.util.Vector();
      java.util.Vector recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 == recoveredValue7) {
            java.lang.String recoveredValue8 = "-----";
            ((java.io.PrintStream)(arg1)).println((java.lang.String)(recoveredValue8));
            boolean recoveredValue9 = ((java.util.Vector)(recoveredValue2)).isEmpty();
            if (!((recoveredValue9 ? 1 : 0) == 0)) {
               java.lang.String recoveredValue10 = "\u001eO3\u0003+F,W,\u0003,V<@:P,E*Oq";
               java.lang.String recoveredValue11 = com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
               ((java.io.PrintStream)(arg1)).println((java.lang.String)(recoveredValue11));
               return;
            }
            java.lang.StringBuilder recoveredValue13 = new java.lang.StringBuilder();
            java.lang.String recoveredValue14 = "+\u0003\u0005\u001c\u0004\t\u001c\t\fL\u001f\u0005\u001c\u0004H";
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprjsd.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
            java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue13)).insert((int)(0), (java.lang.String)(recoveredValue15));
            int recoveredValue17 = ((java.util.Vector)(recoveredValue2)).size();
            java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue16)).append((int)(recoveredValue17));
            java.lang.String recoveredValue19 = "\u0003\u0019b\u0016o\nq\u001ape";
            java.lang.String recoveredValue20 = com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
            java.lang.StringBuilder recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue18)).append((java.lang.String)(recoveredValue20));
            java.lang.String recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue21)).toString();
            ((java.io.PrintStream)(arg1)).println((java.lang.String)(recoveredValue22));
            java.util.Enumeration recoveredValue23 = ((java.util.Vector)(recoveredValue2)).elements();
            java.util.Enumeration recoveredValue24 = recoveredValue23;
            java.util.Enumeration recoveredValue25 = (java.util.Enumeration)(recoveredValue23);
            looprecoveredValue26: while (true) {
               boolean recoveredValue27 = ((java.util.Enumeration)(recoveredValue25)).hasMoreElements();
               if ((recoveredValue27 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.io.PrintStream recoveredValue28 = java.lang.System.out;
                  java.lang.StringBuilder recoveredValue30 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue31 = "QVLH";
                  java.lang.String recoveredValue32 = com.spire.presentation.packages.sprjsd.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
                  java.lang.StringBuilder recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue30)).insert((int)(0), (java.lang.String)(recoveredValue32));
                  java.lang.Object recoveredValue34 = ((java.util.Enumeration)(recoveredValue24)).nextElement();
                  com.spire.presentation.packages.sprmm recoveredValue35 = (com.spire.presentation.packages.sprmm)((java.lang.Object)(recoveredValue34));
                  java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue33)).append((java.lang.Object)(recoveredValue35));
                  java.lang.String recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue36)).toString();
                  ((java.io.PrintStream)(recoveredValue28)).println((java.lang.String)(recoveredValue37));
                  java.util.Enumeration recoveredValue38 = (java.util.Enumeration)(recoveredValue24);
                  recoveredValue25 = recoveredValue38;
                  continue looprecoveredValue26;
               }
            }
         } else {
            com.spire.presentation.packages.sprom recoveredValue39 = arg0[recoveredValue4];
            com.spire.presentation.packages.sprmm recoveredValue40 = ((com.spire.presentation.packages.sprom)(recoveredValue39)).spr_u253D_();
            com.spire.presentation.packages.sprmm recoveredValue41 = recoveredValue40;
            boolean recoveredValue42 = ((com.spire.presentation.packages.sprmm)(recoveredValue40)).spr_u2545__uFEFF__u2014_();
            if ((recoveredValue42 ? 1 : 0) != 0) {
               java.lang.Throwable recoveredValue43 = ((com.spire.presentation.packages.sprmm)(recoveredValue41)).spr_u2533__uFEFF__u2014_();
               if (recoveredValue43 == null) {
                  int recoveredValue44 = recoveredValue4 + (1);
                  ((java.io.PrintStream)(arg1)).println((java.lang.Object)(recoveredValue41));
                  int recoveredValue45 = (int)(recoveredValue44);
                  int recoveredValue46 = (int)(recoveredValue44);
                  recoveredValue4 = recoveredValue45;
                  recoveredValue5 = recoveredValue46;
                  continue looprecoveredValue6;
               } else {
                  java.lang.Throwable recoveredValue47 = ((com.spire.presentation.packages.sprmm)(recoveredValue41)).spr_u2533__uFEFF__u2014_();
                  ((java.lang.Throwable)(recoveredValue47)).printStackTrace((java.io.PrintStream)(arg1));
                  int recoveredValue48 = recoveredValue4 + (1);
                  ((java.io.PrintStream)(arg1)).println((java.lang.Object)(recoveredValue41));
                  int recoveredValue49 = (int)(recoveredValue48);
                  int recoveredValue50 = (int)(recoveredValue48);
                  recoveredValue4 = recoveredValue49;
                  recoveredValue5 = recoveredValue50;
                  continue looprecoveredValue6;
               }
            } else {
               ((java.util.Vector)(recoveredValue2)).addElement((java.lang.Object)(recoveredValue41));
               java.lang.Throwable recoveredValue51 = ((com.spire.presentation.packages.sprmm)(recoveredValue41)).spr_u2533__uFEFF__u2014_();
               if (recoveredValue51 == null) {
                  int recoveredValue52 = recoveredValue4 + (1);
                  ((java.io.PrintStream)(arg1)).println((java.lang.Object)(recoveredValue41));
                  int recoveredValue53 = (int)(recoveredValue52);
                  int recoveredValue54 = (int)(recoveredValue52);
                  recoveredValue4 = recoveredValue53;
                  recoveredValue5 = recoveredValue54;
                  continue looprecoveredValue6;
               } else {
                  java.lang.Throwable recoveredValue55 = ((com.spire.presentation.packages.sprmm)(recoveredValue41)).spr_u2533__uFEFF__u2014_();
                  ((java.lang.Throwable)(recoveredValue55)).printStackTrace((java.io.PrintStream)(arg1));
                  int recoveredValue56 = recoveredValue4 + (1);
                  ((java.io.PrintStream)(arg1)).println((java.lang.Object)(recoveredValue41));
                  int recoveredValue57 = (int)(recoveredValue56);
                  int recoveredValue58 = (int)(recoveredValue56);
                  recoveredValue4 = recoveredValue57;
                  recoveredValue5 = recoveredValue58;
                  continue looprecoveredValue6;
               }
            }
         }
      }
   }

   public void spr_u250E__u222C_/* $VF was: spr┎∬ */(String s, Object object, Object object1) {
      throw new sprcne(sprwle.spr_u2532__u222C_/* $VF was: spr┲∬ */(this, s, object, object1));
   }

   public void spr_u232E__u222C_/* $VF was: spr⌮∬ */(Object object, Object object1) {
      if (!object.equals(object1)) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M0\u00032F,P>D:")));
      }
   }

   public void spr_u215F__u222C_/* $VF was: spr⅟∬ */(String s, boolean i, boolean j) {
      if (i != j) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, s));
      }
   }

   public void spr_u233E__u222D_/* $VF was: spr⌾∭ */(boolean i, boolean j) {
      if (i != j) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0007L\u0005\t\u001b\u001f\t\u000b\r")));
      }
   }

   public boolean spr_u2520__u201D_/* $VF was: spr┠” */(byte[] abyte, byte[] abyte1) {
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, abyte1);
   }

   public void spr_u2521__u222C_/* $VF was: spr┡∬ */(String s, boolean i) {
      if (!i) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, s));
      }
   }

   public void spr_u2326__u222D_/* $VF was: spr⌦∭ */(String s, Object object, Object object1) {
      if (object != null || object1 != null) {
         if (object == null) {
            throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, s));
         }

         if (object1 == null) {
            throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, s));
         }

         if (!object.equals(object1)) {
            throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, s));
         }
      }
   }

   public static void spr_u222B__u222D_/* $VF was: spr∫∭ */(sprom[] asprom) {
      spr_uFE3C__u222D_/* $VF was: spr︼∭ */(asprom, System.out);
   }

   public void spr_u258F__u222C_/* $VF was: spr▏∬ */(int i, int j) {
      if (i != j) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M0\u00032F,P>D:")));
      }
   }

   public void spr_u2019__u222C_/* $VF was: spr’∬ */(String s, long i, long j) {
      if (i != j) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, s));
      }
   }

   public void spr_u2550__u222C_/* $VF was: spr═∬ */(long i, long j) {
      if (i != j) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0007L\u0005\t\u001b\u001f\t\u000b\r")));
      }
   }

   public void spr_u2546__u222C_/* $VF was: spr╆∬ */(boolean i) {
      if (!i) {
         throw new sprcne(sprwle.spr_u2531__u222C_/* $VF was: spr┱∬ */(this, sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M0\u00032F,P>D:")));
      }
   }

   @Override
   public abstract String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();

   public boolean spr_u21C7__u222D_/* $VF was: spr⇇∭ */(byte[] abyte, int i, int j, byte[] abyte1, int k, int l) {
      return sproze.spr_u21C7__u222D_/* $VF was: spr⇇∭ */(abyte, i, j, abyte1, k, l);
   }

   public static void spr_u2154__u222C_/* $VF was: spr⅔∬ */(sprom sprom) {
      spr_u2030__u222C_/* $VF was: spr‰∬ */(sprom, System.out);
   }

   @Override
   public sprmm spr_u253D_/* $VF was: spr┽ */() {
      try {
         this.spr_u232D__u222C_/* $VF was: spr⌭∬ */();
         return this.spr_u252C__u222C_/* $VF was: spr┬∬ */();
      } catch (sprcne sprcne) {
         return sprcne.spr_u251A__u222D_/* $VF was: spr┚∭ */();
      } catch (Exception exception) {
         return sprwle.spr_u2156__u222C_/* $VF was: spr⅖∬ */(
            this, sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0014\u000b\t\u0018\u0018\u0001\u0003\u0006VH") + exception, exception
         );
      }
   }

   public abstract void spr_u232D__u222C_/* $VF was: spr⌭∬ */() throws Exception;

   public void spr_u2515__u222D_/* $VF was: spr┕∭ */(String s, Throwable throwable) {
      throw new sprcne(sprwle.spr_u2156__u222C_/* $VF was: spr⅖∬ */(this, s, throwable));
   }

   private com.spire.presentation.packages.sprmm spr_u252C__u222C_() {
      java.lang.String recoveredValue0 = "l4B&";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprmm recoveredValue2 = com.spire.presentation.packages.sprwle.spr_u25A1__u222C_((com.spire.presentation.packages.sprom)(this), (java.lang.String)(recoveredValue1));
      return (com.spire.presentation.packages.sprmm)(recoveredValue2);
   }
}
