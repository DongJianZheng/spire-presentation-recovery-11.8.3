package com.spire.presentation.packages;

import com.spire.presentation.LineEndLength;
import com.spire.presentation.LineEndType;
import com.spire.presentation.LineEndWidth;

public class sprxkz {
   private static String[] spr_u2026_;
   private static String[] spr_u203C_;
   private static String[] spr_u201D_;
   private static spralq spr_u2031_ = new spralq();

   private static int spr_u2578__u2594_(LineEndType style, LineEndLength length, LineEndWidth width) {
      if (width.getValue() < 0) {
         width = LineEndWidth.MEDIUM;
      }
      if (length.getValue() < 0) {
         length = LineEndLength.MEDIUM;
      }
      return (style.getValue() - 1) * 9 + length.getValue() * 3 + width.getValue();
   }

   private static void spr_u2553__u2594_(LineEndType style, LineEndLength length, LineEndWidth width, String viewBox, String path) {
      int index = spr_u2578__u2594_(style, length, width);
      if (spr_u203C_[index] == null) {
         spr_u203C_[index] = path;
         spr_u201D_[index] = viewBox;
      }
      Object[] info = new Object[] {style, length, width};
      spr_u2031_.put(path, info);
   }

   public static String spr_u2042__u2594_/* $VF was: spr⁂▔ */(LineEndType lineendtype, LineEndLength lineendlength, LineEndWidth lineendwidth) {
      return spr_u201D_[spr_u2578__u2594_/* $VF was: spr╸▔ */(lineendtype, lineendlength, lineendwidth)];
   }

