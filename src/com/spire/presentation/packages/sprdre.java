package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

/** @deprecated */
public class sprdre extends sprnle {
   private Vector spr_u201D_;
   private static final int spr_u2031_ = 1000;

   @Override
   public java.util.Enumeration spr_u2532__u222B_() {
      java.util.Vector recoveredValue0 = this.spr_u201D_;
      if (recoveredValue0 != null) {
         java.util.Vector recoveredValue1 = this.spr_u201D_;
         java.util.Enumeration recoveredValue2 = ((java.util.Vector)(recoveredValue1)).elements();
         return (java.util.Enumeration)(recoveredValue2);
      } else {
         java.util.Vector recoveredValue3 = this.spr_u258E__u222B_();
         java.util.Enumeration recoveredValue4 = ((java.util.Vector)(recoveredValue3)).elements();
         return (java.util.Enumeration)(recoveredValue4);
      }
   }

   public sprdre(Vector vector) {
      super(spr_u25A4__u222B_/* $VF was: spr▤∫ */(vector));
      this.spr_u201D_ = vector;
   }

   public sprdre(byte[] abyte) {
      super(abyte);
   }

   public static sprnle spr_uFE34__u21C6_/* $VF was: spr︴⇆ */(sprbne sprbne) {
      Vector vector = new Vector();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         vector.addElement(enumeration.nextElement());
      }

