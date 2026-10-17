package com.spire.presentation.packages;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

public class sprlkr {
   public static String spr_u2539__u2541_/* $VF was: spr┹╁ */() {
      String s = System.getProperty(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("IO\bRGQC")).toLowerCase();

      try {
         ProcessBuilder processbuilder1 = new ProcessBuilder();
         List list;
         if (s.contains(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u00057"))) {
            String[] astring1 = new String[4];
            boolean flag1 = true;
            astring1[0] = sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("EQB\u0012CDC");
            astring1[1] = sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("C:");
            astring1[2] = sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("QTCNC");
            astring1[3] = sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n?\u0001)\t>B<\u0014<");
            list = Arrays.asList(astring1);
         } else {
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("QTO_N");
            astring[1] = sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n?\u0001)\t>");
            list = Arrays.asList(astring);
         }

         processbuilder1 = new ProcessBuilder(list);
         ProcessBuilder a = processbuilder1;
         processbuilder1.redirectErrorStream(true);
         Process process = a.start();
         BufferedReader bufferedreader = new BufferedReader(new InputStreamReader(process.getInputStream()));
         StringBuilder ax = new StringBuilder();
         BufferedReader bufferedreader1 = bufferedreader;

         String s1;
         while ((s1 = bufferedreader1.readLine()) != null) {
            bufferedreader1 = bufferedreader;
            ax.append(s1).append("\n");
         }

         String axx;
         if (process.waitFor() == 0
            && ax.length() > 0
            && !(axx = ax.toString().trim().split(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("zN\u0019`H"))[0].trim()).isEmpty()) {
            return axx;
         }
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      } catch (InterruptedException interruptedexception) {
         interruptedexception.printStackTrace();
      }

