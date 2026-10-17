package com.spire.presentation.packages;

import com.spire.presentation.LineCapStyle;
import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.LineEndLength;
import com.spire.presentation.LineEndType;
import com.spire.presentation.LineEndWidth;
import com.spire.presentation.LineJoinType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.drawing.PenAlignmentType;

@sprtea
public class sprgjy {
   public static void spr_u215A__u258D_/* $VF was: spr⅚▍ */(TextLineFormat textlineformat, sprqiy sprqiy, byte i, sprjoy sprjoy) {
      sprfly a;
      sprysy ax;
      if ((ax = (sprysy)(a = sprqiy.spr_u2505__u258A_/* $VF was: spr┅▊ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */()).spr_u258C__u258B_/* $VF was: spr▌▋ */(511)) == null) {
         ax = new sprysy();
         a.spr_u2505__u258C_/* $VF was: spr┅▌ */(ax);
         ax.spr_u2523__u258B_/* $VF was: spr┣▋ */(true);
      }

      spruty.spr_u2518__u258E_/* $VF was: spr┘▎ */(textlineformat.getFillFormat(), sprqiy, sprjoy);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(462);
      if (textlineformat.getDashStyle() != LineDashStyleType.NONE && textlineformat.getDashStyle() != LineDashStyleType.CUSTOM) {
         sprnqy sprnqy = new sprnqy(462, spronca.spr_u250E__u2155_/* $VF was: spr┎⅕ */(textlineformat.getDashStyle()).spr_u2540_/* $VF was: spr╀ */());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(459);
      if (!Double.isNaN(textlineformat.spr_u00A7_) && textlineformat.spr_u00A7_ - 0.75 > 1.0E-6) {
         sprnqy sprnqy = new sprnqy(459, (long)(textlineformat.spr_u00A7_ * 12700.0));
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(471);
      if (textlineformat.getCapStyle() != LineCapStyle.NONE && textlineformat.getCapStyle() != LineCapStyle.SQUARE) {
         sprnqy sprnqy = new sprnqy(471, textlineformat.getCapStyle().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(461);
      if (textlineformat.getStyle() != TextLineStyle.NONE && textlineformat.getStyle() != TextLineStyle.SINGLE) {
         sprnqy sprnqy = new sprnqy(461, textlineformat.getStyle().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      ax.spr_u2516__u258C_/* $VF was: spr┖▌ */(textlineformat.getAlignment() == PenAlignmentType.INSET);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(470);
      if (textlineformat.getJoinStyle() != LineJoinType.NONE && textlineformat.getJoinStyle() != null && textlineformat.getJoinStyle().getValue() != i) {
         sprnqy sprnqy = new sprnqy(470, spronca.spr_u257C__u2154_/* $VF was: spr╼⅔ */(textlineformat.getJoinStyle()).spr_u2540_/* $VF was: spr╀ */());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(460);
      if (!Float.isNaN(textlineformat.getMiterLimit()) && textlineformat.getMiterLimit() != 8.0F) {
         sprnqy sprnqy = new sprnqy(460, (long)(textlineformat.getMiterLimit() * 65536.0F));
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      ax.spr_uFE34__u258C_/* $VF was: spr︴▌ */(
         sprqiy.spr_u232D__u258A_/* $VF was: spr⌭▊ */().spr_u201D__u253C_/* $VF was: spr”┼ */() == 20 || sprqiy.spr_u232D__u258A_/* $VF was: spr⌭▊ */().spr_u201D__u253C_/* $VF was: spr”┼ */() == 0
      );
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(464);
      if (textlineformat.getLineBeginType() != LineEndType.UN_DEFINED) {
         sprnqy sprnqy = new sprnqy(464, textlineformat.getLineBeginType().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(466);
      if (textlineformat.getLineBeginWidth() != LineEndWidth.NONE) {
         sprnqy sprnqy = new sprnqy(466, textlineformat.getLineBeginWidth().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(467);
      if (textlineformat.getLineBeginLength() != LineEndLength.NONE) {
         sprnqy sprnqy = new sprnqy(467, textlineformat.getLineBeginLength().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(465);
      if (textlineformat.getLineEndType() != LineEndType.UN_DEFINED) {
         sprnqy sprnqy = new sprnqy(465, textlineformat.getLineEndType().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(468);
      if (textlineformat.getLineEndWidth() != LineEndWidth.NONE) {
         sprnqy sprnqy = new sprnqy(468, textlineformat.getLineEndWidth().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }

      a.spr_u258B__u2514_/* $VF was: spr▋└ */(469);
      if (textlineformat.getLineEndLength() != LineEndLength.NONE) {
         sprnqy sprnqy = new sprnqy(469, textlineformat.getLineEndLength().getValue());
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 1;
      int k1 = 3 << 3 ^ 2;
      int l1 = 4 << 4 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
