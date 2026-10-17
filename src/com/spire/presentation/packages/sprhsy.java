package com.spire.presentation.packages;

import com.spire.presentation.IAutoShape;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.TextAnchorType;
import com.spire.presentation.TriState;

@sprtea
public class sprhsy {
   @sprtea
   public static void spr_u2540__u258C_/* $VF was: spr╀▌ */(ITextFrameProperties itextframeproperties, sprwfy sprwfy, int i, sprlny sprlny) throws Exception {
      if (itextframeproperties != null) {
         spramy spramy = sprlny.spr_u251D__u258E_/* $VF was: spr┝▎ */();
         if (sprwfy == null) {
            spr_u233C__u258D_/* $VF was: spr⌼▍ */(itextframeproperties, spramy.spr_u2595__u2587_/* $VF was: spr▕▇ */().spr_u25D0__u2585_/* $VF was: spr◐▅ */(), i, sprlny);
         } else {
            spr_u233C__u258D_/* $VF was: spr⌼▍ */(itextframeproperties, sprwfy.spr_u2595__u2587_/* $VF was: spr▕▇ */(), i, sprlny);
            sprfgy sprfgy = sprwfy.spr_u2595__u2587_/* $VF was: spr▕▇ */().spr_u25A9__u2584_/* $VF was: spr▩▄ */();
            sprpdy a = new sprpdy(null);
            spramy.spr_u2595__u2587_/* $VF was: spr▕▇ */().spr_u2585__u2586_/* $VF was: spr▅▆ */(a);
            a.spr_u2512__u222F_/* $VF was: spr┒∯ */(sprfgy.spr_u253E__u2586_/* $VF was: spr┾▆ */().spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */());
            sprwfy.spr_u2595__u2587_/* $VF was: spr▕▇ */().spr_u232E__u2584_/* $VF was: spr⌮▄ */().spr_u201D__u2587_/* $VF was: spr”▇ */(a.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + 1);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 4 ^ 1 << 1;
      int j1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   @sprtea
   public static void spr_u233C__u258D_/* $VF was: spr⌼▍ */(ITextFrameProperties itextframeproperties, sprtyx sprtyx, int i, sprlny sprlny) throws Exception {
      sprlay a = new sprlay(null);
      sprtyx.spr_u2545__u2584_/* $VF was: spr╅▄ */(a);
      a.spr_u232B__u2586_/* $VF was: spr⌫▆ */(i);
      sprory.spr_u250C__u258D_/* $VF was: spr┌▍ */((sprxbca)itextframeproperties, a, sprlny);
      sprory.spr_u257B__u258C_/* $VF was: spr╻▌ */((sprxbca)itextframeproperties, sprtyx, sprlny);
   }

   @sprtea
   public static void spr_u215A__u258C_/* $VF was: spr⅚▌ */(IAutoShape iautoshape, spruny spruny, sprlny sprlny) throws Exception {
      if (iautoshape != null && iautoshape.getTextFrame() != null) {
         Shape[] a;
         sprxbca[] asprxbca1;
         if ((a = ((sprenr)iautoshape).spr_u2510__u253F_/* $VF was: spr┐┿ */()).length == 0) {
            asprxbca1 = null;
         } else {
            asprxbca1 = new sprxbca[a.length];
            boolean flag = true;
         }

         sprxbca[] asprxbca = asprxbca1;

         int ax;
         for (int k = ax = 0; k < a.length; k = ++ax) {
            ShapeNode axx;
            if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a[ax], ShapeNode.class)) instanceof sprenr) {
               asprxbca[ax] = ((sprenr)axx).spr_u2557__u253F_/* $VF was: spr╗┿ */();
            }
         }

         sprxbca sprxbca;
         (sprxbca = new sprxbca(iautoshape.getParent())).spr_u2578__u3027_/* $VF was: spr╸〧 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iautoshape.getTextFrame(), sprxbca.class));
         int j;
         if (asprxbca != null) {
            for (int l = j = 0; l < asprxbca.length; l = ++j) {
               if (Double.isNaN(sprxbca.spr_u2328_ + sprxbca.spr_u222B_ + sprxbca.spr_u203C_ + sprxbca.spr_u2030_)) {
                  sprxbca.setMarginLeft(asprxbca[j].getMarginLeft());
                  sprxbca.setMarginRight(asprxbca[j].getMarginRight());
                  sprxbca.setMarginTop(asprxbca[j].getMarginTop());
                  sprxbca.setMarginBottom(asprxbca[j].getMarginBottom());
               }

               if (sprxbca.getColumnCount() < 0) {
                  sprxbca.setColumnCount(asprxbca[j].spr_u222C_);
               }

               if (Double.isNaN(sprxbca.spr_u258B__u25D1_/* $VF was: spr▋◑ */())) {
                  sprxbca.spr_u2447__u25D1_/* $VF was: spr⑇◑ */((float)asprxbca[j].spr_u232D_);
               }

               if (sprxbca.spr_u201C_ == TriState.NULL) {
                  sprxbca.spr_u201C_ = asprxbca[j].spr_u201C_;
               }

               if (sprxbca.getAnchoringType() == TextAnchorType.NONE) {
                  sprxbca.setAnchoringType(asprxbca[j].spr_u232B_);
               }

               if (sprxbca.spr_u00A7_ == TriState.NULL) {
                  sprxbca.spr_u00A7_ = asprxbca[j].spr_u00A7_;
               }
            }
         }

         sprnqy sprnqy = new sprnqy(
            128, sprlny.spr_u2247__u258F_/* $VF was: spr≇▏ */().spr_u2103__u258C_/* $VF was: spr℃▌ */().spr_u322F__u20E0__u258E_/* $VF was: spr㈯⃠▎ */().spr_u2553__u258E_/* $VF was: spr╓▎ */()
         );
         spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqy);
         sprory.spr_u2583__u258D_/* $VF was: spr▃▍ */(sprxbca, spruny, sprlny);
      }
   }
}
