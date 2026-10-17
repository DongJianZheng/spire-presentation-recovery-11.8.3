package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.packages.sprjcr;
import com.spire.presentation.packages.sprlyx;
import com.spire.presentation.packages.sprmsba;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpaia;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprwvn;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class MotionPath implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   public int spr_u2505__u253A_/* $VF was: spr┅┺ */(MotionCommandPathType motioncommandpathtype, sprsuja[] asprsuja, MotionPathPointsType motionpathpointstype, boolean i) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new MotionCmdPathEx(motioncommandpathtype, asprsuja, motionpathpointstype, (boolean)i));
   }

   public ArrayList<MotionCmdPathEx> getMotionCmdPaths() {
      return (ArrayList<MotionCmdPathEx>)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public static sprsuja[] spr_u2449__u2539_/* $VF was: spr⑉┹ */(String s, String s1, int[] aint) {
      if (s.charAt(aint[0]) != 'Z' && s.charAt(aint[0]) != 'z' && s.charAt(aint[0]) != 'E' && s.charAt(aint[0]) != 'e') {
         sprwvn sprwvn = new sprwvn();
         String s4 = s;

         while (!Character.isDigit(s4.charAt(aint[0])) && s.charAt(aint[0]) != '-') {
            if (aint[0] + 1 < s.length()) {
               s4 = s;
               aint[0]++;
            } else {
               new AppException(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("4{9b3gvy7}>'"));
               s4 = s;
            }
         }

         label55:
         while (true) {
            if (!Character.isLetter(s.charAt(aint[0])) && aint[0] + 1 < s.length()) {
               int a = s.indexOf(32, aint[0]);
               String ax = s.substring(aint[0], aint[0] + (a - aint[0]));
               aint[0] = a + 1;
               if ((a = s.indexOf(32, aint[0])) == -1) {
                  a = s.length();
               }

               String s3 = s.substring(aint[0], aint[0] + (a - aint[0]));
               aint[0] = a;
               sprsuja axx = new sprsuja(
                  sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(ax, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()),
                  sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s3, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
               );
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axx);
               if (a == s.length()) {
                  sprwvn = sprwvn;
                  break;
               }

               while (true) {
                  if (aint[0] + 1 >= s.length() || s.charAt(++aint[0]) != ' ') {
                     continue label55;
                  }
               }
            }

            sprwvn = sprwvn;
            break;
         }

         sprsuja[] asprsuja1 = new sprsuja[sprwvn.size()];
         boolean flag = true;
         sprsuja[] asprsuja = asprsuja1;

         int j;
         for (int k = j = 0; k < sprwvn.size(); k = j) {
            int l = j;
            sprsuja sprsuja = (sprsuja)sprwvn.get(j);
            j++;
            asprsuja[l] = sprsuja;
         }

         return asprsuja;
      } else {
         aint[0]++;

         while (aint[0] + 1 < s.length() && s.charAt(++aint[0]) == ' ') {
         }

         return null;
      }
   }

   public static MotionPath spr_u25A9__u2539_/* $VF was: spr▩┹ */(String s, String s1) throws AppException {
      MotionPath motionpath = new MotionPath();
      int i = 0;
      String s2;
      int j = (s2 = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s)).length();
      int k = 0;
      int l = 0;

      for (int j1 = i; j1 != j; j1 = i) {
         int i1 = 0;
         MotionCommandPathType motioncommandpathtype = MotionCommandPathType.MOVE_TO;
         switch (s2.charAt(i)) {
            case 'C':

               k++;
               motioncommandpathtype = MotionCommandPathType.CURVE_TO;
               break;
            case 'E':
               motioncommandpathtype = MotionCommandPathType.END;
               break;
            case 'L':
               k++;
               motioncommandpathtype = MotionCommandPathType.LINE_TO;
               break;
            case 'M':
               k++;
               motioncommandpathtype = MotionCommandPathType.MOVE_TO;
               break;
            case 'Z':
               motioncommandpathtype = MotionCommandPathType.CLOSE_LOOP;
               break;
            case 'c':
               k++;
               i1 = 1;
               motioncommandpathtype = MotionCommandPathType.CURVE_TO;
               break;
            case 'l':
               k++;
               i1 = 1;
               motioncommandpathtype = MotionCommandPathType.LINE_TO;
               break;
            case 'm':
               k++;
               i1 = 1;
               motioncommandpathtype = MotionCommandPathType.MOVE_TO;
               break;
            default:
               throw new AppException(sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0007E\u0007A\u001e\u000e\nA\u0004C\b@\r\u0000"));
         }

         MotionPathPointsType motionpathpointstype = MotionPathPointsType.NONE;
         if (s1 != null && s1.length() > 0 && k != l) {
            l = k;
            switch (s1.charAt(l - 1)) {
               case 'A':

                  motionpathpointstype = MotionPathPointsType.AUTO;
                  break;
               case 'F':
                  motionpathpointstype = MotionPathPointsType.CORNER;
                  break;
               case 'S':
                  motionpathpointstype = MotionPathPointsType.SMOOTH;
                  break;
               case 'T':
                  motionpathpointstype = MotionPathPointsType.STRAIGHT;
                  break;
               case 'a':
                  motionpathpointstype = MotionPathPointsType.CURVE_AUTO;
                  break;
               case 'f':
                  motionpathpointstype = MotionPathPointsType.CURVE_CORNER;
                  break;
               case 's':
                  motionpathpointstype = MotionPathPointsType.CURVE_SMOOTH;
                  break;
               case 't':
                  motionpathpointstype = MotionPathPointsType.CURVE_STRAIGHT;
                  break;
               default:
                  throw new AppException(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\8b8f!)5f;d7g2'"));
            }
         }

         int[] aint1 = new int[1];
         boolean flag = true;
         aint1[0] = i;
         int[] aint = aint1;
         motionpath.spr_u2505__u253A_/* $VF was: spr┅┺ */(motioncommandpathtype, spr_u2449__u2539_/* $VF was: spr⑉┹ */(s2, s1, aint), motionpathpointstype, i1 != 0);
         i = aint[0];
      }

      return motionpath;
   }

   public void spr_u2476__u2539_/* $VF was: spr⑶┹ */(
      int i, MotionCommandPathType motioncommandpathtype, sprsuja[] asprsuja, MotionPathPointsType motionpathpointstype, boolean j
   ) {
      this.spr_u2031_.add(i, new MotionCmdPathEx(motioncommandpathtype, asprsuja, motionpathpointstype, (boolean)j));
   }

   public int addPathPoints(MotionCommandPathType motioncommandpathtype, Point2D[] apoint2d, MotionPathPointsType motionpathpointstype, boolean i) {
      sprsuja[] asprsuja;
      MotionPath motionpath1;
      if (apoint2d != null && apoint2d.length != 0) {
         sprsuja[] asprsuja1 = new sprsuja[apoint2d.length];
         boolean flag = true;
         asprsuja = asprsuja1;

         int a;
         for (int k = a = 0; k < apoint2d.length; k = a) {
            int l = a;
            sprsuja sprsuja = com.spire.presentation.packages.sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(apoint2d[a]);
            a++;
            asprsuja[l] = sprsuja;
         }

         motionpath1 = this;
      } else {
         sprsuja[] asprsuja2 = new sprsuja[0];
         boolean flag1 = true;
         asprsuja = asprsuja2;
         motionpath1 = this;
      }

      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(motionpath1.spr_u2031_, new MotionCmdPathEx(motioncommandpathtype, asprsuja, motionpathpointstype, (boolean)i));
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public MotionCmdPathEx spr_u2534_/* $VF was: spr┴ */(int i) {
      return (MotionCmdPathEx)this.spr_u2031_.get(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String spr_u222E__u253A_/* $VF was: spr∮┺ */(MotionPath motionpath) throws AppException {
      String s = "";

      for (Object __recoveredObject250 : motionpath.spr_u2031_) { MotionCmdPathEx motioncmdpathex = (MotionCmdPathEx)__recoveredObject250;
         String s1;
         switch (sprjcr.spr_u201D_[motioncmdpathex.spr_u201D_.ordinal()]) {
            case 1:

               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2026_ ? 'm' : 'M'));
               break;
            case 2:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2026_ ? 'l' : 'L'));
               break;
            case 3:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2026_ ? 'c' : 'C'));
               break;
            case 4:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2026_ ? 'z' : 'Z'));
               break;
            case 5:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2026_ ? 'e' : 'E'));
               break;
            default:
               throw new AppException(sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\bG\u0005\u0000"));
         }

         s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s1, ' ');
         if (motioncmdpathex.spr_u2031_ != null) {
            sprsuja[] a = motioncmdpathex.spr_u2031_;
            int i = motioncmdpathex.spr_u2031_.length;

            int ax;
            for (int k = ax = 0; k < i; k = ax) {
               float axx = a[ax].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float axxx = a[ax].spr_u3181_();
               s1 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprpaia.spr_u251C__u222B__uFEFF__u2014_/* $VF was: spr├∫﻿— */(axx, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) + ' ');
               StringBuilder stringbuilder = new StringBuilder()
                  .insert(0, sprpaia.spr_u251C__u222B__uFEFF__u2014_/* $VF was: spr├∫﻿— */(axxx, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()))
                  .append(' ');
               ax++;
               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s1, stringbuilder.toString());
            }
         }
      }

      return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String spr_u257F__u2539_/* $VF was: spr╿┹ */(MotionPath motionpath) throws AppException {
      String s = "";

      for (Object __recoveredObject304 : motionpath.spr_u2031_) { MotionCmdPathEx motioncmdpathex = (MotionCmdPathEx)__recoveredObject304;
         switch (sprjcr.spr_u2031_[motioncmdpathex.spr_u203C_.ordinal()]) {
            case 1:

               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'A');
               break;
            case 2:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'F');
               break;
            case 3:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'T');
               break;
            case 4:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'S');
               break;
            case 5:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'a');
               break;
            case 6:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'f');
               break;
            case 7:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 't');
               break;
            case 8:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 's');
            case 9:
               break;
            default:
               throw new AppException(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("o7`:'"));
         }
      }

      return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
   }

   public void spr_u252C__u253A_/* $VF was: spr┬┺ */(MotionCmdPathEx motioncmdpathex) {
      this.spr_u2031_.remove(motioncmdpathex);
   }
}