      return null;
   }

   public static void spr_u251D__u2540_/* $VF was: spr┝╀ */(String s, String s1, String s2, sprmrz sprmrz) throws IOException, InterruptedException {
      spr_u251D__u252F_/* $VF was: spr┝┯ */(
         new StringBuilder()
            .insert(0, spr_u2525__u2540_/* $VF was: spr┥╀ */(sprmrz.spr_u250A__u2541_/* $VF was: spr┊╁ */()))
            .append(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0011_\u001c\u000bU\u0006"))
            .append(s)
            .append(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("yA/\ny\n)\u001fd"))
            .append(sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */())
            .append(" ")
            .append(s1)
            .append("frame_%06d.png")
            .append(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0011W\u0006P\u001c\u0014"))
            .toString()
      );
   }

   public static void spr_u2508__u2541_/* $VF was: spr┈╁ */(String s, sprmrz sprmrz, int i) throws IOException, InterruptedException {
      String s1 = new StringBuilder()
         .insert(0, spr_u2525__u2540_/* $VF was: spr┥╀ */(sprmrz.spr_u250A__u2541_/* $VF was: spr┊╁ */()))
         .append(
            sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "yA Lt\u001eyI=Lt\u0005yN|\u001f{Lt\u001a?\u001e8\u0001<\u001fyI=Lt\u000fc\u001ayN|\u001f{Lt\u001c+\t*\t-L,\u0000-\u001e8\n8\u001f-Lt\u00181\u001e<\r=\u001fy\\yA)\u0005!3?\u0001-L{I*Ny"
            )
         )
         .append(s)
         .toString();
      Object[] aobject = new Object[5];
      boolean flag = true;
      aobject[0] = sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */();
      boolean flag1 = true;
      aobject[1] = sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */() + "frame_%06d.png";
      aobject[2] = i;
      aobject[3] = sprazia.spr_u2541__u2326__uFEFF__u2014_/* $VF was: spr╁⌦﻿— */(s).equals(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012KL\u0012"))
         ? sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0005;\u0014kZm")
         : sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("KKJ\u0014");
      aobject[4] = sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0019/Xk\\)");
      spr_u251D__u252F_/* $VF was: spr┝┯ */(String.format(s1, aobject));
      sprsyia.spr_u2327__u2326__uFEFF__u2014_/* $VF was: spr⌧⌦﻿— */(sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */(), true);
   }

   public static void spr_u2595__u2540_/* $VF was: spr▕╀ */(String s, String s1, sprqlr sprqlr, sprmrz sprmrz, int[] aint) throws IOException, InterruptedException {
      StringBuilder stringbuilder = new StringBuilder().insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */());
      String s4 = sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("OJUBYy\u0019\u0016\u000fB");
      Object[] aobject1 = new Object[1];
      boolean flag1 = true;
      aobject1[0] = aint[0];
      String s2 = stringbuilder.append(String.format(s4, aobject1)).append("_").append("frame_%06d.png").toString();
      String s3 = new StringBuilder()
         .insert(0, spr_u2525__u2540_/* $VF was: spr┥╀ */(sprmrz.spr_u250A__u2541_/* $VF was: spr┊╁ */()))
         .append(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("yA5\u00036\u001cy]yA-L|\byA0L{I*NyA5\u00036\u001cy]yA-L|\byA0L{I*Ny"))
         .append(
            sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000bZOPRYTcESKLJY^\u001c\u0004g\u0016\u0006Pa}\r\u001cJ{D@]BY\u001bHT]HOOHOSH\u0001\u0003O\u001cXSNGHOSH\u0001\u0003X\u001cS@ZUYR\u0001\u0003X\nZVO\u001b\u0019B\u001e\u0006"
            )
         )
         .append(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("A*\u00188\u001e-37\u00194\u000e<\u001ey\\yN|\u001f{"))
         .toString();
      Object[] aobject = new Object[9];
      boolean flag = true;
      aobject[0] = sprqlr.spr_u25A2__u232B_/* $VF was: spr▢⌫ */();
      aobject[1] = s;
      aobject[2] = sprqlr.spr_u25A2__u232B_/* $VF was: spr▢⌫ */();
      aobject[3] = s1;
      aobject[4] = sprqlr.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */();
      aobject[5] = sprqlr.spr_u25A2__u232B_/* $VF was: spr▢⌫ */();
      aobject[6] = 0;
      aobject[7] = sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */();
      aobject[8] = s2;
      spr_u251D__u252F_/* $VF was: spr┝┯ */(String.format(s3, aobject));
   }

   public static int spr_u215A__u2540_/* $VF was: spr⅚╀ */(String s) {
      if (s != null && !s.isEmpty()) {
         int i = -1;

         try {
            return Runtime.getRuntime()
               .exec(new StringBuilder().insert(0, spr_u2525__u2540_/* $VF was: spr┥╀ */(s)).append(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("yA/\t+\u001f0\u00037")).toString())
               .waitFor();
         } catch (InterruptedException interruptedexception) {
            interruptedexception.printStackTrace();
            return i;
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("lJYGOC\u001cETC_M\u001cQTCHNYT\u001cRTC\u001c@ZKLC[v]RT\u0006UU\u001cESTNC_R")
            );
         }
      } else {
         throw new IllegalArgumentException(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("hNY\u0006Z@QVYAlGHN\u001cE]HRIH\u0006^C\u001cCQVH_"));
      }
   }

   private static String spr_u2525__u2540_(String ffmpegPath) {
      return System.getProperty(sprreha.spr_u2156__u201C_("6\u001fw\u00028\u0001<")).toLowerCase().contains(sprmaca.spr_u2156__u201C_("JUHI^")) ? (new StringBuilder()).insert(0, ffmpegPath).append(sprreha.spr_u2156__u201C_("\n?\u0001)\t>")).toString() : (new StringBuilder()).insert(0, ffmpegPath).append(sprmaca.spr_u2156__u201C_("Z@QVYA\u0012CDC")).toString();
   }

   private static int spr_u251D__u252F_(java.lang.String arg0) throws java.io.IOException, java.lang.InterruptedException {
      java.lang.String recoveredValue0 = "6\u001fw\u00028\u0001<";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprreha.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = java.lang.System.getProperty((java.lang.String)(recoveredValue1));
      java.lang.String recoveredValue3 = ((java.lang.String)(recoveredValue2)).toLowerCase();
      java.lang.String recoveredValue4 = "JUHI^";
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      boolean recoveredValue6 = ((java.lang.String)(recoveredValue3)).contains((java.lang.CharSequence)(recoveredValue5));
      java.lang.ProcessBuilder recoveredValue25;
      java.lang.ProcessBuilder recoveredValue26;
      joinrecoveredValue7: {
if ((recoveredValue6 ? 1 : 0) == 0) {
         java.lang.String[] recoveredValue9;
         java.lang.String recoveredValue10;
         java.lang.String recoveredValue11;
         java.lang.String recoveredValue12;
         java.lang.ProcessBuilder recoveredValue13 = new java.lang.ProcessBuilder((switch (0) { default -> {
            recoveredValue9 = new java.lang.String[3];
            recoveredValue10 = "cmd";
            ((java.lang.Object[])(recoveredValue9))[0] = recoveredValue10;
            recoveredValue11 = "C:";
            recoveredValue12 = com.spire.presentation.packages.sprreha.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            ((java.lang.Object[])(recoveredValue9))[1] = recoveredValue12;
            ((java.lang.Object[])(recoveredValue9))[2] = arg0;
            yield (java.lang.String[])(recoveredValue9);
         } }));
         java.lang.ProcessBuilder recoveredValue14 = recoveredValue13;
         recoveredValue25 = (java.lang.ProcessBuilder)(recoveredValue14);
recoveredValue26 = (java.lang.ProcessBuilder)(recoveredValue13);
         break joinrecoveredValue7;
      } else {
         java.lang.String[] recoveredValue17;
         java.lang.String recoveredValue18;
         java.lang.String recoveredValue19;
         java.lang.String recoveredValue20;
         java.lang.String recoveredValue21;
         java.lang.ProcessBuilder recoveredValue22 = new java.lang.ProcessBuilder((switch (0) { default -> {
            recoveredValue17 = new java.lang.String[3];
            recoveredValue18 = "v\u000e0\u0002v\u000e8\u001f1";
            recoveredValue19 = com.spire.presentation.packages.sprreha.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
            ((java.lang.Object[])(recoveredValue17))[0] = recoveredValue19;
            recoveredValue20 = "\u0011E";
            recoveredValue21 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
            ((java.lang.Object[])(recoveredValue17))[1] = recoveredValue21;
            ((java.lang.Object[])(recoveredValue17))[2] = arg0;
            yield (java.lang.String[])(recoveredValue17);
         } }));
         java.lang.ProcessBuilder recoveredValue23 = recoveredValue22;
         recoveredValue25 = (java.lang.ProcessBuilder)(recoveredValue23);
recoveredValue26 = (java.lang.ProcessBuilder)(recoveredValue22);
         break joinrecoveredValue7;
      }
      }
      java.lang.ProcessBuilder recoveredValue27 = ((java.lang.ProcessBuilder)(recoveredValue26)).redirectErrorStream((boolean)(((1 & 1) != 0)));
      java.lang.Process recoveredValue28 = ((java.lang.ProcessBuilder)(recoveredValue25)).start();
      java.lang.Process recoveredValue29 = recoveredValue28;
      java.io.BufferedReader recoveredValue34 = new java.io.BufferedReader((java.io.Reader)((new java.io.InputStreamReader((java.io.InputStream)((((java.lang.Process)(recoveredValue29)).getInputStream()))))));
      java.io.BufferedReader recoveredValue35 = recoveredValue34;
      java.io.BufferedReader recoveredValue36 = (java.io.BufferedReader)(recoveredValue35);
      looprecoveredValue37: while (true) {
         java.lang.String recoveredValue38 = ((java.io.BufferedReader)(recoveredValue36)).readLine();
         java.lang.String recoveredValue39 = recoveredValue38;
         if (recoveredValue38 == null) {
            int recoveredValue40 = ((java.lang.Process)(recoveredValue29)).waitFor();
            return (int)(recoveredValue40);
         } else {
            java.io.BufferedReader recoveredValue41 = (java.io.BufferedReader)(recoveredValue35);
            recoveredValue36 = recoveredValue41;
            continue looprecoveredValue37;
         }
      }
   }
}
