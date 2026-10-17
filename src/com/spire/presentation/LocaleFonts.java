package com.spire.presentation;

import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprdpo;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfjca;
import com.spire.presentation.packages.sprftca;
import com.spire.presentation.packages.sprgtca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprmhba;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class LocaleFonts {
   private TextFont spr_u00B6_;
   private TextFont spr_u201C_;
   private ExtensionList spr_u2018_;
   private static sprmy spr_u2020_;
   private static sprvqz spr_u2026_;
   private static spralq spr_u203C_ = new spralq();
   private spralq spr_u201D_ = new spralq();
   private TextFont spr_u2031_;

   public void setEastAsianFont(TextFont textfont) {
      this.spr_u00B6_ = textfont;
   }

   public String spr_u2586__u2156_(String s) {
      if (s != null && s.length() != 0) {
         sprfjca a;
         if ((a = (sprfjca)spr_u2020_.spr_u2447__u00A9_(s)) == null) {
            return null;
         } else {
            return this.spr_u201D_.containsKey(a.spr_u203C_) ? (String)this.spr_u201D_.get(a.spr_u203C_) : null;
         }
      } else {
         return null;
      }
   }

   public TextFont getEastAsianFont() {
      return this.spr_u00B6_;
   }

   static {
      String[] astring = new String[75];
      boolean flag1 = true;
      astring[0] = sprdpo.spr_u2156__u201C_("goG\u007f");
      astring[1] = sprmhba.spr_u2156__u201C_("\u0004w(k");
      astring[2] = sprdpo.spr_u2156__u201C_("dxHz");
      astring[3] = sprmhba.spr_u2156__u201C_("\u0007j5j");
      astring[4] = sprdpo.spr_u2156__u201C_("euCo");
      astring[5] = sprmhba.spr_u2156__u201C_("\u0014d$f");
      astring[6] = sprdpo.spr_u2156__u201C_("edTq");
      astring[7] = sprmhba.spr_u2156__u201C_("\u0001v7q");
      astring[8] = sprdpo.spr_u2156__u201C_("bxP|");
      astring[9] = sprmhba.spr_u2156__u201C_("\u0000q-l");
      astring[10] = sprdpo.spr_u2156__u201C_("axIo");
      astring[11] = sprmhba.spr_u2156__u201C_("\u0002j1m");
      astring[12] = sprdpo.spr_u2156__u201C_("aoCv");
      astring[13] = sprmhba.spr_u2156__u201C_("\u0002p/w");
      astring[14] = sprdpo.spr_u2156__u201C_("ahTh");
      astring[15] = sprmhba.spr_u2156__u201C_("\rd+l");
      astring[16] = sprdpo.spr_u2156__u201C_("n|Hz");
      astring[17] = sprmhba.spr_u2156__u201C_("\r`'w");
      astring[18] = sprdpo.spr_u2156__u201C_("ntT|");
      astring[19] = sprmhba.spr_u2156__u201C_("\u000ek!d");
      astring[20] = sprdpo.spr_u2156__u201C_("m|H|");
      astring[21] = sprmhba.spr_u2156__u201C_("\u000em(w");
      astring[22] = sprdpo.spr_u2156__u201C_("j|Ir");
      astring[23] = sprmhba.spr_u2156__u201C_("\td1k");
      astring[24] = sprdpo.spr_u2156__u201C_("kq_p");
      astring[25] = sprmhba.spr_u2156__u201C_("\bj+b");
      astring[26] = sprdpo.spr_u2156__u201C_("kdKo");
      astring[27] = sprmhba.spr_u2156__u201C_("\nb$h");
      astring[28] = sprdpo.spr_u2156__u201C_("oiGq");
      astring[29] = sprmhba.spr_u2156__u201C_("\nw<d");
      astring[30] = sprdpo.spr_u2156__u201C_("thHo");
      astring[31] = sprmhba.spr_u2156__u201C_("\u0016l+m");
      astring[32] = sprdpo.spr_u2156__u201C_("udT~");
      astring[33] = sprmhba.spr_u2156__u201C_("\u0011d(i");
      astring[34] = sprdpo.spr_u2156__u201C_("rxJh");
      astring[35] = sprmhba.spr_u2156__u201C_("\u0011m$d");
      astring[36] = sprdpo.spr_u2156__u201C_("ruGt");
      astring[37] = sprmhba.spr_u2156__u201C_("\u0011l'q");
      astring[38] = sprdpo.spr_u2156__u201C_("e|Hn");
      astring[39] = sprmhba.spr_u2156__u201C_("\u001cl,l");
      astring[40] = sprdpo.spr_u2156__u201C_("rzJz");
      astring[41] = sprmhba.spr_u2156__u201C_("\rd+j");
      astring[42] = sprdpo.spr_u2156__u201C_("dhNy");
      astring[43] = sprmhba.spr_u2156__u201C_("\u0011d\"g");
      astring[44] = sprdpo.spr_u2156__u201C_("doGt");
      astring[45] = sprmhba.spr_u2156__u201C_("\u0006u7q");
      astring[46] = sprdpo.spr_u2156__u201C_("jtK\u007f");
      astring[47] = sprmhba.spr_u2156__u201C_("\nv(d");
      astring[48] = sprdpo.spr_u2156__u201C_("uuGj");
      astring[49] = sprmhba.spr_u2156__u201C_("\tl+g");
      astring[50] = sprdpo.spr_u2156__u201C_("r|Jx");
      astring[51] = sprmhba.spr_u2156__u201C_("\u0010b$w");
      astring[52] = sprdpo.spr_u2156__u201C_("r|Jh");
      astring[53] = sprmhba.spr_u2156__u201C_("\u0007p\"l");
      astring[54] = sprdpo.spr_u2156__u201C_("aqGz");
      astring[55] = sprmhba.spr_u2156__u201C_("\u0011c+b");
      astring[56] = sprdpo.spr_u2156__u201C_("udJr");
      astring[57] = sprmhba.spr_u2156__u201C_("\u001du j");
      astring[58] = sprdpo.spr_u2156__u201C_("muGo");
      astring[59] = sprmhba.spr_u2156__u201C_("\u0007d)l");
      astring[60] = sprdpo.spr_u2156__u201C_("~nSe");
      astring[61] = sprmhba.spr_u2156__u201C_("\u0015m+}");
      astring[62] = sprdpo.spr_u2156__u201C_("vuGz");
      astring[63] = sprmhba.spr_u2156__u201C_("\u000bn*j");
      astring[64] = sprdpo.spr_u2156__u201C_("m|Jt");
      astring[65] = sprmhba.spr_u2156__u201C_("\t`5f");
      astring[66] = sprdpo.spr_u2156__u201C_("twHz");
      astring[67] = sprmhba.spr_u2156__u201C_("\u0016p+a");
      astring[68] = sprdpo.spr_u2156__u201C_("u|So");
      astring[69] = sprmhba.spr_u2156__u201C_("\u0006m$h");
      astring[70] = sprdpo.spr_u2156__u201C_("iqEv");
      astring[71] = sprmhba.spr_u2156__u201C_("\u0013d,l");
      astring[72] = sprdpo.spr_u2156__u201C_("e|Tt");
      astring[73] = sprmhba.spr_u2156__u201C_("\t|&l");
      astring[74] = sprdpo.spr_u2156__u201C_("jdBt");
      spr_u2026_ = new sprvqz(astring);
      sprfjca[] asprfjca = new sprfjca[208];
      boolean flag = true;
      boolean flag2 = false;
      asprfjca[0] = new sprfjca(sprmhba.spr_u2156__u201C_("d7(\u0016D"), sprdpo.spr_u2156__u201C_("goG\u007f"), sprftca.COMPLEX_SCRIPT);
      asprfjca[1] = new sprfjca(sprmhba.spr_u2156__u201C_("g\"(\u0007B"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[2] = new sprfjca(sprmhba.spr_u2156__u201C_("f$(\u0000V"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[3] = new sprfjca(sprmhba.spr_u2156__u201C_("\u007f-(\u0011R"), sprdpo.spr_u2156__u201C_("n|Hi"), sprftca.EAST_ASIAN);
      asprfjca[4] = new sprfjca(sprmhba.spr_u2156__u201C_("f6(\u0006_"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[5] = new sprfjca(sprmhba.spr_u2156__u201C_("a$(\u0001N"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[6] = new sprfjca(sprmhba.spr_u2156__u201C_("a (\u0001@"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[7] = new sprfjca(sprmhba.spr_u2156__u201C_("`)(\u0002W"), sprdpo.spr_u2156__u201C_("aoCv"), sprftca.LATIN);
      asprfjca[8] = new sprfjca(sprmhba.spr_u2156__u201C_("`+(\u0010V"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[9] = new sprfjca(sprmhba.spr_u2156__u201C_("c,(\u0003L"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[10] = new sprfjca(sprmhba.spr_u2156__u201C_("c7(\u0003W"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[11] = new sprfjca(sprmhba.spr_u2156__u201C_("m (\fI"), sprdpo.spr_u2156__u201C_("nxDo"), sprftca.COMPLEX_SCRIPT);
      asprfjca[12] = new sprfjca(sprmhba.spr_u2156__u201C_("m0(\rP"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[13] = new sprfjca(sprmhba.spr_u2156__u201C_("l6(\fV"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[14] = new sprfjca(sprmhba.spr_u2156__u201C_("l1(\fQ"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[15] = new sprfjca(sprmhba.spr_u2156__u201C_("o$(\u000fU"), sprdpo.spr_u2156__u201C_("lmGs"), sprftca.EAST_ASIAN);
      asprfjca[16] = new sprfjca(sprmhba.spr_u2156__u201C_("n*(\u000eW"), sprdpo.spr_u2156__u201C_("n|Hz"), sprftca.EAST_ASIAN);
      asprfjca[17] = new sprfjca(sprmhba.spr_u2156__u201C_("k)(\u000bI"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[18] = new sprfjca(sprmhba.spr_u2156__u201C_("k'(\u000bJ"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[19] = new sprfjca(sprmhba.spr_u2156__u201C_("u)(\u0015I"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[20] = new sprfjca(sprmhba.spr_u2156__u201C_("u1(\u0007W"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[21] = new sprfjca(sprmhba.spr_u2156__u201C_("w*(\u0017J"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[22] = new sprfjca(sprmhba.spr_u2156__u201C_("w0(\u0017P"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[23] = new sprfjca(sprmhba.spr_u2156__u201C_("m7(\rW"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[24] = new sprfjca(sprmhba.spr_u2156__u201C_("v.(\u0016N"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[25] = new sprfjca(sprmhba.spr_u2156__u201C_("v4(\u0004I"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[26] = new sprfjca(sprmhba.spr_u2156__u201C_("v3(\u0016@"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[27] = new sprfjca(sprmhba.spr_u2156__u201C_("q-(\u0011M"), sprdpo.spr_u2156__u201C_("ruGt"), sprftca.COMPLEX_SCRIPT);
      asprfjca[28] = new sprfjca(sprmhba.spr_u2156__u201C_("q7(\u0011W"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[29] = new sprfjca(sprmhba.spr_u2156__u201C_("p7(\u0015N"), sprdpo.spr_u2156__u201C_("goG\u007f"), sprftca.COMPLEX_SCRIPT);
      asprfjca[30] = new sprfjca(sprmhba.spr_u2156__u201C_("l!(\fA"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[31] = new sprfjca(sprmhba.spr_u2156__u201C_("p.(\u0010D"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[32] = new sprfjca(sprmhba.spr_u2156__u201C_("g (\u0007\\"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[33] = new sprfjca(sprmhba.spr_u2156__u201C_("v)(\u0016L"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[34] = new sprfjca(sprmhba.spr_u2156__u201C_("`1(\u0000@"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[35] = new sprfjca(sprmhba.spr_u2156__u201C_("i3(\tS"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[36] = new sprfjca(sprmhba.spr_u2156__u201C_("i1(\tQ"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[37] = new sprfjca(sprmhba.spr_u2156__u201C_("c$(\fW"), sprdpo.spr_u2156__u201C_("goG\u007f"), sprftca.COMPLEX_SCRIPT);
      asprfjca[38] = new sprfjca(sprmhba.spr_u2156__u201C_("m<(\u0004H"), sprdpo.spr_u2156__u201C_("goKs"), sprftca.LATIN);
      asprfjca[39] = new sprfjca(sprmhba.spr_u2156__u201C_("$\u007fhI$q+(\u0004_"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[40] = new sprfjca(sprmhba.spr_u2156__u201C_("`0(\u0000V"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[41] = new sprfjca(sprmhba.spr_u2156__u201C_("h.(\bN"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[42] = new sprfjca(sprmhba.spr_u2156__u201C_("d#(\u001fD"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[43] = new sprfjca(sprmhba.spr_u2156__u201C_("n$(\u0002@"), sprdpo.spr_u2156__u201C_("axIo"), sprftca.LATIN);
      asprfjca[44] = new sprfjca(sprmhba.spr_u2156__u201C_("c*(\u0003J"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[45] = new sprfjca(sprmhba.spr_u2156__u201C_("m,(\fK"), sprdpo.spr_u2156__u201C_("bxP|"), sprftca.COMPLEX_SCRIPT);
      asprfjca[46] = new sprfjca(sprmhba.spr_u2156__u201C_("h6(\b\\"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[47] = new sprfjca(sprmhba.spr_u2156__u201C_("n.(\u000e_"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[48] = new sprfjca(sprmhba.spr_u2156__u201C_("n<(\u000eB"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[49] = new sprfjca(sprmhba.spr_u2156__u201C_("v2(\u000e@"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[50] = new sprfjca(sprmhba.spr_u2156__u201C_("0\u007fhI$q+(\u0010_"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[51] = new sprfjca(sprmhba.spr_u2156__u201C_("q1(\u0017P"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[52] = new sprfjca(sprmhba.spr_u2156__u201C_("u$(\fK"), sprdpo.spr_u2156__u201C_("ahTh"), sprftca.COMPLEX_SCRIPT);
      asprfjca[53] = new sprfjca(sprmhba.spr_u2156__u201C_("b0(\fK"), sprdpo.spr_u2156__u201C_("ahLo"), sprftca.COMPLEX_SCRIPT);
      asprfjca[54] = new sprfjca(sprmhba.spr_u2156__u201C_("q$(\fK"), sprdpo.spr_u2156__u201C_("r|Kq"), sprftca.COMPLEX_SCRIPT);
      asprfjca[55] = new sprfjca(sprmhba.spr_u2156__u201C_("q (\fK"), sprdpo.spr_u2156__u201C_("rxJh"), sprftca.COMPLEX_SCRIPT);
      asprfjca[56] = new sprfjca(sprmhba.spr_u2156__u201C_("n+(\fK"), sprdpo.spr_u2156__u201C_("msB|"), sprftca.COMPLEX_SCRIPT);
      asprfjca[57] = new sprfjca(sprmhba.spr_u2156__u201C_("h7(\fK"), sprdpo.spr_u2156__u201C_("bxP|"), sprftca.COMPLEX_SCRIPT);
      asprfjca[58] = new sprfjca(sprmhba.spr_u2156__u201C_("v$(\fK"), sprdpo.spr_u2156__u201C_("bxP|"), sprftca.COMPLEX_SCRIPT);
      asprfjca[59] = new sprfjca(sprmhba.spr_u2156__u201C_("h+(\bK"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[60] = new sprfjca(sprmhba.spr_u2156__u201C_("b)(\u0000V"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[61] = new sprfjca(sprmhba.spr_u2156__u201C_(".j.(\fK"), sprdpo.spr_u2156__u201C_("bxP|"), sprftca.COMPLEX_SCRIPT);
      asprfjca[62] = new sprfjca(sprmhba.spr_u2156__u201C_("6|7(\u0016\\"), sprdpo.spr_u2156__u201C_("udT~"), sprftca.COMPLEX_SCRIPT);
      asprfjca[63] = new sprfjca(sprmhba.spr_u2156__u201C_("a3(\bS"), sprdpo.spr_u2156__u201C_("ruG|"), sprftca.COMPLEX_SCRIPT);
      asprfjca[64] = new sprfjca(sprmhba.spr_u2156__u201C_("d7(\fT"), sprdpo.spr_u2156__u201C_("goG\u007f"), sprftca.COMPLEX_SCRIPT);
      asprfjca[65] = new sprfjca(sprmhba.spr_u2156__u201C_("\u007f-(\u0006K"), sprdpo.spr_u2156__u201C_("n|Hn"), sprftca.EAST_ASIAN);
      asprfjca[66] = new sprfjca(sprmhba.spr_u2156__u201C_("a (\u0006M"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[67] = new sprfjca(sprmhba.spr_u2156__u201C_("`+(\u0002G"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[68] = new sprfjca(sprmhba.spr_u2156__u201C_("`6(\b]"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[69] = new sprfjca(sprmhba.spr_u2156__u201C_("c7(\u0007@"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[70] = new sprfjca(sprmhba.spr_u2156__u201C_("l1(\u0006M"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[71] = new sprfjca(sprmhba.spr_u2156__u201C_("k)(\u0007@"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[72] = new sprfjca(sprmhba.spr_u2156__u201C_("k+(\u000bJ"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[73] = new sprfjca(sprmhba.spr_u2156__u201C_("u1(\u0015Q"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[74] = new sprfjca(sprmhba.spr_u2156__u201C_("6whI$q+(\u0006V"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[75] = new sprfjca(sprmhba.spr_u2156__u201C_("v3(\u0003L"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[76] = new sprfjca(sprmhba.spr_u2156__u201C_("$\u007fhF<w)(\u0004_"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[77] = new sprfjca(sprmhba.spr_u2156__u201C_("h6(\u0007K"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[78] = new sprfjca(sprmhba.spr_u2156__u201C_("0\u007fhF<w)(\u0010_"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[79] = new sprfjca(sprmhba.spr_u2156__u201C_("d7(\u0000B"), sprdpo.spr_u2156__u201C_("goG\u007f"), sprftca.COMPLEX_SCRIPT);
      asprfjca[80] = new sprfjca(sprmhba.spr_u2156__u201C_("\u007f-(\rN"), sprdpo.spr_u2156__u201C_("n|Hi"), sprftca.EAST_ASIAN);
      asprfjca[81] = new sprfjca(sprmhba.spr_u2156__u201C_("a (\u0004Q"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[82] = new sprfjca(sprmhba.spr_u2156__u201C_("`+(\u0004P"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[83] = new sprfjca(sprmhba.spr_u2156__u201C_("`6(\u0000V"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[84] = new sprfjca(sprmhba.spr_u2156__u201C_("c7(\u0006D"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[85] = new sprfjca(sprmhba.spr_u2156__u201C_("6whF<w)(\u0006V"), sprdpo.spr_u2156__u201C_("edTq"), sprftca.LATIN);
      asprfjca[86] = new sprfjca(sprmhba.spr_u2156__u201C_("d7(\t\\"), sprdpo.spr_u2156__u201C_("goG\u007f"), sprftca.COMPLEX_SCRIPT);
      asprfjca[87] = new sprfjca(sprmhba.spr_u2156__u201C_("\u007f-(\u0016B"), sprdpo.spr_u2156__u201C_("n|Hn"), sprftca.EAST_ASIAN);
      asprfjca[88] = new sprfjca(sprmhba.spr_u2156__u201C_("a (\tP"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[89] = new sprfjca(sprmhba.spr_u2156__u201C_("`+(\u0006D"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[90] = new sprfjca(sprmhba.spr_u2156__u201C_("`6(\u0002Q"), sprdpo.spr_u2156__u201C_("j|Rs"), sprftca.LATIN);
      asprfjca[91] = new sprfjca("fr-CH", sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[92] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0bG"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[93] = new sprfjca(sprdpo.spr_u2156__u201C_("gN0kR"), sprmhba.spr_u2156__u201C_("\rd+q"), sprftca.EAST_ASIAN);
      asprfjca[94] = new sprfjca(sprdpo.spr_u2156__u201C_("yC0jT"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[95] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0hG"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[96] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0eO"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[97] = new sprfjca(sprdpo.spr_u2156__u201C_("{T0jH"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[98] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0k\\"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[99] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0oX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[100] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0v\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[101] = new sprfjca(sprdpo.spr_u2156__u201C_("{T0k^"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[102] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0rS"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[103] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0|\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[104] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0bR"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[105] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0iP"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[106] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0lP"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[107] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0pX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[108] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0\u007fX"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[109] = new sprfjca(sprdpo.spr_u2156__u201C_("Cs\u000b-\u0014$"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[110] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0eR"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[111] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0uD"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[112] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0dG"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[113] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0vX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[114] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0lR"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[115] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0rI"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[116] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0gO"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[117] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0j_"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[118] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0|J"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[119] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0c^"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[120] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0mJ"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[121] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0vU"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[122] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0eQ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[123] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0gX"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[124] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0sD"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[125] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0dU"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[126] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0vD"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[127] = new sprfjca(sprdpo.spr_u2156__u201C_("|T0w\\"), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[128] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0dR"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[129] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0uK"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[130] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0nS"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[131] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0hT"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[132] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0vO"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[133] = new sprfjca(sprdpo.spr_u2156__u201C_("|K0cI"), sprmhba.spr_u2156__u201C_("\u0000q-l"), sprftca.LATIN);
      asprfjca[134] = new sprfjca(sprdpo.spr_u2156__u201C_("i\\p\u000bQGiH0bG"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[135] = new sprfjca(sprdpo.spr_u2156__u201C_("Oh\u000bQGiH0e\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[136] = new sprfjca(sprdpo.spr_u2156__u201C_("UpG0hR"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[137] = new sprfjca(sprdpo.spr_u2156__u201C_("Ks\u000bPIsA0eS"), sprmhba.spr_u2156__u201C_("\bj+b"), sprftca.COMPLEX_SCRIPT);
      asprfjca[138] = new sprfjca(sprdpo.spr_u2156__u201C_("zB0a_"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[139] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0kD"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[140] = new sprfjca(sprdpo.spr_u2156__u201C_("VoU0g["), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[141] = new sprfjca(sprdpo.spr_u2156__u201C_("\u007fH0dY"), sprmhba.spr_u2156__u201C_("\u0007`+b"), sprftca.COMPLEX_SCRIPT);
      asprfjca[142] = new sprfjca(sprdpo.spr_u2156__u201C_("jI0uS"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[143] = new sprfjca(sprdpo.spr_u2156__u201C_("oQ0tJ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[144] = new sprfjca(sprdpo.spr_u2156__u201C_("WhR0aI"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[145] = new sprfjca(sprdpo.spr_u2156__u201C_("U|N0tH"), sprmhba.spr_u2156__u201C_("\u0006|7i"), sprftca.LATIN);
      asprfjca[146] = new sprfjca(sprdpo.spr_u2156__u201C_("AnQ0`O"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[147] = new sprfjca(sprdpo.spr_u2156__u201C_("~I0`O"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[148] = new sprfjca(sprdpo.spr_u2156__u201C_("rE0`O"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[149] = new sprfjca(sprdpo.spr_u2156__u201C_("pO0hG"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[150] = new sprfjca(sprdpo.spr_u2156__u201C_("zG0oX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[151] = new sprfjca(sprdpo.spr_u2156__u201C_("nC0uX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[152] = new sprfjca(sprdpo.spr_u2156__u201C_("\u007fT0`O"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[153] = new sprfjca(sprdpo.spr_u2156__u201C_("UpH0`T"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[154] = new sprfjca(sprdpo.spr_u2156__u201C_("KrN0e\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[155] = new sprfjca(sprdpo.spr_u2156__u201C_("GoH0eQ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[156] = new sprfjca(sprdpo.spr_u2156__u201C_("tO0eS"), sprmhba.spr_u2156__u201C_("\u001cl,l"), sprftca.EAST_ASIAN);
      asprfjca[157] = new sprfjca(sprdpo.spr_u2156__u201C_("BnD0bX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[158] = new sprfjca(sprdpo.spr_u2156__u201C_("tA0hZ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[159] = new sprfjca(sprdpo.spr_u2156__u201C_("vJ0aQ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[160] = new sprfjca(sprdpo.spr_u2156__u201C_("qD0jH"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[161] = new sprfjca(sprdpo.spr_u2156__u201C_("\u007fG0tH"), sprmhba.spr_u2156__u201C_("\u0006|7i"), sprftca.LATIN);
      asprfjca[162] = new sprfjca(sprdpo.spr_u2156__u201C_("HnI0|\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[163] = new sprfjca(sprdpo.spr_u2156__u201C_("Wh\\0dR"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[164] = new sprfjca(sprdpo.spr_u2156__u201C_("dI0hZ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[165] = new sprfjca(sprdpo.spr_u2156__u201C_("N|\u000bQGiH0hZ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[166] = new sprfjca(sprdpo.spr_u2156__u201C_("@tJ0vU"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[167] = new sprfjca(sprdpo.spr_u2156__u201C_("mU0g["), sprmhba.spr_u2156__u201C_("\u0004w$g"), sprftca.COMPLEX_SCRIPT);
      asprfjca[168] = new sprfjca(sprdpo.spr_u2156__u201C_("{_0hQ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[169] = new sprfjca(sprdpo.spr_u2156__u201C_("sC0hM"), sprmhba.spr_u2156__u201C_("\u0001`3d"), sprftca.COMPLEX_SCRIPT);
      asprfjca[170] = new sprfjca(sprdpo.spr_u2156__u201C_("nC0hR"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[171] = new sprfjca(sprdpo.spr_u2156__u201C_("Oh\u000b^GsU0e\\"), sprmhba.spr_u2156__u201C_("\u0006d+v"), sprftca.LATIN);
      asprfjca[172] = new sprfjca(sprdpo.spr_u2156__u201C_("Uo\u000bQGiH0tN"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[173] = new sprfjca(sprdpo.spr_u2156__u201C_("nO0jV"), sprmhba.spr_u2156__u201C_("\u0016l+m"), sprftca.COMPLEX_SCRIPT);
      asprfjca[174] = new sprfjca(sprdpo.spr_u2156__u201C_("Uo\u000b^_oJ0tN"), sprmhba.spr_u2156__u201C_("\u0006|7i"), sprftca.LATIN);
      asprfjca[175] = new sprfjca(sprdpo.spr_u2156__u201C_("qI0j\\"), sprmhba.spr_u2156__u201C_("\td*j"), sprftca.COMPLEX_SCRIPT);
      asprfjca[176] = new sprfjca(sprdpo.spr_u2156__u201C_("vK0mU"), sprmhba.spr_u2156__u201C_("\u000em(w"), sprftca.COMPLEX_SCRIPT);
      asprfjca[177] = new sprfjca(sprdpo.spr_u2156__u201C_("~_0a_"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[178] = new sprfjca(sprdpo.spr_u2156__u201C_("\u007fI0eS"), sprmhba.spr_u2156__u201C_("\u0011l'q"), sprftca.COMPLEX_SCRIPT);
      asprfjca[179] = new sprfjca(sprdpo.spr_u2156__u201C_("UpU0`T"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[180] = new sprfjca(sprdpo.spr_u2156__u201C_("|U0oS"), sprmhba.spr_u2156__u201C_("\u0007`+b"), sprftca.COMPLEX_SCRIPT);
      asprfjca[181] = new sprfjca(sprdpo.spr_u2156__u201C_("pJ0oS"), sprmhba.spr_u2156__u201C_("\bi<h"), sprftca.COMPLEX_SCRIPT);
      asprfjca[182] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0oS"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[183] = new sprfjca(sprdpo.spr_u2156__u201C_("rT0oS"), sprmhba.spr_u2156__u201C_("\nw<d"), sprftca.COMPLEX_SCRIPT);
      asprfjca[184] = new sprfjca(sprdpo.spr_u2156__u201C_("\u007fH0oS"), sprmhba.spr_u2156__u201C_("\u0007`+b"), sprftca.COMPLEX_SCRIPT);
      asprfjca[185] = new sprfjca(sprdpo.spr_u2156__u201C_("iM0rP"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[186] = new sprfjca(sprdpo.spr_u2156__u201C_("Dn\u000bQGiH0d\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[187] = new sprfjca(sprdpo.spr_u2156__u201C_("pR0kI"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[188] = new sprfjca(sprdpo.spr_u2156__u201C_("Uo\u000b^_oJ0kX"), sprmhba.spr_u2156__u201C_("\u0006|7i"), sprftca.LATIN);
      asprfjca[189] = new sprfjca(sprdpo.spr_u2156__u201C_("nC0`T"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[190] = new sprfjca(sprdpo.spr_u2156__u201C_("gS0|\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[191] = new sprfjca(sprdpo.spr_u2156__u201C_("eN0|\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[192] = new sprfjca(sprdpo.spr_u2156__u201C_("iH0|\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[193] = new sprfjca(sprdpo.spr_u2156__u201C_("NnD0bX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[194] = new sprfjca(sprdpo.spr_u2156__u201C_("Dn\u000b^_oJ0d\\"), sprmhba.spr_u2156__u201C_("\u0006|7i"), sprftca.LATIN);
      asprfjca[195] = new sprfjca(sprdpo.spr_u2156__u201C_("Rz\u000b^_oJ0rW"), sprmhba.spr_u2156__u201C_("\u0006|7i"), sprftca.LATIN);
      asprfjca[196] = new sprfjca(sprdpo.spr_u2156__u201C_("Uo\u000bQGiH0d\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[197] = new sprfjca(sprdpo.spr_u2156__u201C_("UpL0hR"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[198] = new sprfjca(sprdpo.spr_u2156__u201C_("oK0eU"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[199] = new sprfjca(sprdpo.spr_u2156__u201C_("UpL0uX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[200] = new sprfjca(sprdpo.spr_u2156__u201C_("Wh\\0c^"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[201] = new sprfjca(sprdpo.spr_u2156__u201C_("Wh\\0vX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[202] = new sprfjca(sprdpo.spr_u2156__u201C_("uT0d\\"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[203] = new sprfjca(sprdpo.spr_u2156__u201C_("Uo\u000bQGiH0kX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[204] = new sprfjca(sprdpo.spr_u2156__u201C_("UpG0uX"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[205] = new sprfjca(sprdpo.spr_u2156__u201C_("xH0uZ"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      asprfjca[206] = new sprfjca(sprdpo.spr_u2156__u201C_("Uo\u000b^_oJ0d\\"), sprmhba.spr_u2156__u201C_("\u0006|7i"), sprftca.LATIN);
      asprfjca[207] = new sprfjca(sprdpo.spr_u2156__u201C_("xU0sN"), sprmhba.spr_u2156__u201C_("\td1k"), sprftca.LATIN);
      spr_u2020_ = spr_u2589__u2155_(asprfjca);
   }

   public String spr_u251A__u2156_(String s) {
      return s != null && this.spr_u201D_.containsKey(s) ? (String)this.spr_u201D_.get(s) : this.spr_u2031_.getFontName();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String spr_u2013__u2157_(String s) {
      if (s != null && s.length() != 0) {
         sprfjca a;
         if ((a = (sprfjca)spr_u2020_.spr_u2447__u00A9_(s)) == null) {
            return this.spr_u2031_.getFontName();
         }

         if (this.spr_u201D_.containsKey(a.spr_u203C_)) {
            return (String)this.spr_u201D_.get(a.spr_u203C_);
         }

         switch (sprgtca.spr_u2031_[a.spr_u2031_.ordinal()]) {
            case 1:
            default:
               return this.spr_u2031_.getFontName();
            case 2:

               return this.spr_u00B6_.getFontName();
            case 3:
               return this.spr_u201C_.getFontName();
         }
      } else {
         return this.spr_u2031_.getFontName();
      }
   }

   public void setLatinFont(TextFont textfont) {
      this.spr_u2031_ = textfont;
   }

   public LocaleFonts() {
      this.spr_u2018_ = new ExtensionList();
   }

   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_(s, s1);
      this.spr_u2527__u2539_(sprhfrx);
   }

   public static sprftca spr_u2018__u2157_(String s) {
      if (s != null && s.length() != 0) {
         sprfjca a;
         return (a = (sprfjca)spr_u2020_.spr_u2447__u00A9_(s)) == null ? sprftca.LATIN : a.spr_u2031_;
      } else {
         return sprftca.LATIN;
      }
   }

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
      this.spr_u2120__u2539_(sprhfrx);
   }

   public TextFont getComplexScriptFont() {
      return this.spr_u201C_;
   }

   public TextFont getLatinFont() {
      return this.spr_u2031_;
   }

   public void spr_u2527__u2539_(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_("latin", s);
      this.spr_u2031_ = TextFont.spr_u2534__u3027_(sprhfrx);
      sprhfrx = sprhfr.spr_u2120__u253A_("ea", s);
      this.spr_u00B6_ = TextFont.spr_u2534__u3027_(sprhfrx);
      sprhfrx = sprhfr.spr_u2120__u253A_("cs", s);
      this.spr_u201C_ = TextFont.spr_u2534__u3027_(sprhfrx);
      Iterator iterator = sprhfr.iterator();

      label22:
      while (true) {
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            if ((sprhfrx = spresca.spr_u2527__u2158_((sprkgr)iterator.next(), sprhfr.class)) == null) {
               continue label22;
            }

            if (!"font".equals(sprhfrx.spr_u25A7__u253B_())) {
               iterator1 = iterator;
            } else {
               String ax = sprhfrx.spr_u258B__u253B_("script", "");
               String axx = sprhfrx.spr_u258B__u253B_("typeface", "");
               iterator1 = iterator;
               this.spr_u201D_.put(ax, axx);
            }
         }

         this.spr_u2018_.spr_u2504__u2538_(sprhfr);
         return;
      }
   }

   public void setComplexScriptFont(TextFont textfont) {
      this.spr_u201C_ = textfont;
   }


    private static  sprmy spr_u2589__u2155_(sprfjca ... rules) {
        int a;
        spralq a2 = new spralq();
        int n = a = 0;
        while (n < rules.length) {
            a2.spr_u2545__u00AC_(rules[a].spr_u201D_, rules[a++]);
            n = a;
        }
        return a2;
    }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new TextFont("Arial");
      }

      if (this.spr_u00B6_ == null) {
         this.spr_u00B6_ = new TextFont("Arial");
      }

      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new TextFont("Arial");
      }

      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u2031_.spr_u25A6__u2539_(target, "latin", a);
      this.spr_u00B6_.spr_u25A6__u2539_(target, "ea", a);
      this.spr_u201C_.spr_u25A6__u2539_(target, "cs", a);

      Iterator ax;
      for (Iterator var10000 = ax = this.spr_u201D_.keySet().iterator(); var10000.hasNext(); var10000 = ax) {
         String axx = (String)ax.next();
         sprhfr axxx = target.spr_u25A1__u253B_("font", a);
         axxx.spr_u252E__u253B_("script", "", axx);
         axxx.spr_u252E__u253B_("typeface", "", (String)this.spr_u201D_.get(axx));
      }

      this.spr_u2018_.spr_u2021__u2539_(target);
   }
}