   static {
      String[] astring = new String[45];
      boolean flag = true;
      spr_u203C_ = astring;
      astring = new String[45];
      flag = true;
      spr_u201D_ = astring;
      astring = new String[5];
      flag = true;
      astring[0] = sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0018\u001e\u0019-\u0004(.1\u000f\u0000");
      astring[1] = sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0010\u0019\u0011*\f/,(\u00066&6\u0007\u0007");
      astring[2] = sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006,*-\u00190\u001c\f\u001f:\n3\u001f7.1\u000f\u0000");
      astring[3] = sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e+\"*\u00117\u0014\u001c\n9\u000e7\r<&6\u0007\u0007");
      astring[4] = sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0018\u001e\u0019-\u0004($)\n3.1\u000f\u0000");
      spr_u2026_ = astring;
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.SHORT,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006n\\iKoKn\\iKl^m\u0003rXjY%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.MEDIUM,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006n\\iKoKn\\iKjYg\u0003rXjY%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.LONG,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006n\\iKoKn\\iKgSo\u0003rXjY%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.SHORT,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006m]kKoKm]kKl^m\u0003r^mS%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.MEDIUM,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006m]kKoKm]kKjYg\u0003r^mS%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.LONG,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`C`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006m]kKoKm]kKgSo\u0003r^mS%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.SHORT,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006k_oKoKk_oKl^m\u0003rSg[%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.MEDIUM,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006k_oKoKk_oKjYg\u0003rSg[%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.LONG,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006k_oKoKk_oKgSo\u0003rSg[%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.SHORT,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCnRnCnRn"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2XoS\u007f[\u007fXoS\u007f^iZrRmKj^rYn]rXf_rYn]\u007fXf_rRmFj^%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.MEDIUM,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCnRnCoZj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2XoS\u007f[\u007fXoS\u007f\\mZrRmKhZrYn]r^o\\rYn]\u007f^o\\rRmFhZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.LONG,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("SxSxUiUxRhVn"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2XoS\u007f[\u007fXoS\u007fRiZrRmKf^rYn]r]h]rYn]\u007f]h]rRmFf^%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.SHORT,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCoZjCnRn"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Xf]\u007f[\u007fXf]\u007f^iZrZnR\u007f^jFm\\hFlRkFm\\hKlRkFnZfFj^%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.MEDIUM,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCoZjCoZj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Xf]\u007f[\u007fXf]\u007f\\mZrZnR\u007f\\nFm\\hFj[hFm\\hKj[hFnZfFhZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.LONG,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("SxSxTaQxRhVn"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Xf]\u007f[\u007fXf]\u007fRiZrZnR\u007fRjFm\\hFi\\iFm\\hKi\\iFnZfFf^%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.SHORT,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("SxSxRhVnCnRn"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2^mS\u007f[\u007f^mS\u007f^iZrZjS\u007f^jFl\\oFlRkFl\\oKlRkFn^gFj^%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.MEDIUM,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("SxSxRhVnCoZj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2^mS\u007f[\u007f^mS\u007f\\mZrZjS\u007f\\nFl\\oFj[hFl\\oKj[hFn^gFhZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.LONG,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCiSmUxRhVn"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2^mS\u007f[\u007f^mS\u007fRiZrZjS\u007fRjFl\\oFi\\iFl\\oKi\\iFn^gFf^%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.SHORT,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Zh]\u007f[\u007fZh]\u007fXjYrZh]rZkZrZh]\u007fZkZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.MEDIUM,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Zh]\u007f[\u007fZh]\u007f^mSrZh]rYnZrZh]\u007fYnZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.LONG,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Zh]\u007f[\u007fZh]\u007fSg[rZh]rXjYrZh]\u007fXjY%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.SHORT,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Yi_\u007f[\u007fYi_\u007fXjYrYi_rZkZrYi_\u007fZkZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.MEDIUM,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Yi_\u007f[\u007fYi_\u007f^mSrYi_rYnZrYi_\u007fYnZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.LONG,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`C`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Yi_\u007f[\u007fYi_\u007fSg[rYi_rXjYrYi_\u007fXjY%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.SHORT,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2_k[\u007f[\u007f_k[\u007fXjYr_k[rZkZr_k[\u007fZkZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.MEDIUM,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2_k[\u007f[\u007f_k[\u007f^mSr_k[rYnZr_k[\u007fYnZ%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.LONG,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2_k[\u007f[\u007f_k[\u007fSg[r_k[rXjYr_k[\u007fXjY%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.SHORT,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Zh]\u007f[\u007fZh]\u007fZh]rZh]\u007fZh]rZh]rZh]%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.MEDIUM,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Zh]\u007f[\u007fZh]\u007fYi_rZh]\u007fYi_rZh]rYi_%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.LONG,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Zh]\u007f[\u007fZh]\u007f_k[rZh]\u007f_k[rZh]r_k[%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.SHORT,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Yi_\u007f[\u007fYi_\u007fZh]rYi_\u007fZh]rYi_rZh]%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.MEDIUM,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Yi_\u007f[\u007fYi_\u007fYi_rYi_\u007fYi_rYi_rYi_%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.LONG,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`C`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Yi_\u007f[\u007fYi_\u007f_k[rYi_\u007f_k[rYi_r_k[%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.SHORT,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2_k[\u007f[\u007f_k[\u007fZh]r_k[\u007fZh]r_k[rZh]%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.MEDIUM,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2_k[\u007f[\u007f_k[\u007fYi_r_k[\u007fYi_r_k[rYi_%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.LONG,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2_k[\u007f[\u007f_k[\u007f_k[r_k[\u007f_k[r_k[r_k[%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.SHORT,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2XjY\u007f[<[rRhFhRrZh]rZh]rZh],Fn\\iKhRrZh]\u007fZh]\u007f\\fKn\\iKn\\iKn\\iKn\\iFhR\u007fZh]rZh]%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.MEDIUM,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006l^mKo\boFn_jFhRrYi_rZh]rYi_,Fn\\iKnZfFn\\iKm]kKhR\u007fYi_\u007fZh]\u007fYi_\u007fZh]rZnR\u007fZh]rYi_%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.LONG,
         LineEndWidth.NARROW,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCkVjC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006l^mKo\boFm_lFhRr_k[rZh]r_k[,Fn\\iKnRhFn\\iKk_oKhR\u007f_k[\u007fZh]\u007f_k[\u007fZh]rZf\\\u007fZh]r_k[%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.SHORT,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2^mS\u007f[<[rRhFnZfFn\\iFm]kFn\\i\u0018rYi_\u007f\\fFm]kKn\\iKnZfKn\\iKm]kKn\\iKm]kFhR\u007fYi_rZh]%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.MEDIUM,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`CmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0006jYgKo\boFn_jFnZfFm]kFm]kFm]k\u0018rYi_\u007fZnRrYi_\u007fYi_\u007fZnR\u007fYi_\u007fYi_\u007fYi_\u007fYi_rZnR\u007fYi_rYi_%"
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.LONG,
         LineEndWidth.MEDIUM,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChCmQ`C`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0006jYgKo\boFm_lFnZfFk_oFm]kFk_o\u0018rYi_\u007fZf\\rYi_\u007f_k[\u007fZnR\u007f_k[\u007fYi_\u007f_k[\u007fYi_rZf\\\u007fYi_r_k[%"
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.SHORT,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCkVj"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Sg[\u007f[<[rRhFnRhFn\\iFk_oFn\\i\u0018r_k[\u007f\\fFk_oKn\\iKnRhKn\\iKk_oKn\\iKk_oFhR\u007f_k[rZh]%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.MEDIUM,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hCmQ`"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0006gSoKo\boFn_jFnRhFm]kFk_oFm]k\u0018r_k[\u007fZnRr_k[\u007fYi_\u007fZf\\\u007fYi_\u007f_k[\u007fYi_\u007f_k[rZnR\u007f_k[rYi_%"
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.LONG,
         LineEndWidth.WIDE,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("hChC`[hC`[h"),
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0006gSoKo\boFm_lFnRhFk_oFk_oFk_o\u0018r_k[\u007fZf\\r_k[\u007f_k[\u007fZf\\\u007f_k[\u007f_k[\u007f_k[\u007f_k[rZf\\\u007f_k[r_k[%"
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD, LineEndLength.NONE, LineEndWidth.NONE, null, sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("5RhChNiSxPh\u000bjS\"")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006nXmZ\u007fXkRl\u0003rZlYn\u0007h[mFl_fX%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("5TkTxRiPi\u000bkZl\u000fuVnWuRiPiNmUoCiRkR0Pa[4NkZ`Co[o\u000biRkR\"")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0006n[oR\u007fZo^oFk_fFn[oSrYmFl[rYfFnYrXkKnYrYnKm]r_kR\u007fZoZmFjKnX)S3^\u007fYnKnY\u007fYnKn\\\u007fZlKmZ\u007f_7RoX3YnFkKmZrZlKfFmZ\u007f_rYn\u001drS%"
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD, LineEndLength.NONE, LineEndWidth.NONE, null, sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000emUlChNmUlCaSj\u000biRkR\"")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.TRIANGLE_ARROW_HEAD,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0006nZm\\\u007fYnYoFk_fFm[o]rRr_mFm^rXfFlSrYjFlSrSr_lKgFlS\u007fYjFm^\u007fXfFfKkYr_kR\u007fYo[i\u001dnX3FkKfKfKkY\u007fYjKlS\u007fXgKm^\u007f_mKf\u0003f[l\u0007kYrR\u007fXgFm^\u007fYiFlS\u007fSr_m\u001drR%"
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(LineEndType.DIAMOND, LineEndLength.NONE, LineEndWidth.NONE, null, sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("5SxS0Rh\u0015iS0NiS\""));
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.DIAMOND,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2[\u007f^i_\u007f^i_\u007f^i\\\u007f^i\\r^i\\r^i\\r^i_%")
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.NO_END,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u000ehCjRh[.RoCiT4RjClQxPhCkWxP`CjRxWkClCjZu[xPhNjRxQmNjUxRkNkWxPlPuRmPjCkPaCiVjSxRkClQxQaCkWxPaCjRxWjClClQuRjCkWuPhCjRuWj\u0015uPaNiQ4NlClNlWhNiZa[uZuWjNjVuPaNk[uQmNlPu[uWjC`Nk[xQmNjUxPaN`ClQ\""
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.OVAL,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "2_iY\u007fZnZgFn[mFmRrZoYr^nFfXr\\mFhYrRlFjZrZoYrYfFn[mFnXrZo^\u007fZlFn[mKmRrZo]\u007f^nFn[mKhYrSfKfXr\\mKn[mFj[\u007fZoYrXkKn[iFfKn[nKfKn[iKl_\u007fRgKj[\u007fRlKhY\u007f\\mKgR\u007f^nKn[mKmR\u007fZo]\u007fZlKn[mFnX\u007fZo^rYfKn[mFjZ\u007fZoYr\\mKfXrRlKhYrRgKjZrZo]\u007fYfFn[nKnX%"
         )
      );
      spr_u2553__u2594_/* $VF was: spr╓▔ */(
         LineEndType.STEALTH_ARROW,
         LineEndLength.NONE,
         LineEndWidth.NONE,
         null,
         sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eiSiPxRlZiCiR`C`ZuVnTuRm[hNmUlCiV`SxRiWu[mCiPnNn[xRl[uWnCiUiNiTxRnRxRkCiVkClU\"")
      );
   }

   public static String spr_u21A0__u2594_/* $VF was: spr↠▔ */(LineEndType lineendtype) {
      int a;
      return (a = lineendtype.getValue() - 1) >= 0 && a < spr_u2026_.length ? spr_u2026_[a] : sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\n-\u0000:\u0019\u0000");
   }

   public static String spr_u2542__u2594_/* $VF was: spr╂▔ */(LineEndType lineendtype, LineEndLength lineendlength, LineEndWidth lineendwidth) {
      return spr_u203C_[spr_u2578__u2594_/* $VF was: spr╸▔ */(lineendtype, lineendlength, lineendwidth)];
   }

   public static void spr_u257D__u2593_(java.lang.String arg0, java.lang.String arg1, double arg2, double arg3, com.spire.presentation.LineEndType[] arg4, com.spire.presentation.LineEndLength[] arg5, com.spire.presentation.LineEndWidth[] arg6) {
      com.spire.presentation.packages.spralq recoveredValue0 = com.spire.presentation.packages.sprxkz.spr_u2031_;
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.spralq)(recoveredValue0)).get((java.lang.Object)(arg0));
      java.lang.Object[] recoveredValue2 = (java.lang.Object[])((java.lang.Object)(recoveredValue1));
      java.lang.Object[] recoveredValue3 = (java.lang.Object[])((java.lang.Object)(recoveredValue2));
      java.lang.Object[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.LineEndType recoveredValue5 = com.spire.presentation.LineEndType.UN_DEFINED;
      ((java.lang.Object[])(arg4))[0] = recoveredValue5;
      if (recoveredValue3 == null) {
         com.spire.presentation.LineEndType recoveredValue6 = arg4[0];
         com.spire.presentation.LineEndType recoveredValue7 = com.spire.presentation.LineEndType.UN_DEFINED;
         joinrecoveredValue8: {
   if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
            
            break joinrecoveredValue8;
         } else {
            com.spire.presentation.LineEndType recoveredValue10 = com.spire.presentation.LineEndType.TRIANGLE_ARROW_HEAD;
            ((java.lang.Object[])(arg4))[0] = recoveredValue10;
            
            break joinrecoveredValue8;
         }
         }
         double recoveredValue12 = (arg3 / arg2);
         double recoveredValue13 = recoveredValue12;
         int recoveredValue14 = (recoveredValue12 < 2.5D ? -1 : recoveredValue12 == 2.5D ? 0 : 1);
         joinrecoveredValue15: {
   if (recoveredValue14 >= 0) {
            int recoveredValue16 = (recoveredValue13 > 4.5D ? 1 : recoveredValue13 == 4.5D ? 0 : -1);
            if (recoveredValue16 <= 0) {
               com.spire.presentation.LineEndWidth recoveredValue17 = com.spire.presentation.LineEndWidth.MEDIUM;
               ((java.lang.Object[])(arg6))[0] = recoveredValue17;
               
               break joinrecoveredValue15;
            } else {
               com.spire.presentation.LineEndWidth recoveredValue19 = com.spire.presentation.LineEndWidth.WIDE;
               ((java.lang.Object[])(arg6))[0] = recoveredValue19;
               
               break joinrecoveredValue15;
            }
         } else {
            com.spire.presentation.LineEndWidth recoveredValue21 = com.spire.presentation.LineEndWidth.NARROW;
            ((java.lang.Object[])(arg6))[0] = recoveredValue21;
            
            break joinrecoveredValue15;
         }
         }
         com.spire.presentation.LineEndWidth recoveredValue23 = arg6[0];
         byte recoveredValue24 = ((com.spire.presentation.LineEndWidth)(recoveredValue23)).getValue();
         com.spire.presentation.LineEndLength recoveredValue25 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue24));
         ((java.lang.Object[])(arg5))[0] = recoveredValue25;
         com.spire.presentation.packages.sprgeja recoveredValue26 = com.spire.presentation.packages.sprdnaa.spr_u25A6__u25A5_((java.lang.String)(arg1));
         com.spire.presentation.packages.sprgeja recoveredValue27 = recoveredValue26;
         float recoveredValue28 = ((com.spire.presentation.packages.sprgeja)(recoveredValue26)).spr_u222B__u00AC_();
         double recoveredValue29 = (double)(recoveredValue28);
         float recoveredValue30 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
         double recoveredValue31 = (double)(recoveredValue30);
         double recoveredValue32 = (recoveredValue31 * 1.8D);
         int recoveredValue33 = (recoveredValue29 > recoveredValue32 ? 1 : recoveredValue29 == recoveredValue32 ? 0 : -1);
         joinrecoveredValue34: {
   if (recoveredValue33 <= 0) {
            float recoveredValue35 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u222B__u00AC_();
            double recoveredValue36 = (double)(recoveredValue35);
            float recoveredValue37 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
            double recoveredValue38 = (double)(recoveredValue37);
            double recoveredValue39 = (recoveredValue38 * 1.2D);
            int recoveredValue40 = (recoveredValue36 > recoveredValue39 ? 1 : recoveredValue36 == recoveredValue39 ? 0 : -1);
            if (recoveredValue40 <= 0) {
               float recoveredValue41 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
               double recoveredValue42 = (double)(recoveredValue41);
               float recoveredValue43 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u222B__u00AC_();
               double recoveredValue44 = (double)(recoveredValue43);
               double recoveredValue45 = (recoveredValue44 * 1.8D);
               int recoveredValue46 = (recoveredValue42 > recoveredValue45 ? 1 : recoveredValue42 == recoveredValue45 ? 0 : -1);
               if (recoveredValue46 <= 0) {
                  float recoveredValue47 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
                  double recoveredValue48 = (double)(recoveredValue47);
                  float recoveredValue49 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u222B__u00AC_();
                  double recoveredValue50 = (double)(recoveredValue49);
                  double recoveredValue51 = (recoveredValue50 * 1.2D);
                  int recoveredValue52 = (recoveredValue48 > recoveredValue51 ? 1 : recoveredValue48 == recoveredValue51 ? 0 : -1);
                  joinrecoveredValue53: {
            if (recoveredValue52 <= 0) {
                     
                     break joinrecoveredValue53;
                  } else {
                     com.spire.presentation.LineEndWidth recoveredValue55 = arg6[0];
                     byte recoveredValue56 = ((com.spire.presentation.LineEndWidth)(recoveredValue55)).getValue();
                     int recoveredValue57 = (recoveredValue56 + 1);
                     com.spire.presentation.LineEndLength recoveredValue58 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue57));
                     ((java.lang.Object[])(arg5))[0] = recoveredValue58;
                     
                     break joinrecoveredValue53;
                  }
                  }
                  
                  break joinrecoveredValue34;
               } else {
                  com.spire.presentation.LineEndWidth recoveredValue61 = arg6[0];
                  byte recoveredValue62 = ((com.spire.presentation.LineEndWidth)(recoveredValue61)).getValue();
                  int recoveredValue63 = (recoveredValue62 + 2);
                  com.spire.presentation.LineEndLength recoveredValue64 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue63));
                  ((java.lang.Object[])(arg5))[0] = recoveredValue64;
                  
                  break joinrecoveredValue34;
               }
            } else {
               com.spire.presentation.LineEndWidth recoveredValue66 = arg6[0];
               byte recoveredValue67 = ((com.spire.presentation.LineEndWidth)(recoveredValue66)).getValue();
               int recoveredValue68 = (recoveredValue67 - 1);
               com.spire.presentation.LineEndLength recoveredValue69 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue68));
               ((java.lang.Object[])(arg5))[0] = recoveredValue69;
               
               break joinrecoveredValue34;
            }
         } else {
            com.spire.presentation.LineEndWidth recoveredValue71 = arg6[0];
            byte recoveredValue72 = ((com.spire.presentation.LineEndWidth)(recoveredValue71)).getValue();
            int recoveredValue73 = (recoveredValue72 - 2);
            com.spire.presentation.LineEndLength recoveredValue74 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue73));
            ((java.lang.Object[])(arg5))[0] = recoveredValue74;
            
            break joinrecoveredValue34;
         }
         }
         com.spire.presentation.LineEndLength recoveredValue76 = arg5[0];
         byte recoveredValue77 = ((com.spire.presentation.LineEndLength)(recoveredValue76)).getValue();
         com.spire.presentation.LineEndLength recoveredValue78 = com.spire.presentation.LineEndLength.SHORT;
         byte recoveredValue79 = ((com.spire.presentation.LineEndLength)(recoveredValue78)).getValue();
         joinrecoveredValue80: {
   if (recoveredValue77 >= recoveredValue79) {
            
            break joinrecoveredValue80;
         } else {
            com.spire.presentation.LineEndLength recoveredValue82 = com.spire.presentation.LineEndLength.SHORT;
            ((java.lang.Object[])(arg5))[0] = recoveredValue82;
            
            break joinrecoveredValue80;
         }
         }
         com.spire.presentation.LineEndLength recoveredValue84 = arg5[0];
         byte recoveredValue85 = ((com.spire.presentation.LineEndLength)(recoveredValue84)).getValue();
         com.spire.presentation.LineEndLength recoveredValue86 = com.spire.presentation.LineEndLength.LONG;
         byte recoveredValue87 = ((com.spire.presentation.LineEndLength)(recoveredValue86)).getValue();
         joinrecoveredValue88: {
   if (recoveredValue85 <= recoveredValue87) {
            
            break joinrecoveredValue88;
         } else {
            com.spire.presentation.LineEndLength recoveredValue90 = com.spire.presentation.LineEndLength.LONG;
            ((java.lang.Object[])(arg5))[0] = recoveredValue90;
            
            break joinrecoveredValue88;
         }
         }
         return;
      } else {
         java.lang.Object recoveredValue92 = recoveredValue4[0];
         com.spire.presentation.LineEndType recoveredValue93 = (com.spire.presentation.LineEndType)((java.lang.Object)(recoveredValue92));
         ((java.lang.Object[])(arg4))[0] = recoveredValue93;
         java.lang.Object recoveredValue94 = recoveredValue4[1];
         com.spire.presentation.LineEndLength recoveredValue95 = (com.spire.presentation.LineEndLength)((java.lang.Object)(recoveredValue94));
         ((java.lang.Object[])(arg5))[0] = recoveredValue95;
         java.lang.Object recoveredValue96 = recoveredValue4[2];
         com.spire.presentation.LineEndWidth recoveredValue97 = (com.spire.presentation.LineEndWidth)((java.lang.Object)(recoveredValue96));
         ((java.lang.Object[])(arg6))[0] = recoveredValue97;
         com.spire.presentation.LineEndWidth recoveredValue98 = arg6[0];
         byte recoveredValue99 = ((com.spire.presentation.LineEndWidth)(recoveredValue98)).getValue();
         int recoveredValue100 = java.lang.Math.max((int)(0), (int)(recoveredValue99));
         int recoveredValue101 = (1 << recoveredValue100);
         int recoveredValue102 = (1 + recoveredValue101);
         double recoveredValue103 = (double)(recoveredValue102);
         double recoveredValue104 = (recoveredValue103 * arg2);
         double recoveredValue105 = (recoveredValue104 * 1.2D);
         double recoveredValue106 = recoveredValue105;
         double recoveredValue107 = (recoveredValue106 * 0.97D);
         int recoveredValue108 = (arg3 > recoveredValue107 ? 1 : arg3 == recoveredValue107 ? 0 : -1);
         if (recoveredValue108 <= 0) {
            com.spire.presentation.LineEndType recoveredValue109 = arg4[0];
            com.spire.presentation.LineEndType recoveredValue110 = com.spire.presentation.LineEndType.UN_DEFINED;
            joinrecoveredValue111: {
      if (((java.lang.Object)(recoveredValue109)) != ((java.lang.Object)(recoveredValue110))) {
               
               break joinrecoveredValue111;
            } else {
               com.spire.presentation.LineEndType recoveredValue113 = com.spire.presentation.LineEndType.TRIANGLE_ARROW_HEAD;
               ((java.lang.Object[])(arg4))[0] = recoveredValue113;
               
               break joinrecoveredValue111;
            }
            }
            double recoveredValue115 = (arg3 / arg2);
            double recoveredValue116 = recoveredValue115;
            int recoveredValue117 = (recoveredValue115 < 2.5D ? -1 : recoveredValue115 == 2.5D ? 0 : 1);
            joinrecoveredValue118: {
      if (recoveredValue117 >= 0) {
               int recoveredValue119 = (recoveredValue116 > 4.5D ? 1 : recoveredValue116 == 4.5D ? 0 : -1);
               if (recoveredValue119 <= 0) {
                  com.spire.presentation.LineEndWidth recoveredValue120 = com.spire.presentation.LineEndWidth.MEDIUM;
                  ((java.lang.Object[])(arg6))[0] = recoveredValue120;
                  
                  break joinrecoveredValue118;
               } else {
                  com.spire.presentation.LineEndWidth recoveredValue122 = com.spire.presentation.LineEndWidth.WIDE;
                  ((java.lang.Object[])(arg6))[0] = recoveredValue122;
                  
                  break joinrecoveredValue118;
               }
            } else {
               com.spire.presentation.LineEndWidth recoveredValue124 = com.spire.presentation.LineEndWidth.NARROW;
               ((java.lang.Object[])(arg6))[0] = recoveredValue124;
               
               break joinrecoveredValue118;
            }
            }
            com.spire.presentation.LineEndWidth recoveredValue126 = arg6[0];
            byte recoveredValue127 = ((com.spire.presentation.LineEndWidth)(recoveredValue126)).getValue();
            com.spire.presentation.LineEndLength recoveredValue128 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue127));
            ((java.lang.Object[])(arg5))[0] = recoveredValue128;
            com.spire.presentation.packages.sprgeja recoveredValue129 = com.spire.presentation.packages.sprdnaa.spr_u25A6__u25A5_((java.lang.String)(arg1));
            com.spire.presentation.packages.sprgeja recoveredValue130 = recoveredValue129;
            float recoveredValue131 = ((com.spire.presentation.packages.sprgeja)(recoveredValue129)).spr_u222B__u00AC_();
            double recoveredValue132 = (double)(recoveredValue131);
            float recoveredValue133 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u2525__uFEFF__u2014_();
            double recoveredValue134 = (double)(recoveredValue133);
            double recoveredValue135 = (recoveredValue134 * 1.8D);
            int recoveredValue136 = (recoveredValue132 > recoveredValue135 ? 1 : recoveredValue132 == recoveredValue135 ? 0 : -1);
            joinrecoveredValue137: {
      if (recoveredValue136 <= 0) {
               float recoveredValue138 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u222B__u00AC_();
               double recoveredValue139 = (double)(recoveredValue138);
               float recoveredValue140 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u2525__uFEFF__u2014_();
               double recoveredValue141 = (double)(recoveredValue140);
               double recoveredValue142 = (recoveredValue141 * 1.2D);
               int recoveredValue143 = (recoveredValue139 > recoveredValue142 ? 1 : recoveredValue139 == recoveredValue142 ? 0 : -1);
               if (recoveredValue143 <= 0) {
                  float recoveredValue144 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u2525__uFEFF__u2014_();
                  double recoveredValue145 = (double)(recoveredValue144);
                  float recoveredValue146 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u222B__u00AC_();
                  double recoveredValue147 = (double)(recoveredValue146);
                  double recoveredValue148 = (recoveredValue147 * 1.8D);
                  int recoveredValue149 = (recoveredValue145 > recoveredValue148 ? 1 : recoveredValue145 == recoveredValue148 ? 0 : -1);
                  if (recoveredValue149 <= 0) {
                     float recoveredValue150 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u2525__uFEFF__u2014_();
                     double recoveredValue151 = (double)(recoveredValue150);
                     float recoveredValue152 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u222B__u00AC_();
                     double recoveredValue153 = (double)(recoveredValue152);
                     double recoveredValue154 = (recoveredValue153 * 1.2D);
                     int recoveredValue155 = (recoveredValue151 > recoveredValue154 ? 1 : recoveredValue151 == recoveredValue154 ? 0 : -1);
                     joinrecoveredValue156: {
               if (recoveredValue155 <= 0) {
                        
                        break joinrecoveredValue156;
                     } else {
                        com.spire.presentation.LineEndWidth recoveredValue158 = arg6[0];
                        byte recoveredValue159 = ((com.spire.presentation.LineEndWidth)(recoveredValue158)).getValue();
                        int recoveredValue160 = (recoveredValue159 + 1);
                        com.spire.presentation.LineEndLength recoveredValue161 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue160));
                        ((java.lang.Object[])(arg5))[0] = recoveredValue161;
                        
                        break joinrecoveredValue156;
                     }
                     }
                     
                     break joinrecoveredValue137;
                  } else {
                     com.spire.presentation.LineEndWidth recoveredValue164 = arg6[0];
                     byte recoveredValue165 = ((com.spire.presentation.LineEndWidth)(recoveredValue164)).getValue();
                     int recoveredValue166 = (recoveredValue165 + 2);
                     com.spire.presentation.LineEndLength recoveredValue167 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue166));
                     ((java.lang.Object[])(arg5))[0] = recoveredValue167;
                     
                     break joinrecoveredValue137;
                  }
               } else {
                  com.spire.presentation.LineEndWidth recoveredValue169 = arg6[0];
                  byte recoveredValue170 = ((com.spire.presentation.LineEndWidth)(recoveredValue169)).getValue();
                  int recoveredValue171 = (recoveredValue170 - 1);
                  com.spire.presentation.LineEndLength recoveredValue172 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue171));
                  ((java.lang.Object[])(arg5))[0] = recoveredValue172;
                  
                  break joinrecoveredValue137;
               }
            } else {
               com.spire.presentation.LineEndWidth recoveredValue174 = arg6[0];
               byte recoveredValue175 = ((com.spire.presentation.LineEndWidth)(recoveredValue174)).getValue();
               int recoveredValue176 = (recoveredValue175 - 2);
               com.spire.presentation.LineEndLength recoveredValue177 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue176));
               ((java.lang.Object[])(arg5))[0] = recoveredValue177;
               
               break joinrecoveredValue137;
            }
            }
            com.spire.presentation.LineEndLength recoveredValue179 = arg5[0];
            byte recoveredValue180 = ((com.spire.presentation.LineEndLength)(recoveredValue179)).getValue();
            com.spire.presentation.LineEndLength recoveredValue181 = com.spire.presentation.LineEndLength.SHORT;
            byte recoveredValue182 = ((com.spire.presentation.LineEndLength)(recoveredValue181)).getValue();
            joinrecoveredValue183: {
      if (recoveredValue180 >= recoveredValue182) {
               
               break joinrecoveredValue183;
            } else {
               com.spire.presentation.LineEndLength recoveredValue185 = com.spire.presentation.LineEndLength.SHORT;
               ((java.lang.Object[])(arg5))[0] = recoveredValue185;
               
               break joinrecoveredValue183;
            }
            }
            com.spire.presentation.LineEndLength recoveredValue187 = arg5[0];
            byte recoveredValue188 = ((com.spire.presentation.LineEndLength)(recoveredValue187)).getValue();
            com.spire.presentation.LineEndLength recoveredValue189 = com.spire.presentation.LineEndLength.LONG;
            byte recoveredValue190 = ((com.spire.presentation.LineEndLength)(recoveredValue189)).getValue();
            joinrecoveredValue191: {
      if (recoveredValue188 <= recoveredValue190) {
               
               break joinrecoveredValue191;
            } else {
               com.spire.presentation.LineEndLength recoveredValue193 = com.spire.presentation.LineEndLength.LONG;
               ((java.lang.Object[])(arg5))[0] = recoveredValue193;
               
               break joinrecoveredValue191;
            }
            }
            return;
         } else {
            double recoveredValue195 = (recoveredValue106 * 1.03D);
            int recoveredValue196 = (arg3 < recoveredValue195 ? -1 : arg3 == recoveredValue195 ? 0 : 1);
            if (!(recoveredValue196 >= 0)) {
               return;
            }
            com.spire.presentation.LineEndType recoveredValue197 = arg4[0];
            com.spire.presentation.LineEndType recoveredValue198 = com.spire.presentation.LineEndType.UN_DEFINED;
            joinrecoveredValue199: {
      if (((java.lang.Object)(recoveredValue197)) != ((java.lang.Object)(recoveredValue198))) {
               
               break joinrecoveredValue199;
            } else {
               com.spire.presentation.LineEndType recoveredValue201 = com.spire.presentation.LineEndType.TRIANGLE_ARROW_HEAD;
               ((java.lang.Object[])(arg4))[0] = recoveredValue201;
               
               break joinrecoveredValue199;
            }
            }
            double recoveredValue203 = (arg3 / arg2);
            double recoveredValue204 = recoveredValue203;
            int recoveredValue205 = (recoveredValue203 < 2.5D ? -1 : recoveredValue203 == 2.5D ? 0 : 1);
            joinrecoveredValue206: {
      if (recoveredValue205 >= 0) {
               int recoveredValue207 = (recoveredValue204 > 4.5D ? 1 : recoveredValue204 == 4.5D ? 0 : -1);
               if (recoveredValue207 <= 0) {
                  com.spire.presentation.LineEndWidth recoveredValue208 = com.spire.presentation.LineEndWidth.MEDIUM;
                  ((java.lang.Object[])(arg6))[0] = recoveredValue208;
                  
                  break joinrecoveredValue206;
               } else {
                  com.spire.presentation.LineEndWidth recoveredValue210 = com.spire.presentation.LineEndWidth.WIDE;
                  ((java.lang.Object[])(arg6))[0] = recoveredValue210;
                  
                  break joinrecoveredValue206;
               }
            } else {
               com.spire.presentation.LineEndWidth recoveredValue212 = com.spire.presentation.LineEndWidth.NARROW;
               ((java.lang.Object[])(arg6))[0] = recoveredValue212;
               
               break joinrecoveredValue206;
            }
            }
            com.spire.presentation.LineEndWidth recoveredValue214 = arg6[0];
            byte recoveredValue215 = ((com.spire.presentation.LineEndWidth)(recoveredValue214)).getValue();
            com.spire.presentation.LineEndLength recoveredValue216 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue215));
            ((java.lang.Object[])(arg5))[0] = recoveredValue216;
            com.spire.presentation.packages.sprgeja recoveredValue217 = com.spire.presentation.packages.sprdnaa.spr_u25A6__u25A5_((java.lang.String)(arg1));
            com.spire.presentation.packages.sprgeja recoveredValue218 = recoveredValue217;
            float recoveredValue219 = ((com.spire.presentation.packages.sprgeja)(recoveredValue217)).spr_u222B__u00AC_();
            double recoveredValue220 = (double)(recoveredValue219);
            float recoveredValue221 = ((com.spire.presentation.packages.sprgeja)(recoveredValue218)).spr_u2525__uFEFF__u2014_();
            double recoveredValue222 = (double)(recoveredValue221);
            double recoveredValue223 = (recoveredValue222 * 1.8D);
            int recoveredValue224 = (recoveredValue220 > recoveredValue223 ? 1 : recoveredValue220 == recoveredValue223 ? 0 : -1);
            joinrecoveredValue225: {
      if (recoveredValue224 <= 0) {
               float recoveredValue226 = ((com.spire.presentation.packages.sprgeja)(recoveredValue218)).spr_u222B__u00AC_();
               double recoveredValue227 = (double)(recoveredValue226);
               float recoveredValue228 = ((com.spire.presentation.packages.sprgeja)(recoveredValue218)).spr_u2525__uFEFF__u2014_();
               double recoveredValue229 = (double)(recoveredValue228);
               double recoveredValue230 = (recoveredValue229 * 1.2D);
               int recoveredValue231 = (recoveredValue227 > recoveredValue230 ? 1 : recoveredValue227 == recoveredValue230 ? 0 : -1);
               if (recoveredValue231 <= 0) {
                  float recoveredValue232 = ((com.spire.presentation.packages.sprgeja)(recoveredValue218)).spr_u2525__uFEFF__u2014_();
                  double recoveredValue233 = (double)(recoveredValue232);
                  float recoveredValue234 = ((com.spire.presentation.packages.sprgeja)(recoveredValue218)).spr_u222B__u00AC_();
                  double recoveredValue235 = (double)(recoveredValue234);
                  double recoveredValue236 = (recoveredValue235 * 1.8D);
                  int recoveredValue237 = (recoveredValue233 > recoveredValue236 ? 1 : recoveredValue233 == recoveredValue236 ? 0 : -1);
                  if (recoveredValue237 <= 0) {
                     float recoveredValue238 = ((com.spire.presentation.packages.sprgeja)(recoveredValue218)).spr_u2525__uFEFF__u2014_();
                     double recoveredValue239 = (double)(recoveredValue238);
                     float recoveredValue240 = ((com.spire.presentation.packages.sprgeja)(recoveredValue218)).spr_u222B__u00AC_();
                     double recoveredValue241 = (double)(recoveredValue240);
                     double recoveredValue242 = (recoveredValue241 * 1.2D);
                     int recoveredValue243 = (recoveredValue239 > recoveredValue242 ? 1 : recoveredValue239 == recoveredValue242 ? 0 : -1);
                     joinrecoveredValue244: {
               if (recoveredValue243 <= 0) {
                        
                        break joinrecoveredValue244;
                     } else {
                        com.spire.presentation.LineEndWidth recoveredValue246 = arg6[0];
                        byte recoveredValue247 = ((com.spire.presentation.LineEndWidth)(recoveredValue246)).getValue();
                        int recoveredValue248 = (recoveredValue247 + 1);
                        com.spire.presentation.LineEndLength recoveredValue249 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue248));
                        ((java.lang.Object[])(arg5))[0] = recoveredValue249;
                        
                        break joinrecoveredValue244;
                     }
                     }
                     
                     break joinrecoveredValue225;
                  } else {
                     com.spire.presentation.LineEndWidth recoveredValue252 = arg6[0];
                     byte recoveredValue253 = ((com.spire.presentation.LineEndWidth)(recoveredValue252)).getValue();
                     int recoveredValue254 = (recoveredValue253 + 2);
                     com.spire.presentation.LineEndLength recoveredValue255 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue254));
                     ((java.lang.Object[])(arg5))[0] = recoveredValue255;
                     
                     break joinrecoveredValue225;
                  }
               } else {
                  com.spire.presentation.LineEndWidth recoveredValue257 = arg6[0];
                  byte recoveredValue258 = ((com.spire.presentation.LineEndWidth)(recoveredValue257)).getValue();
                  int recoveredValue259 = (recoveredValue258 - 1);
                  com.spire.presentation.LineEndLength recoveredValue260 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue259));
                  ((java.lang.Object[])(arg5))[0] = recoveredValue260;
                  
                  break joinrecoveredValue225;
               }
            } else {
               com.spire.presentation.LineEndWidth recoveredValue262 = arg6[0];
               byte recoveredValue263 = ((com.spire.presentation.LineEndWidth)(recoveredValue262)).getValue();
               int recoveredValue264 = (recoveredValue263 - 2);
               com.spire.presentation.LineEndLength recoveredValue265 = com.spire.presentation.LineEndLength.getLineEndLengthFromValue((int)(recoveredValue264));
               ((java.lang.Object[])(arg5))[0] = recoveredValue265;
               
               break joinrecoveredValue225;
            }
            }
            com.spire.presentation.LineEndLength recoveredValue267 = arg5[0];
            byte recoveredValue268 = ((com.spire.presentation.LineEndLength)(recoveredValue267)).getValue();
            com.spire.presentation.LineEndLength recoveredValue269 = com.spire.presentation.LineEndLength.SHORT;
            byte recoveredValue270 = ((com.spire.presentation.LineEndLength)(recoveredValue269)).getValue();
            joinrecoveredValue271: {
      if (recoveredValue268 >= recoveredValue270) {
               
               break joinrecoveredValue271;
            } else {
               com.spire.presentation.LineEndLength recoveredValue273 = com.spire.presentation.LineEndLength.SHORT;
               ((java.lang.Object[])(arg5))[0] = recoveredValue273;
               
               break joinrecoveredValue271;
            }
            }
            com.spire.presentation.LineEndLength recoveredValue275 = arg5[0];
            byte recoveredValue276 = ((com.spire.presentation.LineEndLength)(recoveredValue275)).getValue();
            com.spire.presentation.LineEndLength recoveredValue277 = com.spire.presentation.LineEndLength.LONG;
            byte recoveredValue278 = ((com.spire.presentation.LineEndLength)(recoveredValue277)).getValue();
            joinrecoveredValue279: {
      if (recoveredValue276 <= recoveredValue278) {
               
               break joinrecoveredValue279;
            } else {
               com.spire.presentation.LineEndLength recoveredValue281 = com.spire.presentation.LineEndLength.LONG;
               ((java.lang.Object[])(arg5))[0] = recoveredValue281;
               
               break joinrecoveredValue279;
            }
            }
            return;
         }
      }
   }
}
