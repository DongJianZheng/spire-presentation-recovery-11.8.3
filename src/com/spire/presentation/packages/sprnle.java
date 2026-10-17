package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprnle extends sprxue {
   private sprxue[] spr_u201D_;
   private static final int spr_u2031_ = 1000;

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return true;
   }

   public sprnle(byte[] abyte) {
      super(abyte);
   }

   public static sprnle spr_uFE34__u21C6_/* $VF was: spr︴⇆ */(sprbne sprbne) {
      sprxue[] asprxue1 = new sprxue[sprbne.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprxue[] asprxue = asprxue1;
      Enumeration enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      int i = 0;

      for (Enumeration enumeration1 = enumeration; enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         int j = i;
         sprxue sprxue = (sprxue)enumeration.nextElement();
         i++;
         asprxue[j] = sprxue;
      }

      return new sprnle(asprxue);
   }

   @Override
   public byte[] spr_u222D__u21C6_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprxue)(this)).spr_u2031_;
      return (byte[])(recoveredValue0);
   }

   public java.util.Enumeration spr_u2532__u222B_() {
      com.spire.presentation.packages.sprxue[] recoveredValue0 = this.spr_u201D_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprane recoveredValue2 = new com.spire.presentation.packages.sprane((com.spire.presentation.packages.sprnle)(this));
         return (java.util.Enumeration)(recoveredValue2);
      } else {
         java.util.Vector recoveredValue3 = this.spr_u258E__u222B_();
         java.util.Enumeration recoveredValue4 = ((java.util.Vector)(recoveredValue3)).elements();
         return (java.util.Enumeration)(recoveredValue4);
      }
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(36);
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(128);

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */((spra)enumeration.nextElement());
      }

      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      int i = 0;

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         i += ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */().spr_u201D__u2021_/* $VF was: spr”‡ */();
      }

      return 2 + i + 2;
   }

   public sprnle(sprxue[] asprxue) {
      super(spr_u322F__u20E0__u21C6_/* $VF was: spr㈯⃠⇆ */(asprxue));
      this.spr_u201D_ = asprxue;
   }

   public static sprxue[] spr_u233A__u222B_(sprnle arg0) {
      return arg0.spr_u201D_;
   }

   private static byte[] spr_u322F__u20E0__u21C6_(com.spire.presentation.packages.sprxue[] arg0) {
      java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
      java.io.ByteArrayOutputStream recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 == recoveredValue7) {
            byte[] recoveredValue8 = ((java.io.ByteArrayOutputStream)(recoveredValue2)).toByteArray();
            return (byte[])(recoveredValue8);
         } else {
            com.spire.presentation.packages.sprlqe recoveredValue39;
            tryExitrecoveredValue9: {
      try {
               com.spire.presentation.packages.sprxue recoveredValue10 = arg0[recoveredValue4];
               com.spire.presentation.packages.sprlqe recoveredValue11 = (com.spire.presentation.packages.sprlqe)((java.lang.Object)(recoveredValue10));
               com.spire.presentation.packages.sprlqe recoveredValue12 = recoveredValue11;
               byte[] recoveredValue13 = ((com.spire.presentation.packages.sprlqe)(recoveredValue12)).spr_u222D__u21C6_();
               ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((byte[])(recoveredValue13));
               recoveredValue39 = (com.spire.presentation.packages.sprlqe)(recoveredValue12);
               break tryExitrecoveredValue9;
            } catch (java.lang.ClassCastException recoveredValue15) {
               java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)((arg0[recoveredValue4]))).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprngk.spr_u2156__u201C_((java.lang.String)(("\u0002\u0017M\u0004L\u0015\u0002\u0018LQK\u001fR\u0004VQQ\u0019M\u0004N\u0015\u0002\u001eL\u001d[QA\u001eL\u0005C\u0018LQf4p>A\u0005G\u0005q\u0005P\u0018L\u0016"))))))))).toString())));
               throw recoveredValue27;
            } catch (java.io.IOException recoveredValue28) {
               java.lang.IllegalArgumentException recoveredValue38 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprajp.spr_u2156__u201C_((java.lang.String)(("#z%g6v/m(\"%m(t#p2k(efm%v#v5\""))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue28)).toString())))))).toString())));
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