      return new sprdre(vector);
   }

   public sprdre(spra spra) {
      this(spra.spr_u201C_/* $VF was: spr“ */());
   }

   @Override
   public byte[] spr_u222D__u21C6_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprxue)(this)).spr_u2031_;
      return (byte[])(recoveredValue0);
   }

   public sprdre(sprvva sprvva) {
      super(spr_u233B__u222B_/* $VF was: spr⌻∫ */(sprvva));
   }

   private static byte[] spr_u233B__u222B_(com.spire.presentation.packages.sprvva arg0) {
      try {
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sprvva)(arg0)).spr_u2018_();
         return (byte[])(recoveredValue0);
      } catch (java.io.IOException recoveredValue1) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprchk.spr_u2156__u201C_((java.lang.String)(("I\b}\u0004p\u0003<\u0012sFy\b\u007f\tx\u0003<\t~\fy\u0005h"))))));
         throw recoveredValue5;
      }
   }

   private static byte[] spr_u25A4__u222B_(java.util.Vector arg0) {
      java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
      java.io.ByteArrayOutputStream recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((java.util.Vector)(arg0)).size();
         if (recoveredValue5 == recoveredValue7) {
            byte[] recoveredValue8 = ((java.io.ByteArrayOutputStream)(recoveredValue2)).toByteArray();
            return (byte[])(recoveredValue8);
         } else {
            com.spire.presentation.packages.sprlqe recoveredValue39;
            tryExitrecoveredValue9: {
      try {
               java.lang.Object recoveredValue10 = ((java.util.Vector)(arg0)).elementAt((int)(recoveredValue4));
               com.spire.presentation.packages.sprlqe recoveredValue11 = (com.spire.presentation.packages.sprlqe)((java.lang.Object)(recoveredValue10));
               com.spire.presentation.packages.sprlqe recoveredValue12 = recoveredValue11;
               byte[] recoveredValue13 = ((com.spire.presentation.packages.sprlqe)(recoveredValue12)).spr_u222D__u21C6_();
               ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((byte[])(recoveredValue13));
               recoveredValue39 = (com.spire.presentation.packages.sprlqe)(recoveredValue12);
               break tryExitrecoveredValue9;
            } catch (java.lang.ClassCastException recoveredValue15) {
               java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)((((java.util.Vector)(arg0)).elementAt((int)(recoveredValue4))))).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprchk.spr_u2156__u201C_((java.lang.String)(("Fz\ti\bxFu\b<\u000fr\u0016i\u0012<\u0015t\ti\nxFs\bp\u001f<\u0005s\bh\u0007u\b<\"Y4S\u0005h\u0003h5h\u0014u\b{"))))))))).toString())));
               throw recoveredValue27;
            } catch (java.io.IOException recoveredValue28) {
               java.lang.IllegalArgumentException recoveredValue38 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqlfa.spr_u2156__u201C_((java.lang.String)(("QgWzDk]pZ?WpZiQm@vZx\u0014pWkQkG?"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue28)).toString())))))).toString())));
               throw recoveredValue38;
            }
            }
            int recoveredValue40 = recoveredValue4 + (1);
            int recoveredValue41 = (int)(recoveredValue40);
            int recoveredValue42 = (int)(recoveredValue40);
            recoveredValue4 = recoveredValue41;
            recoveredValue5 = recoveredValue42;
            continue looprecoveredValue6;
         }
      }
   }

   private java.util.Vector spr_u258E__u222B_() {
      java.util.Vector recoveredValue1 = new java.util.Vector();
      java.util.Vector recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprxue)(this)).spr_u2031_;
         int recoveredValue8 = recoveredValue7.length;
         if (recoveredValue5 >= recoveredValue8) {
            return (java.util.Vector)(recoveredValue2);
         } else {
            int recoveredValue9 = (recoveredValue4 + 1000);
            byte[] recoveredValue10 = ((com.spire.presentation.packages.sprxue)(this)).spr_u2031_;
            int recoveredValue11 = recoveredValue10.length;
            if (recoveredValue9 <= recoveredValue11) {
               int recoveredValue12 = (recoveredValue4 + 1000);
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = (recoveredValue12 - recoveredValue4);
               byte[] recoveredValue15 = new byte[recoveredValue14];
               byte[] recoveredValue16 = recoveredValue15;
               byte[] recoveredValue17 = ((com.spire.presentation.packages.sprxue)(this)).spr_u2031_;
               int recoveredValue18 = recoveredValue16.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(recoveredValue4), (java.lang.Object)(recoveredValue16), (int)(0), (int)(recoveredValue18));
               int recoveredValue20;
               com.spire.presentation.packages.sprlqe recoveredValue21 = new com.spire.presentation.packages.sprlqe((switch (0) { default -> {
                  recoveredValue20 = recoveredValue4 + (1000);
                  yield (byte[])(recoveredValue16);
               } }));
               ((java.util.Vector)(recoveredValue2)).addElement((java.lang.Object)(recoveredValue21));
               int recoveredValue22 = (int)(recoveredValue20);
               int recoveredValue23 = (int)(recoveredValue20);
               recoveredValue4 = recoveredValue22;
               recoveredValue5 = recoveredValue23;
               continue looprecoveredValue6;
            } else {
               byte[] recoveredValue24 = ((com.spire.presentation.packages.sprxue)(this)).spr_u2031_;
               int recoveredValue25 = recoveredValue24.length;
               int recoveredValue26 = recoveredValue25;
               int recoveredValue27 = (recoveredValue25 - recoveredValue4);
               byte[] recoveredValue28 = new byte[recoveredValue27];
               byte[] recoveredValue29 = recoveredValue28;
               byte[] recoveredValue30 = ((com.spire.presentation.packages.sprxue)(this)).spr_u2031_;
               int recoveredValue31 = recoveredValue29.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue30), (int)(recoveredValue4), (java.lang.Object)(recoveredValue29), (int)(0), (int)(recoveredValue31));
               int recoveredValue33;
               com.spire.presentation.packages.sprlqe recoveredValue34 = new com.spire.presentation.packages.sprlqe((switch (0) { default -> {
                  recoveredValue33 = recoveredValue4 + (1000);
                  yield (byte[])(recoveredValue29);
               } }));
               ((java.util.Vector)(recoveredValue2)).addElement((java.lang.Object)(recoveredValue34));
               int recoveredValue35 = (int)(recoveredValue33);
               int recoveredValue36 = (int)(recoveredValue33);
               recoveredValue4 = recoveredValue35;
               recoveredValue5 = recoveredValue36;
               continue looprecoveredValue6;
            }
         }
      }
   }
}
